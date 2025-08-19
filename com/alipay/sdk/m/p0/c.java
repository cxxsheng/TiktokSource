package com.alipay.sdk.m.p0;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public class c {
    public static String A;
    public static volatile c B;
    public static volatile b C;
    public static Context o;
    public static boolean p;
    public static d q;
    public static d r;
    public static d s;

    /* renamed from: t, reason: collision with root package name */
    public static Object f5139t = new Object();
    public static HandlerThread u;
    public static Handler v;
    public static String w;
    public static String x;
    public static String y;
    public static String z;

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z2, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        com_alipay_sdk_m_p0_c_1257939236_android_content_ContentResolver_registerContentObserver(contentResolver, uri, z2, contentObserver);
    }

    public static void com_alipay_sdk_m_p0_c_1257939236_android_content_ContentResolver_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z2, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100600, contentResolver)) {
            contentResolver.registerContentObserver(uri, z2, contentObserver);
            return;
        }
        Object[] objArr = {uri, Boolean.valueOf(z2), contentObserver};
        if (HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
            contentResolver.registerContentObserver(uri, z2, contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1257939236);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z2, contentObserver);
    }

    public boolean c() {
        return p;
    }

    public String b() {
        if (!c()) {
            return null;
        }
        a(4, (String) null);
        return A;
    }

    public static void f() {
        p = ProfileManager.VERSION.equals(a("persist.sys.identifierid.supported", "0"));
    }

    public static void g() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SqlWorkThread");
        u = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        a aVar = new a(u.getLooper());
        QmiHandler.setName2(aVar, "c_g_v");
        v = aVar;
    }

    public String a() {
        if (!c()) {
            return null;
        }
        String str = x;
        if (str != null) {
            return str;
        }
        a(0, (String) null);
        if (q == null) {
            a(o, 0, null);
        }
        return x;
    }

    public static class a extends TransmitHandler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_alipay_sdk_m_p0_c$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public a(Looper looper) {
            super(looper);
        }

        public void com_alipay_sdk_m_p0_c$a_fork_by_async_handleMessage(Message message) {
            if (message.what == 11) {
                String unused = c.w = c.C.a(message.getData().getInt("type"), message.getData().getString("appid"));
                synchronized (c.f5139t) {
                    c.f5139t.notify();
                }
            }
        }
    }

    public String a(String str) {
        if (!c()) {
            return null;
        }
        String str2 = z;
        if (str2 != null) {
            return str2;
        }
        a(2, str);
        if (s == null && z != null) {
            a(o, 2, str);
        }
        return z;
    }

    public String b(String str) {
        if (!c()) {
            return null;
        }
        String str2 = y;
        if (str2 != null) {
            return str2;
        }
        a(1, str);
        if (r == null && y != null) {
            a(o, 1, str);
        }
        return y;
    }

    public static c a(Context context) {
        if (B == null) {
            synchronized (c.class) {
                o = context.getApplicationContext();
                B = new c();
            }
        }
        if (C == null) {
            synchronized (c.class) {
                o = context.getApplicationContext();
                g();
                C = new b(o);
                f();
            }
        }
        return B;
    }

    public static String a(String str, String str2) {
        try {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str, "unknown"});
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    private void b(int i, String str) {
        Message messageObtainMessage = v.obtainMessage();
        messageObtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2) {
            bundle.putString("appid", str);
        }
        messageObtainMessage.setData(bundle);
        v.sendMessage(messageObtainMessage);
    }

    public void a(int i, String str) {
        synchronized (f5139t) {
            b(i, str);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                f5139t.wait(2000L);
            } catch (InterruptedException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (SystemClock.uptimeMillis() - jUptimeMillis < 2000) {
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                            }
                        } else {
                            String str2 = w;
                            if (str2 != null) {
                                z = str2;
                                w = null;
                            }
                        }
                        A = w;
                        w = null;
                    } else {
                        String str3 = w;
                        if (str3 != null) {
                            y = str3;
                            w = null;
                        }
                    }
                } else {
                    x = w;
                    w = null;
                }
            }
        }
    }

    public static void a(Context context, int i, String str) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    s = new d(B, 2, str);
                    ContentResolver contentResolver = context.getContentResolver();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("content://com.vivo.vms.IdProvider/IdentifierId/AAID_");
                    sb.append(str);
                    android_content_ContentResolver_fork_by_transmit_registerContentObserver(contentResolver, Uri.parse(StringBuilderCache.release(sb)), false, s);
                    return;
                }
                return;
            }
            r = new d(B, 1, str);
            ContentResolver contentResolver2 = context.getContentResolver();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("content://com.vivo.vms.IdProvider/IdentifierId/VAID_");
            sb2.append(str);
            android_content_ContentResolver_fork_by_transmit_registerContentObserver(contentResolver2, Uri.parse(StringBuilderCache.release(sb2)), false, r);
            return;
        }
        q = new d(B, 0, null);
        android_content_ContentResolver_fork_by_transmit_registerContentObserver(context.getContentResolver(), Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, q);
    }
}

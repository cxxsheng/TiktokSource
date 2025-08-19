package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes3.dex */
public class UserTrackMethodJniBridge {
    public static Context a;
    public static String b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static Class g;
    public static Class h;
    public static Class i;
    public static Constructor j;
    public static Method k;
    public static Method l;

    /* renamed from: m, reason: collision with root package name */
    public static Method f5135m;
    public static Method n;
    public static final char[] o = "0123456789abcdef".toCharArray();

    public static synchronized String a() {
        String str;
        String str2 = b;
        if (str2 == null || str2.length() == 0) {
            b = b();
        }
        str = b;
        return str.substring(0, str.length() / 8);
    }

    public static String a(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "";
        }
    }

    public static int addUtRecord(String str, int i2, int i3, String str2, long j2, String str3, String str4, String str5, String str6, String str7) {
        Map map;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
        if (utAvaiable() != 0 && str != null && str.length() != 0) {
            if (str2 == null) {
                str2 = "";
            }
            try {
                String strValueOf = String.valueOf(i2 % 100);
                HashMap map2 = new HashMap();
                map2.put("plugin", String.valueOf(i3));
                map2.put("pid", String.valueOf(Process.myPid()));
                map2.put("tid", String.valueOf(ThreadMethodProxy.currentThread().getId()));
                map2.put("time", String.valueOf(j2));
                if (d == 0) {
                    c = f.c(a) ? 1 : 0;
                    d = 1;
                }
                map2.put("ui", String.valueOf(c));
                map2.put("sid", a());
                map2.put(UserBox.TYPE, b());
                map2.put("msg", a(str3));
                map2.put("rsv1", a(str4));
                map2.put("rsv2", a(str5));
                map2.put("rsv3", a(str6));
                map2.put("rsv4", a(str7));
                Object objNewInstance = j.newInstance("Page_SecurityGuardSDK", 19999, str, str2, strValueOf, map2);
                if (objNewInstance != null && (map = (Map) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(k, objNewInstance, new Object[0])) != null && map.size() != 0 && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(l, h, new Object[0])) != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(f5135m, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0])) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(n, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, new Object[]{map});
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    public static String b() throws NoSuchAlgorithmException {
        try {
            String string = UUID.randomUUID().toString();
            String strValueOf = String.valueOf(System.nanoTime());
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(strValueOf);
            return bytesToHex(messageDigest.digest(StringBuilderCache.release(sb).getBytes("UTF-8")));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & 255;
            int i4 = i2 * 2;
            char[] cArr2 = o;
            cArr[i4] = cArr2[i3 >>> 4];
            cArr[i4 + 1] = cArr2[i3 & 15];
        }
        return new String(cArr);
    }

    public static String getStackTrace(int i2, int i3) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace == null || stackTrace.length <= 0 || i2 <= 0 || i3 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < stackTrace.length && i4 < i3 && sb.length() < i2; i5++) {
            if (i5 > 1) {
                i4++;
                StackTraceElement stackTraceElement = stackTrace[i5];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(stackTraceElement.getClassName());
                sb2.append(".");
                sb2.append(stackTraceElement.getMethodName());
                sb.append(StringBuilderCache.release(sb2));
                if (i5 < stackTrace.length - 1) {
                    sb.append("#");
                }
            }
        }
        return sb.toString();
    }

    public static void init(Context context) {
        if (context != null) {
            a = context;
        }
    }

    public static int utAvaiable() {
        if (f == 0) {
            synchronized (UserTrackMethodJniBridge.class) {
                if (f == 0) {
                    try {
                        g = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ut.mini.internal.UTOriginalCustomHitBuilder");
                        h = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ut.mini.UTAnalytics");
                        i = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ut.mini.UTTracker");
                        j = g.getConstructor(String.class, Integer.TYPE, String.class, String.class, String.class, Map.class);
                        k = g.getMethod("build", new Class[0]);
                        l = h.getMethod("getInstance", new Class[0]);
                        f5135m = h.getMethod("getDefaultTracker", new Class[0]);
                        n = i.getMethod("send", Map.class);
                        e = 1;
                    } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    }
                    f = 1;
                }
            }
        }
        return e;
    }
}

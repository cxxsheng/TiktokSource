package com.alipay.sdk.app;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.s.a;
import com.alipay.sdk.m.u.e;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;

/* loaded from: classes21.dex */
public final class PayResultActivity extends Activity {
    public static final HashMap<String, Object> c = new HashMap<>();
    public com.alipay.sdk.m.s.a a = null;

    public static final class b {
        public static volatile String a;
        public static volatile String b;
    }

    public boolean com_alipay_sdk_app_PayResultActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_alipay_sdk_app_PayResultActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_alipay_sdk_app_PayResultActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_alipay_sdk_app_PayResultActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    /* loaded from: classes19.dex */
    public static class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Activity a;

        @Override // java.lang.Runnable
        public void run() {
            this.a.finish();
        }

        public a(Activity activity) {
            this.a = activity;
        }
    }

    public static void a(String str) {
        b.b = com.alipay.sdk.m.j.b.a();
        a(c, str);
    }

    public static void com_alipay_sdk_app_PayResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(PayResultActivity payResultActivity) {
        payResultActivity.com_alipay_sdk_app_PayResultActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(payResultActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(PayResultActivity payResultActivity) {
        com_alipay_sdk_app_PayResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(payResultActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(payResultActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(PayResultActivity payResultActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(payResultActivity);
        payResultActivity.com_alipay_sdk_app_PayResultActivity__onResume$___twin___();
    }

    public static void com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(PayResultActivity payResultActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(payResultActivity);
        payResultActivity.com_alipay_sdk_app_PayResultActivity__onStart$___twin___();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        INVOKESPECIAL_com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        try {
            Intent intent = getIntent();
            if (!TextUtils.isEmpty(intent.getStringExtra("orderSuffix"))) {
                b.a = intent.getStringExtra("phonecashier.pay.hash");
                String stringExtra = intent.getStringExtra("orderSuffix");
                String stringExtra2 = intent.getStringExtra("externalPkgName");
                com.alipay.sdk.m.s.a aVarA = a.C0032a.a(intent);
                this.a = aVarA;
                if (aVarA == null) {
                    finish();
                }
                a(this, b.a, stringExtra, stringExtra2);
                a(this, 300);
                return;
            }
            if (this.a == null) {
                finish();
            }
            String stringExtra3 = intent.getStringExtra("phonecashier.pay.result");
            int intExtra = intent.getIntExtra("phonecashier.pay.resultOrderHash", 0);
            if (intExtra != 0 && TextUtils.equals(b.a, String.valueOf(intExtra))) {
                if (!TextUtils.isEmpty(stringExtra3)) {
                    a(stringExtra3, b.a);
                } else {
                    a(b.a);
                }
                b.a = "";
                a(this, 300);
                return;
            }
            com.alipay.sdk.m.s.a aVar = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected ");
            sb.append(b.a);
            sb.append(", got ");
            sb.append(intExtra);
            com.alipay.sdk.m.k.a.b(aVar, "biz", "SchemePayWrongHashEx", StringBuilderCache.release(sb));
            a(b.a);
            a(this, 300);
        } catch (Throwable unused) {
            finish();
        }
    }

    public static void a(String str, String str2) {
        b.b = str;
        a(c, str2);
    }

    public static boolean a(HashMap<String, Object> map, String str) {
        Object obj;
        if (map == null || str == null || (obj = map.get(str)) == null) {
            return false;
        }
        synchronized (obj) {
            obj.notifyAll();
        }
        return true;
    }

    public static void INVOKESPECIAL_com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void a(Activity activity, int i) {
        new TransmitHandler().postDelayed(new a(activity), i);
    }

    public static boolean com_alipay_sdk_app_PayResultActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(PayResultActivity payResultActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), payResultActivity.getClass().getName(), null);
        }
        return payResultActivity.com_alipay_sdk_app_PayResultActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public static void a(Activity activity, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            try {
                intent.setPackage("hk.alipay.wallet");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("alipayhk://platformapi/startApp?appId=20000125&schemePaySession=");
                sb.append(URLEncoder.encode(str, "UTF-8"));
                sb.append("&orderSuffix=");
                sb.append(URLEncoder.encode(str2, "UTF-8"));
                sb.append("&packageName=");
                sb.append(URLEncoder.encode(str3, "UTF-8"));
                sb.append("&externalPkgName=");
                sb.append(URLEncoder.encode(str3, "UTF-8"));
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
            } catch (UnsupportedEncodingException e) {
                e.a(e);
            }
            if (activity != null) {
                try {
                    AppJumpProxy.startActivity(activity, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_PayResultActivity_a_android_app_Activity_startActivity"));
                } catch (Throwable unused) {
                    activity.finish();
                }
            }
        }
    }
}

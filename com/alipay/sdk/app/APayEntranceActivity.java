package com.alipay.sdk.app;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.j.b;
import com.alipay.sdk.m.s.a;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class APayEntranceActivity extends Activity {
    public static final ConcurrentHashMap<String, a> h = new ConcurrentHashMap<>();
    public String a;
    public String b;
    public com.alipay.sdk.m.s.a c;

    public interface a {
        void a(String str);
    }

    public boolean com_alipay_sdk_app_APayEntranceActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_alipay_sdk_app_APayEntranceActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_alipay_sdk_app_APayEntranceActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_alipay_sdk_app_APayEntranceActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_alipay_sdk_app_APayEntranceActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_alipay_sdk_app_APayEntranceActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void finish() {
        String str = this.b;
        com.alipay.sdk.m.k.a.a(this.c, "biz", "BSAFinish", str + "|" + TextUtils.isEmpty(this.a));
        if (TextUtils.isEmpty(this.a)) {
            this.a = b.a();
            com.alipay.sdk.m.s.a aVar = this.c;
            if (aVar != null) {
                aVar.b(true);
            }
        }
        if (str != null) {
            a aVarRemove = h.remove(str);
            if (aVarRemove != null) {
                aVarRemove.a(this.a);
            } else {
                com.alipay.sdk.m.k.a.b(this.c, "wr", "refNull", "session=".concat(str));
            }
        }
        try {
            super.finish();
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(this.c, "wr", "APStartFinish", th);
        }
    }

    public static void com_alipay_sdk_app_APayEntranceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(APayEntranceActivity aPayEntranceActivity) {
        aPayEntranceActivity.com_alipay_sdk_app_APayEntranceActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(aPayEntranceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(APayEntranceActivity aPayEntranceActivity) {
        com_alipay_sdk_app_APayEntranceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(aPayEntranceActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(aPayEntranceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(APayEntranceActivity aPayEntranceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(aPayEntranceActivity);
        aPayEntranceActivity.com_alipay_sdk_app_APayEntranceActivity__onResume$___twin___();
    }

    public static void com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(APayEntranceActivity aPayEntranceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(aPayEntranceActivity);
        aPayEntranceActivity.com_alipay_sdk_app_APayEntranceActivity__onStart$___twin___();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        INVOKESPECIAL_com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        try {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                finish();
                return;
            }
            String string = extras.getString("ap_order_info");
            String string2 = extras.getString("ap_target_packagename");
            this.b = extras.getString("ap_session");
            String string3 = extras.getString("ap_local_info", "{}");
            if (!TextUtils.isEmpty(this.b)) {
                com.alipay.sdk.m.s.a aVarA = a.C0032a.a(this.b);
                this.c = aVarA;
                com.alipay.sdk.m.k.a.a(aVarA, "biz", "BSAEntryCreate", this.b + "|" + SystemClock.elapsedRealtime());
            }
            Intent intent = new Intent();
            intent.putExtra("order_info", string);
            intent.putExtra("localInfo", string3);
            intent.setClassName(string2, "com.alipay.android.app.flybird.ui.window.FlyBirdWindowActivity");
            try {
                AppJumpProxy.startActivityForResult(this, intent, 1000, TokenCert.with("bpea-auto_create_com_alipay_sdk_app_APayEntranceActivity_onCreate_android_app_Activity_startActivityForResult"));
            } catch (Throwable th) {
                com.alipay.sdk.m.k.a.a(this.c, "wr", "APStartEx", th);
                finish();
            }
            if (this.c != null) {
                Context applicationContext = getApplicationContext();
                com.alipay.sdk.m.s.a aVar = this.c;
                com.alipay.sdk.m.k.a.a(applicationContext, aVar, string, aVar.d);
                this.c.a(true);
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    public static void INVOKESPECIAL_com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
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

    public static boolean com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(APayEntranceActivity aPayEntranceActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), aPayEntranceActivity.getClass().getName(), null);
        }
        return aPayEntranceActivity.com_alipay_sdk_app_APayEntranceActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public void com_alipay_sdk_app_APayEntranceActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        com.alipay.sdk.m.k.a.a(this.c, "biz", "BSAOnAR", this.b + "|" + i + Constants.ACCEPT_TIME_SEPARATOR_SP + i2);
        if (i == 1000) {
            if (intent != null) {
                try {
                    this.a = intent.getStringExtra("result");
                } catch (Throwable unused) {
                }
            }
            finish();
        }
    }

    public static void com_alipay_sdk_app_APayEntranceActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(APayEntranceActivity aPayEntranceActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(aPayEntranceActivity.getClass().getSimpleName());
        }
        aPayEntranceActivity.com_alipay_sdk_app_APayEntranceActivity__onActivityResult$___twin___(i, i2, intent);
    }
}

package com.alibaba.alibclinkpartner.simple;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes53.dex */
public class ALSLEntranceActivity extends Activity {
    public boolean com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        INVOKESPECIAL_com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(ALSLEntranceActivity aLSLEntranceActivity) {
        aLSLEntranceActivity.com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(aLSLEntranceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(ALSLEntranceActivity aLSLEntranceActivity) {
        com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(aLSLEntranceActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(aLSLEntranceActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(ALSLEntranceActivity aLSLEntranceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(aLSLEntranceActivity);
        aLSLEntranceActivity.com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onResume$___twin___();
    }

    public static void com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(ALSLEntranceActivity aLSLEntranceActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(aLSLEntranceActivity);
        aLSLEntranceActivity.com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onStart$___twin___();
    }

    public static void INVOKESPECIAL_com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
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

    public static boolean com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(ALSLEntranceActivity aLSLEntranceActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), aLSLEntranceActivity.getClass().getName(), null);
        }
        return aLSLEntranceActivity.com_alibaba_alibclinkpartner_simple_ALSLEntranceActivity__onKeyDown$___twin___(i, keyEvent);
    }
}

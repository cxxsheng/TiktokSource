package com.bytedance.android.live.landscape;

import X.AbstractActivityC1618080s6F;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1297800jlf;
import X.C1297810jlg;
import Y.AObjectS165S0100000_28;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.depend.share.ShareScreenOrientation;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.List;

/* loaded from: classes22.dex */
public class LandscapeShareActivity extends AbstractActivityC1618080s6F {
    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01037c);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC1618080s6F
    public final C1297800jlf X3() {
        C1297800jlf c1297800jlfLIZ = C1297810jlg.LIZ(this);
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Integer.valueOf(ShareScreenOrientation.Landscape.getStatus()));
        c1297800jlfLIZ.getClass();
        c1297800jlfLIZ.c = mutableLiveData;
        c1297800jlfLIZ.b.observe(this, new AObjectS165S0100000_28(this, 1));
        c1297800jlfLIZ.d.observe(this, new AObjectS165S0100000_28(this, 2));
        return c1297800jlfLIZ;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        MatchShareParam matchShareParam = this.d;
        LandscapeShareFragment landscapeShareFragment = new LandscapeShareFragment();
        landscapeShareFragment.c = matchShareParam;
        this.a = landscapeShareFragment;
        W3(Boolean.TRUE, landscapeShareFragment);
    }

    @Override // X.AbstractActivityC1618080s6F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.lan.lan44", "com_bytedance_android_live_landscape_LandscapeShareActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.lan.lan44", "com_bytedance_android_live_landscape_LandscapeShareActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC1618080s6F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.lan.lan44", "INVOKESPECIAL_com_bytedance_android_live_landscape_LandscapeShareActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        MatchShareParam matchShareParam = this.d;
        LandscapeShareFragment landscapeShareFragment = new LandscapeShareFragment();
        landscapeShareFragment.c = matchShareParam;
        this.a = landscapeShareFragment;
        W3(Boolean.TRUE, landscapeShareFragment);
    }

    @Override // X.AbstractActivityC1618080s6F, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
        super.onCreate(bundle);
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4366);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.lan.lan44", "com_bytedance_android_live_landscape_LandscapeShareActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveShareActivity", e.getMessage());
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}

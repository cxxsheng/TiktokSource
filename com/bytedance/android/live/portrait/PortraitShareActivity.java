package com.bytedance.android.live.portrait;

import X.AbstractActivityC1618080s6F;
import X.C071K;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1297800jlf;
import X.C1297810jlg;
import X.C1302760jtf;
import X.C1505605oB;
import X.C1617950s62;
import X.C1E8F;
import X.InterfaceC1297820jlh;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.share.ShareScreenOrientation;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class PortraitShareActivity extends AbstractActivityC1618080s6F implements C1E8F {
    public InterfaceC1297820jlh e = Y3();

    @Override // X.C1E8F
    public final void LJIIL() {
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01037b);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1617950s62 c1617950s62LIZ = C1302760jtf.LIZ(this.d);
        this.a = c1617950s62LIZ;
        W3(Boolean.TRUE, c1617950s62LIZ);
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
        mutableLiveData.setValue(Integer.valueOf(ShareScreenOrientation.Portrait.getStatus()));
        if (c1297800jlfLIZ != null) {
            c1297800jlfLIZ.c = mutableLiveData;
            MutableLiveData<Boolean> mutableLiveData2 = c1297800jlfLIZ.d;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(this, new AObjectS165S0100000_28(this, 3));
            }
        }
        return c1297800jlfLIZ;
    }

    public final InterfaceC1297820jlh Y3() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Integer value = new SSettingKey<Integer>() { // from class: X.04Uk
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return iHostBusiness.getAssignUiModeDelegate(this, 32, value.intValue());
        }
        return null;
    }

    @Override // X.AbstractActivityC1618080s6F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.por.por8", "com_bytedance_android_live_portrait_PortraitShareActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.por.por8", "com_bytedance_android_live_portrait_PortraitShareActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context newBase) {
        Context contextLIZIZ;
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        InterfaceC1297820jlh interfaceC1297820jlh = this.e;
        if (interfaceC1297820jlh != null) {
            interfaceC1297820jlh.LIZJ(newBase);
        }
        InterfaceC1297820jlh interfaceC1297820jlh2 = this.e;
        if (interfaceC1297820jlh2 == null || (contextLIZIZ = interfaceC1297820jlh2.LIZIZ(newBase)) == null) {
            contextLIZIZ = newBase;
        }
        super.attachBaseContext(contextLIZIZ);
        InterfaceC1297820jlh interfaceC1297820jlh3 = this.e;
        if (interfaceC1297820jlh3 != null) {
            interfaceC1297820jlh3.LIZ(newBase);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // X.AbstractActivityC1618080s6F, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.por.por8", "INVOKESPECIAL_com_bytedance_android_live_portrait_PortraitShareActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C1617950s62 c1617950s62LIZ = C1302760jtf.LIZ(this.d);
        this.a = c1617950s62LIZ;
        W3(Boolean.TRUE, c1617950s62LIZ);
    }

    @Override // X.AbstractActivityC1618080s6F, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
        C1505605oB.LIZ(getWindow());
        Window window = getWindow();
        if (window != null) {
            C1505605oB.LIZIZ(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
        if (this.e == null) {
            this.e = Y3();
        }
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4366);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.por.por8", "com_bytedance_android_live_portrait_PortraitShareActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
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

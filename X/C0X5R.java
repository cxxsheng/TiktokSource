package X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5R, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0X5R extends FragmentActivity implements InterfaceC197466127p {
    public final String a = "BaseCloudGameActivity";
    public C19758012Bz b;

    @Override // X.InterfaceC197466127p
    public final FragmentActivity getActivity() {
        return this;
    }

    @Override // X.InterfaceC197466127p
    public final Context getContext() {
        return this;
    }

    @Override // X.InterfaceC197466127p
    public final void close() {
        finish();
    }

    @Override // X.InterfaceC197466127p
    public final boolean LJJLIIIJL() {
        if (!isDestroyed() && !isFinishing()) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void finish() {
        C1EWE.LIZIZ(4, this.a, "finish");
        finishAndRemoveTask();
    }

    @Override // X.InterfaceC197466127p
    public final FrameLayout getContainer() {
        View viewFindViewById = findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (FrameLayout) viewFindViewById;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.act.v2.BaseCloudGameActivity", "com_bytedance_gamecp_cloudgame_impl_activity_v2_BaseCloudGameActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3() {
        C19758012Bz c19758012Bz;
        String stringExtra = getIntent().getStringExtra("gameId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(stringExtra);
        if (c197358123lLIZJ != null) {
            c19758012Bz = c197358123lLIZJ.LIZ;
        } else {
            c19758012Bz = null;
        }
        this.b = c19758012Bz;
        if (c19758012Bz != null) {
            c19758012Bz.LIZ = this;
        } else {
            finish();
        }
    }

    @Override // X.InterfaceC197466127p
    public final void setOrientation(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        setIntent(intent);
        W3();
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            if (z) {
                C846970X4i.LIZ(getWindow());
                C846970X4i.LIZIZ(getWindow());
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        if (!z) {
            return;
        }
        C846970X4i.LIZ(getWindow());
        C846970X4i.LIZIZ(getWindow());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d134c);
        getWindow().setGravity(80);
        getWindow().setLayout(-1, -1);
        getWindow().setDimAmount(0.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        C846970X4i.LIZ(getWindow());
        C846970X4i.LIZIZ(getWindow());
        if (new SettingKey<Boolean>() { // from class: X.0Fq8
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            setFinishOnTouchOutside(false);
        }
        W3();
    }
}

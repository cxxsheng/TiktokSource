package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractActivityC356590Dri<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> extends AbsActivity implements InterfaceC356610Drk<STATE, PROPS>, InterfaceC355980Dqj {
    public static final /* synthetic */ int c = 0;
    public C356580Drh<STATE, PROPS> a;
    public ConstraintLayout b;

    @Override // X.InterfaceC355980Dqj
    public final Activity getContainerContext() {
        return this;
    }

    @Override // X.InterfaceC355980Dqj
    public final Object getPlatformContainer() {
        return this;
    }

    @Override // X.InterfaceC356610Drk
    public final void preloadLayout(InterfaceC355980Dqj platformContainerDelegate) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
    }

    @Override // X.InterfaceC355980Dqj
    public final Window getContainerWindow() {
        return getWindow();
    }

    @Override // X.InterfaceC355980Dqj
    public final ConstraintLayout getRootView() {
        ConstraintLayout constraintLayout = this.b;
        Intrinsics.checkNotNull(constraintLayout);
        return constraintLayout;
    }

    @Override // X.InterfaceC355980Dqj
    public final View getActivityDecorView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        return viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C356580Drh<STATE, PROPS> c356580Drh = this.a;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIJJLI();
        }
    }

    @Override // X.InterfaceC355980Dqj
    public final void closeContainer() {
        C356580Drh<STATE, PROPS> c356580Drh = this.a;
        if (c356580Drh == null || !c356580Drh.LJFF.LJIIIZ().LIZ) {
            finish();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C356580Drh<STATE, PROPS> c356580Drh = this.a;
        if (c356580Drh != null) {
            c356580Drh.LIZIZ();
        }
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C356580Drh<STATE, PROPS> c356580Drh = this.a;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIJI();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.abscontainer.arc.pla.con.PlatformFullscreenContainer", "com_bytedance_android_shopping_abscontainer_arch_platform_container_PlatformFullscreenContainer_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.abscontainer.arc.pla.con.PlatformFullscreenContainer", "com_bytedance_android_shopping_abscontainer_arch_platform_container_PlatformFullscreenContainer_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        StatusBarUtils.setTransparentSystemUI(this);
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            C346430DbK c346430DbK = C346430DbK.LIZ;
            Window window = getWindow();
            c346430DbK.getClass();
            C346430DbK.LIZ(window);
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    @Override // X.InterfaceC356610Drk
    public final C355560Dq3 initView(ConstraintLayout rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return C355920Dqd.LIZ.LIZ(rootView);
    }

    @Override // X.InterfaceC356610Drk
    public final C356660Drp<STATE, PROPS> injectBizModule(C355550Dq2<STATE, PROPS> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        return new C356660Drp<>();
    }

    @Override // X.InterfaceC356610Drk
    public final Set<AbstractC354900Doz<STATE, PROPS>> injectCustomEvents(C355550Dq2<STATE, PROPS> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AbstractActivityC356590Dri.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.__res_0x7f01013d, R.anim.__res_0x7f010130);
        ConstraintLayout constraintLayout = new ConstraintLayout(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ViewGroup.LayoutParams(-1, -1));
        constraintLayout.setBackground(new ColorDrawable(-1));
        this.b = constraintLayout;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, constraintLayout);
        PageInfo pageInfo = (PageInfo) getIntent().getParcelableExtra("pageInfo");
        if (pageInfo != null) {
            C356580Drh<STATE, PROPS> c356580Drh = new C356580Drh<>(this, this, pageInfo);
            this.a = c356580Drh;
            c356580Drh.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        C356580Drh<STATE, PROPS> c356580Drh;
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AbstractActivityC356590Dri.class.getName(), null);
        }
        if (i == 4 && keyEvent != null && keyEvent.getAction() == 0 && (c356580Drh = this.a) != null && c356580Drh.LJFF.LJIIIZ().LIZ) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}

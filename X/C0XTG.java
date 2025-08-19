package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.model.NotifyParentMode;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0XTG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XTG extends C852090XOa {
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(NotifyParentMode notifyParentMode) {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            EventBusWrapper.unregister(callScope);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        super.LJJIL();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            EventBusWrapper.register(callScope);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XTG(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (Intrinsics.areEqual(bundle.getString("module_ui_type", ""), SideBarConst$ModuleUiType.PROFILE_VERTICAL_LIST.getValue())) {
            final C849860XFl c849860XFl = this.a;
            C0WZY c0wzy = new C0WZY(c849860XFl) { // from class: X.0WZX
                @Override // X.C0WZY, com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView
                public final void D1() {
                    LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2bb0, this);
                    setLeftIconView((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nxa));
                    setTitleView((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6));
                    setSubTitleView((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uqu));
                    setDotView((DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gax));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c849860XFl, null, 0);
                    Intrinsics.checkNotNullParameter(c849860XFl, "sideBarContext");
                }

                @Override // X.C0WZY, X.InterfaceC828980WXd
                public final void updateDotTip(boolean z) {
                    DuxTextView subTitleView;
                    if (z && (subTitleView = getSubTitleView()) != null && subTitleView.getVisibility() == 0) {
                        return;
                    }
                    super.updateDotTip(z);
                }

                @Override // X.C0WZY, X.InterfaceC828980WXd
                public final void updateSubTitle(String str) {
                    DuxBadgeView dotView;
                    if (str != null && str.length() != 0 && (dotView = getDotView()) != null && dotView.getVisibility() == 0) {
                        return;
                    }
                    super.updateSubTitle(str);
                }

                @Override // X.C0WZY, com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ui.ProfileTeenagerProtectionItemView", "com_ss_android_ugc_aweme_sidebar_ui_ProfileTeenagerProtectionItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // X.C0WZY, X.InterfaceC828980WXd
                public final void LLI(int i, Integer num) {
                    DuxTextView subTitleView;
                    if (i > 0 && (subTitleView = getSubTitleView()) != null && subTitleView.getVisibility() == 0) {
                        return;
                    }
                    super.LLI(i, num);
                }
            };
            this.p.LJIILIIL(c0wzy);
            return c0wzy;
        }
        return super.LJJIJIIJI(bundle, viewGroup);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "navigation_panel");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_wellbeing", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileTeenagerProtectionComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileTeenagerProtectionComponent", "clickTeenagerProtectionTools", "()V", "0");
            ComplianceServiceProvider.teenModeService().setTimeLockEnterForm("navigation_panel");
            ComplianceServiceProvider.settingsService().LIZJ("SlideSettingPageFragment clickTeenagerProtectionTools");
            ComplianceServiceProvider.parentalService().enterDigitalWellbeing(this.a.LIZ.getActivity(), new C858660XfZ(TokenEnum.SLIDE_SETTING_PAGE_CLICK_PROTECTION).LIZJ());
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}

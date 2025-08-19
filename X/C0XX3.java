package X;

import Y.AObjectS158S0100000_20;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XX3, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XX3 extends RoundedLinearLayout implements InterfaceC854330XWq {
    public final C0XX2 b;
    public boolean c;
    public final C0XXT d;
    public final AObjectS158S0100000_20 e;

    public abstract void LIZJ();

    public final C0XX2 getCContext() {
        return this.b;
    }

    public final C0XXT getHomePageControllerAbility() {
        return this.d;
    }

    @Override // X.InterfaceC854330XWq
    public void onOpen() {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(this.b.LIZ.requireActivity(), this.e);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        LJ(i, false);
    }

    @Override // X.InterfaceC854330XWq
    public void onClose(String enterMethod) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.e);
        }
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedLinearLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.con2.tem2.BaseHomePageControllerItemView", "com_ss_android_ugc_aweme_homepage_controller_templateui_BaseHomePageControllerItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(int i, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (z) {
            super.setBackgroundColor(i);
            return;
        }
        if (this.c) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6626262");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2E5E5E5");
        }
        super.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XX3(C0XX2 cContext, Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = cContext;
        this.c = true;
        C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
        this.d = mPFHomePageControllerAbility;
        this.e = new AObjectS158S0100000_20(this, 138);
        setRadius(DuxUnitExtensionKt.dp2px(16));
        LIZJ();
        if (mPFHomePageControllerAbility != null) {
            mPFHomePageControllerAbility.pt0(this);
        }
    }

    public final void LIZLLL(String schema, Activity activity, Bundle params, List<String> list) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), schema);
        smartRouteBuildRoute.withParam(params);
        smartRouteBuildRoute.open();
    }
}

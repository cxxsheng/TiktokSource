package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.ui.IECStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2258908mO extends DmtStatusView implements IECStatusView {
    public C2258908mO() {
        throw null;
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void resetEC() {
        super.reset();
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void showECEmpty() {
        super.showEmpty();
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void showECError() {
        super.showError();
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void showECLoading() {
        super.showLoading();
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final boolean isECReset() {
        return super.isReset();
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void setECStatus(int i) {
        super.setStatus(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2258908mO(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ui.ECHostStatusView", "com_ss_android_ugc_aweme_commerce_sdk_hostimpl_ui_ECHostStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public final void setEmptyViewAndErrorView(Context context, View view, View view2) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        if (view != null) {
            builderCreateDefaultBuilder.setEmptyView(view);
        }
        if (view2 != null) {
            builderCreateDefaultBuilder.setErrorView(view2);
        }
        ECDuxLoadingAnimationView eCDuxLoadingAnimationView = new ECDuxLoadingAnimationView(context, null, 6);
        builderCreateDefaultBuilder.LJIIIZ(eCDuxLoadingAnimationView);
        ViewGroup.LayoutParams layoutParams2 = eCDuxLoadingAnimationView.getLayoutParams();
        if (layoutParams2 != null && (layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDuxLoadingAnimationView, layoutParams);
        }
        setBuilder(builderCreateDefaultBuilder);
    }
}

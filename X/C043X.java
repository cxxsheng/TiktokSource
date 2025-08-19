package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.043X, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C043X extends FlowControlUIAlbumBottom {
    public final ECCommentModel a;
    public final DmtTextView b;
    public final TextView c;
    public final TextView d;

    public final TextView getEcCommentCanSelectCountTv() {
        return this.d;
    }

    public final TextView getEcCommentGoToEditTv() {
        return this.c;
    }

    public final ECCommentModel getEcCommentModel() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
    public View getHintTextView() {
        View view = new View(getContext());
        view.setVisibility(8);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
    public DmtTextView getSureTextView() {
        DmtTextView dmtTextView = this.b;
        if (dmtTextView == null) {
            return new DmtTextView(getContext());
        }
        return dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.flo.ECCommentFlowControlUIBottomView", "com_ss_android_ugc_aweme_ecommerce_flow_ECCommentFlowControlUIBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C043X(Context context, ECCommentModel eCCommentModel) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = eCCommentModel;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c71, (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j3j);
        this.b = dmtTextView;
        Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        if (dmtTextView != null) {
            AnonymousClass0453.LIZ(dmtTextView, numValueOf);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j3l);
        this.c = textView;
        if (textView != null) {
            AnonymousClass0453.LIZ(textView, numValueOf);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c1l);
        this.d = textView2;
        addView(viewInflate, layoutParams);
        if (eCCommentModel != null) {
            if (eCCommentModel.getAdjustCommentBtnText()) {
                if (dmtTextView != null) {
                    dmtTextView.setText(context.getString(R.string.__res_0x7f112763));
                }
                if (eCCommentModel == null) {
                    return;
                }
            }
            if (eCCommentModel.getAlbumBgWhite() && textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060752));
            }
        }
    }
}

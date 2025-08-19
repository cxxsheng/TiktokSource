package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1403205Ul extends FlowControlUIEditor {
    public View a;
    public DmtTextView b;

    public final View getNextStepView() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        return this.a;
    }

    public final DmtTextView getTextView() {
        return this.b;
    }

    public final void setNextStepView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.a = view;
    }

    public final void setTextView(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.b = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.b.setText(text);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.IMEmojiEditFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_im_flow_IMEmojiEditFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403205Ul(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1fab, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.esd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.esr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1098904Bk.LIZ(156.0f), C1098904Bk.LIZ(44.0f));
        layoutParams.gravity = 8388613;
        layoutParams.rightMargin = C739390Ssg.LIZ(0.0f);
        layoutParams.bottomMargin = C739390Ssg.LIZ(6.0f);
        addView(viewInflate, layoutParams);
    }
}

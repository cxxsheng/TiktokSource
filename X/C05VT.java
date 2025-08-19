package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05VT, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VT implements IFlowControlUIEditor, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final String getUITag() {
        return "IMMessageEditFlowControlUIEditor";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C05VT(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final FlowControlUIEditor getView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FlowControlUIEditor(context) { // from class: X.05Uj
            public final View a;

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
            public void setNextBtnText(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
            public View getNextView() {
                return this.a;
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.ImMessageEditFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_im_flow_ImMessageEditFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2df5, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                this.a = viewInflate;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C739390Ssg.LIZ(90.0f), C739390Ssg.LIZ(36.0f));
                layoutParams.gravity = 8388613;
                layoutParams.leftMargin = C739390Ssg.LIZ(15.0f);
                layoutParams.rightMargin = C739390Ssg.LIZ(15.0f);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.bottomMargin = C679440QeB.LIZ(context2);
                addView(viewInflate, layoutParams);
            }
        };
    }
}

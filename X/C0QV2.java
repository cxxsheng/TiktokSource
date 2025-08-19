package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordGray;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.setting.ImBottomUiConfigConfig;
import com.ss.android.ugc.aweme.setting.ImEditPageBottomUiSettingExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QV2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QV2 implements IFlowControlUIEditor, InterfaceC680210QfQ {
    public final CreationData a;
    public final ObjectContainer b;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final String getUITag() {
        return "NoteStyleEditFlowControlUIEditor";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final FlowControlUIEditor getView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final CreationData creationData = this.a;
        return new FlowControlUIEditor(creationData, context) { // from class: X.0QeA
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.flo.NoteStyleEditFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_flow_NoteStyleEditFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                int iIntValue;
                int iIntValue2;
                FlowEditor flowEditor;
                FlowControl nextFlowControl;
                String btnText;
                TextView textView;
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2e58, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate);
                this.a = viewInflate;
                FlowConfig flowConfig = creationData.getFlowConfig();
                if (flowConfig != null && (flowEditor = flowConfig.getFlowEditor()) != null && (nextFlowControl = flowEditor.getNextFlowControl()) != null && (btnText = nextFlowControl.getBtnText()) != null && (viewInflate instanceof DmtTextView) && (textView = (TextView) viewInflate) != null) {
                    textView.setText(btnText);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C739390Ssg.LIZ(90.0f), C739390Ssg.LIZ(36.0f));
                layoutParams.gravity = 8388613;
                layoutParams.leftMargin = C739390Ssg.LIZ(15.0f);
                layoutParams.rightMargin = C739390Ssg.LIZ(15.0f);
                ImBottomUiConfigConfig data = ImEditPageBottomUiSettingExperiment.INSTANCE.getData();
                Integer noNavBottomSize = data.getNoNavBottomSize();
                if (noNavBottomSize != null) {
                    iIntValue = noNavBottomSize.intValue();
                } else {
                    iIntValue = 4;
                }
                int iLIZ = C739390Ssg.LIZ(iIntValue);
                Integer hasNavBottomSize = data.getHasNavBottomSize();
                if (hasNavBottomSize != null) {
                    iIntValue2 = hasNavBottomSize.intValue();
                } else {
                    iIntValue2 = 10;
                }
                layoutParams.bottomMargin = (!StudioCreateCameraSpecificationsRecordGray.LIZ() || C2276541Dwv.LIZLLL(context)) ? C739390Ssg.LIZ(iIntValue2) : iLIZ;
                addView(viewInflate, layoutParams);
            }
        };
    }

    public C0QV2(CreationData creationData, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = creationData;
        this.b = diContainer;
    }
}

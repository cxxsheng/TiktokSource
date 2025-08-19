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
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0LB9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LB9 implements IFlowControlUIEditor, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public C1403105Uk b;
    public final C680150QfK c;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final String getUITag() {
        return "IMAlbumEditFlowControlUIEditor";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0LB9.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public C0LB9(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.05Uk] */
    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditor
    public final FlowControlUIEditor getView(final Context context) {
        ComposerPassData composerPassData;
        String customBtnText;
        InfiniIMShareModel infiniIMShareModel;
        IMStartEditPageParam startEditPageParam;
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new FlowControlUIEditor(context) { // from class: X.05Uk
            public final View a;

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
            public View getNextView() {
                return this.a;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
            public void setNextBtnText(String text) {
                TextView textView;
                Intrinsics.checkNotNullParameter(text, "text");
                View view = this.a;
                if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                    textView.setText(text);
                }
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.ImAlbumEditFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_im_flow_ImAlbumEditFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C739390Ssg.LIZ(88.0f), C739390Ssg.LIZ(36.0f));
                layoutParams.gravity = 8388613;
                layoutParams.leftMargin = C739390Ssg.LIZ(15.0f);
                layoutParams.rightMargin = C739390Ssg.LIZ(16.0f);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.bottomMargin = C679440QeB.LIZ(context2);
                addView(viewInflate, layoutParams);
            }
        };
        Map<PassDataType, ComposerPassData> composerPassData2 = ((CreationData) this.c.getValue(this, d[0])).getPassThroughData().getComposerPassData();
        if (composerPassData2 != null) {
            composerPassData = composerPassData2.get(PassDataType.IM_SHARE);
        } else {
            composerPassData = null;
        }
        if ((composerPassData instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData) != null && (startEditPageParam = infiniIMShareModel.getStartEditPageParam()) != null) {
            customBtnText = startEditPageParam.getCustomBtnText();
        } else {
            customBtnText = null;
        }
        if (customBtnText != null) {
            C1403105Uk c1403105Uk = this.b;
            if (c1403105Uk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextView");
                c1403105Uk = null;
            }
            c1403105Uk.setNextBtnText(customBtnText);
        } else {
            C1403105Uk c1403105Uk2 = this.b;
            if (c1403105Uk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextView");
                c1403105Uk2 = null;
            }
            String string = context.getString(R.string.__res_0x7f1130a6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1403105Uk2.setNextBtnText(string);
        }
        C1403105Uk c1403105Uk3 = this.b;
        if (c1403105Uk3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nextView");
            return null;
        }
        return c1403105Uk3;
    }
}

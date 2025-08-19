package X;

import Y.ACListenerS16S0200000_2;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creation.BizData;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423360Gc7 extends FlowControlUIEditor {
    public Function0<? extends Object> a;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        return new TextView(getContext());
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextOnClickListener(Function0<? extends Object> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.ImFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_im_flow_ImFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C423360Gc7(CreationData creationData, Context context) {
        String shootWay;
        String string;
        TextView textView;
        IMStartEditPageParam startEditPageParam;
        ImShootBaseData baseData;
        BizData bizData;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String conversationId = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2df5, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        viewInflate.setMinimumWidth(C739390Ssg.LIZ(88.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C739390Ssg.LIZ(36.0f));
        layoutParams.gravity = 8388613;
        layoutParams.leftMargin = C739390Ssg.LIZ(15.0f);
        layoutParams.rightMargin = C739390Ssg.LIZ(15.0f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams.bottomMargin = C679440QeB.LIZ(context2);
        addView(viewInflate, layoutParams);
        Creation creation = creationData.getCreation();
        if (creation != null && (bizData = creation.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(shootWay, "im_mango");
        InfiniIMShareModel infiniIMShareModelLIZ = C0TMK.LIZ(creationData);
        if (infiniIMShareModelLIZ != null && (startEditPageParam = infiniIMShareModelLIZ.getStartEditPageParam()) != null && (baseData = startEditPageParam.getBaseData()) != null) {
            conversationId = baseData.getConversationId();
        }
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(conversationId);
        if (zAreEqual && !zIsNotNullOrEmpty) {
            string = getContext().getString(R.string.__res_0x7f1173fd);
        } else {
            string = getContext().getString(R.string.__res_0x7f1173fc);
        }
        Intrinsics.checkNotNull(string);
        if ((viewInflate instanceof TextView) && (textView = (TextView) viewInflate) != null) {
            textView.setText(string);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS16S0200000_2(viewInflate, this, 1151));
    }
}

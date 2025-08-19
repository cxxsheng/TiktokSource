package X;

import Y.ACListenerS22S0200000_9;
import Y.ACListenerS46S0100000_9;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MVDataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.MVDataConfig;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUA extends FlowControlUIEditor {
    public final CreationData a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final DuxTextView d;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final CreationData getCreationData() {
        return this.a;
    }

    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final InterfaceC679710Qec getFlowControlApi() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        if (LIZ()) {
            return new View(getContext());
        }
        return this.d;
    }

    public final int getSlotDuration() {
        MVDataConfig mvData;
        Integer num;
        MVDataConfigCompat mVDataConfigCompat;
        Map<String, Object> commenParams;
        DataConfig dataConfig;
        Creation creation = this.a.getCreation();
        Object obj = null;
        if (creation != null && (dataConfig = creation.getDataConfig()) != null) {
            mvData = dataConfig.getMvData();
        } else {
            mvData = null;
        }
        if ((mvData instanceof MVDataConfigCompat) && (mVDataConfigCompat = (MVDataConfigCompat) mvData) != null && (commenParams = mVDataConfigCompat.getCommenParams()) != null) {
            obj = commenParams.get("extra_template_followup_slot_duration");
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean LIZ() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        MVDataConfig mvData;
        Boolean bool;
        MVDataConfigCompat mVDataConfigCompat;
        Map<String, Object> commenParams;
        DataConfig dataConfig;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.a.getEditorData().getPackData());
        if (infiniPackData == null || (originDataList = infiniPackData.getOriginDataList()) == null || (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) == null) {
            return false;
        }
        Creation creation = this.a.getCreation();
        Object obj = null;
        if (creation != null && (dataConfig = creation.getDataConfig()) != null) {
            mvData = dataConfig.getMvData();
        } else {
            mvData = null;
        }
        if ((mvData instanceof MVDataConfigCompat) && (mVDataConfigCompat = (MVDataConfigCompat) mvData) != null && (commenParams = mVDataConfigCompat.getCommenParams()) != null) {
            obj = commenParams.get("extra_template_followup_support_flexible_slot");
        }
        if (((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) || infiniClipOriginalData.getType() != InfiniResourceMode.VIDEO || infiniClipOriginalData.getDuration() >= getSlotDuration()) {
            return false;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.flo.TemplateFollowupFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_flow_TemplateFollowupFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GUA(CreationData creationData, ObjectContainer diContainer, InterfaceC679710Qec flowControlApi, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = creationData;
        this.b = diContainer;
        this.c = flowControlApi;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1d39, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._26i_res_0x7f0abd2b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = duxTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS46S0100000_9(this, 53));
        if (LIZ()) {
            duxTextView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080596));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061bec));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS22S0200000_9(context, this, 31));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        addView(viewInflate, layoutParams);
    }
}

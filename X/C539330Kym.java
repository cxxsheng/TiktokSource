package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.aweme.tools.infini.im.ui.IMRecognizeSenseLoadingDialog;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539330Kym extends FlowControlUIEditor implements InterfaceC680210QfQ {
    public final CreationData a;
    public final ObjectContainer b;
    public DuxTextView c;
    public FrameLayout d;
    public View e;
    public DuxImageView f;
    public DuxTextView g;
    public DuxTextView h;
    public View i;
    public IMRecognizeSenseLoadingDialog j;
    public Integer k;
    public Function0<? extends Object> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f1640m;
    public InterfaceC679930Qey n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final CreationData getCreationData() {
        return this.a;
    }

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.b;
    }

    public final IMRecognizeSenseLoadingDialog getLoadingDialog() {
        return this.j;
    }

    public final String getImagePath() {
        return (String) this.f1640m.getValue();
    }

    public final InterfaceC533870Kpy getRecognizeSenseApi() {
        return (InterfaceC533870Kpy) this.p.getValue();
    }

    public final FacialGuessShootInfo getSenseConfig() {
        return (FacialGuessShootInfo) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        LIZ(new ALambdaS843S0100000_12(this, 357));
        return new View(getContext());
    }

    public final String getPhotoPath() {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String draftDirFilePath;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.a.getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null) {
            return draftDirFilePath;
        }
        return "";
    }

    public final void setLoadingDialog(IMRecognizeSenseLoadingDialog iMRecognizeSenseLoadingDialog) {
        Intrinsics.checkNotNullParameter(iMRecognizeSenseLoadingDialog, "<set-?>");
        this.j = iMRecognizeSenseLoadingDialog;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextOnClickListener(Function0<? extends Object> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    public final void LIZ(Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.imr7", "saf2ru", "java/lang/Exception", ProfileManager.VERSION);
            IMRecognizeSenseLogger.LIZ("IMRecognizeSenseControlUIEditorView safe run e: " + e);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.flo.imr7", "com_ss_android_ugc_aweme_tools_infini_im_flow_IMRecognizeSenseControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C539330Kym(CreationData creationData, ObjectContainer diContainer, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = creationData;
        this.b = diContainer;
        this.j = new IMRecognizeSenseLoadingDialog(context, new ALambdaS896S0100000_12(this, 1059));
        this.f1640m = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 355));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(670));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 358));
        LIZ(new ALambdaS537S0200000_12(this, context, 89));
        C690170QvU.LJ(this, InterfaceC533870Kpy.class, new ALambdaS485S0200000_12(context, this, 379));
        C690170QvU.LJ(this, InterfaceC533860Kpx.class, new ALambdaS485S0200000_12(context, this, 380));
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS843S0100000_12(this, 359));
        InterfaceC533870Kpy recognizeSenseApi = getRecognizeSenseApi();
        if (recognizeSenseApi != null) {
            recognizeSenseApi.vF0(getImagePath());
        }
        InfiniIMShareModel imShareModel = creationData.getImShareModel();
        IMRecognizeSenseLogger.LIZLLL(imShareModel != null ? imShareModel.getRecognizeSenseData() : null);
    }
}

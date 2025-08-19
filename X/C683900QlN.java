package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683900QlN extends FlowControlUIEditor implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final View b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC680210QfQ
    public ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        return getVAlwaysBlind();
    }

    private final InterfaceC683930QlQ getLocationController() {
        return (InterfaceC683930QlQ) this.c.getValue();
    }

    private final InterfaceC683910QlO getPublishController() {
        return (InterfaceC683910QlO) this.e.getValue();
    }

    private final View getVAlwaysBlind() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final InterfaceC683920QlP getPermissionController() {
        return (InterfaceC683920QlP) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextOnClickListener(Function0<? extends Object> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getPublishController().LIZIZ(listener);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.tex.flo.SocialTextControlUIEditorView", "com_ss_android_ugc_aweme_social_camera_text_flow_SocialTextControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C683900QlN(ObjectContainer diContainer, Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = diContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3557, this, false);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 762));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 763));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 765));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 766));
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        getPermissionController().LIZ();
        getPublishController().LIZ();
        getLocationController().LIZ();
    }
}

package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.ui.StickerHelpBoxView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735950Sn8 extends FrameLayout implements InterfaceC735000Slb {
    public final Lazy a;
    public InterfaceC735970SnA b;

    @Override // X.InterfaceC735000Slb
    public final boolean LIZIZ() {
        return false;
    }

    public final InterfaceC735970SnA getLayerInfoProvider() {
        return this.b;
    }

    @Override // X.InterfaceC735000Slb
    public final void LJI() {
        getHelpBoxView().LJIIL();
    }

    @Override // X.InterfaceC735000Slb
    public final void LJJIJLIJ() {
        getHelpBoxView().LJ();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJ() {
        return getHelpBoxView().LJIIIIZZ();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJFF() {
        return getHelpBoxView().LJIIIIZZ();
    }

    @Override // X.InterfaceC735000Slb
    public Pair<Float, Float> getHelpBoxBtnSize() {
        return getHelpBoxView().getHelpBoxBtnSize();
    }

    @Override // X.InterfaceC735000Slb
    public float getHelpBoxDefaultPadding() {
        return getHelpBoxView().getHelpBoxOutSideDefaultPadding();
    }

    @Override // X.InterfaceC735000Slb
    public RectF getHelpBoxRectF() {
        return getHelpBoxView().getHelpBoxRectF();
    }

    public final StickerHelpBoxView getHelpBoxView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StickerHelpBoxView) value;
    }

    @Override // X.InterfaceC735000Slb
    public final void LIZ() {
        getHelpBoxView().LJIILIIL();
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showHelpBox] rect:");
        sb.append(getHelpBoxView().getHelpBoxRectF());
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
    }

    public final void setLayerInfoProvider(InterfaceC735970SnA interfaceC735970SnA) {
        this.b = interfaceC735970SnA;
    }

    @Override // X.InterfaceC735000Slb
    public void setGuideHelpBoxVisibility(boolean z) {
        getHelpBoxView().setGuideHelpBoxVisibility(z);
    }

    @Override // X.InterfaceC735000Slb
    public void setHelpBoxPadding(float f) {
        getHelpBoxView().setHelpBoxOutSidePadding(f);
    }

    @Override // X.InterfaceC735000Slb
    public final RectF LIZJ(float f) {
        InterfaceC735970SnA interfaceC735970SnA = this.b;
        if (interfaceC735970SnA == null) {
            return new RectF();
        }
        return getHelpBoxView().LIZJ(f, new RectF(LIZLLL(interfaceC735970SnA)), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C735950Sn8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fd7, this);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 347));
    }

    public static Rect LIZLLL(InterfaceC735970SnA interfaceC735970SnA) {
        Rect rect = new Rect();
        rect.left = (int) (interfaceC735970SnA.getCenterX() - (interfaceC735970SnA.getWidth() * 0.5f));
        rect.top = (int) (interfaceC735970SnA.getCenterY() - (interfaceC735970SnA.getHeight() * 0.5f));
        rect.right = (int) (interfaceC735970SnA.getCenterX() + (interfaceC735970SnA.getWidth() * 0.5f));
        rect.bottom = (int) (interfaceC735970SnA.getCenterY() + (interfaceC735970SnA.getHeight() * 0.5f));
        return rect;
    }

    public final void LJII(C735990SnC info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.b = info;
        getHelpBoxView().LJIL(LIZLLL(info));
        C719870S5m c719870S5m = C719870S5m.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[redrawHelpBox] info: ");
        sb.append(info);
        StringBuilderCache.release(sb);
        c719870S5m.LIZJ();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.ImageTemplateLayerView", "com_ss_android_ugc_aweme_template_ImageTemplateLayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

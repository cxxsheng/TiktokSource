package X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731880SgZ extends AbstractC732600Shj implements InterfaceC732430ShS<BaseSticker> {
    public final Function0<InterfaceC733950Sju> a;
    public final int b;
    public final InterfaceC731870SgY c;
    public final Function1<RectF, RectF> d;
    public BaseSticker e;
    public final Lazy f;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return true;
    }

    public final BaseSticker LIZ() {
        BaseSticker baseSticker = (BaseSticker) CollectionsKt___CollectionsKt.firstOrNull((List) this.a.invoke().LJLLI());
        if (baseSticker == null) {
            return (BaseSticker) this.f.getValue();
        }
        return baseSticker;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        BaseSticker baseSticker = this.e;
        if (baseSticker != null) {
            baseSticker.LJLLILLLL(f);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        BaseSticker baseSticker = this.e;
        if (baseSticker != null) {
            PointF pointF = detector.LJIIJ;
            baseSticker.LJLLI(pointF.x, pointF.y);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleFactor) {
        Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
        BaseSticker baseSticker = this.e;
        if (baseSticker != null) {
            baseSticker.LJLLL(scaleFactor.getScaleFactor());
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDown(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float y = event.getY() - this.b;
        for (BaseSticker baseSticker : this.a.invoke().LJLLI()) {
            if (baseSticker.LJJLIL(event.getX(), y)) {
                if (!baseSticker.LJJIIJ()) {
                    return true;
                }
                baseSticker.LJLL(event.getX(), y);
                this.e = baseSticker;
                this.c.LIZ(baseSticker);
                return true;
            }
        }
        this.e = null;
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final /* bridge */ /* synthetic */ void LJIILL(BaseSticker baseSticker, float f, float f2) {
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIIJJI(Object target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        return true;
    }

    public C731880SgZ(Function0 stickerService, int i, C735410SmG gestureInterceptListener, Function1 regionTransformer) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(gestureInterceptListener, "gestureInterceptListener");
        Intrinsics.checkNotNullParameter(regionTransformer, "regionTransformer");
        this.a = stickerService;
        this.b = i;
        this.c = gestureInterceptListener;
        this.d = regionTransformer;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1253));
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIIZZ(BaseSticker target, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        StickerContainer container;
        for (BaseSticker baseSticker : this.a.invoke().LJLLI()) {
            float f3 = i;
            float f4 = i2;
            if (baseSticker.l && baseSticker.LJLJI() && (container = this.a.invoke().getContainer()) != null) {
                int width = container.getWidth();
                int height = container.getHeight();
                float f5 = width;
                float fLJIL = baseSticker.LJIL() * f5;
                float f6 = height;
                float fLJJ = baseSticker.LJJ() * f6;
                float fLJJLIIIJJI = baseSticker.LJJLIIIJJI() * f5 * 0.5f;
                float fLJJIL = baseSticker.LJJIL() * f6 * 0.5f;
                if (C733580SjJ.LIZ(f3, f4, baseSticker.LJJJJLL(), new RectF(fLJIL - fLJJLIIIJJI, fLJJ - fLJJIL, fLJIL + fLJJLIIIJJI, fLJJ + fLJJIL))) {
                    if (!baseSticker.LJJIIJ()) {
                        this.e = null;
                        return LIZ();
                    }
                    baseSticker.LJLL(f, f2);
                    this.e = baseSticker;
                    this.c.LIZ(baseSticker);
                    return this.e;
                }
            }
        }
        this.e = null;
        return LIZ();
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker target, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        BaseSticker baseSticker = this.e;
        if (baseSticker != null) {
            baseSticker.LJZ(f3, f4, f3 * touchLayer.getWidth(), f4 * touchLayer.getHeight(), f6, f5, z);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker target, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        BaseSticker baseSticker = this.e;
        if (baseSticker != null) {
            baseSticker.LJLLI(f5 * touchLayer.getWidth(), f6 * touchLayer.getHeight());
            return true;
        }
        return true;
    }
}

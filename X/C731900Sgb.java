package X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Sgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731900Sgb extends AbstractC732600Shj implements InterfaceC732430ShS<BaseSticker> {
    public final Function0<InterfaceC733950Sju> a;
    public final int b;
    public final InterfaceC731870SgY c;
    public final InterfaceC731910Sgc d;
    public final IEditPageEventsDelegate e;
    public BaseSticker f;
    public final Lazy g;

    @Override // X.InterfaceC732430ShS
    public final void LJII() {
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIIZ() {
        this.f = null;
    }

    @Override // X.InterfaceC732430ShS
    public final void LJIIL() {
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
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
    public final boolean onRotationBegin(C1FYP c1fyp) {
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

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            baseSticker.LJLLILLLL(f);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        BaseSticker baseSticker = this.f;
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
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            baseSticker.LJLLL(scaleFactor.getScaleFactor());
            return true;
        }
        return true;
    }

    @Override // X.AbstractC732600Shj, X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float y = event.getY() - this.b;
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            baseSticker.LJZI(event.getX(), y);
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
                if (!C732820Si5.LIZ(baseSticker)) {
                    this.f = null;
                    return true;
                }
                baseSticker.LJLL(event.getX(), y);
                this.f = baseSticker;
                this.c.LIZ(baseSticker);
                return true;
            }
        }
        this.f = null;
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

    @Override // X.InterfaceC732430ShS
    public final void LJIIIIZZ(BaseSticker target, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(target, "target");
        BaseSticker baseSticker = this.f;
        if (baseSticker != null) {
            baseSticker.LJZI(f3, f4);
        }
    }

    public C731900Sgb(PropertyReference0Impl stickerService, int i, InterfaceC731870SgY gestureInterceptListener, InterfaceC731910Sgc interfaceC731910Sgc, IEditPageEventsDelegate delegate) {
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        Intrinsics.checkNotNullParameter(gestureInterceptListener, "gestureInterceptListener");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = stickerService;
        this.b = i;
        this.c = gestureInterceptListener;
        this.d = interfaceC731910Sgc;
        this.e = delegate;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1297));
    }

    public final boolean LIZ(BaseSticker baseSticker, float f, boolean z, float f2, float f3) {
        int iLJIILIIL;
        int iLIZJ;
        boolean z2;
        int iLIZ;
        C734720Sl9 c734720Sl9;
        float fLIZ = C901003Xh.LIZ(2.0f);
        RectF rectFLJJJJIZL = baseSticker.LJJJJIZL();
        rectFLJJJJIZL.inset(fLIZ, fLIZ);
        float topY = rectFLJJJJIZL.top;
        float bottomY = rectFLJJJJIZL.bottom;
        StickerContainer container = this.a.invoke().getContainer();
        if (baseSticker instanceof TextStickerV2) {
            TextStickerV2 textStickerV2 = (TextStickerV2) baseSticker;
            topY = textStickerV2.f14098Y.LJJIII().getTopY();
            bottomY = textStickerV2.f14098Y.LJJIII().getBottomY();
        }
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = baseSticker.g;
            if (c734710Sl8 != null && (c734720Sl9 = c734710Sl8.LIZIZ) != null) {
                iLJIILIIL = (int) c734720Sl9.LJII;
            } else {
                iLJIILIIL = 0;
            }
        } else {
            C736350Snm.LIZ.getClass();
            iLJIILIIL = C736350Snm.LJIILIIL(container);
        }
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl82 = baseSticker.g;
            if (c734710Sl82 != null) {
                iLIZ = c734710Sl82.LIZ();
            } else {
                iLIZ = UserPublishActiveness.INVALID_VALUE;
            }
            iLIZJ = iLIZ + iLJIILIIL;
        } else {
            C736350Snm.LIZ.getClass();
            iLIZJ = C736350Snm.LIZJ(container) + C736350Snm.LJIILIIL(container);
        }
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(rectFLJJJJIZL.top, topY);
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(rectFLJJJJIZL.bottom, bottomY);
        if (Math.abs(1.0d - f2) > 0.05d) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (fCoerceAtLeast > iLIZJ) {
            if (z) {
                if (z2 || f3 < 0.0f || f > 0.0f) {
                    return true;
                }
            } else if (f > 0.0f) {
                return true;
            }
        }
        if (fCoerceAtMost < iLJIILIIL) {
            if (z) {
                if (z2 || f3 > 0.0f || f < 0.0f) {
                    return true;
                }
            } else if (f < 0.0f) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC732430ShS
    public final BaseSticker LJIIJ(int i, int i2, float f, float f2, Function2 function2) {
        int currentTimeStamp;
        RectF rectF;
        int iLIZJ;
        StickerContainer container = this.a.invoke().getContainer();
        BaseSticker baseSticker = null;
        if (container == null) {
            return null;
        }
        int width = container.getWidth();
        int height = container.getHeight();
        InterfaceC731910Sgc interfaceC731910Sgc = this.d;
        if (interfaceC731910Sgc != null) {
            currentTimeStamp = interfaceC731910Sgc.getCurrentTimeStamp();
        } else {
            currentTimeStamp = -1;
        }
        List<BaseSticker> listLJLLI = this.a.invoke().LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (!((BaseSticker) obj).h) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseSticker baseSticker2 = (BaseSticker) it.next();
            if (currentTimeStamp <= 0 || (baseSticker2.LJJJLZIJ() <= currentTimeStamp && baseSticker2.LJJIIZI() >= currentTimeStamp)) {
                float f3 = i;
                float f4 = i2;
                if (baseSticker2.LJJJJJL().LJIIL(f3, f4)) {
                    InterfaceC731910Sgc interfaceC731910Sgc2 = this.d;
                    if (interfaceC731910Sgc2 != null) {
                        interfaceC731910Sgc2.LIZ(baseSticker2);
                    }
                    this.f = baseSticker;
                    return (BaseSticker) this.g.getValue();
                }
                int iLJIILIIL = 0;
                if (baseSticker2.l && baseSticker2.LJLJI() && (!C731840SgV.LIZ(baseSticker2) || !ExtensionKt.LJIIJ())) {
                    if (this.e.LIZLLL().LJLLILLLL().LJIIJJI()) {
                        StickerContainer container2 = this.a.invoke().getContainer();
                        if (C0S4R.LIZ()) {
                            iLIZJ = this.a.invoke().LJJIIZI().LIZ();
                        } else {
                            C736350Snm.LIZ.getClass();
                            iLIZJ = C736350Snm.LIZJ(container2);
                        }
                        if (C0S4R.LIZ()) {
                            C734720Sl9 c734720Sl9 = this.a.invoke().LJJIIZI().LIZIZ;
                            if (c734720Sl9 != null) {
                                iLJIILIIL = (int) c734720Sl9.LJII;
                            }
                        } else {
                            C736350Snm.LIZ.getClass();
                            iLJIILIIL = C736350Snm.LJIILIIL(container2);
                        }
                        float f5 = width;
                        float fLJIL = baseSticker2.LJIL() * f5;
                        float fLJJLIIIJJI = baseSticker2.LJJLIIIJJI() * f5 * 0.5f;
                        float f6 = iLJIILIIL;
                        float f7 = iLIZJ;
                        float fLJJIL = baseSticker2.LJJIL() * height * 0.5f;
                        rectF = new RectF(fLJIL - fLJJLIIIJJI, ((baseSticker2.LJJ() * f7) + f6) - fLJJIL, fLJIL + fLJJLIIIJJI, f6 + (baseSticker2.LJJ() * f7) + fLJJIL);
                    } else {
                        float f8 = width;
                        float fLJIL2 = baseSticker2.LJIL() * f8;
                        float f9 = height;
                        float fLJJ = baseSticker2.LJJ() * f9;
                        float fLJJLIIIJJI2 = baseSticker2.LJJLIIIJJI() * f8 * 0.5f;
                        float fLJJIL2 = baseSticker2.LJJIL() * f9 * 0.5f;
                        rectF = new RectF(fLJIL2 - fLJJLIIIJJI2, fLJJ - fLJJIL2, fLJIL2 + fLJJLIIIJJI2, fLJJ + fLJJIL2);
                    }
                    if (C733580SjJ.LIZ(f3, f4, baseSticker2.LJJJJLL(), rectF)) {
                        if (!C732820Si5.LIZ(baseSticker2)) {
                            this.f = null;
                            this.c.LIZ(null);
                            return (BaseSticker) this.g.getValue();
                        }
                        baseSticker2.LJLL(f, f2);
                        this.f = baseSticker2;
                        this.c.LIZ(baseSticker2);
                        BaseSticker baseSticker3 = this.f;
                        if (baseSticker3 != null) {
                            baseSticker3.LJLLI(0.0f, 0.0f);
                        }
                        return baseSticker2;
                    }
                }
                baseSticker = null;
            }
        }
        this.f = baseSticker;
        this.c.LIZ(baseSticker);
        return (BaseSticker) this.g.getValue();
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILIIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        if (this.e.LIZLLL().LJLLILLLL().LJIIJJI() && LIZ(target, f4, true, f5, f6)) {
            return true;
        }
        BaseSticker baseSticker2 = this.f;
        if (baseSticker2 != null) {
            baseSticker2.LJZ(f3, f4, f3 * touchLayer.getWidth(), f4 * touchLayer.getHeight(), f6, f5, z);
        }
        if (!C0S4R.LIZ()) {
            return true;
        }
        this.a.invoke().LJJJ(target);
        return true;
    }

    @Override // X.InterfaceC732430ShS
    public final boolean LJIILJJIL(BaseSticker baseSticker, View touchLayer, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z) {
        AbstractC733370Siy abstractC733370SiyLJJJJJL;
        BaseSticker target = baseSticker;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        if (this.e.LIZLLL().LJLLILLLL().LJIIJJI() && LIZ(target, f6, false, f7, f8)) {
            return true;
        }
        BaseSticker baseSticker2 = this.f;
        if (baseSticker2 != null && (abstractC733370SiyLJJJJJL = baseSticker2.LJJJJJL()) != null) {
            abstractC733370SiyLJJJJJL.LJIJJ(f5, f6, f5 * touchLayer.getWidth(), f6 * touchLayer.getHeight(), z, true, f8, f7);
        }
        if (!C0S4R.LIZ()) {
            return true;
        }
        this.a.invoke().LJJJ(target);
        return true;
    }
}

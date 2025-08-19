package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.componentsmarket.api.draggable.DraggableComponentState;
import com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.DraggableContainerView;
import com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger.RegionId;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0oUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479560oUp extends AbstractC1642780sk5 {
    public final View LJII;
    public final ConstraintLayout LJIIIIZZ;
    public final FrameLayout LJIIIZ;
    public final DraggableContainerView LJIIJ;
    public FrameLayout LJIIJJI;
    public FrameLayout LJIIL;
    public final Space LJIILIIL;
    public final Space LJIILJJIL;
    public final View LJIILL;
    public Pair<Integer, Integer> LJIILLIIL;
    public final CompositeDisposable LJIIZILJ;

    @Override // X.AbstractC1642780sk5
    public final ConstraintLayout LJIILL() {
        return this.LJIIIIZZ;
    }

    public final int LJIJ() {
        return RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        ALogger.d("DraggableComponentView", "onAttach");
        LJIJJ((int) (LJIJ() * 0.31466666f));
        DraggableContainerView draggableContainerView = this.LJIIJ;
        this.LJIIJJI = draggableContainerView;
        if (draggableContainerView != null) {
            draggableContainerView.addView(this.LJII);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        ALogger.e("DraggableComponentView", "DraggableComponentView onDetach");
        this.LJIIZILJ.clear();
        this.LJIIJ.setDragCallback(null);
        this.LJIILLIIL = TuplesKt.to(0, 0);
        this.LJIIJJI = null;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C1479580oUr) {
            C1479580oUr c1479580oUr = (C1479580oUr) e;
            LJIILLIIL(c1479580oUr.LIZ, c1479580oUr.LIZIZ, c1479580oUr.LIZJ);
            return true;
        }
        return false;
    }

    public final void LJIJJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRegionBWidth, width:");
        sb.append(i);
        ALogger.d("DraggableComponentView", StringBuilderCache.release(sb));
        if (i == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.LJIILJJIL.getLayoutParams();
        int iMin = Math.min((int) (LJIJ() * 0.31466666f), i);
        if (layoutParams.width != iMin) {
            layoutParams.width = iMin;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIILJJIL, layoutParams);
        }
    }

    public final void LJIJI(RegionId regionId, int i) {
        FrameLayout frameLayout = this.LJIIJJI;
        if (frameLayout != null) {
            frameLayout.getVisibility();
        }
        RegionId regionId2 = RegionId.A;
        LJIILJJIL(new AbstractC1479640oUx() { // from class: X.0oUv
        });
    }

    public C1479560oUp(Context context, View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        this.LJII = cardView;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ae5, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.LJIIIIZZ = constraintLayout;
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.dkl);
        this.LJIIJ = (DraggableContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.h2y);
        this.LJIILIIL = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.vuo);
        this.LJIILJJIL = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.vun);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.htz);
        this.LJIILLIIL = TuplesKt.to(0, 0);
        this.LJIIZILJ = new CompositeDisposable();
    }

    public final C1479350oUU LJIIZILJ(DraggableComponentState.Style style, int i) {
        float y;
        int height;
        FrameLayout frameLayout = this.LJIIJJI;
        if (frameLayout == null || frameLayout.getWidth() == 0 || frameLayout.getHeight() == 0 || frameLayout.getVisibility() != 0) {
            return null;
        }
        float width = frameLayout.getWidth();
        float height2 = frameLayout.getHeight() / width;
        float fLJIJ = width / LJIJ();
        float f = height2 * fLJIJ * 0.46182266f;
        if (style == DraggableComponentState.Style.HORIZONTAL) {
            y = frameLayout.getY();
            height = this.LJIIIIZZ.getHeight() - i;
        } else {
            y = frameLayout.getY();
            height = this.LJIIIIZZ.getHeight();
        }
        float x = frameLayout.getX() / this.LJIIIIZZ.getWidth();
        float y2 = (frameLayout.getY() + frameLayout.getHeight()) / this.LJIIIIZZ.getHeight();
        float x2 = (frameLayout.getX() + frameLayout.getWidth()) / this.LJIIIIZZ.getWidth();
        C1479350oUU c1479350oUU = new C1479350oUU(0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f);
        c1479350oUU.LJIIJJI(C1479300oUP.LIZ(y / height, 4));
        c1479350oUU.LJIIIZ(C1479300oUP.LIZ(x, 4));
        c1479350oUU.LJIIJ(C1479300oUP.LIZ(x2, 4));
        c1479350oUU.LJII(C1479300oUP.LIZ(y2, 4));
        c1479350oUU.LJIIL(C1479300oUP.LIZ(fLJIJ, 4));
        c1479350oUU.LJIIIIZZ(C1479300oUP.LIZ(f, 4));
        return c1479350oUU;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0213  */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0oUq] */
    @Override // com.bytedance.android.anya.BaseMVIView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21111217ch r13, com.bytedance.android.anya.MVIState r14) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1479560oUp.LIZIZ(X.17ch, com.bytedance.android.anya.MVIState):void");
    }

    public final void LJIILLIIL(C1479350oUU c1479350oUU, DraggableComponentState.Style style, int i) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculate layout: ");
        sb.append(c1479350oUU);
        ALogger.d("DraggableComponentView", StringBuilderCache.release(sb));
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.LJIIIIZZ);
        constraintSet.LJIILL(R.id.h2y);
        if (style == DraggableComponentState.Style.DEFAULT || (c1479350oUU.LIZLLL() == 1.0f && c1479350oUU.LJFF() == 0.0f)) {
            FrameLayout frameLayout = this.LJIIJJI;
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
            constraintSet.clear(R.id.h2y, 3);
            constraintSet.clear(R.id.h2y, 6);
            constraintSet.clear(R.id.h2y, 4);
            constraintSet.clear(R.id.h2y, 7);
            constraintSet.connect(R.id.h2y, 3, R.id.j_5, 3);
            constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6);
            constraintSet.applyTo(this.LJIIIIZZ);
            C1479350oUU c1479350oUULJIIZILJ = LJIIZILJ(style, i);
            if (c1479350oUULJIIZILJ == null) {
                return;
            }
            LJIILJJIL(new C1479630oUw(c1479350oUULJIIZILJ));
            return;
        }
        float fLJI = c1479350oUU.LJI() * LJIJ();
        float fLIZJ = (c1479350oUU.LIZJ() / c1479350oUU.LJI()) * 2.1653333f * fLJI;
        if (this.LJIILLIIL.getFirst().intValue() != 0 && this.LJIILLIIL.getSecond().intValue() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("expand size: ");
            sb2.append(this.LJIILLIIL);
            ALogger.d("DraggableComponentView", StringBuilderCache.release(sb2));
            fLJI = this.LJIILLIIL.getFirst().intValue();
            fLIZJ = this.LJIILLIIL.getSecond().intValue();
        }
        Rect rect = new Rect();
        rect.left = this.LJIILIIL.getLeft();
        rect.top = this.LJIILIIL.getTop();
        rect.bottom = this.LJIIIIZZ.getHeight() - i;
        rect.right = this.LJIILIIL.getRight();
        if (style == DraggableComponentState.Style.HORIZONTAL) {
            float height = (this.LJIIIIZZ.getHeight() - i) * c1479350oUU.LJFF();
            float width = this.LJIIIIZZ.getWidth() * c1479350oUU.LIZLLL();
            RectF rectF = new RectF(width, height, width + fLJI, height + fLIZJ);
            if (rectF.left < this.LJIILIIL.getLeft()) {
                float left = this.LJIILIIL.getLeft();
                rectF.left = left;
                rectF.right = left + fLJI;
            }
            if (rectF.right > this.LJIILIIL.getRight()) {
                float right = this.LJIILIIL.getRight();
                rectF.right = right;
                rectF.left = right - fLJI;
            }
            if (rectF.left < this.LJIILIIL.getLeft()) {
                rectF.left = this.LJIILIIL.getLeft();
            }
            if (rectF.right > this.LJIILIIL.getRight()) {
                rectF.right = this.LJIILIIL.getRight();
            }
            float f = rectF.right - rectF.left;
            float f2 = rectF.top;
            float f3 = rect.top;
            if (f2 < f3) {
                rectF.top = f3;
                rectF.bottom = f3 + fLIZJ;
            }
            float f4 = rectF.bottom;
            float f5 = rect.bottom;
            if (f4 > f5) {
                rectF.bottom = f5;
                rectF.top = f5 - fLIZJ;
            }
            if (rectF.top < f3) {
                rectF.top = f3;
            }
            if (rectF.bottom > f5) {
                rectF.bottom = f5;
            }
            constraintSet.clear(R.id.h2y, 3);
            constraintSet.clear(R.id.h2y, 6);
            constraintSet.clear(R.id.h2y, 4);
            constraintSet.clear(R.id.h2y, 7);
            i2 = 3;
            constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF.left);
            constraintSet.connect(R.id.h2y, 3, R.id.j_5, 3, (int) rectF.top);
            LJIJI(RegionId.A, (int) f);
            constraintSet.applyTo(this.LJIIIIZZ);
        } else {
            i2 = 3;
        }
        if (style == DraggableComponentState.Style.VERTICAL) {
            float height2 = this.LJIIIIZZ.getHeight() * c1479350oUU.LJFF();
            float width2 = this.LJIIIIZZ.getWidth() * c1479350oUU.LIZLLL();
            RectF rectF2 = new RectF(width2, height2, width2 + fLJI, height2 + fLIZJ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("rect: ");
            sb3.append(rectF2);
            sb3.append(", reginA:");
            sb3.append(TuplesKt.to(Integer.valueOf(this.LJIILIIL.getWidth()), Integer.valueOf(this.LJIILIIL.getHeight())));
            sb3.append(", reginB:");
            sb3.append(TuplesKt.to(Integer.valueOf(this.LJIILJJIL.getWidth()), Integer.valueOf(this.LJIILJJIL.getHeight())));
            ALogger.d("DraggableComponentView", StringBuilderCache.release(sb3));
            if (rectF2.left < this.LJIILIIL.getLeft()) {
                rectF2.left = this.LJIILIIL.getLeft();
                rectF2.right = this.LJIILIIL.getLeft() + fLJI;
            }
            if (rectF2.right > this.LJIILJJIL.getRight()) {
                rectF2.right = this.LJIILJJIL.getRight();
                rectF2.left = this.LJIILJJIL.getRight() - fLJI;
            }
            if (rectF2.left < this.LJIILJJIL.getLeft() && rectF2.right > this.LJIILJJIL.getLeft() && rectF2.bottom > rect.bottom) {
                rectF2.right = this.LJIILJJIL.getRight();
                rectF2.left = this.LJIILJJIL.getRight() - fLJI;
            }
            if (rectF2.left < this.LJIILIIL.getLeft()) {
                rectF2.left = this.LJIILIIL.getLeft();
            }
            if (rectF2.right > this.LJIILJJIL.getRight()) {
                rectF2.right = this.LJIILJJIL.getRight();
            }
            float f6 = rectF2.right;
            float f7 = f6 - rectF2.left;
            if (f6 > this.LJIILJJIL.getLeft() && rectF2.left >= this.LJIILJJIL.getLeft()) {
                if (rectF2.top < this.LJIILJJIL.getTop()) {
                    rectF2.top = this.LJIILJJIL.getTop();
                    rectF2.bottom = this.LJIILJJIL.getTop() + fLIZJ;
                }
                if (rectF2.bottom > this.LJIILJJIL.getBottom()) {
                    rectF2.bottom = this.LJIILJJIL.getBottom();
                    rectF2.top = this.LJIILJJIL.getBottom() - fLIZJ;
                }
                if (rectF2.top < this.LJIILJJIL.getTop()) {
                    rectF2.top = this.LJIILJJIL.getTop();
                }
                if (rectF2.bottom > this.LJIILJJIL.getBottom()) {
                    rectF2.bottom = this.LJIILJJIL.getBottom();
                }
                if (rectF2.bottom > rect.bottom) {
                    LJIJI(RegionId.B, (int) f7);
                    constraintSet.clear(R.id.h2y, i2);
                    constraintSet.clear(R.id.h2y, 6);
                    constraintSet.clear(R.id.h2y, 4);
                    constraintSet.clear(R.id.h2y, 7);
                    constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF2.left);
                    constraintSet.connect(R.id.h2y, i2, R.id.j_5, i2, (int) rectF2.top);
                    constraintSet.applyTo(this.LJIIIIZZ);
                    return;
                }
                LJIJI(RegionId.A, (int) f7);
                constraintSet.clear(R.id.h2y, i2);
                constraintSet.clear(R.id.h2y, 6);
                constraintSet.clear(R.id.h2y, 4);
                constraintSet.clear(R.id.h2y, 7);
                constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF2.left);
                constraintSet.connect(R.id.h2y, i2, R.id.j_5, i2, (int) rectF2.top);
                constraintSet.applyTo(this.LJIIIIZZ);
                return;
            }
            float f8 = rectF2.top;
            float f9 = rect.top;
            if (f8 < f9) {
                rectF2.top = f9;
                rectF2.bottom = f9 + fLIZJ;
            }
            float f10 = rectF2.bottom;
            float f11 = rect.bottom;
            if (f10 > f11) {
                rectF2.bottom = f11;
                rectF2.top = f11 - fLIZJ;
            }
            if (rectF2.top < f9) {
                rectF2.top = f9;
            }
            if (rectF2.bottom > f11) {
                rectF2.bottom = f11;
            }
            constraintSet.clear(R.id.h2y, i2);
            constraintSet.clear(R.id.h2y, 6);
            constraintSet.clear(R.id.h2y, 4);
            constraintSet.clear(R.id.h2y, 7);
            constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF2.left);
            constraintSet.connect(R.id.h2y, i2, R.id.j_5, i2, (int) rectF2.top);
            constraintSet.applyTo(this.LJIIIIZZ);
            LJIJI(RegionId.A, (int) f7);
        }
    }
}

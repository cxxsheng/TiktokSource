package com.bytedance.android.livesdk.gift.grouplive.component.view;

import X.AbstractC21210017sd;
import X.C1621630sBy;
import X.C17MI;
import X.C17NE;
import X.C21209417sX;
import X.C21209817sb;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC1479650oUy;
import X.InterfaceC1650920sxD;
import Y.AConsumerS130S0100000_43;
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
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentState;
import com.bytedance.android.livesdk.gift.grouplive.component.dragger.DraggableContainerView;
import com.bytedance.android.livesdk.gift.grouplive.component.dragger.RegionId;
import com.bytedance.android.livesdk.gift.grouplive.component.model.Layout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class GroupComponentView extends BaseMVIView<GroupComponentState, AbstractC21210017sd> {
    public final Context LJII;
    public final ConstraintLayout LJIIIIZZ;
    public final FrameLayout LJIIIZ;
    public final DraggableContainerView LJIIJ;
    public FrameLayout LJIIJJI;
    public FrameLayout LJIIL;
    public final Space LJIILIIL;
    public final Space LJIILJJIL;
    public final View LJIILL;
    public C17MI LJIILLIIL;
    public Layout LJIIZILJ;
    public int LJIJ;
    public Pair<Integer, Integer> LJIJI;
    public String LJIJJ;
    public final CompositeDisposable LJIJJLI;

    public final int LJIILLIIL() {
        return RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        LJIJ((int) (LJIILLIIL() * 0.31466666f));
        RxUtilKt.LIZIZ(((InterfaceC1650920sxD) C658270Pl8.LIZ(InterfaceC1650920sxD.class)).MX0().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 299), 161)), this.LJIJJLI);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17MI c17mi = this.LJIILLIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.LJIJJLI.clear();
        this.LJIIJ.setDragCallback(null);
        this.LJIIZILJ = null;
        this.LJIJI = TuplesKt.to(0, 0);
    }

    public final void LJIJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRegionBWidth, width:");
        sb.append(i);
        C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb));
        if (i == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.LJIILJJIL.getLayoutParams();
        int iMin = Math.min((int) (LJIILLIIL() * 0.31466666f), i);
        if (layoutParams.width != iMin) {
            layoutParams.width = iMin;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIILJJIL, layoutParams);
        }
    }

    public GroupComponentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJII = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c3a, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        this.LJIIIIZZ = constraintLayout;
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.dkl);
        this.LJIIJ = (DraggableContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.h2y);
        this.LJIILIIL = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.vuo);
        this.LJIILJJIL = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.vun);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.htz);
        this.LJIJI = TuplesKt.to(0, 0);
        this.LJIJJ = "";
        this.LJIJJLI = new CompositeDisposable();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        C17NE<?> c17neM8;
        View hybridView;
        C17NE<?> c17neM82;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C21209417sX) {
            C17MI c17mi = this.LJIILLIIL;
            if (c17mi != null && (c17neM82 = c17mi.m8()) != null) {
                c17neM82.updateScreenMetrics(LJIILLIIL(), RangesKt___RangesKt.coerceAtLeast(C1621630sBy.LJJI(), C1621630sBy.LJIL()));
            }
            C17MI c17mi2 = this.LJIILLIIL;
            if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null && (hybridView = c17neM8.getHybridView()) != null) {
                hybridView.requestLayout();
            }
            C21209417sX c21209417sX = (C21209417sX) e;
            LJIILL(c21209417sX.LIZ, c21209417sX.LIZIZ, c21209417sX.LIZJ);
            return true;
        }
        return false;
    }

    public final void LJIIZILJ(RegionId regionId, int i) {
        boolean z;
        FrameLayout frameLayout = this.LJIIJJI;
        boolean z2 = true;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (regionId != RegionId.B) {
            z2 = false;
        }
        LJIILJJIL(new C21209817sb(z, z2, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0203  */
    /* JADX WARN: Type inference failed for: r0v88, types: [X.17sV] */
    @Override // com.bytedance.android.anya.BaseMVIView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21111217ch r18, com.bytedance.android.anya.MVIState r19) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.grouplive.component.view.GroupComponentView.LIZIZ(X.17ch, com.bytedance.android.anya.MVIState):void");
    }

    public final void LJIILL(Layout layout, GroupComponentState.Style style, int i) {
        ViewGroup.LayoutParams layoutParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculate layout: ");
        sb.append(layout);
        C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb));
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.LJIIIIZZ);
        constraintSet.LJIILL(R.id.h2y);
        if (style == GroupComponentState.Style.DEFAULT || (layout.getLeft() == 1.0f && layout.getTop() == 0.0f)) {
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
            constraintSet.connect(R.id.h2y, 7, R.id.j_5, 7);
            constraintSet.applyTo(this.LJIIIIZZ);
            return;
        }
        float widthPercent = layout.getWidthPercent() * LJIILLIIL();
        float heightPercent = (layout.getHeightPercent() / layout.getWidthPercent()) * 2.1653333f * widthPercent;
        if (this.LJIJI.getFirst().intValue() != 0 && this.LJIJI.getSecond().intValue() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("expand size: ");
            sb2.append(this.LJIJI);
            C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb2));
            widthPercent = this.LJIJI.getFirst().intValue();
            heightPercent = this.LJIJI.getSecond().intValue();
        }
        Rect rect = new Rect();
        rect.left = this.LJIILIIL.getLeft();
        rect.top = this.LJIILIIL.getTop();
        rect.bottom = this.LJIIIIZZ.getHeight() - i;
        rect.right = this.LJIILIIL.getRight();
        if (style == GroupComponentState.Style.HORIZONTAL) {
            float height = (this.LJIIIIZZ.getHeight() - i) * layout.getTop();
            float width = this.LJIIIIZZ.getWidth() * layout.getLeft();
            RectF rectF = new RectF(width, height, width + widthPercent, height + heightPercent);
            if (rectF.left < this.LJIILIIL.getLeft()) {
                float left = this.LJIILIIL.getLeft();
                rectF.left = left;
                rectF.right = left + widthPercent;
            }
            if (rectF.right > this.LJIILIIL.getRight()) {
                float right = this.LJIILIIL.getRight();
                rectF.right = right;
                rectF.left = right - widthPercent;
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
                rectF.bottom = f3 + heightPercent;
            }
            float f4 = rectF.bottom;
            float f5 = rect.bottom;
            if (f4 > f5) {
                rectF.bottom = f5;
                rectF.top = f5 - heightPercent;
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
            constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF.left);
            constraintSet.connect(R.id.h2y, 3, R.id.j_5, 3, (int) rectF.top);
            LJIIZILJ(RegionId.A, (int) f);
            constraintSet.applyTo(this.LJIIIIZZ);
        }
        if (style == GroupComponentState.Style.VERTICAL) {
            float height2 = this.LJIIIIZZ.getHeight() * layout.getTop();
            float width2 = this.LJIIIIZZ.getWidth() * layout.getLeft();
            RectF rectF2 = new RectF(width2, height2, width2 + widthPercent, height2 + heightPercent);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("rect: ");
            sb3.append(rectF2);
            sb3.append(", reginA:");
            sb3.append(TuplesKt.to(Integer.valueOf(this.LJIILIIL.getWidth()), Integer.valueOf(this.LJIILIIL.getHeight())));
            sb3.append(", reginB:");
            sb3.append(TuplesKt.to(Integer.valueOf(this.LJIILJJIL.getWidth()), Integer.valueOf(this.LJIILJJIL.getHeight())));
            C21223317um.LIZ("GroupComponentView", StringBuilderCache.release(sb3));
            if (rectF2.left < this.LJIILIIL.getLeft()) {
                rectF2.left = this.LJIILIIL.getLeft();
                rectF2.right = this.LJIILIIL.getLeft() + widthPercent;
            }
            if (rectF2.right > this.LJIILJJIL.getRight()) {
                rectF2.right = this.LJIILJJIL.getRight();
                rectF2.left = this.LJIILJJIL.getRight() - widthPercent;
            }
            if (rectF2.left < this.LJIILJJIL.getLeft() && rectF2.right > this.LJIILJJIL.getLeft() && rectF2.bottom > rect.bottom) {
                rectF2.right = this.LJIILJJIL.getRight();
                rectF2.left = this.LJIILJJIL.getRight() - widthPercent;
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
                    rectF2.bottom = this.LJIILJJIL.getTop() + heightPercent;
                }
                if (rectF2.bottom > this.LJIILJJIL.getBottom()) {
                    rectF2.bottom = this.LJIILJJIL.getBottom();
                    rectF2.top = this.LJIILJJIL.getBottom() - heightPercent;
                }
                if (rectF2.top < this.LJIILJJIL.getTop()) {
                    rectF2.top = this.LJIILJJIL.getTop();
                }
                if (rectF2.bottom > this.LJIILJJIL.getBottom()) {
                    rectF2.bottom = this.LJIILJJIL.getBottom();
                }
                if (rectF2.bottom > rect.bottom) {
                    LJIIZILJ(RegionId.B, (int) f7);
                    constraintSet.clear(R.id.h2y, 3);
                    constraintSet.clear(R.id.h2y, 6);
                    constraintSet.clear(R.id.h2y, 4);
                    constraintSet.clear(R.id.h2y, 7);
                    constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF2.left);
                    constraintSet.connect(R.id.h2y, 3, R.id.j_5, 3, (int) rectF2.top);
                    constraintSet.applyTo(this.LJIIIIZZ);
                    return;
                }
                LJIIZILJ(RegionId.A, (int) f7);
                constraintSet.clear(R.id.h2y, 3);
                constraintSet.clear(R.id.h2y, 6);
                constraintSet.clear(R.id.h2y, 4);
                constraintSet.clear(R.id.h2y, 7);
                constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF2.left);
                constraintSet.connect(R.id.h2y, 3, R.id.j_5, 3, (int) rectF2.top);
                constraintSet.applyTo(this.LJIIIIZZ);
                return;
            }
            float f8 = rectF2.top;
            float f9 = rect.top;
            if (f8 < f9) {
                rectF2.top = f9;
                rectF2.bottom = f9 + heightPercent;
            }
            float f10 = rectF2.bottom;
            float f11 = rect.bottom;
            if (f10 > f11) {
                rectF2.bottom = f11;
                rectF2.top = f11 - heightPercent;
            }
            if (rectF2.top < f9) {
                rectF2.top = f9;
            }
            if (rectF2.bottom > f11) {
                rectF2.bottom = f11;
            }
            constraintSet.clear(R.id.h2y, 3);
            constraintSet.clear(R.id.h2y, 6);
            constraintSet.clear(R.id.h2y, 4);
            constraintSet.clear(R.id.h2y, 7);
            constraintSet.connect(R.id.h2y, 6, R.id.j_5, 6, (int) rectF2.left);
            constraintSet.connect(R.id.h2y, 3, R.id.j_5, 3, (int) rectF2.top);
            constraintSet.applyTo(this.LJIIIIZZ);
            LJIIZILJ(RegionId.A, (int) f7);
        }
    }
}

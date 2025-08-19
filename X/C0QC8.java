package X;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QC8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QC8 {
    public final C0QC3 LIZ;
    public final ViewGroup LIZIZ;
    public Rect LIZJ = new Rect(-1, -1, -1, -1);
    public final String LIZLLL = "TAG_TALK_ROOM_LAYOUT";
    public final int LJ = UtilityKotlinExtentionsKt.LJIIJ(2);
    public final int LJFF = (ScreenUtils.getScreenWidth() * 95) / 375;

    public final void LIZIZ() {
        Object tag;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt != null) {
                tag = childAt.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, this.LIZLLL)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 0);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        Object tag;
        View childAt;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            View childAt2 = viewGroup.getChildAt(0);
            if (childAt2 != null) {
                tag = childAt2.getTag();
            } else {
                tag = null;
            }
            if (Intrinsics.areEqual(tag, this.LIZLLL) && (childAt = viewGroup.getChildAt(0)) != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(childAt, z);
            }
        }
    }

    public C0QC8(C0QC3 c0qc3, ViewGroup viewGroup) {
        this.LIZ = c0qc3;
        this.LIZIZ = viewGroup;
    }

    public final void LIZ(int i, int i2, int i3) {
        LIZIZ();
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i3;
            layoutParams.topToTop = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
            recyclerView.setTag(this.LIZLLL);
            recyclerView.setAdapter(new C0QC9(2, i, i2, true));
            recyclerView.setLayoutManager(new GridLayoutManager(viewGroup.getContext(), 2));
            recyclerView.addItemDecoration(new C05SH(2, this.LJ, new ColorDrawable(C1621630sBy.LJ(R.color.transparent))));
            viewGroup.addView(recyclerView, 0);
        }
    }

    public final void LJ(int i, int i2, Pair<Integer, Integer> pair) {
        if (i != 8 && i != 12) {
            if (pair != null && pair.getFirst().intValue() > 0) {
                int screenWidth = ScreenUtils.getScreenWidth();
                LIZJ(screenWidth, (pair.getSecond().intValue() * screenWidth) / pair.getFirst().intValue(), UtilityKotlinExtentionsKt.LJIIJ(132), true);
                return;
            }
            Rect rect = new Rect(0, 0, 0, 0);
            if (!Intrinsics.areEqual(rect, this.LIZJ)) {
                C0QC3 c0qc3 = this.LIZ;
                if (c0qc3 != null) {
                    c0qc3.LIZJ(false);
                }
                this.LIZJ = rect;
            }
            LIZIZ();
            return;
        }
        if (i == 12) {
            if (i2 == 5) {
                int screenWidth2 = (ScreenUtils.getScreenWidth() - (this.LJ * 2)) / 3;
                int i3 = (int) (screenWidth2 / 1.127d);
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(246);
                LIZJ(screenWidth2, i3, iLJIIJ, false);
                LIZIZ();
                ViewGroup viewGroup = this.LIZIZ;
                if (viewGroup != null) {
                    RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = iLJIIJ;
                    layoutParams.topToTop = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
                    recyclerView.setTag(this.LIZLLL);
                    recyclerView.setAdapter(new C0QC9(9, screenWidth2, i3, true));
                    recyclerView.setLayoutManager(new GridLayoutManager(viewGroup.getContext(), 3));
                    recyclerView.addItemDecoration(new C05SH(3, this.LJ, new ColorDrawable(C1621630sBy.LJ(R.color.transparent))));
                    viewGroup.addView(recyclerView, 0);
                    return;
                }
                return;
            }
            int screenWidth3 = (ScreenUtils.getScreenWidth() - this.LJ) / 2;
            int i4 = (int) (screenWidth3 * 1.786d);
            int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(246);
            LIZJ(screenWidth3, i4, iLJIIJ2, false);
            LIZ(screenWidth3, i4, iLJIIJ2);
            return;
        }
        if (i2 != 1) {
            if (i2 != 102) {
                int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(130);
                Rect rect2 = new Rect(0, 0, 0, 0);
                if (!Intrinsics.areEqual(rect2, this.LIZJ)) {
                    C0QC3 c0qc32 = this.LIZ;
                    if (c0qc32 != null) {
                        c0qc32.LIZJ(false);
                    }
                    this.LIZJ = rect2;
                }
                LIZIZ();
                ViewGroup viewGroup2 = this.LIZIZ;
                if (viewGroup2 == null) {
                    return;
                }
                RecyclerView recyclerView2 = new RecyclerView(viewGroup2.getContext());
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(this.LJFF, -1);
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iLJIIJ3;
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = UtilityKotlinExtentionsKt.LJIIJ(12);
                layoutParams2.endToEnd = 0;
                layoutParams2.topToTop = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams2);
                recyclerView2.setTag(this.LIZLLL);
                int i5 = this.LJFF;
                recyclerView2.setAdapter(new C0QC9(6, i5, i5, false));
                recyclerView2.setLayoutManager(new GridLayoutManager(viewGroup2.getContext(), 1));
                recyclerView2.addItemDecoration(new C05SH(1, this.LJ, new ColorDrawable(C1621630sBy.LJ(R.color.transparent))));
                viewGroup2.addView(recyclerView2, 0);
                return;
            }
            int screenWidth4 = (ScreenUtils.getScreenWidth() - this.LJ) / 2;
            int i6 = (int) (screenWidth4 * 1.786d);
            int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(246);
            LIZJ(screenWidth4, i6, iLJIIJ4, false);
            LIZ(screenWidth4, i6, iLJIIJ4);
            return;
        }
        int screenWidth5 = ScreenUtils.getScreenWidth();
        int i7 = this.LJFF;
        int i8 = this.LJ;
        int iLJIIJ5 = UtilityKotlinExtentionsKt.LJIIJ(142);
        LIZJ((screenWidth5 - i7) - i8, (i7 * 6) + (i8 * 5), iLJIIJ5, false);
        LIZIZ();
        ViewGroup viewGroup3 = this.LIZIZ;
        if (viewGroup3 == null) {
            return;
        }
        RecyclerView recyclerView3 = new RecyclerView(viewGroup3.getContext());
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(this.LJFF, -1);
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iLJIIJ5;
        layoutParams3.endToEnd = 0;
        layoutParams3.topToTop = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, layoutParams3);
        recyclerView3.setTag(this.LIZLLL);
        int i9 = this.LJFF;
        recyclerView3.setAdapter(new C0QC9(6, i9, i9, false));
        recyclerView3.setLayoutManager(new GridLayoutManager(viewGroup3.getContext(), 1));
        recyclerView3.addItemDecoration(new C05SH(1, this.LJ, new ColorDrawable(C1621630sBy.LJ(R.color.transparent))));
        viewGroup3.addView(recyclerView3, 0);
    }

    public final void LIZJ(int i, int i2, int i3, boolean z) {
        C0QC3 c0qc3;
        Rect rect = new Rect(i, i2, 0, i3);
        if (!Intrinsics.areEqual(rect, this.LIZJ) || ((c0qc3 = this.LIZ) != null && !c0qc3.LJIILIIL)) {
            C0QC3 c0qc32 = this.LIZ;
            if (c0qc32 != null) {
                c0qc32.setPreviewSizeAndLocation(i, i2, 0, i3, z);
            }
            this.LIZJ = rect;
        }
    }
}

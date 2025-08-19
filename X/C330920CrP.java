package X;

import X.C330880CrL;
import X.C330920CrP;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS139S0201000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0CrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330920CrP {
    public final InterfaceC330420Cqb LIZ;
    public final RecyclerView LIZIZ;
    public final C330900CrN LIZJ;
    public final PagerSnapHelper LIZLLL;
    public int LJ;
    public int LJFF;
    public View LJI;
    public boolean LJII;
    public Integer LJIIIIZZ;

    public final void LIZ() {
        View childAt;
        boolean z = false;
        this.LJ = 0;
        this.LJFF = -1;
        this.LJI = null;
        this.LJIIIIZZ = null;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = UserPublishActiveness.INVALID_VALUE;
        LIZLLL(new ALambdaS139S0201000_7(this.LIZIZ.getWidth() / 2, intRef2, intRef, 0));
        if (intRef.element == 1) {
            if (r1.getWidth() + this.LIZIZ.getChildAt(0).getX() > r1.getWidth() * 0.75f) {
                intRef.element = 0;
            }
        }
        int i = intRef.element;
        if (i >= 0 && (childAt = this.LIZIZ.getChildAt(i)) != null) {
            this.LJ = (int) childAt.getX();
            this.LJI = childAt;
            this.LJFF = this.LIZIZ.getChildAdapterPosition(childAt);
            if (this.LJ == 0) {
                z = true;
            }
            this.LJII = z;
        }
    }

    public final void LIZLLL(Function2<? super C330880CrL, ? super Integer, Unit> function2) {
        int childCount = this.LIZIZ.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.LIZIZ.getChildAt(i);
            if (childAt instanceof C330880CrL) {
                function2.invoke(childAt, Integer.valueOf(i));
            }
        }
    }

    public final int LIZIZ(float f) {
        return LJ(f, (int) C330900CrN.LJIIJ(this.LIZJ, this.LJFF, null, Boolean.FALSE, null, 10), (int) C330900CrN.LJIIJ(this.LIZJ, this.LJFF, null, Boolean.TRUE, null, 10));
    }

    public final void LIZJ(boolean z) {
        float f;
        RecyclerView recyclerView;
        View viewLIZIZ;
        C330900CrN c330900CrN = this.LIZJ;
        c330900CrN.getClass();
        if (C335350CyY.LIZ() && (recyclerView = c330900CrN.LIZIZ.getRecyclerView()) != null && (viewLIZIZ = C337470D4s.LIZIZ(recyclerView, AFLambdaS359S0000000_7.get$arr$(132))) != null) {
            c330900CrN.LJIIZILJ(recyclerView.getChildAdapterPosition(viewLIZIZ), viewLIZIZ, null);
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        LJFF(f);
        this.LJ = 0;
        this.LJFF = -1;
        this.LJI = null;
        this.LJIIIIZZ = null;
    }

    public final void LJFF(final float f) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final int iLJ;
        ViewGroup.LayoutParams layoutParams;
        int i;
        int width;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i2;
        int width2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        RecyclerView.LayoutManager layoutManager;
        Integer numValueOf;
        if (this.LJI != null && f >= 0.0f) {
            this.LIZIZ.stopScroll();
            if (this.LIZJ.LIZIZ.me() > 0) {
                z = true;
            } else {
                z = false;
            }
            ViewGroup.LayoutParams layoutParams2 = null;
            if (z && this.LJFF < this.LIZJ.LIZJ()) {
                int iLJIIJJI = this.LIZJ.LJIIJJI(this.LJFF, true);
                int iLJIIJJI2 = this.LIZJ.LJIIJJI(this.LJFF, false);
                Integer numValueOf2 = Integer.valueOf(this.LIZJ.LJ(this.LJFF, true));
                if (numValueOf2.intValue() > 0) {
                    numValueOf2.intValue();
                } else {
                    this.LIZJ.LJIILIIL();
                }
                Integer numValueOf3 = Integer.valueOf(this.LIZJ.LJ(this.LJFF, false));
                if (numValueOf3.intValue() > 0) {
                    numValueOf3.intValue();
                } else {
                    this.LIZJ.LJIILIIL();
                }
                final int iLJ2 = LJ(f, iLJIIJJI, iLJIIJJI2);
                final int i3 = -1;
                if (C335350CyY.LIZ()) {
                    this.LJIIIIZZ = Integer.valueOf(LIZIZ(f));
                }
                final int iLJ3 = LJ(f, this.LIZJ.LJIIIZ(this.LJFF, null, true), this.LIZJ.LJIIIZ(this.LJFF, null, false));
                final int iLJ4 = LJ(f, this.LIZJ.LIZLLL(this.LJFF, null, true), this.LIZJ.LIZLLL(this.LJFF, null, false));
                final int iLJ5 = LJ(f, this.LIZJ.LJIIIIZZ(this.LJFF, true), this.LIZJ.LJIIIIZZ(this.LJFF, false));
                Function2<C330880CrL, Integer, Unit> function2 = new Function2<C330880CrL, Integer, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.helper.TransitionManager$onTransitionSpecialForHalf$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(C330880CrL c330880CrL, Integer num) {
                        ViewGroup.MarginLayoutParams marginLayoutParams4;
                        C330880CrL view = c330880CrL;
                        num.intValue();
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (view.getLayoutParams().width != iLJ2) {
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            int i4 = iLJ2;
                            int i5 = i3;
                            layoutParams3.width = i4;
                            layoutParams3.height = i5;
                            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                int i6 = iLJ3;
                                int i7 = iLJ4;
                                marginLayoutParams4.topMargin = i6;
                                marginLayoutParams4.bottomMargin = i7;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                            view.setRadius(iLJ5);
                        }
                        return Unit.INSTANCE;
                    }
                };
                int childCount = this.LIZIZ.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.LIZIZ.getChildAt(i4);
                    if ((childAt instanceof C330880CrL) && (layoutManager = this.LIZIZ.getLayoutManager()) != null && (numValueOf = Integer.valueOf(layoutManager.getPosition(childAt))) != null && numValueOf.intValue() < this.LIZJ.LIZJ()) {
                        function2.invoke(childAt, Integer.valueOf(i4));
                    }
                }
                Iterator it = ((ArrayList) this.LIZ.getAnchorV4VM().H1).iterator();
                while (it.hasNext()) {
                    ((InterfaceC328350CnG) it.next()).l3(iLJ2);
                }
                if (this.LJFF >= 0) {
                    View view = this.LJI;
                    if (view != null) {
                        layoutParams2 = view.getLayoutParams();
                    }
                    if ((layoutParams2 instanceof RecyclerView.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        i2 = marginLayoutParams3.leftMargin;
                    } else {
                        i2 = 0;
                    }
                    if (this.LJII && this.LJI != null) {
                        if (this.LJFF == this.LIZJ.LIZJ() - 1) {
                            width2 = this.LIZIZ.getWidth() - this.LIZJ.LJIIJJI(this.LJFF, true);
                        } else {
                            width2 = (this.LIZIZ.getWidth() - this.LIZJ.LJIIJJI(this.LJFF, true)) / 2;
                        }
                    } else {
                        width2 = this.LJ;
                    }
                    int i5 = (int) ((width2 + ((-width2) * f)) - i2);
                    RecyclerView.LayoutManager layoutManager2 = this.LIZIZ.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(this.LJFF, i5);
                    this.LIZ.getAnchorV4VM().Ll1(false, true, Integer.valueOf(this.LJFF), Integer.valueOf(i5));
                    return;
                }
                return;
            }
            if (this.LIZJ.LJIILL()) {
                int iLJIIJJI3 = this.LIZJ.LJIIJJI(this.LJFF, true);
                int iLJIIJJI4 = this.LIZJ.LJIIJJI(this.LJFF, false);
                int iLJ6 = this.LIZJ.LJ(this.LJFF, true);
                int iLJ7 = this.LIZJ.LJ(this.LJFF, false);
                final int iLJ8 = LJ(f, iLJIIJJI3, iLJIIJJI4);
                if (C335350CyY.LIZ()) {
                    iLJ = -1;
                } else {
                    iLJ = LJ(f, iLJ6, iLJ7);
                }
                if (C335350CyY.LIZ()) {
                    this.LJIIIIZZ = Integer.valueOf(LIZIZ(f));
                }
                final int iLJ9 = LJ(f, this.LIZJ.LJIIIZ(this.LJFF, null, true), this.LIZJ.LJIIIZ(this.LJFF, null, false));
                final int iLJ10 = LJ(f, this.LIZJ.LIZLLL(this.LJFF, null, true), this.LIZJ.LIZLLL(this.LJFF, null, false));
                final int iLJ11 = LJ(f, this.LIZJ.LJIIIIZZ(this.LJFF, true), this.LIZJ.LJIIIIZZ(this.LJFF, false));
                LIZLLL(new Function2<C330880CrL, Integer, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.helper.TransitionManager$onTransitionSmallDevice$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(C330880CrL c330880CrL, Integer num) {
                        Integer num2;
                        int iIntValue;
                        ViewGroup.MarginLayoutParams marginLayoutParams4;
                        C330880CrL view2 = c330880CrL;
                        num.intValue();
                        Intrinsics.checkNotNullParameter(view2, "view");
                        int i6 = iLJ8;
                        int i7 = iLJ;
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        layoutParams3.width = i6;
                        layoutParams3.height = i7;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
                        Object tag = view2.getTag();
                        if (tag instanceof Integer) {
                            num2 = (Integer) tag;
                        } else {
                            num2 = null;
                        }
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iLJ12 = C330920CrP.LJ(f, this.this$0.LIZJ.LJI(iIntValue, true), this.this$0.LIZJ.LJI(iIntValue, false));
                        int iLJ13 = C330920CrP.LJ(f, this.this$0.LIZJ.LJII(iIntValue, true), this.this$0.LIZJ.LJII(iIntValue, false));
                        int i8 = iLJ9;
                        int i9 = iLJ10;
                        ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                            marginLayoutParams4.topMargin = i8;
                            marginLayoutParams4.bottomMargin = i9;
                            marginLayoutParams4.leftMargin = iLJ12;
                            marginLayoutParams4.rightMargin = iLJ13;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams4);
                        }
                        view2.setRadius(iLJ11);
                        return Unit.INSTANCE;
                    }
                });
                if (this.LJFF >= 0) {
                    View view2 = this.LJI;
                    if (view2 != null) {
                        layoutParams = view2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof RecyclerView.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i = marginLayoutParams2.leftMargin;
                    } else {
                        i = 0;
                    }
                    if (this.LJII && this.LJI != null) {
                        width = (this.LIZIZ.getWidth() - this.LIZJ.LJIIJJI(this.LJFF, true)) / 2;
                    } else {
                        width = this.LJ;
                    }
                    RecyclerView.LayoutManager layoutManager3 = this.LIZIZ.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager3).scrollToPositionWithOffset(this.LJFF, (int) ((width + ((-width) * f)) - i));
                }
                if (f == 1.0f) {
                    this.LIZLLL.attachToRecyclerView(this.LIZIZ);
                } else {
                    this.LIZLLL.attachToRecyclerView(null);
                }
                this.LIZIZ.requestLayout();
                return;
            }
            if (C330900CrN.LJIIJ(this.LIZJ, this.LJFF, null, Boolean.FALSE, null, 10) != C330900CrN.LJIIJ(this.LIZJ, this.LJFF, null, Boolean.TRUE, null, 10)) {
                int iLJ12 = LJ(f, this.LIZJ.LJIIIZ(this.LJFF, null, true), this.LIZJ.LJIIIZ(this.LJFF, null, false));
                int iLJ13 = LJ(f, this.LIZJ.LIZLLL(this.LJFF, null, true), this.LIZJ.LIZLLL(this.LJFF, null, false));
                View view3 = this.LJI;
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                        marginLayoutParams.topMargin = iLJ12;
                        marginLayoutParams.bottomMargin = iLJ13;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    }
                }
                this.LJIIIIZZ = Integer.valueOf(LIZIZ(f));
                this.LIZIZ.requestLayout();
            }
        }
    }

    public static int LJ(float f, int i, int i2) {
        float f2 = i;
        return (int) (f2 + ((i2 - f2) * f));
    }

    public C330920CrP(InterfaceC330420Cqb headAbility, C330910CrO recyclerView, C330900CrN sizeHelper, C330940CrR pagerSnapHelper) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        Intrinsics.checkNotNullParameter(pagerSnapHelper, "pagerSnapHelper");
        this.LIZ = headAbility;
        this.LIZIZ = recyclerView;
        this.LIZJ = sizeHelper;
        this.LIZLLL = pagerSnapHelper;
        this.LJFF = -1;
        sizeHelper.LIZLLL = this;
    }
}

package androidx.appcompat.widget;

import X.C0XNL;
import X.C1CJ4;
import X.C1CJC;
import X.C1CJG;
import X.C1CJJ;
import X.C1CJK;
import X.C1CJP;
import X.C1CK6;
import X.C1CKB;
import X.C1CKH;
import X.C1CKJ;
import X.C840080Wqh;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;

/* loaded from: classes43.dex */
public class ActionMenuView extends LinearLayoutCompat implements C1CJ4, C1CJC {
    public C1CJJ a;
    public Context b;
    public int c;
    public boolean d;
    public ActionMenuPresenter e;
    public C1CJG f;
    public C1CJP g;
    public boolean h;
    public int i;
    public final int j;
    public final int k;
    public C1CKJ l;

    public ActionMenuView() {
        throw null;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public int getPopupTheme() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    public final boolean LJ() {
        ActionMenuPresenter actionMenuPresenter = this.e;
        if (actionMenuPresenter != null && actionMenuPresenter.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        ActionMenuPresenter actionMenuPresenter = this.e;
        if (actionMenuPresenter != null && actionMenuPresenter.LIZJ()) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        ActionMenuPresenter actionMenuPresenter = this.e;
        if (actionMenuPresenter != null && actionMenuPresenter.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final LinearLayoutCompat.LayoutParams generateDefaultLayoutParams() {
        C1CKB c1ckb = new C1CKB();
        ((LinearLayout.LayoutParams) c1ckb).gravity = 16;
        return c1ckb;
    }

    public final void LIZIZ() {
        ActionMenuPresenter actionMenuPresenter = this.e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.LIZIZ();
            C1CK6 c1ck6 = actionMenuPresenter.u;
            if (c1ck6 != null && c1ck6.LIZIZ()) {
                c1ck6.LJIIIZ.dismiss();
            }
        }
    }

    public final boolean LJFF() {
        ActionMenuPresenter actionMenuPresenter = this.e;
        if (actionMenuPresenter == null) {
            return false;
        }
        if (actionMenuPresenter.v == null && !actionMenuPresenter.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C1CKB c1ckb = new C1CKB();
        ((LinearLayout.LayoutParams) c1ckb).gravity = 16;
        return c1ckb;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        ActionMenuPresenter actionMenuPresenter = this.e;
        C840080Wqh c840080Wqh = actionMenuPresenter.j;
        if (c840080Wqh != null) {
            return c840080Wqh.getDrawable();
        }
        if (actionMenuPresenter.l) {
            return actionMenuPresenter.k;
        }
        return null;
    }

    public Menu getMenu() {
        if (this.a == null) {
            Context context = getContext();
            C1CJJ c1cjj = new C1CJJ(context);
            this.a = c1cjj;
            c1cjj.setCallback(new C1CJP() { // from class: X.1CKD
                @Override // X.C1CJP
                public final void onMenuModeChange(C1CJJ c1cjj2) {
                    C1CJP c1cjp = this.a.g;
                    if (c1cjp != null) {
                        c1cjp.onMenuModeChange(c1cjj2);
                    }
                }

                @Override // X.C1CJP
                public final boolean onMenuItemSelected(C1CJJ c1cjj2, MenuItem menuItem) {
                    Toolbar.OnMenuItemClickListener onMenuItemClickListener;
                    C1CKJ c1ckj = this.a.l;
                    if (c1ckj == null || (onMenuItemClickListener = ((C1CKI) c1ckj).LIZ.mOnMenuItemClickListener) == null || !onMenuItemClickListener.onMenuItemClick(menuItem)) {
                        return false;
                    }
                    return true;
                }
            });
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.e = actionMenuPresenter;
            actionMenuPresenter.f5052m = true;
            actionMenuPresenter.n = true;
            C1CJG c1cjg = this.f;
            if (c1cjg == null) {
                c1cjg = new C1CJG() { // from class: X.1CKG
                    @Override // X.C1CJG
                    public final boolean LIZ(C1CJJ c1cjj2) {
                        return false;
                    }

                    @Override // X.C1CJG
                    public final void onCloseMenu(C1CJJ c1cjj2, boolean z) {
                    }
                };
            }
            actionMenuPresenter.e = c1cjg;
            this.a.addMenuPresenter(this.e, this.b);
            ActionMenuPresenter actionMenuPresenter2 = this.e;
            actionMenuPresenter2.h = this;
            this.a = actionMenuPresenter2.c;
        }
        return this.a;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1CKB;
    }

    @Override // X.C1CJC
    public final void initialize(C1CJJ c1cjj) {
        this.a = c1cjj;
    }

    public void setOnMenuItemClickListener(C1CKJ c1ckj) {
        this.l = c1ckj;
    }

    public void setOverflowReserved(boolean z) {
        this.d = z;
    }

    @Override // X.C1CJ4
    public final boolean LIZ(C1CJK c1cjk) {
        return this.a.performItemAction(c1cjk, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return LIZJ(layoutParams);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.e.r = z;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1CKB(getContext(), attributeSet);
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.e = actionMenuPresenter;
        actionMenuPresenter.h = this;
        this.a = actionMenuPresenter.c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final LinearLayoutCompat.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1CKB(getContext(), attributeSet);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.e;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.updateMenuView(false);
            if (this.e.LIZJ()) {
                this.e.LIZIZ();
                this.e.LIZLLL();
            }
        }
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        ActionMenuPresenter actionMenuPresenter = this.e;
        C840080Wqh c840080Wqh = actionMenuPresenter.j;
        if (c840080Wqh != null) {
            c840080Wqh.setImageDrawable(drawable);
        } else {
            actionMenuPresenter.l = true;
            actionMenuPresenter.k = drawable;
        }
    }

    public void setPopupTheme(int i) {
        if (this.c != i) {
            this.c = i;
            if (i == 0) {
                this.b = getContext();
            } else {
                this.b = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public static C1CKB LIZJ(ViewGroup.LayoutParams layoutParams) {
        C1CKB c1ckb;
        if (layoutParams != null) {
            if (layoutParams instanceof C1CKB) {
                c1ckb = new C1CKB((C1CKB) layoutParams);
            } else {
                c1ckb = new C1CKB(layoutParams);
            }
            if (((LinearLayout.LayoutParams) c1ckb).gravity <= 0) {
                ((LinearLayout.LayoutParams) c1ckb).gravity = 16;
            }
            return c1ckb;
        }
        C1CKB c1ckb2 = new C1CKB();
        ((LinearLayout.LayoutParams) c1ckb2).gravity = 16;
        return c1ckb2;
    }

    public final boolean LIZLLL(int i) {
        boolean zLJII = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof C1CKH)) {
            zLJII = false | ((C1CKH) childAt).LJII();
        }
        if (i > 0 && (childAt2 instanceof C1CKH)) {
            return zLJII | ((C1CKH) childAt2).LJI();
        }
        return zLJII;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayoutCompat.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return LIZJ(layoutParams);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.j = (int) (56.0f * f);
        this.k = (int) (f * 4.0f);
        this.b = context;
        this.c = 0;
    }

    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v70, types: [boolean, int] */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        ?? r0;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        ActionMenuItemView actionMenuItemView;
        C1CJJ c1cjj;
        boolean z7 = this.h;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (z7 != z) {
            this.i = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.h && (c1cjj = this.a) != null && size != this.i) {
            this.i = size;
            c1cjj.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (this.h) {
            if (childCount > 0) {
                int mode = View.MeasureSpec.getMode(i2);
                int size2 = View.MeasureSpec.getSize(i);
                int size3 = View.MeasureSpec.getSize(i2);
                int paddingLeft = getPaddingLeft() + getPaddingRight();
                int paddingTop = getPaddingTop() + getPaddingBottom();
                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
                int i6 = size2 - paddingLeft;
                int i7 = this.j;
                int i8 = i6 / i7;
                int i9 = i6 % i7;
                if (i8 == 0) {
                    setMeasuredDimension(i6, 0);
                    return;
                }
                int i10 = i7 + (i9 / i8);
                int childCount2 = getChildCount();
                int iMax = 0;
                int i11 = 0;
                int iMax2 = 0;
                boolean z8 = false;
                int i12 = 0;
                long j = 0;
                for (int i13 = 0; i13 < childCount2; i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() != 8) {
                        boolean z9 = childAt instanceof ActionMenuItemView;
                        i11++;
                        if (z9) {
                            int i14 = this.k;
                            r0 = 0;
                            childAt.setPadding(i14, 0, i14, 0);
                        } else {
                            r0 = 0;
                        }
                        C1CKB c1ckb = (C1CKB) childAt.getLayoutParams();
                        c1ckb.LJFF = r0;
                        c1ckb.LIZJ = r0;
                        c1ckb.LIZIZ = r0;
                        c1ckb.LIZLLL = r0;
                        ((LinearLayout.LayoutParams) c1ckb).leftMargin = r0;
                        ((LinearLayout.LayoutParams) c1ckb).rightMargin = r0;
                        if (z9 && ((ActionMenuItemView) childAt).LJIJJLI()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c1ckb.LJ = z4;
                        if (c1ckb.LIZ) {
                            i4 = 1;
                        } else {
                            i4 = i8;
                        }
                        C1CKB c1ckb2 = (C1CKB) childAt.getLayoutParams();
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingTop, View.MeasureSpec.getMode(childMeasureSpec));
                        if (z9 && (actionMenuItemView = (ActionMenuItemView) childAt) != null && actionMenuItemView.LJIJJLI()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i4 > 0 && (!z5 || i4 >= 2)) {
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(i4 * i10, Integer.MIN_VALUE), iMakeMeasureSpec);
                            int measuredWidth = childAt.getMeasuredWidth();
                            i5 = measuredWidth / i10;
                            if (measuredWidth % i10 != 0) {
                                i5++;
                            }
                            if (z5 && i5 < 2) {
                                i5 = 2;
                            }
                        } else {
                            i5 = 0;
                        }
                        if (!c1ckb2.LIZ && z5) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        c1ckb2.LIZLLL = z6;
                        c1ckb2.LIZIZ = i5;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i5, 1073741824), iMakeMeasureSpec);
                        iMax2 = Math.max(iMax2, i5);
                        if (c1ckb.LIZLLL) {
                            i12++;
                        }
                        if (c1ckb.LIZ) {
                            z8 = true;
                        }
                        i8 -= i5;
                        iMax = Math.max(iMax, childAt.getMeasuredHeight());
                        if (i5 == 1) {
                            j |= 1 << i13;
                        }
                    }
                }
                if (z8 && i11 == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z10 = false;
                if (i12 > 0) {
                    while (i8 > 0) {
                        int i15 = UserPublishActiveness.INVALID_VALUE;
                        int i16 = 0;
                        long j2 = 0;
                        for (int i17 = 0; i17 < childCount2; i17++) {
                            C1CKB c1ckb3 = (C1CKB) getChildAt(i17).getLayoutParams();
                            if (c1ckb3.LIZLLL) {
                                int i18 = c1ckb3.LIZIZ;
                                if (i18 < i15) {
                                    j2 = 1 << i17;
                                    i15 = i18;
                                    i16 = 1;
                                } else if (i18 == i15) {
                                    j2 |= 1 << i17;
                                    i16++;
                                }
                            }
                        }
                        j |= j2;
                        if (i16 > i8) {
                            break;
                        }
                        int i19 = i15 + 1;
                        for (int i20 = 0; i20 < childCount2; i20++) {
                            View childAt2 = getChildAt(i20);
                            C1CKB c1ckb4 = (C1CKB) childAt2.getLayoutParams();
                            long j3 = 1 << i20;
                            if ((j2 & j3) == 0) {
                                if (c1ckb4.LIZIZ == i19) {
                                    j |= j3;
                                }
                            } else {
                                if (z2 && c1ckb4.LJ && i8 == 1) {
                                    int i21 = this.k;
                                    childAt2.setPadding(i21 + i10, 0, i21, 0);
                                }
                                c1ckb4.LIZIZ++;
                                c1ckb4.LJFF = true;
                                i8--;
                            }
                        }
                        z10 = true;
                    }
                }
                if (!z8 && i11 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i8 > 0 && j != 0 && (i8 < i11 - 1 || z3 || iMax2 > 1)) {
                    float fBitCount = Long.bitCount(j);
                    if (!z3) {
                        if ((j & 1) != 0 && !((C1CKB) getChildAt(0).getLayoutParams()).LJ) {
                            fBitCount -= 0.5f;
                        }
                        int i22 = childCount2 - 1;
                        if ((j & (1 << i22)) != 0 && !((C1CKB) getChildAt(i22).getLayoutParams()).LJ) {
                            fBitCount -= 0.5f;
                        }
                    }
                    if (fBitCount > 0.0f) {
                        i3 = (int) ((i8 * i10) / fBitCount);
                    } else {
                        i3 = 0;
                    }
                    for (int i23 = 0; i23 < childCount2; i23++) {
                        if ((j & (1 << i23)) != 0) {
                            View childAt3 = getChildAt(i23);
                            C1CKB c1ckb5 = (C1CKB) childAt3.getLayoutParams();
                            if (childAt3 instanceof ActionMenuItemView) {
                                c1ckb5.LIZJ = i3;
                                c1ckb5.LJFF = true;
                                if (i23 == 0 && !c1ckb5.LJ) {
                                    ((LinearLayout.LayoutParams) c1ckb5).leftMargin = (-i3) / 2;
                                }
                                z10 = true;
                            } else if (c1ckb5.LIZ) {
                                c1ckb5.LIZJ = i3;
                                c1ckb5.LJFF = true;
                                ((LinearLayout.LayoutParams) c1ckb5).rightMargin = (-i3) / 2;
                                z10 = true;
                            } else {
                                if (i23 != 0) {
                                    ((LinearLayout.LayoutParams) c1ckb5).leftMargin = i3 / 2;
                                }
                                if (i23 != childCount2 - 1) {
                                    ((LinearLayout.LayoutParams) c1ckb5).rightMargin = i3 / 2;
                                }
                            }
                        }
                    }
                }
                if (z10) {
                    for (int i24 = 0; i24 < childCount2; i24++) {
                        View childAt4 = getChildAt(i24);
                        C1CKB c1ckb6 = (C1CKB) childAt4.getLayoutParams();
                        if (c1ckb6.LJFF) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1ckb6.LIZIZ * i10) + c1ckb6.LIZJ, 1073741824), childMeasureSpec);
                        }
                    }
                }
                if (mode == 1073741824) {
                    iMax = size3;
                }
                setMeasuredDimension(i6, iMax);
                return;
            }
        } else {
            for (int i25 = 0; i25 < childCount; i25++) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i25).getLayoutParams();
                layoutParams.rightMargin = 0;
                layoutParams.leftMargin = 0;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int width;
        int paddingLeft;
        if (!this.h) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i6 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C1CKB c1ckb = (C1CKB) childAt.getLayoutParams();
                if (c1ckb.LIZ) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (LIZLLL(i10)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zIsLayoutRtl) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c1ckb).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c1ckb).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i11 = i6 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i8 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c1ckb).leftMargin) + ((LinearLayout.LayoutParams) c1ckb).rightMargin;
                    LIZLLL(i10);
                    i9++;
                }
            }
        }
        if (childCount == 1 && i8 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i12 = (i7 / 2) - (measuredWidth2 / 2);
            int i13 = i6 - (measuredHeight2 / 2);
            childAt2.layout(i12, i13, measuredWidth2 + i12, measuredHeight2 + i13);
            return;
        }
        int i14 = i9 - (i8 ^ 1);
        if (i14 > 0) {
            i5 = paddingRight / i14;
        } else {
            i5 = 0;
        }
        int iMax = Math.max(0, i5);
        if (zIsLayoutRtl) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                C1CKB c1ckb2 = (C1CKB) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1ckb2.LIZ) {
                    int i16 = width2 - ((LinearLayout.LayoutParams) c1ckb2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i6 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c1ckb2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            C1CKB c1ckb3 = (C1CKB) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1ckb3.LIZ) {
                int i19 = paddingLeft2 + ((LinearLayout.LayoutParams) c1ckb3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i6 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft2 = i19 + measuredWidth4 + ((LinearLayout.LayoutParams) c1ckb3).rightMargin + iMax;
            }
        }
    }
}

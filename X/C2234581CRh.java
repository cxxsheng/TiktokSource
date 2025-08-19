package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;

@RemoteViews.RemoteView
/* renamed from: X.1CRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234581CRh extends ViewGroup implements InterfaceC8308036h, InterfaceC1652750t0A {
    public static final int[] r = {2, 3, 4, 6, 8};
    public static final int[] s = {0, 1, 5, 7, 16, 17, 18, 19};

    /* renamed from: t, reason: collision with root package name */
    public static InterfaceC285470B0s f4634t;
    public View a;
    public int b;
    public final Rect c;
    public final Rect d;
    public int e;
    public boolean f;
    public View[] g;
    public View[] h;
    public final C2234591CRi i;
    public final Map<View, Integer> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C2234541CRd f4635m;
    public boolean n;
    public boolean o;
    public final C2234611CRk p;
    public boolean q;

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public int getGravity() {
        return this.b;
    }

    public int getIgnoreGravity() {
        return this.e;
    }

    @Override // X.InterfaceC1652750t0A
    public final void LIZJ() {
        this.n = false;
        this.o = true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1CS2(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C2234581CRh.class.getName();
    }

    public String getFpsGroup() {
        return this.f4635m.LIZJ;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.f = true;
    }

    @Override // android.view.View
    public int getBaseline() {
        View view = this.a;
        if (view != null) {
            return view.getBaseline();
        }
        return super.getBaseline();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        if (this.o) {
            return this.n;
        }
        return super.hasOverlappingRendering();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4635m.LIZIZ();
    }

    public static void setHookDrawChild(InterfaceC285470B0s interfaceC285470B0s) {
        f4634t = interfaceC285470B0s;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1CS2;
    }

    public void setEnableOptimize(boolean z) {
        this.q = z;
    }

    public void setIgnoreGravity(int i) {
        this.e = i;
    }

    @Override // X.InterfaceC8308036h
    public void setFpsGroup(String str) {
        this.f4635m.LJ(str);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1CS2(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1CS2) {
            return new C1CS2((C1CS2) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C1CS2((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C1CS2(layoutParams);
    }

    public void setGravity(int i) {
        if (this.b != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.b = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.b;
        if ((8388615 & i3) != i2) {
            this.b = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.b;
        if ((i3 & 112) != i2) {
            this.b = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.lay.MeasureOnceRelativeLayout", "com_bytedance_highperformanceview_layout_MeasureOnceRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final C1CS2 LJI(int i, int[] iArr) {
        View viewLJFF = LJFF(i, iArr);
        if (viewLJFF != null && (viewLJFF.getLayoutParams() instanceof C1CS2)) {
            return (C1CS2) viewLJFF.getLayoutParams();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        if (isAttachedToWindow() && !isInLayout() && !this.f4635m.LIZJ()) {
            C2234541CRd c2234541CRd = this.f4635m;
            C2234611CRk c2234611CRk = this.p;
            c2234611CRk.LIZ = view;
            c2234611CRk.LIZIZ = view2;
            c2234541CRd.LJFF(c2234611CRk.LIZLLL);
            return;
        }
        super.onDescendantInvalidated(view, view2);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1CRk] */
    public C2234581CRh(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet, 0, 0);
        this.b = 8388659;
        this.c = new Rect();
        this.d = new Rect();
        this.i = new C2234591CRi();
        this.j = new HashMap();
        this.k = false;
        this.l = false;
        this.f4635m = new C2234541CRd();
        this.n = false;
        this.o = false;
        this.p = new C1CRX() { // from class: X.1CRk
            @Override // X.C1CRX
            public final void LIZ(View view, View view2) {
                super/*android.view.ViewGroup*/.onDescendantInvalidated(view, view2);
            }
        };
        this.q = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04061f, R.attr.__res_0x7f0406aa}, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.b = typedArrayObtainStyledAttributes.getInt(0, this.b);
        typedArrayObtainStyledAttributes.recycle();
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i <= 17) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        this.l = i >= 18;
    }

    public final View LJFF(int i, int[] iArr) {
        C2234601CRj c2234601CRj;
        View view;
        int i2 = iArr[i];
        if (i2 == 0 || (c2234601CRj = this.i.LIZIZ.get(i2)) == null) {
            return null;
        }
        View view2 = c2234601CRj.LIZ;
        while (view2.getVisibility() == 8) {
            C1CS2 c1cs2 = (C1CS2) view2.getLayoutParams();
            c1cs2.resolveLayoutDirection(view2.getLayoutDirection());
            C2234601CRj c2234601CRj2 = this.i.LIZIZ.get(c1cs2.LIZ[i]);
            if (c2234601CRj2 == null || view2 == (view = c2234601CRj2.LIZ)) {
                return null;
            }
            view2 = view;
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x02ae A[PHI: r21
      0x02ae: PHI (r21v9 boolean) = (r21v6 boolean), (r21v2 boolean) binds: [B:170:0x0334, B:145:0x02ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x038f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r37, int r38) {
        /*
            Method dump skipped, instructions count: 1280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2234581CRh.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        InterfaceC285470B0s interfaceC285470B0s = f4634t;
        if (interfaceC285470B0s != null && interfaceC285470B0s.LIZ(this, view, j)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void LIZIZ(C1CS2 c1cs2, int i, int[] iArr) {
        c1cs2.LIZJ = Integer.MIN_VALUE;
        c1cs2.LJ = Integer.MIN_VALUE;
        C1CS2 c1cs2LJI = LJI(0, iArr);
        if (c1cs2LJI != null) {
            c1cs2.LJ = c1cs2LJI.LIZJ - (((ViewGroup.MarginLayoutParams) c1cs2LJI).leftMargin + ((ViewGroup.MarginLayoutParams) c1cs2).rightMargin);
        } else if (c1cs2.LJIIIZ && iArr[0] != 0 && i >= 0) {
            c1cs2.LJ = (i - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1cs2).rightMargin;
        }
        C1CS2 c1cs2LJI2 = LJI(1, iArr);
        if (c1cs2LJI2 != null) {
            c1cs2.LIZJ = c1cs2LJI2.LJ + ((ViewGroup.MarginLayoutParams) c1cs2LJI2).rightMargin + ((ViewGroup.MarginLayoutParams) c1cs2).leftMargin;
        } else if (c1cs2.LJIIIZ && iArr[1] != 0) {
            c1cs2.LIZJ = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1cs2).leftMargin;
        }
        C1CS2 c1cs2LJI3 = LJI(5, iArr);
        if (c1cs2LJI3 != null) {
            c1cs2.LIZJ = c1cs2LJI3.LIZJ + ((ViewGroup.MarginLayoutParams) c1cs2).leftMargin;
        } else if (c1cs2.LJIIIZ && iArr[5] != 0) {
            c1cs2.LIZJ = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1cs2).leftMargin;
        }
        C1CS2 c1cs2LJI4 = LJI(7, iArr);
        if (c1cs2LJI4 != null) {
            c1cs2.LJ = c1cs2LJI4.LJ - ((ViewGroup.MarginLayoutParams) c1cs2).rightMargin;
        } else if (c1cs2.LJIIIZ && iArr[7] != 0 && i >= 0) {
            c1cs2.LJ = (i - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1cs2).rightMargin;
        }
        if (iArr[9] != 0) {
            c1cs2.LIZJ = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1cs2).leftMargin;
        }
        if (iArr[11] != 0 && i >= 0) {
            c1cs2.LJ = (i - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1cs2).rightMargin;
        }
    }

    public final void LIZLLL(C1CS2 c1cs2, int i, int i2) {
        int i3;
        int baseline;
        int[] iArr = c1cs2.LIZ;
        View viewLJFF = LJFF(4, iArr);
        if (viewLJFF != null && (baseline = viewLJFF.getBaseline()) != -1 && (viewLJFF.getLayoutParams() instanceof C1CS2)) {
            i3 = ((C1CS2) viewLJFF.getLayoutParams()).LIZLLL + baseline;
        } else {
            i3 = -1;
        }
        if (i3 != -1) {
            if (i2 != -1) {
                i3 -= i2;
            }
            c1cs2.LIZLLL = i3;
            c1cs2.LJFF = Integer.MIN_VALUE;
            return;
        }
        c1cs2.LIZLLL = Integer.MIN_VALUE;
        c1cs2.LJFF = Integer.MIN_VALUE;
        C1CS2 c1cs2LJI = LJI(2, iArr);
        if (c1cs2LJI != null) {
            c1cs2.LJFF = c1cs2LJI.LIZLLL - (((ViewGroup.MarginLayoutParams) c1cs2LJI).topMargin + ((ViewGroup.MarginLayoutParams) c1cs2).bottomMargin);
        } else if (c1cs2.LJIIIZ && iArr[2] != 0 && i >= 0) {
            c1cs2.LJFF = (i - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1cs2).bottomMargin;
        }
        C1CS2 c1cs2LJI2 = LJI(3, iArr);
        if (c1cs2LJI2 != null) {
            c1cs2.LIZLLL = c1cs2LJI2.LJFF + ((ViewGroup.MarginLayoutParams) c1cs2LJI2).bottomMargin + ((ViewGroup.MarginLayoutParams) c1cs2).topMargin;
        } else if (c1cs2.LJIIIZ && iArr[3] != 0) {
            c1cs2.LIZLLL = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1cs2).topMargin;
        }
        C1CS2 c1cs2LJI3 = LJI(6, iArr);
        if (c1cs2LJI3 != null) {
            c1cs2.LIZLLL = c1cs2LJI3.LIZLLL + ((ViewGroup.MarginLayoutParams) c1cs2).topMargin;
        } else if (c1cs2.LJIIIZ && iArr[6] != 0) {
            c1cs2.LIZLLL = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1cs2).topMargin;
        }
        C1CS2 c1cs2LJI4 = LJI(8, iArr);
        if (c1cs2LJI4 != null) {
            c1cs2.LJFF = c1cs2LJI4.LJFF - ((ViewGroup.MarginLayoutParams) c1cs2).bottomMargin;
        } else if (c1cs2.LJIIIZ && iArr[8] != 0 && i >= 0) {
            c1cs2.LJFF = (i - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1cs2).bottomMargin;
        }
        if (iArr[10] != 0) {
            c1cs2.LIZLLL = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1cs2).topMargin;
        }
        if (iArr[12] != 0 && i >= 0) {
            c1cs2.LJFF = (i - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1cs2).bottomMargin;
        }
    }

    public final void LJII(View view, C1CS2 c1cs2, int i, int i2) {
        view.measure(LJ(c1cs2.LIZJ, c1cs2.LJ, ((ViewGroup.MarginLayoutParams) c1cs2).width, ((ViewGroup.MarginLayoutParams) c1cs2).leftMargin, ((ViewGroup.MarginLayoutParams) c1cs2).rightMargin, getPaddingLeft(), getPaddingRight(), i), LJ(c1cs2.LIZLLL, c1cs2.LJFF, ((ViewGroup.MarginLayoutParams) c1cs2).height, ((ViewGroup.MarginLayoutParams) c1cs2).topMargin, ((ViewGroup.MarginLayoutParams) c1cs2).bottomMargin, getPaddingTop(), getPaddingBottom(), i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(android.view.View r6, X.C1CS2 r7, int r8, boolean r9) {
        /*
            r5 = this;
            int r0 = r5.getLayoutDirection()
            r7.resolveLayoutDirection(r0)
            int[] r2 = r7.LIZ
            int r1 = r7.LIZJ
            r4 = 1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r3) goto L23
            int r1 = r7.LJ
            if (r1 == r3) goto L33
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 - r0
            r7.LIZJ = r1
        L1b:
            r0 = 21
            r0 = r2[r0]
            if (r0 != 0) goto L22
            r4 = 0
        L22:
            return r4
        L23:
            if (r1 == r3) goto L33
            int r0 = r7.LJ
            if (r0 != r3) goto L31
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LJ = r1
            goto L1b
        L31:
            if (r1 != r3) goto L1b
        L33:
            int r0 = r7.LJ
            if (r0 != r3) goto L1b
            r0 = 13
            r0 = r2[r0]
            if (r0 != 0) goto L54
            r0 = 14
            r0 = r2[r0]
            if (r0 != 0) goto L54
            int r1 = r5.getPaddingLeft()
            int r0 = r7.leftMargin
            int r1 = r1 + r0
            r7.LIZJ = r1
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LJ = r1
            goto L1b
        L54:
            if (r9 != 0) goto L63
            int r1 = r6.getMeasuredWidth()
            int r8 = r8 - r1
            int r0 = r8 / 2
            r7.LIZJ = r0
            int r0 = r0 + r1
            r7.LJ = r0
            return r4
        L63:
            int r1 = r5.getPaddingLeft()
            int r0 = r7.leftMargin
            int r1 = r1 + r0
            r7.LIZJ = r1
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LJ = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2234581CRh.LJIIIIZZ(android.view.View, X.1CS2, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(android.view.View r6, X.C1CS2 r7, int r8, boolean r9) {
        /*
            r5 = this;
            int[] r2 = r7.LIZ
            int r1 = r7.LIZLLL
            r4 = 1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r3) goto L1c
            int r1 = r7.LJFF
            if (r1 == r3) goto L2c
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 - r0
            r7.LIZLLL = r1
        L14:
            r0 = 12
            r0 = r2[r0]
            if (r0 != 0) goto L1b
            r4 = 0
        L1b:
            return r4
        L1c:
            if (r1 == r3) goto L2c
            int r0 = r7.LJFF
            if (r0 != r3) goto L2a
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LJFF = r1
            goto L14
        L2a:
            if (r1 != r3) goto L14
        L2c:
            int r0 = r7.LJFF
            if (r0 != r3) goto L14
            r0 = 13
            r0 = r2[r0]
            if (r0 != 0) goto L4d
            r0 = 15
            r0 = r2[r0]
            if (r0 != 0) goto L4d
            int r1 = r5.getPaddingTop()
            int r0 = r7.topMargin
            int r1 = r1 + r0
            r7.LIZLLL = r1
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LJFF = r1
            goto L14
        L4d:
            if (r9 != 0) goto L5c
            int r1 = r6.getMeasuredHeight()
            int r8 = r8 - r1
            int r0 = r8 / 2
            r7.LIZLLL = r0
            int r0 = r0 + r1
            r7.LJFF = r0
            return r4
        L5c:
            int r1 = r5.getPaddingTop()
            int r0 = r7.topMargin
            int r1 = r1 + r0
            r7.LIZLLL = r1
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LJFF = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2234581CRh.LJIIIZ(android.view.View, X.1CS2, int, boolean):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C1CS2 c1cs2 = (C1CS2) childAt.getLayoutParams();
                childAt.layout(c1cs2.LIZJ, c1cs2.LIZLLL, c1cs2.LJ, c1cs2.LJFF);
            }
        }
    }

    public final int LJ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        int i9;
        int i10;
        int i11 = 0;
        if (i8 < 0) {
            z = true;
        } else {
            z = false;
        }
        int i12 = 1073741824;
        if (z && !this.k) {
            if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
                i3 = Math.max(0, i2 - i);
            } else {
                if (i3 < 0) {
                    i3 = 0;
                }
                return View.MeasureSpec.makeMeasureSpec(i3, i11);
            }
            i11 = 1073741824;
            return View.MeasureSpec.makeMeasureSpec(i3, i11);
        }
        if (i == Integer.MIN_VALUE) {
            i9 = i6 + i4;
        } else {
            i9 = i;
        }
        if (i2 == Integer.MIN_VALUE) {
            i10 = (i8 - i7) - i5;
        } else {
            i10 = i2;
        }
        int i13 = i10 - i9;
        if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
            if (z) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else if (i3 >= 0) {
            if (i13 >= 0) {
                i3 = Math.min(i13, i3);
            }
        } else if (i3 == -1) {
            if (z) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else {
            if (i3 == -2 && i13 >= 0) {
                i3 = i13;
                i11 = Integer.MIN_VALUE;
            } else {
                i3 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i3, i11);
        }
        i11 = i12;
        return View.MeasureSpec.makeMeasureSpec(i3, i11);
    }
}

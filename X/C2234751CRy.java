package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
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

@RemoteViews.RemoteView
/* renamed from: X.1CRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234751CRy extends ViewGroup {
    public static final int[] o = {2, 3, 4, 6, 8};
    public static final int[] p = {0, 1, 5, 7, 16, 17, 18, 19};
    public View a;
    public int b;
    public final Rect c;
    public final Rect d;
    public int e;
    public boolean f;
    public View[] g;
    public View[] h;
    public final C2234761CRz i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4636m;
    public boolean n;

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

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1CS1(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C2234751CRy.class.getName();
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

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1CS1;
    }

    public void setAllowChildHorizontalBeyond(boolean z) {
        this.l = z;
    }

    public void setAllowChildVerticalBeyond(boolean z) {
        this.f4636m = z;
    }

    public void setIgnoreAlignMarginForLeftRightOf(boolean z) {
        this.n = z;
    }

    public void setIgnoreGravity(int i) {
        this.e = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1CS1(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1CS1) {
            return new C1CS1((C1CS1) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C1CS1((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C1CS1(layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.w.BadgeCompatRelativeLayout", "com_bytedance_android_shopping_mall_homepage_card_headercard_widget_BadgeCompatRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final C1CS1 LIZJ(int i, int[] iArr) {
        View viewLIZIZ = LIZIZ(i, iArr);
        if (viewLIZIZ != null && (viewLIZIZ.getLayoutParams() instanceof C1CS1)) {
            return (C1CS1) viewLIZIZ.getLayoutParams();
        }
        return null;
    }

    public final View LIZIZ(int i, int[] iArr) {
        C1CS0 c1cs0;
        View view;
        int i2 = iArr[i];
        if (i2 == 0 || (c1cs0 = this.i.LIZIZ.get(i2)) == null) {
            return null;
        }
        View view2 = c1cs0.LIZ;
        while (view2.getVisibility() == 8) {
            C1CS1 c1cs1 = (C1CS1) view2.getLayoutParams();
            c1cs1.resolveLayoutDirection(view2.getLayoutDirection());
            C1CS0 c1cs02 = this.i.LIZIZ.get(c1cs1.LIZ[i]);
            if (c1cs02 == null || view2 == (view = c1cs02.LIZ)) {
                return null;
            }
            view2 = view;
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01d7 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r52, int r53) {
        /*
            Method dump skipped, instructions count: 1704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2234751CRy.onMeasure(int, int):void");
    }

    public C2234751CRy(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        super(context, attributeSet, i, 0);
        this.b = 8388659;
        this.c = new Rect();
        this.d = new Rect();
        this.i = new C2234761CRz();
        this.j = false;
        this.k = false;
        this.l = false;
        this.f4636m = false;
        this.n = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04061f, R.attr.__res_0x7f0406aa}, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, new int[]{R.attr.__res_0x7f04061f, R.attr.__res_0x7f0406aa}, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        this.e = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.b = typedArrayObtainStyledAttributes.getInt(0, this.b);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = context.getApplicationInfo().targetSdkVersion;
        if (i2 <= 17) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.k = i2 >= 18;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C1CS1 c1cs1 = (C1CS1) childAt.getLayoutParams();
                childAt.layout(c1cs1.LIZJ, c1cs1.LIZLLL, c1cs1.LJ, c1cs1.LJFF);
            }
        }
    }

    public final int LIZ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        int i9;
        int i10;
        int i11 = 0;
        if (i8 < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i12 = 1073741824;
        if (z2 && !this.j) {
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
            if (z2) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else if (i3 >= 0) {
            if (i13 >= 0) {
                if (z) {
                    i3 = Math.max(i13, i3);
                } else {
                    i3 = Math.min(i13, i3);
                }
            }
        } else if (i3 == -1) {
            if (z2) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else {
            if (i3 == -2 && i13 >= 0 && !z) {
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

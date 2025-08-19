package com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.baseui;

import X.C0XNL;
import X.C2234691CRs;
import X.C2234711CRu;
import X.C2234731CRw;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;

@RemoteViews.RemoteView
/* loaded from: classes43.dex */
public class LiveMeasureOnceRelativeLayout extends RelativeLayout {
    public static final int[] l = {2, 3, 4, 6, 8};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f5739m = {0, 1, 5, 7, 16, 17, 18, 19};
    public View a;
    public final Rect b;
    public final Rect c;
    public boolean d;
    public View[] e;
    public View[] f;
    public final C2234691CRs g;
    public final Map<View, Integer> h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return LiveMeasureOnceRelativeLayout.class.getName();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.d = true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        if (this.k) {
            return new C2234711CRu();
        }
        return super.generateDefaultLayoutParams();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public int getBaseline() {
        if (this.k) {
            View view = this.a;
            if (view != null) {
                return view.getBaseline();
            }
            return super.getBaseline();
        }
        return super.getBaseline();
    }

    public void setEnableOptimize(boolean z) {
        this.k = z;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.k) {
            return layoutParams instanceof C2234711CRu;
        }
        return super.checkLayoutParams(layoutParams);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (this.k) {
            return new C2234711CRu(getContext(), attributeSet);
        }
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (this.k && view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof C2234711CRu) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new C2234711CRu((RelativeLayout.LayoutParams) layoutParams));
            }
        }
        super.addView(view);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.k) {
            if (layoutParams instanceof C2234711CRu) {
                return new C2234711CRu((C2234711CRu) layoutParams);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                return new C2234711CRu((RelativeLayout.LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new C2234711CRu((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new C2234711CRu(layoutParams);
        }
        return super.generateLayoutParams(layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.anc12.baseui.LiveMeasureOnceRelativeLayout", "com_bytedance_android_live_componentsmarket_impl_components_anchorinfo_baseui_LiveMeasureOnceRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final C2234711CRu LJ(int i, int[] iArr) {
        View viewLIZLLL = LIZLLL(i, iArr);
        if (viewLIZLLL != null && (viewLIZLLL.getLayoutParams() instanceof C2234711CRu)) {
            return (C2234711CRu) viewLIZLLL.getLayoutParams();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.k && view != null && layoutParams != null && !(layoutParams instanceof C2234711CRu) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234711CRu((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, layoutParams);
    }

    public void onSetLayoutParams(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.k && !(layoutParams instanceof C2234711CRu)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, generateLayoutParams(layoutParams));
        } else {
            requestLayout();
        }
    }

    public final View LIZLLL(int i, int[] iArr) {
        C2234731CRw c2234731CRw;
        View view;
        int i2 = iArr[i];
        if (i2 == 0 || (c2234731CRw = this.g.LIZIZ.get(i2)) == null) {
            return null;
        }
        View view2 = c2234731CRw.LIZ;
        while (view2.getVisibility() == 8) {
            C2234731CRw c2234731CRw2 = this.g.LIZIZ.get(((C2234711CRu) view2.getLayoutParams()).getRules()[i]);
            if (c2234731CRw2 == null || view2 == (view = c2234731CRw2.LIZ)) {
                return null;
            }
            view2 = view;
        }
        return view2;
    }

    public LiveMeasureOnceRelativeLayout(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet, 0, 0);
        this.b = new Rect();
        this.c = new Rect();
        this.g = new C2234691CRs();
        this.h = new HashMap();
        this.i = false;
        this.j = false;
        this.k = new SettingKey<Boolean>() { // from class: X.07zO
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i <= 17) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.j = i >= 18;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x02cd A[PHI: r20
      0x02cd: PHI (r20v9 boolean) = (r20v4 boolean), (r20v6 boolean), (r20v2 boolean) binds: [B:189:0x0372, B:183:0x0351, B:156:0x02cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03a6  */
    @Override // android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r40, int r41) {
        /*
            Method dump skipped, instructions count: 1293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.baseui.LiveMeasureOnceRelativeLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.k && view != null && layoutParams != null && !(layoutParams instanceof C2234711CRu) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234711CRu((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, i, layoutParams);
    }

    public final void LIZ(C2234711CRu c2234711CRu, int i, int[] iArr) {
        c2234711CRu.LIZ = Integer.MIN_VALUE;
        c2234711CRu.LIZJ = Integer.MIN_VALUE;
        C2234711CRu c2234711CRuLJ = LJ(0, iArr);
        if (c2234711CRuLJ != null) {
            c2234711CRu.LIZJ = c2234711CRuLJ.LIZ - (((RelativeLayout.LayoutParams) c2234711CRuLJ).leftMargin + ((RelativeLayout.LayoutParams) c2234711CRu).rightMargin);
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && iArr[0] != 0 && i >= 0) {
            c2234711CRu.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234711CRu).rightMargin;
        }
        C2234711CRu c2234711CRuLJ2 = LJ(1, iArr);
        if (c2234711CRuLJ2 != null) {
            c2234711CRu.LIZ = c2234711CRuLJ2.LIZJ + ((RelativeLayout.LayoutParams) c2234711CRuLJ2).rightMargin + ((RelativeLayout.LayoutParams) c2234711CRu).leftMargin;
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && iArr[1] != 0) {
            c2234711CRu.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234711CRu).leftMargin;
        }
        C2234711CRu c2234711CRuLJ3 = LJ(5, iArr);
        if (c2234711CRuLJ3 != null) {
            c2234711CRu.LIZ = c2234711CRuLJ3.LIZ + ((RelativeLayout.LayoutParams) c2234711CRu).leftMargin;
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && iArr[5] != 0) {
            c2234711CRu.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234711CRu).leftMargin;
        }
        C2234711CRu c2234711CRuLJ4 = LJ(7, iArr);
        if (c2234711CRuLJ4 != null) {
            c2234711CRu.LIZJ = c2234711CRuLJ4.LIZJ - ((RelativeLayout.LayoutParams) c2234711CRu).rightMargin;
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && iArr[7] != 0 && i >= 0) {
            c2234711CRu.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234711CRu).rightMargin;
        }
        if (iArr[9] != 0) {
            c2234711CRu.LIZ = getPaddingLeft() + ((RelativeLayout.LayoutParams) c2234711CRu).leftMargin;
        }
        if (iArr[11] != 0 && i >= 0) {
            c2234711CRu.LIZJ = (i - getPaddingRight()) - ((RelativeLayout.LayoutParams) c2234711CRu).rightMargin;
        }
    }

    public final void LIZIZ(C2234711CRu c2234711CRu, int i, int i2) {
        int i3;
        int baseline;
        int[] rules = c2234711CRu.getRules();
        View viewLIZLLL = LIZLLL(4, rules);
        if (viewLIZLLL != null && (baseline = viewLIZLLL.getBaseline()) != -1 && (viewLIZLLL.getLayoutParams() instanceof C2234711CRu)) {
            i3 = ((C2234711CRu) viewLIZLLL.getLayoutParams()).LIZIZ + baseline;
        } else {
            i3 = -1;
        }
        if (i3 != -1) {
            if (i2 != -1) {
                i3 -= i2;
            }
            c2234711CRu.LIZIZ = i3;
            c2234711CRu.LIZLLL = Integer.MIN_VALUE;
            return;
        }
        c2234711CRu.LIZIZ = Integer.MIN_VALUE;
        c2234711CRu.LIZLLL = Integer.MIN_VALUE;
        C2234711CRu c2234711CRuLJ = LJ(2, rules);
        if (c2234711CRuLJ != null) {
            c2234711CRu.LIZLLL = c2234711CRuLJ.LIZIZ - (((RelativeLayout.LayoutParams) c2234711CRuLJ).topMargin + ((RelativeLayout.LayoutParams) c2234711CRu).bottomMargin);
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && rules[2] != 0 && i >= 0) {
            c2234711CRu.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234711CRu).bottomMargin;
        }
        C2234711CRu c2234711CRuLJ2 = LJ(3, rules);
        if (c2234711CRuLJ2 != null) {
            c2234711CRu.LIZIZ = c2234711CRuLJ2.LIZLLL + ((RelativeLayout.LayoutParams) c2234711CRuLJ2).bottomMargin + ((RelativeLayout.LayoutParams) c2234711CRu).topMargin;
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && rules[3] != 0) {
            c2234711CRu.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234711CRu).topMargin;
        }
        C2234711CRu c2234711CRuLJ3 = LJ(6, rules);
        if (c2234711CRuLJ3 != null) {
            c2234711CRu.LIZIZ = c2234711CRuLJ3.LIZIZ + ((RelativeLayout.LayoutParams) c2234711CRu).topMargin;
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && rules[6] != 0) {
            c2234711CRu.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234711CRu).topMargin;
        }
        C2234711CRu c2234711CRuLJ4 = LJ(8, rules);
        if (c2234711CRuLJ4 != null) {
            c2234711CRu.LIZLLL = c2234711CRuLJ4.LIZLLL - ((RelativeLayout.LayoutParams) c2234711CRu).bottomMargin;
        } else if (((RelativeLayout.LayoutParams) c2234711CRu).alignWithParent && rules[8] != 0 && i >= 0) {
            c2234711CRu.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234711CRu).bottomMargin;
        }
        if (rules[10] != 0) {
            c2234711CRu.LIZIZ = getPaddingTop() + ((RelativeLayout.LayoutParams) c2234711CRu).topMargin;
        }
        if (rules[12] != 0 && i >= 0) {
            c2234711CRu.LIZLLL = (i - getPaddingBottom()) - ((RelativeLayout.LayoutParams) c2234711CRu).bottomMargin;
        }
    }

    public final void LJFF(View view, C2234711CRu c2234711CRu, int i, int i2) {
        view.measure(LIZJ(c2234711CRu.LIZ, c2234711CRu.LIZJ, ((RelativeLayout.LayoutParams) c2234711CRu).width, ((RelativeLayout.LayoutParams) c2234711CRu).leftMargin, ((RelativeLayout.LayoutParams) c2234711CRu).rightMargin, getPaddingLeft(), getPaddingRight(), i), LIZJ(c2234711CRu.LIZIZ, c2234711CRu.LIZLLL, ((RelativeLayout.LayoutParams) c2234711CRu).height, ((RelativeLayout.LayoutParams) c2234711CRu).topMargin, ((RelativeLayout.LayoutParams) c2234711CRu).bottomMargin, getPaddingTop(), getPaddingBottom(), i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(android.view.View r6, X.C2234711CRu r7, int r8, boolean r9) {
        /*
            r5 = this;
            r5.getLayoutDirection()
            int[] r4 = r7.getRules()
            int r1 = r7.LIZ
            r3 = 1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L21
            int r1 = r7.LIZJ
            if (r1 == r2) goto L31
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 - r0
            r7.LIZ = r1
        L19:
            r0 = 21
            r0 = r4[r0]
            if (r0 != 0) goto L20
            r3 = 0
        L20:
            return r3
        L21:
            if (r1 == r2) goto L31
            int r0 = r7.LIZJ
            if (r0 != r2) goto L2f
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LIZJ = r1
            goto L19
        L2f:
            if (r1 != r2) goto L19
        L31:
            int r0 = r7.LIZJ
            if (r0 != r2) goto L19
            r0 = 13
            r0 = r4[r0]
            if (r0 != 0) goto L52
            r0 = 14
            r0 = r4[r0]
            if (r0 != 0) goto L52
            int r1 = r5.getPaddingLeft()
            int r0 = r7.leftMargin
            int r1 = r1 + r0
            r7.LIZ = r1
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LIZJ = r1
            goto L19
        L52:
            if (r9 != 0) goto L61
            int r1 = r6.getMeasuredWidth()
            int r8 = r8 - r1
            int r0 = r8 / 2
            r7.LIZ = r0
            int r0 = r0 + r1
            r7.LIZJ = r0
            return r3
        L61:
            int r1 = r5.getPaddingLeft()
            int r0 = r7.leftMargin
            int r1 = r1 + r0
            r7.LIZ = r1
            int r0 = r6.getMeasuredWidth()
            int r1 = r1 + r0
            r7.LIZJ = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.baseui.LiveMeasureOnceRelativeLayout.LJI(android.view.View, X.1CRu, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.view.View r6, X.C2234711CRu r7, int r8, boolean r9) {
        /*
            r5 = this;
            int[] r4 = r7.getRules()
            int r1 = r7.LIZIZ
            r3 = 1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L1e
            int r1 = r7.LIZLLL
            if (r1 == r2) goto L2e
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 - r0
            r7.LIZIZ = r1
        L16:
            r0 = 12
            r0 = r4[r0]
            if (r0 != 0) goto L1d
            r3 = 0
        L1d:
            return r3
        L1e:
            if (r1 == r2) goto L2e
            int r0 = r7.LIZLLL
            if (r0 != r2) goto L2c
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LIZLLL = r1
            goto L16
        L2c:
            if (r1 != r2) goto L16
        L2e:
            int r0 = r7.LIZLLL
            if (r0 != r2) goto L16
            r0 = 13
            r0 = r4[r0]
            if (r0 != 0) goto L4f
            r0 = 15
            r0 = r4[r0]
            if (r0 != 0) goto L4f
            int r1 = r5.getPaddingTop()
            int r0 = r7.topMargin
            int r1 = r1 + r0
            r7.LIZIZ = r1
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LIZLLL = r1
            goto L16
        L4f:
            if (r9 != 0) goto L5e
            int r1 = r6.getMeasuredHeight()
            int r8 = r8 - r1
            int r0 = r8 / 2
            r7.LIZIZ = r0
            int r0 = r0 + r1
            r7.LIZLLL = r0
            return r3
        L5e:
            int r1 = r5.getPaddingTop()
            int r0 = r7.topMargin
            int r1 = r1 + r0
            r7.LIZIZ = r1
            int r0 = r6.getMeasuredHeight()
            int r1 = r1 + r0
            r7.LIZLLL = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.baseui.LiveMeasureOnceRelativeLayout.LJII(android.view.View, X.1CRu, int, boolean):boolean");
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.k) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C2234711CRu c2234711CRu = (C2234711CRu) childAt.getLayoutParams();
                childAt.layout(c2234711CRu.LIZ, c2234711CRu.LIZIZ, c2234711CRu.LIZJ, c2234711CRu.LIZLLL);
            }
        }
    }

    public final int LIZJ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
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
        if (z && !this.i) {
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

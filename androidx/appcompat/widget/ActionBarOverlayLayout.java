package androidx.appcompat.widget;

import X.C0XNL;
import X.C1CJJ;
import X.C1CL0;
import X.C1CL8;
import X.C1CLD;
import X.C1INY;
import X.C2232811CKm;
import X.C2232841CKp;
import X.C2232941CKz;
import X.InterfaceC2232831CKo;
import X.InterfaceC2232901CKv;
import X.RunnableC2232921CKx;
import X.RunnableC2232931CKy;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ActionBarOverlayLayout extends ViewGroup implements C1CL8, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {
    public static final int[] B = {R.attr.__res_0x7f040042, android.R.attr.windowContentOverlay};
    public final NestedScrollingParentHelper A;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public InterfaceC2232831CKo e;
    public Drawable f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5050m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public WindowInsetsCompat q;
    public WindowInsetsCompat r;
    public WindowInsetsCompat s;

    /* renamed from: t, reason: collision with root package name */
    public WindowInsetsCompat f5051t;
    public InterfaceC2232901CKv u;
    public OverScroller v;
    public ViewPropertyAnimator w;
    public final C1CL0 x;
    public final RunnableC2232931CKy y;
    public final RunnableC2232921CKx z;

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C2232941CKz();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.A.getNestedScrollAxes();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIJ();
    }

    @Override // X.C1CL8
    public final boolean LIZ() {
        LJIIL();
        return this.e.LIZ();
    }

    @Override // X.C1CL8
    public final boolean LIZIZ() {
        LJIIL();
        return this.e.LIZIZ();
    }

    @Override // X.C1CL8
    public final void LIZJ() {
        LJIIL();
        this.e.LIZJ();
    }

    @Override // X.C1CL8
    public final boolean LIZLLL() {
        LJIIL();
        return this.e.LIZLLL();
    }

    @Override // X.C1CL8
    public final boolean LJ() {
        LJIIL();
        return this.e.LJ();
    }

    @Override // X.C1CL8
    public final boolean LJFF() {
        LJIIL();
        return this.e.LJFF();
    }

    @Override // X.C1CL8
    public final void LJII() {
        LJIIL();
        this.e.LLLIIIIL();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public CharSequence getTitle() {
        LJIIL();
        return this.e.getTitle();
    }

    public final void LJIIJ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.y);
        TimonTransmit.android_view_View_removeCallbacks(this, this.z);
        ViewPropertyAnimator viewPropertyAnimator = this.w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void LJIIL() {
        InterfaceC2232831CKo wrapper;
        if (this.c == null) {
            this.c = (ContentFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.action_bar_container);
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.action_bar);
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC2232831CKo) {
                wrapper = (InterfaceC2232831CKo) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof Toolbar) {
                wrapper = ((Toolbar) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getWrapper();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't make a decor toolbar out of ");
                sb.append(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getClass().getSimpleName());
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            this.e = wrapper;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2232941CKz;
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.i = z;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C2232941CKz(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C2232941CKz(getContext(), attributeSet);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LJIIJJI(getContext());
        ViewCompat.requestApplyInsets(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        InterfaceC2232901CKv interfaceC2232901CKv = this.u;
        if (interfaceC2232901CKv != null) {
            ((C2232811CKm) interfaceC2232901CKv).LJIILJJIL = i;
        }
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.j) {
            this.j = z;
            if (!z) {
                LJIIJ();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        LJIIL();
        this.e.setIcon(drawable);
    }

    public void setLogo(int i) {
        LJIIL();
        this.e.LLLFZ(i);
    }

    @Override // X.C1CL8
    public void setWindowCallback(Window.Callback callback) {
        LJIIL();
        this.e.setWindowCallback(callback);
    }

    @Override // X.C1CL8
    public void setWindowTitle(CharSequence charSequence) {
        LJIIL();
        this.e.setWindowTitle(charSequence);
    }

    @Override // X.C1CL8
    public final void LJIIIIZZ(int i) {
        LJIIL();
        if (i != 2) {
            if (i != 5) {
                if (i == 109) {
                    setOverlayMode(true);
                    return;
                }
                return;
            }
            this.e.LLLIIL();
            return;
        }
        this.e.LLJLL();
    }

    public void setActionBarHideOffset(int i) {
        LJIIJ();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC2232901CKv interfaceC2232901CKv) {
        this.u = interfaceC2232901CKv;
        if (getWindowToken() != null) {
            ((C2232811CKm) this.u).LJIILJJIL = this.b;
            int i = this.f5050m;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.requestApplyInsets(this);
            }
        }
    }

    public void setIcon(int i) {
        LJIIL();
        this.e.setIcon(i);
    }

    public void setOverlayMode(boolean z) {
        boolean z2;
        this.h = z;
        if (z && getContext().getApplicationInfo().targetSdkVersion < 19) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.g = z2;
    }

    public final void LJIIJJI(Context context) {
        boolean z;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(B);
        boolean z2 = false;
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        if (drawable == null) {
            z = true;
        } else {
            z = false;
        }
        setWillNotDraw(z);
        typedArrayObtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z2 = true;
        }
        this.g = z2;
        this.v = new OverScroller(context);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int bottom;
        super.draw(canvas);
        if (this.f != null && !this.g) {
            if (this.d.getVisibility() == 0) {
                bottom = (int) (this.d.getBottom() + this.d.getTranslationY() + 0.5f);
            } else {
                bottom = 0;
            }
            this.f.setBounds(0, bottom, getWidth(), this.f.getIntrinsicHeight() + bottom);
            this.f.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        if (this.j && !this.k) {
            if (this.l <= this.d.getHeight()) {
                LJIIJ();
                TimonTransmit.android_view_View_postDelayed(this, this.y, 600L);
            } else {
                LJIIJ();
                TimonTransmit.android_view_View_postDelayed(this, this.z, 600L);
            }
        }
    }

    @Override // android.view.View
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

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        LJIIL();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, this);
        boolean zLJIIIZ = LJIIIZ(this.d, new Rect(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom()), false);
        ViewCompat.computeSystemWindowInsets(this, windowInsetsCompat, this.n);
        Rect rect = this.n;
        WindowInsetsCompat windowInsetsCompatInset = windowInsetsCompat.inset(rect.left, rect.top, rect.right, rect.bottom);
        this.q = windowInsetsCompatInset;
        if (!this.r.equals(windowInsetsCompatInset)) {
            this.r = this.q;
            zLJIIIZ = true;
        }
        if (!this.o.equals(this.n)) {
            this.o.set(this.n);
        } else {
            if (zLJIIIZ) {
            }
            return windowInsetsCompat.consumeDisplayCutout().consumeSystemWindowInsets().consumeStableInsets().toWindowInsets();
        }
        requestLayout();
        return windowInsetsCompat.consumeDisplayCutout().consumeSystemWindowInsets().consumeStableInsets().toWindowInsets();
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        boolean z;
        boolean z2;
        super.onWindowSystemUiVisibilityChanged(i);
        LJIIL();
        int i2 = this.f5050m ^ i;
        this.f5050m = i;
        if ((i & 4) == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 256) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        InterfaceC2232901CKv interfaceC2232901CKv = this.u;
        if (interfaceC2232901CKv != null) {
            ((C2232811CKm) interfaceC2232901CKv).LJIILL = !z2;
            if (!z && z2) {
                C2232811CKm c2232811CKm = (C2232811CKm) interfaceC2232901CKv;
                if (!c2232811CKm.LJIIZILJ) {
                    c2232811CKm.LJIIZILJ = true;
                    c2232811CKm.LJIJJ(true);
                }
            } else {
                C2232811CKm c2232811CKm2 = (C2232811CKm) interfaceC2232901CKv;
                if (c2232811CKm2.LJIIZILJ) {
                    c2232811CKm2.LJIIZILJ = false;
                    c2232811CKm2.LJIJJ(true);
                }
            }
        }
        if ((i2 & 256) != 0 && this.u != null) {
            ViewCompat.requestApplyInsets(this);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // X.C1CL8
    public final void LJI(C1CJJ c1cjj, C1CLD c1cld) {
        LJIIL();
        this.e.LJI(c1cjj, c1cld);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1CL0] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.CONSUMED;
        this.q = windowInsetsCompat;
        this.r = windowInsetsCompat;
        this.s = windowInsetsCompat;
        this.f5051t = windowInsetsCompat;
        this.x = new AnimatorListenerAdapter() { // from class: X.1CL0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = this.a;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.k = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = this.a;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.k = false;
            }
        };
        this.y = new RunnableC2232931CKy(this);
        this.z = new RunnableC2232921CKx(this);
        LJIIJJI(context);
        this.A = new NestedScrollingParentHelper(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int measuredHeight;
        LJIIL();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        if ((ViewCompat.getWindowSystemUiVisibility(this) & 256) != 0) {
            z = true;
            measuredHeight = this.a;
            if (this.i && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            z = false;
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        this.p.set(this.n);
        WindowInsetsCompat windowInsetsCompat = this.q;
        this.s = windowInsetsCompat;
        if (!this.h && !z) {
            Rect rect = this.p;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.s = windowInsetsCompat.inset(0, measuredHeight, 0, 0);
        } else {
            Insets insetsLIZIZ = Insets.LIZIZ(windowInsetsCompat.getSystemWindowInsetLeft(), this.s.getSystemWindowInsetTop() + measuredHeight, this.s.getSystemWindowInsetRight(), this.s.getSystemWindowInsetBottom());
            C1INY c1iny = new C1INY(this.s);
            c1iny.LIZ.LJI(insetsLIZIZ);
            this.s = c1iny.LIZ();
        }
        LJIIIZ(this.c, this.p, true);
        if (!this.f5051t.equals(this.s)) {
            WindowInsetsCompat windowInsetsCompat2 = this.s;
            this.f5051t = windowInsetsCompat2;
            ViewCompat.dispatchApplyWindowInsets(this.c, windowInsetsCompat2);
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        C2232811CKm c2232811CKm;
        C2232841CKp c2232841CKp;
        this.A.onNestedScrollAccepted(view, view2, i);
        this.l = getActionBarHideOffset();
        LJIIJ();
        InterfaceC2232901CKv interfaceC2232901CKv = this.u;
        if (interfaceC2232901CKv != null && (c2232841CKp = (c2232811CKm = (C2232811CKm) interfaceC2232901CKv).LJIJJ) != null) {
            c2232841CKp.LIZ();
            c2232811CKm.LJIJJ = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) != 0 && this.d.getVisibility() == 0) {
            return this.j;
        }
        return false;
    }

    public static boolean LJIIIZ(View view, Rect rect, boolean z) {
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i = marginLayoutParams.leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            marginLayoutParams.leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = marginLayoutParams.topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            marginLayoutParams.topMargin = i4;
            z2 = true;
        }
        int i5 = marginLayoutParams.rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            marginLayoutParams.rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = marginLayoutParams.bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                marginLayoutParams.bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        if (i2 == 0 && onStartNestedScroll(view, view2, i)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.j || !z) {
            return false;
        }
        this.v.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
        if (this.v.getFinalY() > this.d.getHeight()) {
            LJIIJ();
            this.z.run();
        } else {
            LJIIJ();
            this.y.run();
        }
        this.k = true;
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.l + i2;
        this.l = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = marginLayoutParams.leftMargin + paddingLeft;
                int i7 = marginLayoutParams.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        onNestedScroll(view, i, i2, i3, i4, i5);
    }
}

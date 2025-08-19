package com.bytedance.android.live.uikit.refresh;

import X.C1EOZ;
import X.C1EPF;
import X.C1EPG;
import X.C1EPI;
import X.C1EPJ;
import X.C1EPK;
import X.C1EPL;
import X.C1EPN;
import X.C840230Wqw;
import X.InterfaceC283240Awh;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout;
import com.bytedance.android.live.uikit.refresh.MaterialProgressDrawable;

/* loaded from: classes46.dex */
public class I18nSwipeRefreshLayout extends ViewGroup {
    public static final int[] D = {R.attr.enabled};
    public final C1EPF A;
    public final C1EPG B;
    public final C1EPI C;
    public View a;
    public InterfaceC283240Awh b;
    public C1EOZ c;
    public boolean d;
    public final int e;
    public float f;
    public final int g;
    public int h;
    public boolean i;
    public float j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final DecelerateInterpolator f6209m;
    public C840230Wqw n;
    public int o;
    public int p;
    public int q;
    public MaterialProgressDrawable r;
    public C1EPK s;

    /* renamed from: t, reason: collision with root package name */
    public C1EPL f6210t;
    public C1EPJ u;
    public C1EPJ v;
    public final float w;
    public boolean x;
    public int y;
    public int z;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void LIZ() {
        if (this.a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.n)) {
                    this.a = childAt;
                    return;
                }
            }
        }
    }

    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f = i;
    }

    public void setOnRefreshListener(InterfaceC283240Awh interfaceC283240Awh) {
        this.b = interfaceC283240Awh;
    }

    public void setStartEndRefreshListener(C1EOZ c1eoz) {
        this.c = c1eoz;
    }

    public void setAnimationProgress(float f) {
        ViewCompat.setScaleX(this.n, f);
        ViewCompat.setScaleY(this.n, f);
    }

    public void setColorSchemeColors(int... iArr) {
        LIZ();
        C1EPN c1epn = this.r.b;
        c1epn.LJIIIZ = iArr;
        c1epn.LJIIJ = 0;
        c1epn.LJIIJ = 0;
    }

    public void setColorViewAlpha(int i) {
        this.n.getBackground().setAlpha(i);
        this.r.b.LJIJJ = i;
    }

    public final void LIZJ(int i) {
        this.n.bringToFront();
        this.n.offsetTopAndBottom(i);
        this.h = this.n.getTop();
    }

    public void setColorSchemeResources(int... iArr) {
        Resources resources = getResources();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setProgressBackgroundColor(int i) {
        this.n.setBackgroundColor(i);
        this.r.b.LJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
    }

    public void setSize(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i == 0) {
            int i2 = (int) (displayMetrics.density * 56.0f);
            this.y = i2;
            this.z = i2;
        } else {
            int i3 = (int) (displayMetrics.density * 40.0f);
            this.y = i3;
            this.z = i3;
        }
        this.n.setImageDrawable(null);
        this.r.LIZIZ(i);
        this.n.setImageDrawable(this.r);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1EPK, android.view.animation.Animation] */
    public void setRefreshing(boolean z) {
        if (z && this.d != z) {
            this.d = z;
            LIZJ(((int) (this.w + this.q)) - this.h);
            this.x = false;
            C1EPF c1epf = this.A;
            this.n.setVisibility(0);
            this.r.b.LJIJJ = 255;
            ?? r2 = new Animation() { // from class: X.1EPK
                @Override // android.view.animation.Animation
                public final void applyTransformation(float f, Transformation transformation) {
                    this.a.setAnimationProgress(f);
                }
            };
            this.s = r2;
            r2.setDuration(this.g);
            if (c1epf != null) {
                this.n.a = c1epf;
            }
            this.n.clearAnimation();
            this.n.startAnimation(this.s);
            return;
        }
        LIZIZ(z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bb  */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.1EPJ, android.view.animation.Animation] */
    /* JADX WARN: Type inference failed for: r2v22, types: [X.1EPJ, android.view.animation.Animation] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.o;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        if (i2 >= i3) {
            return i2 + 1;
        }
        return i2;
    }

    public final void LIZIZ(boolean z, boolean z2) {
        if (this.d != z) {
            this.x = z2;
            LIZ();
            this.d = z;
            if (z) {
                int i = this.h;
                C1EPF c1epf = this.A;
                this.p = i;
                reset();
                setDuration(200L);
                setInterpolator(this.f6209m);
                if (c1epf != null) {
                    this.n.a = c1epf;
                }
                this.n.clearAnimation();
                this.n.startAnimation(this.B);
                return;
            }
            C1EPF c1epf2 = this.A;
            C1EPL c1epl = new C1EPL(this);
            this.f6210t = c1epl;
            c1epl.setDuration(150L);
            C840230Wqw c840230Wqw = this.n;
            c840230Wqw.a = c1epf2;
            c840230Wqw.clearAnimation();
            this.n.startAnimation(this.f6210t);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == null) {
            LIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.n.measure(View.MeasureSpec.makeMeasureSpec(this.y, 1073741824), View.MeasureSpec.makeMeasureSpec(this.z, 1073741824));
        if (!this.i) {
            this.i = true;
            int i3 = -this.n.getMeasuredHeight();
            this.q = i3;
            this.h = i3;
        }
        this.o = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.n) {
                this.o = i4;
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EPF] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1EPG] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1EPI] */
    public I18nSwipeRefreshLayout(Context context, AttributeSet attributeSet) throws SecurityException {
        super(context, attributeSet);
        this.f = -1.0f;
        this.l = -1;
        this.o = -1;
        this.A = new Animation.AnimationListener() { // from class: X.1EPF
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                InterfaceC283240Awh interfaceC283240Awh;
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = this.a;
                if (i18nSwipeRefreshLayout.d) {
                    MaterialProgressDrawable materialProgressDrawable = i18nSwipeRefreshLayout.r;
                    materialProgressDrawable.b.LJIJJ = 255;
                    materialProgressDrawable.start();
                    I18nSwipeRefreshLayout i18nSwipeRefreshLayout2 = this.a;
                    if (i18nSwipeRefreshLayout2.x && (interfaceC283240Awh = i18nSwipeRefreshLayout2.b) != null) {
                        interfaceC283240Awh.onRefresh();
                    }
                } else {
                    i18nSwipeRefreshLayout.r.stop();
                    this.a.n.setVisibility(8);
                    this.a.setColorViewAlpha(255);
                    this.a.getClass();
                    I18nSwipeRefreshLayout i18nSwipeRefreshLayout3 = this.a;
                    i18nSwipeRefreshLayout3.LIZJ(i18nSwipeRefreshLayout3.q - i18nSwipeRefreshLayout3.h);
                }
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout4 = this.a;
                i18nSwipeRefreshLayout4.h = i18nSwipeRefreshLayout4.n.getTop();
            }
        };
        this.B = new Animation() { // from class: X.1EPG
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                this.a.getClass();
                int iAbs = (int) (this.a.w - Math.abs(r0.q));
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = this.a;
                this.a.LIZJ((i18nSwipeRefreshLayout.p + ((int) ((iAbs - r1) * f))) - i18nSwipeRefreshLayout.n.getTop());
            }
        };
        this.C = new Animation() { // from class: X.1EPI
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = this.a;
                i18nSwipeRefreshLayout.LIZJ((i18nSwipeRefreshLayout.p + ((int) ((i18nSwipeRefreshLayout.q - r1) * f))) - i18nSwipeRefreshLayout.n.getTop());
            }
        };
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f6209m = new DecelerateInterpolator(2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = (int) (displayMetrics.density * 40.0f);
        this.y = i;
        this.z = i;
        this.n = new C840230Wqw(getContext());
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
        this.r = materialProgressDrawable;
        materialProgressDrawable.b.LJIL = -328966;
        this.n.setImageDrawable(materialProgressDrawable);
        this.n.setVisibility(8);
        addView(this.n);
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        float f = displayMetrics.density * 64.0f;
        this.w = f;
        this.f = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            LIZ();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.n.getMeasuredWidth();
        int measuredHeight2 = this.n.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.h;
        this.n.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }
}

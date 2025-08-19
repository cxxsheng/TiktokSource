package com.bytedance.android.livesdk.feed;

import X.C08Y2;
import X.C0X3I;
import X.C0X3J;
import X.C0X3K;
import X.C0X3L;
import X.C0XNL;
import X.C1621630sBy;
import X.C1639130seC;
import Y.ACListenerS9S0101000_4;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.feed.LiveDrawerPagerSlidingTabStrip;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Locale;

/* loaded from: classes14.dex */
public class LiveDrawerPagerSlidingTabStrip extends HorizontalScrollView {
    public static final int[] N = {R.attr.textSize, R.attr.textColor};
    public final ColorStateList A;
    public final int B;
    public int C;
    public int D;
    public final Locale E;
    public final SparseArray<String> F;
    public final SparseArray<String> G;
    public C08Y2 H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6438J;
    public boolean K;
    public LiveDrawerTabScrollShadow L;
    public int M;
    public final LinearLayout.LayoutParams a;
    public final LinearLayout.LayoutParams b;
    public final C0X3I c;
    public ViewPager.OnPageChangeListener d;
    public final LinearLayout e;
    public ViewPager f;
    public int g;
    public int h;
    public float i;
    public final Paint j;
    public final Paint k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6439m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f6440t;
    public int u;
    public int v;
    public int w;
    public int x;
    public ColorStateList y;
    public int z;

    public void setIconResId(int i) {
    }

    public int getDividerColor() {
        return this.p;
    }

    public int getDividerPadding() {
        return this.v;
    }

    public int getIndicatorColor() {
        return this.n;
    }

    public int getIndicatorHeight() {
        return this.f6440t;
    }

    public int getIndicatorWidth() {
        return this.l;
    }

    public ViewPager getPager() {
        return this.f;
    }

    public int getScrollOffset() {
        return this.s;
    }

    public boolean getShouldExpand() {
        return this.q;
    }

    public int getTabBackground() {
        return this.D;
    }

    public int getTabPaddingLeftRight() {
        return this.w;
    }

    public ColorStateList getTextColor() {
        return this.y;
    }

    public int getTextSize() {
        return this.x;
    }

    public int getUnderlineColor() {
        return this.o;
    }

    public int getUnderlineHeight() {
        return this.u;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.h;
        return savedState;
    }

    public final boolean LIZIZ() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return false;
        }
        if (getWidth() >= childAt.getWidth() + getPaddingLeft() + getPaddingRight()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        int i;
        ColorStateList colorStateList;
        for (int i2 = 0; i2 < this.g; i2++) {
            View childAt = this.e.getChildAt(i2);
            childAt.setBackgroundResource(this.D);
            Object tag = childAt.getTag();
            if (tag instanceof C0X3J) {
                C0X3J c0x3j = (C0X3J) tag;
                TextView textView = c0x3j.LIZ;
                if (this.h == i2) {
                    i = this.z;
                } else {
                    i = this.x;
                }
                textView.setTextSize(0, i);
                c0x3j.LIZ.setTypeface(null, this.B);
                TextView textView2 = c0x3j.LIZ;
                if (i2 == this.h) {
                    colorStateList = this.A;
                } else {
                    colorStateList = this.y;
                }
                textView2.setTextColor(colorStateList);
                if (this.r) {
                    c0x3j.LIZ.setAllCaps(true);
                }
            }
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3b
            @Override // android.os.Parcelable.Creator
            public final LiveDrawerPagerSlidingTabStrip.SavedState[] newArray(int i) {
                return new LiveDrawerPagerSlidingTabStrip.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LiveDrawerPagerSlidingTabStrip.SavedState createFromParcel(Parcel parcel) {
                return new LiveDrawerPagerSlidingTabStrip.SavedState(parcel);
            }
        };
        public int a;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    public void setAllCaps(boolean z) {
        this.r = z;
    }

    public void setIndicatorBottomMargin(int i) {
        this.I = i;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.d = onPageChangeListener;
    }

    public void setOnTabClickListener(C08Y2 c08y2) {
        this.H = c08y2;
    }

    public void setShadeView(LiveDrawerTabScrollShadow liveDrawerTabScrollShadow) {
        this.L = liveDrawerTabScrollShadow;
    }

    public void setTabBackground(int i) {
        this.D = i;
    }

    public void setTextSelectedStyle(int i) {
        this.M = i;
    }

    public void setDividerColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.v = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.n = i;
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.f6440t = i;
        invalidate();
    }

    public void setIndicatorRadius(int i) {
        this.f6439m = i;
        LIZLLL();
    }

    public void setIndicatorWidth(int i) {
        this.l = i;
        LIZLLL();
    }

    public void setScrollOffset(int i) {
        this.s = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.q = z;
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.w = i;
        LIZLLL();
    }

    public void setTabTextSelectSize(int i) {
        this.z = i;
        LIZLLL();
    }

    public void setTextSize(int i) {
        this.x = i;
        LIZLLL();
    }

    public void setUnderlineColor(int i) {
        this.o = i;
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.u = i;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setDividerColorResource(int i) {
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setTextColor(int i) {
        this.y = ColorStateList.valueOf(i);
        LIZLLL();
    }

    public void setTextColorResource(int i) {
        this.y = getResources().getColorStateList(i);
        LIZLLL();
    }

    public void setUnderlineColorResource(int i) {
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.h = savedState.a;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.LiveDrawerPagerSlidingTabStrip", "com_bytedance_android_livesdk_feed_LiveDrawerPagerSlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setViewPager(ViewPager viewPager) {
        this.f = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.setOnPageChangeListener(this.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
            this.g = this.f.getAdapter().getCount();
            for (int i = 0; i < this.g; i++) {
                if (this.f.getAdapter() instanceof C0X3K) {
                    C0X3K c0x3k = (C0X3K) this.f.getAdapter();
                    getContext();
                    LIZ(i, c0x3k.LIZ());
                } else if (this.f.getAdapter() instanceof C0X3L) {
                    int iLIZ = ((C0X3L) this.f.getAdapter()).LIZ();
                    ImageButton imageButton = new ImageButton(getContext());
                    imageButton.setImageResource(iLIZ);
                    LIZ(i, imageButton);
                } else {
                    CharSequence pageTitle = this.f.getAdapter().getPageTitle(i);
                    if (pageTitle != null) {
                        String string = pageTitle.toString();
                        C0X3J c0x3j = new C0X3J();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3cf0, null, false);
                        c0x3j.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.text);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.ei5);
                        c0x3j.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.icon);
                        c0x3j.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        c0x3j.LIZ.setText(string);
                        c0x3j.LIZ.setGravity(17);
                        c0x3j.LIZ.setSingleLine();
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c0x3j);
                        LIZ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                }
            }
            LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0X3H
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = this.a;
                    liveDrawerPagerSlidingTabStrip.h = liveDrawerPagerSlidingTabStrip.f.getCurrentItem();
                    LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip2 = this.a;
                    int i2 = liveDrawerPagerSlidingTabStrip2.h;
                    int childCount = liveDrawerPagerSlidingTabStrip2.e.getChildCount();
                    if (childCount != 0 && i2 >= 0 && i2 < childCount) {
                        View childAt = liveDrawerPagerSlidingTabStrip2.e.getChildAt(i2);
                        childAt.setSelected(true);
                        Object tag = childAt.getTag();
                        if (tag instanceof C0X3J) {
                            C0X3J c0x3j2 = (C0X3J) tag;
                            String str = liveDrawerPagerSlidingTabStrip2.F.get(i2);
                            if (!TextUtils.isEmpty(str)) {
                                View view = c0x3j2.LIZJ;
                                if (view instanceof HSImageView) {
                                    view.setVisibility(0);
                                    ImageLoader.LJIIJ((HSImageView) c0x3j2.LIZJ, str);
                                }
                            }
                            if (!TextUtils.isEmpty(liveDrawerPagerSlidingTabStrip2.G.get(i2))) {
                                c0x3j2.LIZ.setTextColor(C1621630sBy.LJFF(liveDrawerPagerSlidingTabStrip2.G.get(i2), liveDrawerPagerSlidingTabStrip2.n));
                            }
                            if (liveDrawerPagerSlidingTabStrip2.M == 1) {
                                c0x3j2.LIZ.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                        }
                    }
                    LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip3 = this.a;
                    liveDrawerPagerSlidingTabStrip3.LIZJ(liveDrawerPagerSlidingTabStrip3.h, 0);
                }
            });
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter INSTANCE.");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (!isInEditMode() && this.g != 0) {
            int height = getHeight();
            if (!TextUtils.isEmpty(this.G.get(this.h))) {
                this.j.setColor(C1621630sBy.LJFF(this.G.get(this.h), this.n));
            } else {
                this.j.setColor(this.n);
            }
            View childAt = this.e.getChildAt(this.h);
            float left = childAt.getLeft();
            float right = childAt.getRight();
            if (this.i > 0.0f && (i = this.h) < this.g - 1) {
                View childAt2 = this.e.getChildAt(i + 1);
                float left2 = childAt2.getLeft();
                float right2 = childAt2.getRight();
                float f = this.i;
                float f2 = 1.0f - f;
                left = (left * f2) + (left2 * f);
                right = (right2 * f) + (f2 * right);
            }
            int i2 = this.l;
            if (i2 != 0) {
                float f3 = ((right - left) - i2) / 2.0f;
                left += f3;
                right -= f3;
            }
            int i3 = this.f6439m;
            if (i3 > 0) {
                int i4 = height - this.f6440t;
                int i5 = this.I;
                float f4 = i3;
                canvas.drawRoundRect(left, i4 - i5, right, height - i5, f4, f4, this.j);
            } else {
                int i6 = height - this.f6440t;
                int i7 = this.I;
                canvas.drawRect(left, i6 - i7, right, height - i7, this.j);
            }
            this.j.setColor(this.o);
            canvas.drawRect(0.0f, height - this.u, this.e.getWidth(), height, this.j);
            if (!LIZIZ()) {
                this.f6438J = false;
            } else {
                LiveDrawerTabScrollShadow liveDrawerTabScrollShadow = this.L;
                if (liveDrawerTabScrollShadow != null) {
                    boolean z = this.f6438J;
                    boolean z2 = this.K;
                    liveDrawerTabScrollShadow.d = z2;
                    liveDrawerTabScrollShadow.e = z;
                    if (z2 || z) {
                        liveDrawerTabScrollShadow.invalidate();
                    }
                }
            }
            this.k.setColor(this.p);
            for (int i8 = 0; i8 < this.g - 1; i8++) {
                View childAt3 = this.e.getChildAt(i8);
                canvas.drawLine(childAt3.getRight(), this.v, childAt3.getRight(), height - this.v, this.k);
            }
        }
    }

    public final void LIZ(int i, View view) {
        LinearLayout.LayoutParams layoutParams;
        view.setFocusable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS9S0101000_4(i, this, 0));
        int i2 = this.w;
        view.setPadding(i2, 0, i2, 0);
        if (C1639130seC.LIZ(getContext())) {
            int i3 = this.w;
            view.setPaddingRelative(i3, 0, i3, 0);
        }
        LinearLayout linearLayout = this.e;
        if (this.q) {
            layoutParams = this.b;
        } else {
            layoutParams = this.a;
        }
        linearLayout.addView(view, i, layoutParams);
    }

    public final void LIZJ(int i, int i2) {
        View childAt;
        int left;
        if (this.g == 0 || (childAt = this.e.getChildAt(i)) == null) {
            return;
        }
        if (C1639130seC.LIZ(getContext())) {
            left = childAt.getLeft() - i2;
        } else {
            left = childAt.getLeft() + i2;
        }
        if (i > 0 || i2 > 0) {
            left -= this.s;
        }
        if (left != this.C) {
            this.C = left;
            scrollTo(left, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0X3I] */
    public LiveDrawerPagerSlidingTabStrip(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        this.c = new ViewPager.OnPageChangeListener() { // from class: X.0X3I
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = this.a;
                    liveDrawerPagerSlidingTabStrip.LIZJ(liveDrawerPagerSlidingTabStrip.f.getCurrentItem(), 0);
                }
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.d;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = this.a;
                liveDrawerPagerSlidingTabStrip.h = i;
                ViewPager.OnPageChangeListener onPageChangeListener = liveDrawerPagerSlidingTabStrip.d;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(i);
                }
                this.a.LIZLLL();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                LiveDrawerPagerSlidingTabStrip liveDrawerPagerSlidingTabStrip = this.a;
                liveDrawerPagerSlidingTabStrip.i = f;
                liveDrawerPagerSlidingTabStrip.LIZJ(i, (int) (liveDrawerPagerSlidingTabStrip.e.getChildAt(i).getWidth() * f));
                this.a.invalidate();
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.d;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(i, f, i2);
                }
            }
        };
        this.h = 0;
        this.i = 0.0f;
        this.l = 0;
        this.f6439m = 0;
        this.n = 16737894;
        this.o = 436207616;
        this.p = 436207616;
        this.q = false;
        this.r = true;
        this.s = 52;
        this.f6440t = 8;
        this.u = 2;
        this.v = 12;
        this.w = 24;
        this.x = 12;
        this.y = ColorStateList.valueOf(16737894);
        this.z = 20;
        ColorStateList colorStateList = getResources().getColorStateList(com.ss.android.ugc.aweme.R.color.__res_0x7f061f27);
        this.A = colorStateList;
        this.B = 1;
        this.C = 0;
        this.D = com.ss.android.ugc.aweme.R.drawable.__res_0x7f086003;
        this.F = new SparseArray<>();
        new SparseArray();
        this.G = new SparseArray<>();
        this.I = 0;
        this.f6438J = false;
        this.K = false;
        this.L = null;
        this.M = 0;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.e = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.s = (int) TypedValue.applyDimension(1, this.s, displayMetrics);
        this.f6440t = (int) TypedValue.applyDimension(1, this.f6440t, displayMetrics);
        this.u = (int) TypedValue.applyDimension(1, this.u, displayMetrics);
        this.v = (int) TypedValue.applyDimension(1, this.v, displayMetrics);
        this.w = (int) TypedValue.applyDimension(1, this.w, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1, displayMetrics);
        this.x = (int) TypedValue.applyDimension(1, this.x, displayMetrics);
        this.z = (int) TypedValue.applyDimension(1, this.z, displayMetrics);
        this.l = (int) TypedValue.applyDimension(1, this.l, displayMetrics);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, N);
        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.x);
        this.y = typedArrayObtainStyledAttributes.getColorStateList(1);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040d3e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d3f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d40, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d41, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d42, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d43, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d44, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d45, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d46, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d47, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d48, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d49, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d4f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d50, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d51, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d53, com.ss.android.ugc.aweme.R.attr.__res_0x7f040d54});
        this.n = typedArrayObtainStyledAttributes2.getColor(4, this.n);
        this.o = typedArrayObtainStyledAttributes2.getColor(18, this.o);
        this.p = typedArrayObtainStyledAttributes2.getColor(1, this.p);
        this.f6440t = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, this.f6440t);
        this.u = typedArrayObtainStyledAttributes2.getDimensionPixelSize(19, this.u);
        this.v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.v);
        this.w = typedArrayObtainStyledAttributes2.getDimensionPixelSize(10, this.w);
        this.D = typedArrayObtainStyledAttributes2.getResourceId(0, this.D);
        this.q = typedArrayObtainStyledAttributes2.getBoolean(12, this.q);
        this.s = typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, this.s);
        this.r = typedArrayObtainStyledAttributes2.getBoolean(13, this.r);
        this.x = typedArrayObtainStyledAttributes2.getDimensionPixelSize(16, this.x);
        this.y = typedArrayObtainStyledAttributes2.getColorStateList(14);
        this.z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, this.z);
        this.l = typedArrayObtainStyledAttributes2.getDimensionPixelSize(7, this.l);
        this.f6439m = typedArrayObtainStyledAttributes2.getDimensionPixelSize(6, 0);
        this.B = typedArrayObtainStyledAttributes2.getInt(17, 1);
        typedArrayObtainStyledAttributes2.recycle();
        Paint paint = new Paint();
        this.j = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(iApplyDimension);
        this.a = new LinearLayout.LayoutParams(-2, -1);
        this.b = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.E == null) {
            this.E = getResources().getConfiguration().locale;
        }
        if (this.y == null) {
            this.y = ColorStateList.valueOf(16737894);
        }
        if (colorStateList == null) {
            this.A = this.y;
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        LiveDrawerTabScrollShadow liveDrawerTabScrollShadow;
        super.onScrollChanged(i, i2, i3, i4);
        int measuredWidth = getChildAt(0).getMeasuredWidth() - getMeasuredWidth();
        if (LIZIZ()) {
            this.K = true;
            this.f6438J = true;
        }
        if (getScrollX() == 0) {
            this.K = false;
        } else if (getScrollX() == measuredWidth) {
            this.f6438J = false;
        }
        boolean z = this.f6438J;
        if ((z || this.K) && (liveDrawerTabScrollShadow = this.L) != null) {
            boolean z2 = this.K;
            liveDrawerTabScrollShadow.d = z2;
            liveDrawerTabScrollShadow.e = z;
            if (z2 || z) {
                liveDrawerTabScrollShadow.invalidate();
            }
        }
    }
}

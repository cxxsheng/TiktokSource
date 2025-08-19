package com.bytedance.android.live.effect.base;

import X.C0X3M;
import X.C0X3O;
import X.C0X3P;
import X.C0X3Q;
import X.C0X3R;
import X.C0XNL;
import X.C10742041x;
import X.C1621630sBy;
import X.C1639130seC;
import Y.ACListenerS13S0101000_20;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class LiveEffectPagerSlidingTabStrip extends HorizontalScrollView {
    public static final int[] Q = {R.attr.textSize, R.attr.textColor};
    public final int A;
    public final boolean B;
    public int C;
    public ColorStateList D;
    public final int E;
    public int F;
    public int G;
    public final Locale H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public final SparseArray<C0X3O> f5759J;
    public final SparseArray<String> K;
    public final SparseArray<String> L;
    public final SparseArray<String> M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f5760O;
    public LiveEffectScene P;
    public final LinearLayout.LayoutParams a;
    public final LinearLayout.LayoutParams b;
    public final C0X3M c;
    public ViewPager.OnPageChangeListener d;
    public final LinearLayout e;
    public ViewPager f;
    public int g;
    public int h;
    public float i;
    public int j;
    public final double k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f5761m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5762t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public final int z;

    public void setIconResId(int i) {
    }

    public int getDividerColor() {
        return this.r;
    }

    public int getDividerPadding() {
        return this.x;
    }

    public int getIndicatorColor() {
        return this.p;
    }

    public int getIndicatorHeight() {
        return this.v;
    }

    public int getIndicatorWidth() {
        return this.n;
    }

    public ViewPager getPager() {
        return this.f;
    }

    public int getScrollOffset() {
        return this.u;
    }

    public boolean getShouldExpand() {
        return this.s;
    }

    public int getTabBackground() {
        return this.G;
    }

    public int getTabPaddingLeftRight() {
        return this.y;
    }

    public View getTailView() {
        return this.I;
    }

    public ColorStateList getTextColor() {
        return this.D;
    }

    public int getTextSize() {
        return this.C;
    }

    public int getUnderlineColor() {
        return this.q;
    }

    public int getUnderlineHeight() {
        return this.w;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.h;
        return savedState;
    }

    public final void LIZLLL() {
        for (int i = 0; i < this.g; i++) {
            View childAt = this.e.getChildAt(i);
            if (this.B) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, com.ss.android.ugc.aweme.R.id.u3y);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(this.G);
                }
            } else {
                childAt.setBackgroundResource(this.G);
            }
            Object tag = childAt.getTag();
            if (tag instanceof C0X3P) {
                C0X3P c0x3p = (C0X3P) tag;
                c0x3p.LIZ.setTextSize(0, this.C);
                c0x3p.LIZ.setTypeface(null, this.E);
                c0x3p.LIZ.setTextColor(this.D);
                if (this.f5762t) {
                    c0x3p.LIZ.setAllCaps(true);
                }
            }
        }
    }

    public final void LIZIZ() {
        int i;
        LinearLayout.LayoutParams layoutParams;
        View c10742041x;
        int i2;
        ViewPager viewPager;
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue() && ((viewPager = this.f) == null || viewPager.getAdapter() == null)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        this.g = this.f.getAdapter().getCount();
        int i3 = 0;
        while (true) {
            i = this.g;
            if (i3 >= i) {
                break;
            }
            if (this.f.getAdapter() instanceof C0X3Q) {
                C0X3Q c0x3q = (C0X3Q) this.f.getAdapter();
                getContext();
                LIZ(i3, c0x3q.LIZ());
            } else if (this.f.getAdapter() instanceof C0X3R) {
                int iLIZ = ((C0X3R) this.f.getAdapter()).LIZ();
                ImageButton imageButton = new ImageButton(getContext());
                imageButton.setImageResource(iLIZ);
                LIZ(i3, imageButton);
            } else if (this.f5759J.get(i3) != null) {
                int i4 = this.f5759J.get(i3).LIZ;
                ImageButton imageButton2 = new ImageButton(getContext());
                imageButton2.setImageResource(i4);
                LIZ(i3, imageButton2);
            } else {
                CharSequence pageTitle = this.f.getAdapter().getPageTitle(i3);
                if (pageTitle != null) {
                    String string = pageTitle.toString();
                    C0X3P c0x3p = new C0X3P();
                    if (this.B) {
                        final Context context = getContext();
                        c10742041x = new LinearLayout(context) { // from class: X.041w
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
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.StickerSlideTabItemViewNew", "com_bytedance_android_live_effect_sticker_ui_StickerSlideTabItemViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, null, 0);
                                Intrinsics.checkNotNullParameter(context, "context");
                                setOrientation(0);
                                setGravity(1);
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setId(com.ss.android.ugc.aweme.R.id.u3y);
                                SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemViewNew.<init>()");
                                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
                                simpleDraweeView.setId(com.ss.android.ugc.aweme.R.id.icon);
                                SceneContextHookUtil.setViewInvokePoint(simpleDraweeView, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemViewNew.<init>()");
                                int iLIZ2 = (int) C1752906my.LIZ(context, 13.0f);
                                int iLIZ3 = (int) C1752906my.LIZ(context, 3.0f);
                                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iLIZ2, iLIZ2);
                                layoutParams2.gravity = 1;
                                layoutParams2.rightMargin = iLIZ3;
                                simpleDraweeView.setVisibility(8);
                                linearLayout.addView(simpleDraweeView, layoutParams2);
                                TextView textView = new TextView(context);
                                textView.setId(com.ss.android.ugc.aweme.R.id.text);
                                SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemViewNew.<init>()");
                                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                                layoutParams3.gravity = 17;
                                linearLayout.addView(textView, layoutParams3);
                                View view = new View(context);
                                view.setId(com.ss.android.ugc.aweme.R.id.ztz);
                                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.effect.sticker.ui.StickerSlideTabItemViewNew.<init>()");
                                int iLIZ4 = (int) C1752906my.LIZ(context, 6.0f);
                                int iLIZ5 = (int) C1752906my.LIZ(context, 9.0f);
                                int iLIZ6 = (int) C1752906my.LIZ(context, 5.0f);
                                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iLIZ4, iLIZ4);
                                layoutParams4.topMargin = iLIZ5;
                                layoutParams4.rightMargin = iLIZ6;
                                linearLayout.addView(view, layoutParams4);
                                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -1);
                                layoutParams5.gravity = 16;
                                addView(linearLayout, layoutParams5);
                            }
                        };
                    } else {
                        c10742041x = new C10742041x(getContext());
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.ztz);
                    c0x3p.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.icon);
                    c0x3p.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    c0x3p.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.text);
                    if (this.B) {
                        int i5 = this.A;
                        if (i3 == 0) {
                            i2 = this.z + i5;
                        } else {
                            i2 = i5;
                        }
                        if (i3 == this.g - 1) {
                            i5 += this.z;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.u3y);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                            marginLayoutParams.setMargins(i2, 0, i5, 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, marginLayoutParams);
                        }
                    }
                    c0x3p.LIZ.setText(string);
                    c0x3p.LIZ.setGravity(17);
                    c0x3p.LIZ.setSingleLine();
                    c10742041x.setTag(c0x3p);
                    LIZ(i3, c10742041x);
                }
            }
            i3++;
        }
        View view = this.I;
        if (view != null) {
            if (this.s) {
                layoutParams = this.b;
            } else {
                layoutParams = this.a;
            }
            if (this.B) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.u3y);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    int i6 = this.y;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(i6, 0, i6, 0);
                }
            } else {
                int i7 = this.y;
                view.setPadding(i7, 0, i7, 0);
            }
            this.e.addView(this.I, i, layoutParams);
        }
        LIZLLL();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0X3N
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = this.a;
                liveEffectPagerSlidingTabStrip.h = liveEffectPagerSlidingTabStrip.f.getCurrentItem();
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip2 = this.a;
                liveEffectPagerSlidingTabStrip2.LJ(liveEffectPagerSlidingTabStrip2.h, true);
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip3 = this.a;
                liveEffectPagerSlidingTabStrip3.LIZJ(liveEffectPagerSlidingTabStrip3.h, 0);
            }
        });
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3Y
            @Override // android.os.Parcelable.Creator
            public final LiveEffectPagerSlidingTabStrip.SavedState[] newArray(int i) {
                return new LiveEffectPagerSlidingTabStrip.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LiveEffectPagerSlidingTabStrip.SavedState createFromParcel(Parcel parcel) {
                return new LiveEffectPagerSlidingTabStrip.SavedState(parcel);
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
        this.f5762t = z;
    }

    public void setIndicatorBottomMargin(int i) {
        this.N = i;
    }

    public void setLiveEffectScene(LiveEffectScene liveEffectScene) {
        this.P = liveEffectScene;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.d = onPageChangeListener;
    }

    public void setOnScrollListenerByTabStrip(View.OnScrollChangeListener onScrollChangeListener) {
        setOnScrollChangeListener(onScrollChangeListener);
    }

    public void setTabBackground(int i) {
        this.G = i;
    }

    public void setTailView(View view) {
        this.I = view;
    }

    public void setTextSelectedStyle(int i) {
        this.f5760O = i;
    }

    public void setDividerColor(int i) {
        this.r = i;
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.x = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.v = i;
        invalidate();
    }

    public void setIndicatorRadius(int i) {
        this.o = i;
        LIZLLL();
    }

    public void setIndicatorWidth(int i) {
        this.n = i;
        LIZLLL();
    }

    public void setScrollOffset(int i) {
        this.u = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.s = z;
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.y = i;
        LIZLLL();
    }

    public void setTextSize(int i) {
        this.C = i;
        LIZLLL();
    }

    public void setUnderlineColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.w = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setTextColor(int i) {
        this.D = ColorStateList.valueOf(i);
        LIZLLL();
    }

    public void setTextColorResource(int i) {
        this.D = getResources().getColorStateList(i);
        LIZLLL();
    }

    public void setUnderlineColorResource(int i) {
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.h = savedState.a;
        requestLayout();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.setOnPageChangeListener(this.c);
            LIZIZ();
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter INSTANCE.");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ba.LiveEffectPagerSlidingTabStrip", "com_bytedance_android_live_effect_base_LiveEffectPagerSlidingTabStrip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (!isInEditMode() && this.g != 0) {
            int height = getHeight();
            if (!TextUtils.isEmpty(this.M.get(this.h))) {
                this.l.setColor(C1621630sBy.LJFF(this.M.get(this.h), this.p));
            } else {
                this.l.setColor(this.p);
            }
            View childAt = this.e.getChildAt(this.h);
            float left = childAt.getLeft();
            float right = childAt.getRight();
            if (this.i > 0.0f && (i = this.h) < this.g - 1) {
                View childAt2 = this.e.getChildAt(i + 1);
                float left2 = childAt2.getLeft();
                float right2 = childAt2.getRight();
                float f = this.i;
                left = (left2 * f) + ((1.0f - f) * left);
                right = (right2 * f) + ((1.0f - f) * right);
            }
            int i2 = this.n;
            if (i2 != 0) {
                float f2 = ((right - left) - i2) / 2.0f;
                left += f2;
                right -= f2;
            }
            int i3 = this.o;
            if (i3 > 0) {
                int i4 = height - this.v;
                int i5 = this.N;
                canvas.drawRoundRect(left, i4 - i5, right, height - i5, i3, i3, this.l);
            } else {
                int i6 = height - this.v;
                int i7 = this.N;
                canvas.drawRect(left, i6 - i7, right, height - i7, this.l);
            }
            this.l.setColor(this.q);
            canvas.drawRect(0.0f, height - this.w, this.e.getWidth(), height, this.l);
            this.f5761m.setColor(this.r);
            for (int i8 = 0; i8 < this.g - 1; i8++) {
                View childAt3 = this.e.getChildAt(i8);
                if (!this.B) {
                    int i9 = this.y;
                    childAt3.setPadding(i9, 0, i9, 0);
                }
                canvas.drawLine(childAt3.getRight(), this.x, childAt3.getRight(), height - this.x, this.f5761m);
            }
        }
    }

    public final void LIZ(int i, View view) {
        LinearLayout.LayoutParams layoutParams;
        view.setFocusable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS13S0101000_20(this, i, 0));
        if (this.s) {
            layoutParams = this.b;
        } else {
            layoutParams = this.a;
        }
        if (this.B) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.u3y);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                int i2 = this.y;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(i2, 0, i2, 0);
            }
        } else {
            int i3 = this.y;
            view.setPadding(i3, 0, i3, 0);
        }
        this.e.addView(view, i, layoutParams);
    }

    public final void LIZJ(int i, int i2) {
        int left;
        if (this.g == 0) {
            return;
        }
        if (C1639130seC.LIZ(getContext())) {
            left = this.e.getChildAt(i).getLeft() - i2;
        } else {
            left = this.e.getChildAt(i).getLeft() + i2;
        }
        if (i > 0 || i2 > 0) {
            left -= this.u;
        }
        if (left != this.F) {
            this.F = left;
            scrollTo(left, 0);
        }
    }

    public final void LJ(int i, boolean z) {
        C0X3O c0x3o;
        int childCount = this.e.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            View childAt = this.e.getChildAt(i);
            childAt.setSelected(z);
            Object tag = childAt.getTag();
            if (tag instanceof C0X3P) {
                C0X3P c0x3p = (C0X3P) tag;
                if (z) {
                    String str = this.K.get(i);
                    if (!TextUtils.isEmpty(str)) {
                        View view = c0x3p.LIZJ;
                        if (view instanceof SimpleDraweeView) {
                            view.setVisibility(0);
                            ImageLoader.LJIILL((SimpleDraweeView) c0x3p.LIZJ, str);
                        }
                    }
                    if (!TextUtils.isEmpty(this.M.get(i))) {
                        c0x3p.LIZ.setTextColor(C1621630sBy.LJFF(this.M.get(i), this.p));
                    }
                } else {
                    String str2 = this.L.get(i);
                    if (!TextUtils.isEmpty(str2)) {
                        View view2 = c0x3p.LIZJ;
                        if (view2 instanceof SimpleDraweeView) {
                            view2.setVisibility(0);
                            ImageLoader.LJIILL((SimpleDraweeView) c0x3p.LIZJ, str2);
                        }
                    }
                    c0x3p.LIZ.setTextColor(this.D);
                }
                if (this.f5760O == 1) {
                    if (z) {
                        c0x3p.LIZ.setTypeface(Typeface.DEFAULT_BOLD);
                        return;
                    } else {
                        c0x3p.LIZ.setTypeface(Typeface.DEFAULT);
                        return;
                    }
                }
                return;
            }
            if (!(childAt instanceof ImageButton) || (c0x3o = this.f5759J.get(i)) == null) {
                return;
            }
            if (z) {
                ((ImageView) childAt).setImageResource(c0x3o.LIZIZ);
            } else {
                ((ImageView) childAt).setImageResource(c0x3o.LIZ);
            }
            childAt.setContentDescription(C1621630sBy.LJJIII(c0x3o.LIZJ));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0X3M] */
    public LiveEffectPagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.c = new ViewPager.OnPageChangeListener() { // from class: X.0X3M
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.d;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 0) {
                    LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = this.a;
                    liveEffectPagerSlidingTabStrip.LIZJ(liveEffectPagerSlidingTabStrip.f.getCurrentItem(), 0);
                }
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.d;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip = this.a;
                int i3 = liveEffectPagerSlidingTabStrip.j;
                if (f > liveEffectPagerSlidingTabStrip.k) {
                    liveEffectPagerSlidingTabStrip.j = i + 1;
                } else {
                    liveEffectPagerSlidingTabStrip.j = i;
                }
                if (i3 != liveEffectPagerSlidingTabStrip.j) {
                    liveEffectPagerSlidingTabStrip.LJ(i3, false);
                    LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip2 = this.a;
                    liveEffectPagerSlidingTabStrip2.LJ(liveEffectPagerSlidingTabStrip2.j, true);
                }
                LiveEffectPagerSlidingTabStrip liveEffectPagerSlidingTabStrip3 = this.a;
                liveEffectPagerSlidingTabStrip3.h = i;
                liveEffectPagerSlidingTabStrip3.i = f;
                if (liveEffectPagerSlidingTabStrip3.e.getChildAt(i) == null) {
                    return;
                }
                this.a.LIZJ(i, (int) (r1.e.getChildAt(i).getWidth() * f));
                this.a.invalidate();
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.d;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(i, f, i2);
                }
            }
        };
        this.h = 0;
        this.i = 0.0f;
        this.j = 0;
        this.k = 0.5d;
        this.n = 0;
        this.o = 0;
        this.p = 16737894;
        this.q = 436207616;
        this.r = 436207616;
        this.s = false;
        this.f5762t = true;
        this.u = 52;
        this.v = 8;
        this.w = 2;
        this.x = 12;
        this.y = 24;
        this.z = 0;
        this.A = 0;
        this.B = false;
        this.C = 12;
        this.D = ColorStateList.valueOf(16737894);
        this.E = 1;
        this.F = 0;
        this.G = com.ss.android.ugc.aweme.R.drawable.__res_0x7f086708;
        this.f5759J = new SparseArray<>();
        this.K = new SparseArray<>();
        this.L = new SparseArray<>();
        this.M = new SparseArray<>();
        this.N = 0;
        this.f5760O = 0;
        this.P = LiveEffectScene.Live;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.e = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.u = (int) TypedValue.applyDimension(1, this.u, displayMetrics);
        this.v = (int) TypedValue.applyDimension(1, this.v, displayMetrics);
        this.w = (int) TypedValue.applyDimension(1, this.w, displayMetrics);
        this.x = (int) TypedValue.applyDimension(1, this.x, displayMetrics);
        this.y = (int) TypedValue.applyDimension(1, this.y, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1, displayMetrics);
        this.C = (int) TypedValue.applyDimension(1, this.C, displayMetrics);
        this.n = (int) TypedValue.applyDimension(1, this.n, displayMetrics);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.C);
        this.D = typedArrayObtainStyledAttributes.getColorStateList(1);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040e67, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e68, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e69, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e70, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e71, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e72, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e74, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e75, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e76, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e77, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e78, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e79, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e7a});
        this.p = typedArrayObtainStyledAttributes2.getColor(6, this.p);
        this.q = typedArrayObtainStyledAttributes2.getColor(17, this.q);
        this.r = typedArrayObtainStyledAttributes2.getColor(2, this.r);
        this.v = typedArrayObtainStyledAttributes2.getDimensionPixelSize(7, this.v);
        this.w = typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, this.w);
        this.x = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, this.x);
        this.y = typedArrayObtainStyledAttributes2.getDimensionPixelSize(10, this.y);
        this.G = typedArrayObtainStyledAttributes2.getResourceId(0, this.G);
        this.s = typedArrayObtainStyledAttributes2.getBoolean(12, this.s);
        this.u = typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, this.u);
        this.f5762t = typedArrayObtainStyledAttributes2.getBoolean(13, this.f5762t);
        this.C = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, this.C);
        this.D = typedArrayObtainStyledAttributes2.getColorStateList(14);
        this.n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.n);
        this.o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(8, 0);
        this.E = typedArrayObtainStyledAttributes2.getInt(16, 1);
        this.A = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, 0);
        this.z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, 0);
        this.B = typedArrayObtainStyledAttributes2.getBoolean(4, false);
        typedArrayObtainStyledAttributes2.recycle();
        Paint paint = new Paint();
        this.l = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f5761m = paint2;
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(iApplyDimension);
        this.a = new LinearLayout.LayoutParams(-2, -1);
        this.b = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.H == null) {
            this.H = getResources().getConfiguration().locale;
        }
        if (this.D == null) {
            this.D = ColorStateList.valueOf(16737894);
        }
    }
}

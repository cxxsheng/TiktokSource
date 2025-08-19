package com.bytedance.android.live.effect.beauty.smallitem;

import X.C0X0Y;
import X.C0X0Z;
import X.C0XNL;
import X.C10742041x;
import X.C1621630sBy;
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
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecLevelSlidingTab;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes14.dex */
public class LiveBeautySecLevelSlidingTab extends HorizontalScrollView {
    public static final int[] D = {R.attr.textSize, R.attr.textColor};
    public final List<String> A;
    public C0X0Z B;
    public int C;
    public final LinearLayout.LayoutParams a;
    public final LinearLayout.LayoutParams b;
    public ViewPager.OnPageChangeListener c;
    public final LinearLayout d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f5771m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public ColorStateList s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5772t;
    public int u;
    public final Locale v;
    public final SparseArray<Pair<Integer, Integer>> w;
    public final SparseArray<String> x;
    public final SparseArray<String> y;
    public final SparseArray<String> z;

    public void setIconResId(int i) {
    }

    public void setIndicatorBottomMargin(int i) {
    }

    public int getCurrentPosition() {
        return this.f;
    }

    public List<String> getDatas() {
        return this.A;
    }

    public int getDividerColor() {
        return this.j;
    }

    public int getDividerPadding() {
        return this.p;
    }

    public int getIndicatorColor() {
        return this.h;
    }

    public int getIndicatorHeight() {
        return this.n;
    }

    public int getIndicatorWidth() {
        return this.g;
    }

    public int getScrollOffset() {
        return this.f5771m;
    }

    public boolean getShouldExpand() {
        return this.k;
    }

    public int getTabBackground() {
        return this.u;
    }

    public int getTabPaddingLeftRight() {
        return this.q;
    }

    public ColorStateList getTextColor() {
        return this.s;
    }

    public int getTextSize() {
        return this.r;
    }

    public int getUnderlineColor() {
        return this.i;
    }

    public int getUnderlineHeight() {
        return this.o;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.f;
        return savedState;
    }

    public final void LIZJ() {
        for (int i = 0; i < this.e; i++) {
            View childAt = this.d.getChildAt(i);
            childAt.setBackgroundResource(this.u);
            Object tag = childAt.getTag();
            if (tag instanceof C0X0Y) {
                C0X0Y c0x0y = (C0X0Y) tag;
                c0x0y.LIZ.setTextSize(0, this.r);
                c0x0y.LIZ.setTypeface(null, this.f5772t);
                c0x0y.LIZ.setTextColor(this.s);
                if (this.l) {
                    c0x0y.LIZ.setAllCaps(true);
                }
            }
        }
    }

    public final void LIZ() {
        LinearLayout.LayoutParams layoutParams;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        this.e = ((ArrayList) this.A).size();
        for (int i = 0; i < this.e; i++) {
            CharSequence charSequence = (CharSequence) ((ArrayList) this.A).get(i);
            if (charSequence != null) {
                String string = charSequence.toString();
                C0X0Y c0x0y = new C0X0Y();
                C10742041x c10742041x = new C10742041x(getContext());
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.ztz);
                c0x0y.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.icon);
                c0x0y.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10742041x, com.ss.android.ugc.aweme.R.id.text);
                c0x0y.LIZ = textView;
                textView.setText(string);
                c0x0y.LIZ.setGravity(17);
                c0x0y.LIZ.setSingleLine();
                c10742041x.setTag(c0x0y);
                c10742041x.setFocusable(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10742041x, new ACListenerS13S0101000_20(this, i, 1));
                if (this.k) {
                    layoutParams = this.b;
                } else {
                    layoutParams = this.a;
                }
                int i2 = this.q;
                c10742041x.setPadding(i2, 0, i2, 0);
                this.d.addView(c10742041x, i, layoutParams);
            }
        }
        LIZJ();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3Z
            @Override // android.os.Parcelable.Creator
            public final LiveBeautySecLevelSlidingTab.SavedState[] newArray(int i) {
                return new LiveBeautySecLevelSlidingTab.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LiveBeautySecLevelSlidingTab.SavedState createFromParcel(Parcel parcel) {
                return new LiveBeautySecLevelSlidingTab.SavedState(parcel);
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
        this.l = z;
    }

    public void setIndicatorRadius(int i) {
        LIZJ();
    }

    public void setOnClickItemListener(C0X0Z c0x0z) {
        this.B = c0x0z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.c = onPageChangeListener;
    }

    public void setTabBackground(int i) {
        this.u = i;
    }

    public void setTextSelectedStyle(int i) {
        this.C = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
    }

    public void setDividerColor(int i) {
        this.j = i;
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.p = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.h = i;
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.n = i;
        invalidate();
    }

    public void setIndicatorWidth(int i) {
        this.g = i;
        LIZJ();
    }

    public void setScrollOffset(int i) {
        this.f5771m = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.k = z;
        requestLayout();
    }

    public void setTabPaddingLeftRight(int i) {
        this.q = i;
        LIZJ();
    }

    public void setTextSize(int i) {
        this.r = i;
        LIZJ();
    }

    public void setUnderlineColor(int i) {
        this.i = i;
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.o = i;
        invalidate();
    }

    public final void LIZIZ(int i) {
        LIZLLL(this.f, false);
        this.f = i;
        LIZLLL(i, true);
    }

    public void setDividerColorResource(int i) {
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    public void setTextColor(int i) {
        this.s = ColorStateList.valueOf(i);
        LIZJ();
    }

    public void setTextColorResource(int i) {
        this.s = getResources().getColorStateList(i);
        LIZJ();
    }

    public void setUnderlineColorResource(int i) {
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        invalidate();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f = savedState.a;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.LiveBeautySecLevelSlidingTab", "com_bytedance_android_live_effect_beauty_smallitem_LiveBeautySecLevelSlidingTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i, boolean z) {
        Pair<Integer, Integer> pair;
        int childCount = this.d.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            View childAt = this.d.getChildAt(i);
            childAt.setSelected(z);
            Object tag = childAt.getTag();
            if (tag instanceof C0X0Y) {
                C0X0Y c0x0y = (C0X0Y) tag;
                if (z) {
                    String str = this.x.get(i);
                    if (!TextUtils.isEmpty(str)) {
                        View view = c0x0y.LIZJ;
                        if (view instanceof SimpleDraweeView) {
                            view.setVisibility(0);
                            ImageLoader.LJIILL((SimpleDraweeView) c0x0y.LIZJ, str);
                        }
                    }
                    if (!TextUtils.isEmpty(this.z.get(i))) {
                        c0x0y.LIZ.setTextColor(C1621630sBy.LJFF(this.z.get(i), this.h));
                    }
                } else {
                    String str2 = this.y.get(i);
                    if (!TextUtils.isEmpty(str2)) {
                        View view2 = c0x0y.LIZJ;
                        if (view2 instanceof SimpleDraweeView) {
                            view2.setVisibility(0);
                            ImageLoader.LJIILL((SimpleDraweeView) c0x0y.LIZJ, str2);
                        }
                    }
                    c0x0y.LIZ.setTextColor(this.s);
                }
                if (this.C == 1) {
                    if (z) {
                        c0x0y.LIZ.setTypeface(Typeface.DEFAULT_BOLD);
                        return;
                    } else {
                        c0x0y.LIZ.setTypeface(Typeface.DEFAULT);
                        return;
                    }
                }
                return;
            }
            if (!(childAt instanceof ImageButton) || (pair = this.w.get(i)) == null) {
                return;
            }
            if (z) {
                ((ImageView) childAt).setImageResource(pair.second.intValue());
            } else {
                ((ImageView) childAt).setImageResource(pair.first.intValue());
            }
        }
    }

    public LiveBeautySecLevelSlidingTab(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.h = 16737894;
        this.i = 436207616;
        this.j = 436207616;
        this.l = true;
        this.f5771m = 52;
        this.n = 8;
        this.o = 2;
        this.p = 12;
        this.q = 24;
        this.r = 12;
        this.s = ColorStateList.valueOf(16737894);
        this.f5772t = 1;
        this.u = com.ss.android.ugc.aweme.R.drawable.__res_0x7f086708;
        this.w = new SparseArray<>();
        this.x = new SparseArray<>();
        this.y = new SparseArray<>();
        this.z = new SparseArray<>();
        this.A = new ArrayList();
        this.C = 0;
        setFillViewport(true);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f5771m = (int) TypedValue.applyDimension(1, this.f5771m, displayMetrics);
        this.n = (int) TypedValue.applyDimension(1, this.n, displayMetrics);
        this.o = (int) TypedValue.applyDimension(1, this.o, displayMetrics);
        this.p = (int) TypedValue.applyDimension(1, this.p, displayMetrics);
        this.q = (int) TypedValue.applyDimension(1, this.q, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1, displayMetrics);
        this.r = (int) TypedValue.applyDimension(1, this.r, displayMetrics);
        this.g = (int) TypedValue.applyDimension(1, this.g, displayMetrics);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.r);
        this.s = typedArrayObtainStyledAttributes.getColorStateList(1);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f040e67, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e68, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e69, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6a, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6b, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6c, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6d, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6e, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e6f, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e70, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e71, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e72, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e74, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e75, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e76, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e77, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e78, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e79, com.ss.android.ugc.aweme.R.attr.__res_0x7f040e7a});
        this.h = typedArrayObtainStyledAttributes2.getColor(6, this.h);
        this.i = typedArrayObtainStyledAttributes2.getColor(17, this.i);
        this.j = typedArrayObtainStyledAttributes2.getColor(2, this.j);
        this.n = typedArrayObtainStyledAttributes2.getDimensionPixelSize(7, this.n);
        this.o = typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, this.o);
        this.p = typedArrayObtainStyledAttributes2.getDimensionPixelSize(3, this.p);
        this.q = typedArrayObtainStyledAttributes2.getDimensionPixelSize(10, this.q);
        this.u = typedArrayObtainStyledAttributes2.getResourceId(0, this.u);
        this.k = typedArrayObtainStyledAttributes2.getBoolean(12, this.k);
        this.f5771m = typedArrayObtainStyledAttributes2.getDimensionPixelSize(11, this.f5771m);
        this.l = typedArrayObtainStyledAttributes2.getBoolean(13, this.l);
        this.r = typedArrayObtainStyledAttributes2.getDimensionPixelSize(15, this.r);
        this.s = typedArrayObtainStyledAttributes2.getColorStateList(14);
        this.g = typedArrayObtainStyledAttributes2.getDimensionPixelSize(9, this.g);
        typedArrayObtainStyledAttributes2.getDimensionPixelSize(8, 0);
        this.f5772t = typedArrayObtainStyledAttributes2.getInt(16, 1);
        typedArrayObtainStyledAttributes2.recycle();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(iApplyDimension);
        this.a = new LinearLayout.LayoutParams(-2, -1);
        this.b = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.v == null) {
            this.v = getResources().getConfiguration().locale;
        }
        if (this.s == null) {
            this.s = ColorStateList.valueOf(16737894);
        }
    }
}

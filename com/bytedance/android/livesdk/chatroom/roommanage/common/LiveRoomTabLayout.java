package com.bytedance.android.livesdk.chatroom.roommanage.common;

import X.C0XNL;
import X.C839670Wq2;
import X.C839690Wq4;
import Y.ACListenerS8S0101000_3;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.textview.TextDrawable;
import com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class LiveRoomTabLayout extends LinearLayout {
    public final LinearLayout a;
    public ViewPager b;
    public final LayoutInflater c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public float i;
    public final int j;
    public final int k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f6327m;
    public final Rect n;
    public final RectF o;
    public final TextDrawable[] p;
    public final LinearLayout.LayoutParams q;
    public final LinearLayout.LayoutParams r;
    public final C839670Wq2 s;

    /* renamed from: t, reason: collision with root package name */
    public OnCategoryTabListener f6328t;

    /* loaded from: classes34.dex */
    public interface OnCategoryTabListener {
        void onCurrentTabClick(int i);

        void onOtherTabClick(int i);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.h;
        return savedState;
    }

    public final void LIZJ() {
        C839690Wq4 c839690Wq4;
        for (int i = 0; i < this.d; i++) {
            View childAt = this.a.getChildAt(i);
            if (childAt != null && (c839690Wq4 = (C839690Wq4) childAt.getTag()) != null) {
                c839690Wq4.LIZ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0623b6));
            }
        }
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        return Math.max(0, getChildAt(0).getWidth() - (((getWidth() - getPaddingLeft()) - getPaddingRight()) - this.a.getPaddingRight()));
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.0X3a
            @Override // android.os.Parcelable.Creator
            public final LiveRoomTabLayout.SavedState[] newArray(int i) {
                return new LiveRoomTabLayout.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LiveRoomTabLayout.SavedState createFromParcel(Parcel parcel) {
                return new LiveRoomTabLayout.SavedState(parcel);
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

    public void setOnTabClickListener(OnCategoryTabListener onCategoryTabListener) {
        this.f6328t = onCategoryTabListener;
    }

    public static TextView LIZ(View view) {
        C839690Wq4 c839690Wq4;
        if (view == null || !(view.getTag() instanceof C839690Wq4) || (c839690Wq4 = (C839690Wq4) view.getTag()) == null) {
            return null;
        }
        return c839690Wq4.LIZ;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.h = savedState.a;
        requestLayout();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.g = (int) motionEvent.getX();
        }
        if (2 == motionEvent.getAction() && this.g == 0) {
            this.g = (int) motionEvent.getX();
        }
        if (1 == motionEvent.getAction()) {
            motionEvent.getX();
            this.g = 0;
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.com.LiveRoomTabLayout", "com_bytedance_android_livesdk_chatroom_roommanage_common_LiveRoomTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        int i2;
        if (this.d == 0) {
            return;
        }
        if (this.e && i != this.b.getCurrentItem()) {
            return;
        }
        Rect rect = this.f6327m;
        View childAt = this.a.getChildAt(this.h);
        TextView textViewLIZ = LIZ(childAt);
        if (textViewLIZ != null) {
            float left = childAt.getLeft() + textViewLIZ.getLeft();
            float width = textViewLIZ.getWidth() + left;
            if (this.i > 0.0f && (i2 = this.h) < this.d - 1) {
                View childAt2 = this.a.getChildAt(i2 + 1);
                TextView textViewLIZ2 = LIZ(childAt2);
                if (textViewLIZ2 != null) {
                    float left2 = childAt2.getLeft() + textViewLIZ2.getLeft();
                    float f = this.i;
                    float f2 = 1.0f - f;
                    left = (left * f2) + (left2 * f);
                    width = ((textViewLIZ2.getWidth() + left2) * f) + (f2 * width);
                    rect.set(((int) left) + getPaddingLeft(), getPaddingTop() + childAt.getTop() + textViewLIZ.getTop(), ((int) width) + getPaddingLeft(), getPaddingTop() + childAt.getTop() + textViewLIZ.getTop() + textViewLIZ.getHeight());
                }
            } else {
                rect.set(((int) left) + getPaddingLeft(), getPaddingTop() + childAt.getTop() + textViewLIZ.getTop(), ((int) width) + getPaddingLeft(), getPaddingTop() + childAt.getTop() + textViewLIZ.getTop() + textViewLIZ.getHeight());
            }
        }
        int width2 = this.f;
        if (this.f6327m.left < getScrollX() + this.j) {
            width2 = this.f6327m.left;
        } else if (this.f6327m.right > (getScrollX() + (getWidth() - this.a.getPaddingRight())) - this.j) {
            width2 = this.f6327m.right - (getWidth() - this.a.getPaddingRight());
        }
        if (width2 != this.f) {
            scrollTo(width2, 0);
            this.f = width2;
        }
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null) {
            return;
        }
        this.b = viewPager;
        if (viewPager.getAdapter() != null) {
            viewPager.setOnPageChangeListener(this.s);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            ViewPager viewPager2 = this.b;
            if (viewPager2 != null && viewPager2.getAdapter() != null) {
                int count = this.b.getAdapter().getCount();
                this.d = count;
                if (count == 2) {
                    this.a.setWeightSum(1.0f);
                } else if (count == 3) {
                    this.a.setWeightSum(1.5f);
                }
                PagerAdapter adapter = this.b.getAdapter();
                for (int i = 0; i < this.d; i++) {
                    CharSequence pageTitle = adapter.getPageTitle(i);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.c, R.layout.__res_0x7f0d3f24, this, false);
                    C839690Wq4 c839690Wq4 = new C839690Wq4();
                    c839690Wq4.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v02);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c839690Wq4);
                    TextView textView = c839690Wq4.LIZ;
                    textView.setText(pageTitle);
                    textView.setGravity(17);
                    textView.setSingleLine();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setFocusable(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS8S0101000_3(this, i, 0));
                    if (i == 0) {
                        this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, this.q);
                    } else {
                        this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, this.r);
                    }
                }
                LIZJ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Wq3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                        LiveRoomTabLayout liveRoomTabLayout = this.a;
                        liveRoomTabLayout.h = liveRoomTabLayout.b.getCurrentItem();
                        LiveRoomTabLayout liveRoomTabLayout2 = this.a;
                        liveRoomTabLayout2.LIZIZ(liveRoomTabLayout2.h);
                    }
                });
                return;
            }
            return;
        }
        throw new IllegalStateException("ViewPager does not have adapter instance.");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        View childAt;
        TextView textViewLIZ;
        super.draw(canvas);
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            int i3 = this.h;
            if (i2 >= i3 - 1 && i2 <= i3 + 1 && (textViewLIZ = LIZ((childAt = this.a.getChildAt(i2)))) != null) {
                TextDrawable textDrawable = this.p[(i2 - this.h) + 1];
                int iSave = canvas.save();
                canvas.clipRect(this.f6327m);
                float fApplyDimension = TypedValue.applyDimension(0, textViewLIZ.getTextSize(), textDrawable.LIZ.getDisplayMetrics());
                if (fApplyDimension != textDrawable.LIZIZ.getTextSize()) {
                    textDrawable.LIZIZ.setTextSize(fApplyDimension);
                    textDrawable.LIZ();
                }
                textDrawable.LIZIZ(textViewLIZ.getTypeface());
                CharSequence text = textViewLIZ.getText();
                if (text == null) {
                    text = "";
                }
                textDrawable.LJI = text;
                textDrawable.LIZ();
                textDrawable.LJ = ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0623b6));
                int colorForState = textDrawable.LJ.getColorForState(textDrawable.getState(), -1);
                if (textDrawable.LIZIZ.getColor() != colorForState) {
                    textDrawable.LIZIZ.setColor(colorForState);
                }
                int left = childAt.getLeft() + textViewLIZ.getLeft() + ((textViewLIZ.getWidth() - textDrawable.getIntrinsicWidth()) / 2) + getPaddingLeft();
                int top = childAt.getTop() + textViewLIZ.getTop() + ((textViewLIZ.getHeight() - textDrawable.getIntrinsicHeight()) / 2) + getPaddingTop();
                this.n.set(left, top, textDrawable.getIntrinsicWidth() + left, textDrawable.getIntrinsicHeight() + top);
                textDrawable.setBounds(this.n);
                textDrawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        canvas.translate(getScrollX(), 0.0f);
        canvas.restoreToCount(iSave2);
        LinearLayout linearLayout = this.a;
        if (linearLayout != null && linearLayout.getChildCount() > 0 && this.a.getChildAt(this.h) != null) {
            View childAt2 = this.a.getChildAt(this.h);
            float left2 = childAt2.getLeft();
            float right = childAt2.getRight();
            if (this.i > 0.0f && (i = this.h) < this.d - 1) {
                View childAt3 = this.a.getChildAt(i + 1);
                float left3 = childAt3.getLeft();
                float right2 = childAt3.getRight();
                float f = this.i;
                float f2 = 1.0f - f;
                left2 = (left2 * f2) + (left3 * f);
                right = (right2 * f) + (f2 * right);
            }
            float fWidth = ((right - left2) - this.n.width()) / 2.0f;
            this.o.set(left2 + fWidth, getHeight(), right - fWidth, getHeight() - UIUtils.dip2Px(getContext(), 2.0f));
            canvas.drawRoundRect(this.o, UIUtils.dip2Px(getContext(), 1.0f), UIUtils.dip2Px(getContext(), 1.0f), this.l);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        System.currentTimeMillis();
        super.onMeasure(i, i2);
        Logger.debug();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Wq2] */
    public LiveRoomTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i = 0;
        this.j = 10;
        this.f6327m = new Rect();
        this.n = new Rect();
        this.o = new RectF();
        this.p = new TextDrawable[3];
        this.s = new ViewPager.OnPageChangeListener() { // from class: X.0Wq2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
                if (i2 == 0) {
                    LiveRoomTabLayout liveRoomTabLayout = this.a;
                    liveRoomTabLayout.e = false;
                    if (liveRoomTabLayout.b.getCurrentItem() == 0) {
                        this.a.scrollTo(0, 0);
                        return;
                    }
                    int currentItem = this.a.b.getCurrentItem();
                    LiveRoomTabLayout liveRoomTabLayout2 = this.a;
                    if (currentItem == liveRoomTabLayout2.d - 1) {
                        liveRoomTabLayout2.scrollTo(liveRoomTabLayout2.getScrollRange(), 0);
                    } else {
                        liveRoomTabLayout2.LIZIZ(liveRoomTabLayout2.b.getCurrentItem());
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
                LiveRoomTabLayout liveRoomTabLayout = this.a;
                liveRoomTabLayout.h = i2;
                liveRoomTabLayout.i = f;
                LinearLayout linearLayout = liveRoomTabLayout.a;
                if (linearLayout != null && linearLayout.getChildCount() > i2) {
                    this.a.LIZIZ(i2);
                    this.a.invalidate();
                }
            }
        };
        this.c = LayoutInflater.from(context);
        setWillNotDraw(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        addView(linearLayout);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.j = (int) TypedValue.applyDimension(1, 10, displayMetrics);
        this.k = (int) TypedValue.applyDimension(1, this.k, displayMetrics);
        Paint paint = new Paint();
        this.l = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        this.q = layoutParams;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        this.r = layoutParams2;
        layoutParams.weight = 0.5f;
        layoutParams2.weight = 0.5f;
        while (true) {
            TextDrawable[] textDrawableArr = this.p;
            if (i < textDrawableArr.length) {
                textDrawableArr[i] = new TextDrawable(getContext());
                i++;
            } else {
                this.l.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0623b6));
                LIZJ();
                invalidate();
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        System.currentTimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        Logger.debug();
    }
}

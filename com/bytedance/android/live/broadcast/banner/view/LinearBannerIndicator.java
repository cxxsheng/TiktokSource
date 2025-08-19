package com.bytedance.android.live.broadcast.banner.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LinearBannerIndicator extends LinearLayout {
    public final Context a;
    public final Drawable b;
    public final Drawable c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public final int i;
    public int j;

    public final int getSize() {
        return getChildCount();
    }

    public final void setSelectedHeight(int i) {
        this.e = i;
    }

    public final void setSelectedWidth(int i) {
        this.d = i;
    }

    public final void setUnSelectedHeight(int i) {
        this.g = i;
    }

    public final void setUnSelectedWidth(int i) {
        this.f = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ban.v.LinearBannerIndicator", "com_bytedance_android_live_broadcast_banner_view_LinearBannerIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectPosition(int i) {
        int childCount = getChildCount();
        if (i >= 0 && i < childCount) {
            View childAt = getChildAt(this.j);
            if (childAt != null) {
                UIUtils.updateLayout(childAt, this.f, this.g);
                childAt.setBackgroundDrawable(this.c);
            }
            this.j = i;
            View childAt2 = getChildAt(i);
            if (childAt2 != null) {
                UIUtils.updateLayout(childAt2, this.d, this.e);
                childAt2.setBackgroundDrawable(this.b);
            }
        }
    }

    public final void setData(int i) {
        LinearLayout.LayoutParams layoutParams;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (i <= 1) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        int i2 = 0;
        do {
            View view = new View(this.a);
            if (i2 == 0) {
                this.j = 0;
                view.setBackgroundDrawable(this.b);
                layoutParams = new LinearLayout.LayoutParams(this.d, this.e);
            } else {
                view.setBackgroundDrawable(this.c);
                layoutParams = new LinearLayout.LayoutParams(this.f, this.g);
            }
            layoutParams.leftMargin = this.h;
            layoutParams.rightMargin = this.i;
            addView(view, layoutParams);
            i2++;
        } while (i2 < i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearBannerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e90, R.attr.__res_0x7f040e91, R.attr.__res_0x7f040e92, R.attr.__res_0x7f040e93, R.attr.__res_0x7f040e94, R.attr.__res_0x7f040e95});
            if (typedArrayObtainStyledAttributes != null) {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
                this.b = drawable == null ? typedArrayObtainStyledAttributes.getResources().getDrawable(R.drawable.__res_0x7f0870b2) : drawable;
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
                this.c = drawable2 == null ? typedArrayObtainStyledAttributes.getResources().getDrawable(R.drawable.__res_0x7f0870b3) : drawable2;
                this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, iDip2Px);
                this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, iDip2Px);
                this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, iDip2Px);
                this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, iDip2Px);
                typedArrayObtainStyledAttributes.recycle();
            }
        } else {
            this.b = getResources().getDrawable(R.drawable.__res_0x7f0870b2);
            this.c = getResources().getDrawable(R.drawable.__res_0x7f0870b3);
        }
        this.h = (int) UIUtils.dip2Px(context, 2.0f);
        this.i = (int) UIUtils.dip2Px(context, 2.0f);
    }
}

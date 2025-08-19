package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class MusicControlItem extends LinearLayout {
    public View a;
    public final boolean b;
    public View c;
    public TextView d;

    public final View getIconView() {
        return this.c;
    }

    public final TextView getTitleView() {
        return this.d;
    }

    public final void setIconView(View view) {
        this.c = view;
    }

    public final void setTitleView(TextView textView) {
        this.d = textView;
    }

    public final void setIconDrawable(Drawable iconDrawable) {
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
        View view = this.a;
        if (view != null) {
            view.setBackground(iconDrawable);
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
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.MusicControlItem", "com_bytedance_android_live_soloktv_view_MusicControlItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MusicControlItem(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        boolean z = false;
        if (context != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040792});
            if (typedArrayObtainStyledAttributes != null) {
                z = typedArrayObtainStyledAttributes.getBoolean(0, false);
            }
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        this.b = z;
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        setOrientation(1);
    }

    public final void LIZ(Drawable iconDrawable, String title) {
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
        Intrinsics.checkNotNullParameter(title, "title");
        if (this.c == null) {
            View view = new View(getContext());
            this.c = view;
            this.a = view;
            if (this.b) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(34), UtilityKotlinExtentionsKt.LJIIJ(34)));
                KtvUtilsKt.LIZ(UtilityKotlinExtentionsKt.LJIIJ(34), view);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(32), UtilityKotlinExtentionsKt.LJIIJ(32)));
            }
            addView(view);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setBackground(iconDrawable);
        }
        if (this.d == null) {
            TextView textView = new TextView(getContext());
            this.d = textView;
            textView.setLines(1);
            textView.setMaxLines(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            if (this.b) {
                textView.setTextSize(2, 12.0f);
            } else {
                textView.setTextSize(1, 12.0f);
            }
            textView.setGravity(17);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#5dffffff"));
            addView(textView);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(title);
        }
    }
}

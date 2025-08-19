package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C2199608cp;
import X.C826900WPd;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GameDetailCommonButton extends ConstraintLayout {
    public TextView a;
    public final ProcessView b;

    public final TextView getTvDes() {
        return this.a;
    }

    public final void E1() {
        TextPaint paint;
        TextView textView = this.a;
        if (textView != null && (paint = textView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }

    public final void setTvDes(TextView textView) {
        this.a = textView;
    }

    private final void setBackGround(Drawable drawable) {
        if (drawable != null) {
            setBackground(drawable);
        }
    }

    private final void setButtonText(String str) {
        TextView textView;
        if (str != null && (textView = this.a) != null) {
            textView.setText(str);
        }
    }

    private final void setButtonTextColor(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            TextView textView = this.a;
            if (textView != null) {
                textView.setTextColor(iIntValue);
            }
        }
    }

    private final void setButtonTextSizeSp(Float f) {
        if (f != null) {
            float fFloatValue = f.floatValue();
            TextView textView = this.a;
            if (textView != null) {
                textView.setTextSize(2, fFloatValue);
            }
        }
    }

    public final void setStrokeWidth(float f) {
        ProcessView processView = this.b;
        if (processView != null) {
            processView.setStrokeWidth(C826900WPd.LIZIZ(f));
        }
    }

    private final void setButtonTextPadding(Rect rect) {
        TextView textView;
        if (rect != null && (textView = this.a) != null) {
            textView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    private final void setButtonTextTypeface(int i) {
        TextView textView = this.a;
        if (textView != null) {
            textView.setTypeface(Typeface.defaultFromStyle(i));
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            C2199608cp.LIZ(LivePhotoEditExperiments.DEFAULT, textView2);
        }
    }

    private final void setProcessViewColor(CommonButtonConfig commonButtonConfig) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer processViewColor = commonButtonConfig.getProcessViewColor(context);
        if (processViewColor != null) {
            int iIntValue = processViewColor.intValue();
            ProcessView processView = this.b;
            if (processView != null) {
                processView.setColor(iIntValue);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.GameDetailCommonButton", "com_bytedance_android_gamecp_business_gamedetail_view_GameDetailCommonButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(CommonButtonConfig btnUIStyle) {
        Intrinsics.checkNotNullParameter(btnUIStyle, "btnUIStyle");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setButtonText(btnUIStyle.getButtonText(context));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        setButtonTextColor(btnUIStyle.getButtonTextColor(context2));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        setButtonTextPadding(btnUIStyle.getButtonTextPadding(context3));
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        setButtonTextSizeSp(Float.valueOf(btnUIStyle.getButtonTextSizeSp(context4)));
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        setButtonTextTypeface(btnUIStyle.getButtonTextTypeface(context5));
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        setBackGround(btnUIStyle.getBackgroundDrawable(context6));
        setProcessViewColor(btnUIStyle);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameDetailCommonButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailCommonButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d1408, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        this.b = (ProcessView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.urm);
        setStrokeWidth(2.0f);
    }
}

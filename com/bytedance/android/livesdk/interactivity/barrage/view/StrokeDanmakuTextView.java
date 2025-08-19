package com.bytedance.android.livesdk.interactivity.barrage.view;

import X.C0XNL;
import X.C818160VwR;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class StrokeDanmakuTextView extends AppCompatTextView {
    public AppCompatTextView a;
    public float b;
    public int c;
    public boolean d;
    public boolean e;
    public final Boolean f;

    public final Boolean getBugfixEnable() {
        return this.f;
    }

    public AppCompatTextView getOutlineTextView() {
        return this.a;
    }

    public final void init() {
        TextPaint paint;
        if (this.b > 0.0f) {
            this.d = true;
            AppCompatTextView outlineTextView = getOutlineTextView();
            if (outlineTextView != null && (paint = outlineTextView.getPaint()) != null) {
                paint.setStrokeWidth(this.b);
                paint.setStyle(Paint.Style.STROKE);
            }
            AppCompatTextView outlineTextView2 = getOutlineTextView();
            if (outlineTextView2 != null) {
                outlineTextView2.setTextColor(this.c);
            }
            AppCompatTextView outlineTextView3 = getOutlineTextView();
            if (outlineTextView3 != null) {
                outlineTextView3.setGravity(getGravity());
                return;
            }
            return;
        }
        this.d = false;
    }

    public void setOutlineTextView(AppCompatTextView appCompatTextView) {
        this.a = appCompatTextView;
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            outlineTextView.setTypeface(typeface);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        AppCompatTextView outlineTextView;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d && (outlineTextView = getOutlineTextView()) != null) {
            outlineTextView.draw(canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            outlineTextView.setTextSize(1, f);
        }
        this.e = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.v.StrokeDanmakuTextView", "com_bytedance_android_livesdk_interactivity_barrage_view_StrokeDanmakuTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(params);
            }
        } else {
            super.setLayoutParams(params);
        }
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(outlineTextView, params);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StrokeDanmakuTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            outlineTextView.setTextSize(i, f);
        }
        this.e = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        super.setTypeface(typeface, i);
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            outlineTextView.setTypeface(typeface, i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        AppCompatTextView outlineTextView;
        CharSequence text;
        AppCompatTextView outlineTextView2;
        super.onMeasure(i, i2);
        if (this.d) {
            AppCompatTextView outlineTextView3 = getOutlineTextView();
            if (outlineTextView3 != null) {
                text = outlineTextView3.getText();
            } else {
                text = null;
            }
            if (!Intrinsics.areEqual(text, getText())) {
                AppCompatTextView outlineTextView4 = getOutlineTextView();
                if (outlineTextView4 != null) {
                    outlineTextView4.setText(getText());
                }
                if (this.f.booleanValue() && (outlineTextView2 = getOutlineTextView()) != null) {
                    outlineTextView2.forceLayout();
                }
                postInvalidate();
                AppCompatTextView outlineTextView5 = getOutlineTextView();
                if (outlineTextView5 != null) {
                    outlineTextView5.measure(i, i2);
                    return;
                }
                return;
            }
        }
        if (!this.e || (outlineTextView = getOutlineTextView()) == null) {
            return;
        }
        outlineTextView.measure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrokeDanmakuTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new SettingKey<Boolean>() { // from class: X.0454
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d15, R.attr.__res_0x7f040d16, R.attr.__res_0x7f040ead, R.attr.__res_0x7f040eae}, 0, 0);
            if (typedArrayObtainStyledAttributes == null) {
                return;
            }
            this.b = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
            this.c = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0623a8));
        }
        setOutlineTextView(new AppCompatTextView(context, attributeSet, 0));
        init();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        AppCompatTextView outlineTextView = getOutlineTextView();
        if (outlineTextView != null) {
            outlineTextView.setPadding(i, i2, i3, i4);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AppCompatTextView outlineTextView;
        super.onLayout(z, i, i2, i3, i4);
        if (this.d && (outlineTextView = getOutlineTextView()) != null) {
            outlineTextView.layout(i, i2, i3, i4);
        }
    }
}

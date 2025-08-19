package com.bytedance.android.live.recharge.platform.core.ui;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DiamondFitTextView extends LiveTextView {
    public float c;
    public float d;
    public int e;
    public String f;
    public String g;

    private final int getAvailableWidth() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup.getWidth() == 0) {
            return 0;
        }
        int childCount = viewGroup.getChildCount();
        int width = 0;
        for (int i = 0; i < childCount; i++) {
            if (viewGroup.getChildAt(i) != this) {
                width += viewGroup.getChildAt(i).getWidth();
            }
        }
        return (viewGroup.getWidth() - width) - 20;
    }

    public final void setDesTextSize(float f) {
        this.d = f;
    }

    public final void LJIJJLI(String str) {
        if (str != null && str.length() > 5) {
            this.c = C1621630sBy.LIZJ(15.0f);
        }
        setTextSize(0, this.c);
        LJIL(str, this.d, false);
    }

    @Override // com.bytedance.android.live.core.widget.LiveTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.pla.co.ui.DiamondFitTextView", "com_bytedance_android_live_recharge_platform_core_ui_DiamondFitTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiamondFitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        new TextPaint();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e81});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, C1621630sBy.LIZJ(13.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        new TextPaint().set((Paint) getPaint());
        this.c = getTextSize();
    }

    public final void LJIL(String str, float f, boolean z) {
        if (!TextUtils.isEmpty(str) && f != 0.0f) {
            if (z) {
                LJIJJLI(str);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(this.g);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) f);
            Intrinsics.checkNotNull(str);
            int length = str.length();
            int length2 = str.length();
            String str2 = this.g;
            Intrinsics.checkNotNull(str2);
            spannableStringBuilder.setSpan(absoluteSizeSpan, length, length2 + str2.length(), 33);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C1621630sBy.LJ(this.e));
            int length3 = str.length();
            int length4 = str.length();
            String str3 = this.g;
            Intrinsics.checkNotNull(str3);
            spannableStringBuilder.setSpan(foregroundColorSpan, length3, length4 + str3.length(), 33);
            setText(spannableStringBuilder);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != i3) {
            getParent();
            LJIJJLI(this.f);
        }
    }
}

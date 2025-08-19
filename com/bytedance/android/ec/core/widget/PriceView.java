package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import X.C321050CbU;
import Y.AObjectS0S0000001_7;
import Y.AObjectS0S0010000_7;
import Y.AObjectS11S0100001_7;
import Y.AObjectS1S0001000_7;
import Y.AObjectS20S1000000_7;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class PriceView extends com.bytedance.android.ec.core.widget.price.PriceView {
    public boolean isPriceBold;
    public Boolean isPriceViewRefactor;
    public boolean isYangBold;
    public String mCustomPrefix4ContentDescription;
    public Paint mDeleteLinePaint;
    public float mDeleteLineWidth;
    public String mExtraText;
    public int mExtraTextColor;
    public float mExtraTextSize;
    public boolean mHideYang;
    public String mMaxPriceDecimalText;
    public String mMaxPriceIntegerText;
    public float mMaxWidth;
    public boolean mNeedPriceBorder;
    public Paint mPrefixPaint;
    public float mPrefixSpaceSize;
    public String mPrefixText;
    public float mPrefixTextSize;
    public Paint mPriceDecimalPaint;
    public String mPriceDecimalText;
    public float mPriceDecimalTextSize;
    public Paint mPriceExtraPaint;
    public Paint mPriceIntegerPaint;
    public String mPriceIntegerText;
    public int mPriceTextColor;
    public float mPriceTextSize;
    public boolean mShowDeleteLine;
    public float mSpaceSize;
    public boolean mThinDecimal;
    public Paint mYangPaint;
    public String mYangText;
    public float mYangTextSize;
    public float mYangWidth;

    public boolean com_bytedance_android_ec_core_widget_PriceView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public String getExtraText() {
        return this.mExtraText;
    }

    public String getMaxPriceDecimalText() {
        return this.mMaxPriceDecimalText;
    }

    public String getMaxPriceIntegerText() {
        return this.mMaxPriceIntegerText;
    }

    public String getPrefixText() {
        return this.mPrefixText;
    }

    public String getPriceDecimalText() {
        return this.mPriceDecimalText;
    }

    public String getPriceIntegerText() {
        return this.mPriceIntegerText;
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView
    public boolean enablePriceFeature() {
        if (this.isPriceViewRefactor == null) {
            this.isPriceViewRefactor = Boolean.valueOf(ECSettingKeys.getPRICE_VIEW_REFACTOR());
        }
        return this.isPriceViewRefactor.booleanValue();
    }

    private void measureYangIcon() {
        if (!TextUtils.isEmpty(this.mYangText)) {
            Rect rect = new Rect();
            Paint paint = this.mYangPaint;
            String str = this.mYangText;
            paint.getTextBounds(str, 0, str.length(), rect);
            this.mYangWidth = rect.width();
        }
    }

    private float getCalculateViewWidth() {
        float fMeasureText;
        float fMeasureText2;
        float f;
        float fMeasureText3 = 0.0f;
        if (!TextUtils.isEmpty(this.mPriceIntegerText)) {
            fMeasureText = this.mPriceIntegerPaint.measureText(this.mPriceIntegerText);
            if (!TextUtils.isEmpty(this.mPriceDecimalText)) {
                fMeasureText += this.mPriceDecimalPaint.measureText(this.mPriceDecimalText);
            }
            if (!TextUtils.isEmpty(this.mMaxPriceIntegerText)) {
                fMeasureText += this.mPriceIntegerPaint.measureText(this.mMaxPriceIntegerText);
                if (!TextUtils.isEmpty(this.mMaxPriceDecimalText)) {
                    fMeasureText += this.mPriceDecimalPaint.measureText(this.mMaxPriceDecimalText);
                }
            }
        } else {
            fMeasureText = 0.0f;
        }
        if (!TextUtils.isEmpty(this.mPrefixText)) {
            fMeasureText2 = this.mPrefixPaint.measureText(this.mPrefixText) + this.mPrefixSpaceSize;
        } else {
            fMeasureText2 = 0.0f;
        }
        if (!this.mHideYang) {
            f = this.mYangWidth + this.mSpaceSize;
        } else {
            f = 0.0f;
        }
        if (!TextUtils.isEmpty(this.mExtraText)) {
            fMeasureText3 = this.mPriceExtraPaint.measureText(this.mExtraText);
        }
        return fMeasureText2 + f + fMeasureText + fMeasureText3 + getPaddingRight() + getPaddingLeft() + 0.5f;
    }

    public String generateContentDescription() {
        int i;
        if (TextUtils.isEmpty(this.mPriceIntegerText)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(this.mCustomPrefix4ContentDescription)) {
            Context context = getContext();
            if (this.mShowDeleteLine) {
                i = R.string.__res_0x7f1182d3;
            } else {
                i = R.string.__res_0x7f118277;
            }
            sb.append(context.getString(i));
        } else {
            sb.append(this.mCustomPrefix4ContentDescription);
        }
        sb.append(this.mPriceIntegerText);
        if (!TextUtils.isEmpty(this.mPriceDecimalText)) {
            sb.append(this.mPriceDecimalText);
        }
        if (!TextUtils.isEmpty(this.mMaxPriceIntegerText)) {
            sb.append(this.mMaxPriceIntegerText.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "至"));
            if (!TextUtils.isEmpty(this.mMaxPriceDecimalText)) {
                sb.append(this.mMaxPriceDecimalText);
            }
        }
        sb.append(getContext().getString(R.string.__res_0x7f118276));
        if (!TextUtils.isEmpty(this.mExtraText)) {
            sb.append(this.mExtraText);
        }
        return sb.toString();
    }

    public void setExtraTextSize(float f) {
        this.mExtraTextSize = f;
    }

    public static /* synthetic */ Unit lambda$setMaxWidth$18(PriceBuilder priceBuilder) {
        priceBuilder.setAutoResize(true);
        return null;
    }

    public void setPrefixTextColor(int i) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS1S0001000_7(i, 1));
        }
    }

    public void setupCustomPrefix4ContentDescription(String str) {
        this.mCustomPrefix4ContentDescription = str;
        setContentDescription(generateContentDescription());
    }

    public void setDeleteLineWidth(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0000001_7(f, 0));
        } else {
            this.mDeleteLineWidth = f;
        }
    }

    public void setExtraText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS20S1000000_7(str, 1));
            return;
        }
        this.mExtraText = str;
        requestLayout();
        invalidate();
    }

    public void setExtraTextColor(int i) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS1S0001000_7(i, 0));
            return;
        }
        this.mExtraTextColor = i;
        this.mPriceExtraPaint.setColor(i);
        requestLayout();
        invalidate();
    }

    public void setHideYang(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0010000_7(z, 3));
            return;
        }
        this.mHideYang = z;
        invalidate();
        requestLayout();
    }

    public void setPrefixText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS20S1000000_7(str, 0));
            return;
        }
        this.mPrefixText = str;
        requestLayout();
        invalidate();
    }

    public void setShowDeleteLine(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0010000_7(z, 0));
            return;
        }
        this.mShowDeleteLine = z;
        invalidate();
        requestLayout();
    }

    public void setSpaceSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0000001_7(f, 1));
            return;
        }
        this.mSpaceSize = f;
        invalidate();
        requestLayout();
    }

    public void setYangTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS11S0100001_7(this, f, 1));
            return;
        }
        this.mYangTextSize = f;
        this.mYangPaint.setTextSize(f);
        requestLayout();
        invalidate();
    }

    private int calculateViewHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int defaultSize = TextView.getDefaultSize(getMinimumHeight(), i);
        if (mode == 1073741824) {
            return defaultSize;
        }
        float paddingBottom = this.mPriceTextSize + getPaddingBottom() + getPaddingTop() + 0.5f;
        if (defaultSize == 0) {
            return Math.round(paddingBottom);
        }
        return Math.round(Math.min(paddingBottom, defaultSize));
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, com.bytedance.android.ec.core.widget.IPriceView
    public void setMaxWidth(float f) {
        if (enablePriceFeature()) {
            if (f > 0.0f) {
                super.setMaxWidth(f);
            } else {
                super.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
            }
            updatePrice(new Function1() { // from class: X.0Dtq
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PriceView.lambda$setMaxWidth$18((PriceBuilder) obj);
                }
            });
            return;
        }
        this.mMaxWidth = f;
        requestLayout();
        invalidate();
    }

    public void setPriceBold(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0010000_7(z, 1));
            return;
        }
        this.isPriceBold = z;
        if (z) {
            this.mPriceIntegerPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        requestLayout();
        invalidate();
    }

    public void setPriceDecimalTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS11S0100001_7(this, f, 0));
            return;
        }
        this.mThinDecimal = true;
        this.mPriceDecimalTextSize = f;
        this.mPriceDecimalPaint.setTextSize(f);
        invalidate();
        requestLayout();
    }

    public void setPriceText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS20S1000000_7(str, 3));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mThinDecimal && str.contains(".")) {
            int iIndexOf = str.indexOf(".");
            this.mPriceIntegerText = str.substring(0, iIndexOf);
            this.mPriceDecimalText = str.substring(iIndexOf);
        } else {
            this.mPriceIntegerText = str;
            this.mPriceDecimalText = null;
        }
        requestLayout();
        invalidate();
    }

    public void setPriceTextColor(int i) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS1S0001000_7(i, 2));
            return;
        }
        this.mPriceTextColor = i;
        this.mYangPaint.setColor(i);
        this.mPriceIntegerPaint.setColor(this.mPriceTextColor);
        this.mPriceDecimalPaint.setColor(this.mPriceTextColor);
        this.mDeleteLinePaint.setColor(this.mPriceTextColor);
        invalidate();
        requestLayout();
    }

    public void setPriceTextSize(float f) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0000001_7(f, 2));
            return;
        }
        this.mPriceTextSize = f;
        this.mPriceIntegerPaint.setTextSize(f);
        if (this.mThinDecimal) {
            this.mPriceDecimalPaint.setTextSize(f * 0.8f);
        }
        requestLayout();
        invalidate();
    }

    public void setThinDecimal(final boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new Function1() { // from class: X.0Dtp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.a.lambda$setThinDecimal$10(z, (PriceBuilder) obj);
                }
            });
            return;
        }
        this.mThinDecimal = z;
        if (z) {
            this.mPriceDecimalTextSize = this.mPriceTextSize * 0.8f;
        } else {
            this.mPriceDecimalTextSize = this.mPriceTextSize;
        }
        this.mPriceDecimalPaint.setTextSize(this.mPriceDecimalTextSize);
        invalidate();
        requestLayout();
    }

    public void setYangBold(boolean z) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS0S0010000_7(z, 2));
            return;
        }
        this.isYangBold = z;
        if (z) {
            this.mYangPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        requestLayout();
        invalidate();
    }

    public void setMaxPriceText(String str) {
        if (enablePriceFeature()) {
            updatePrice(new AObjectS20S1000000_7(str, 2));
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (this.mThinDecimal && str.contains(".")) {
                int iIndexOf = str.indexOf(".");
                this.mMaxPriceIntegerText = str.substring(0, iIndexOf);
                this.mMaxPriceDecimalText = str.substring(iIndexOf);
            } else {
                this.mMaxPriceIntegerText = str;
                this.mMaxPriceDecimalText = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.mMaxPriceIntegerText);
            this.mMaxPriceIntegerText = StringBuilderCache.release(sb);
        } else {
            this.mMaxPriceIntegerText = null;
        }
        requestLayout();
        invalidate();
    }

    public PriceView(Context context) {
        super(context);
        this.mDeleteLinePaint = new Paint();
        this.mPriceTextColor = -364470;
        this.mHideYang = false;
        this.mPriceTextSize = UIUtils.sp2px(getContext(), 20.0f);
        this.mSpaceSize = UIUtils.dip2Px(getContext(), 5.0f);
        this.mDeleteLineWidth = UIUtils.sp2px(getContext(), 1.0f);
        this.mYangWidth = 0.0f;
        this.mPrefixSpaceSize = UIUtils.sp2px(getContext(), 2.0f);
        this.mExtraTextSize = UIUtils.sp2px(getContext(), 10.0f);
        this.mExtraTextColor = -364470;
        this.mMaxWidth = 0.0f;
        this.mNeedPriceBorder = false;
        this.isPriceViewRefactor = null;
        init(context, null);
    }

    private int calculateViewWidth(int i) {
        float f;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        float f2 = this.mPriceTextSize;
        if (this.mThinDecimal) {
            f = this.mPriceDecimalTextSize;
        } else {
            f = f2;
        }
        float f3 = this.mYangTextSize;
        float f4 = this.mPrefixTextSize;
        float f5 = this.mExtraTextSize;
        float textSize = this.mPriceIntegerPaint.getTextSize();
        float f6 = this.mPriceTextSize;
        if (textSize < f6) {
            this.mPriceIntegerPaint.setTextSize(f6);
        }
        if (this.mPriceDecimalPaint.getTextSize() < f) {
            this.mPriceDecimalPaint.setTextSize(f);
        }
        float textSize2 = this.mYangPaint.getTextSize();
        float f7 = this.mYangTextSize;
        if (textSize2 < f7) {
            this.mYangPaint.setTextSize(f7);
        }
        float textSize3 = this.mPrefixPaint.getTextSize();
        float f8 = this.mPrefixTextSize;
        if (textSize3 < f8) {
            this.mPrefixPaint.setTextSize(f8);
        }
        float textSize4 = this.mPriceExtraPaint.getTextSize();
        float f9 = this.mExtraTextSize;
        if (textSize4 < f9) {
            this.mPriceExtraPaint.setTextSize(f9);
        }
        float calculateViewWidth = getCalculateViewWidth();
        float f10 = this.mMaxWidth;
        if (f10 > 0.0f && calculateViewWidth > f10) {
            while (calculateViewWidth > this.mMaxWidth && f2 > 1.0f) {
                float f11 = f2 - 1.0f;
                if (f11 >= 0.0f) {
                    this.mPriceIntegerPaint.setTextSize(f11);
                    f2 = f11;
                }
                float f12 = f - 1.0f;
                if (f12 >= 0.0f) {
                    this.mPriceDecimalPaint.setTextSize(f12);
                    f = f12;
                }
                float f13 = f3 - 1.0f;
                if (f13 >= 0.0f) {
                    this.mYangPaint.setTextSize(f13);
                    f3 = f13;
                }
                float f14 = f4 - 1.0f;
                if (f14 >= 0.0f) {
                    this.mPrefixPaint.setTextSize(f14);
                    f4 = f14;
                }
                float f15 = f5 - 1.0f;
                if (f15 >= 0.0f) {
                    this.mPriceExtraPaint.setTextSize(f15);
                    f5 = f15;
                }
                calculateViewWidth = getCalculateViewWidth();
            }
        }
        if (size == 0) {
            return (int) calculateViewWidth;
        }
        return (int) Math.min(calculateViewWidth, size);
    }

    private void readAttr(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04014b, R.attr.__res_0x7f0405b7, R.attr.__res_0x7f0405b8, R.attr.__res_0x7f0405b9, R.attr.__res_0x7f040649, R.attr.__res_0x7f0408e0, R.attr.__res_0x7f040912, R.attr.__res_0x7f040945, R.attr.__res_0x7f040a0c, R.attr.__res_0x7f040a0d, R.attr.__res_0x7f040a0e, R.attr.__res_0x7f040a0f, R.attr.__res_0x7f040a10, R.attr.__res_0x7f040a18, R.attr.__res_0x7f040a19, R.attr.__res_0x7f040a1b, R.attr.__res_0x7f040a1c, R.attr.__res_0x7f040a1d, R.attr.__res_0x7f040a1f, R.attr.__res_0x7f040c3c, R.attr.__res_0x7f040c75, R.attr.__res_0x7f040d28, R.attr.__res_0x7f040dba, R.attr.__res_0x7f040f4c});
            this.mPriceIntegerText = typedArrayObtainStyledAttributes.getString(15);
            this.mPriceTextColor = typedArrayObtainStyledAttributes.getColor(16, -364470);
            this.mPriceTextSize = typedArrayObtainStyledAttributes.getDimension(17, this.mPriceTextSize);
            this.mPriceDecimalTextSize = typedArrayObtainStyledAttributes.getDimension(14, this.mPriceDecimalTextSize);
            this.mYangTextSize = typedArrayObtainStyledAttributes.getDimension(23, 0.0f);
            this.mHideYang = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.mSpaceSize = typedArrayObtainStyledAttributes.getDimension(20, this.mSpaceSize);
            this.isPriceBold = typedArrayObtainStyledAttributes.getBoolean(13, this.isPriceBold);
            this.mShowDeleteLine = typedArrayObtainStyledAttributes.getBoolean(19, this.mShowDeleteLine);
            this.mThinDecimal = typedArrayObtainStyledAttributes.getBoolean(22, false);
            this.mPrefixText = typedArrayObtainStyledAttributes.getString(9);
            this.mPrefixTextSize = typedArrayObtainStyledAttributes.getDimension(12, this.mPriceTextSize);
            this.mExtraText = typedArrayObtainStyledAttributes.getString(1);
            this.mExtraTextColor = typedArrayObtainStyledAttributes.getColor(2, -364470);
            this.mExtraTextSize = typedArrayObtainStyledAttributes.getDimension(3, this.mExtraTextSize);
            this.mMaxWidth = typedArrayObtainStyledAttributes.getDimension(18, this.mMaxWidth);
            this.mNeedPriceBorder = typedArrayObtainStyledAttributes.getBoolean(7, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f;
        float fMeasureText;
        super.draw(canvas);
        if (enablePriceFeature()) {
            return;
        }
        if (!TextUtils.isEmpty(this.mYangText) || !TextUtils.isEmpty(this.mPriceIntegerText)) {
            float height = getHeight();
            Paint.FontMetrics fontMetrics = this.mYangPaint.getFontMetrics();
            Paint.FontMetrics fontMetrics2 = this.mPriceIntegerPaint.getFontMetrics();
            if (this.mYangTextSize > this.mPriceTextSize) {
                float paddingTop = getPaddingTop();
                float f2 = fontMetrics.descent;
                f = (paddingTop + (((height + f2) - fontMetrics.ascent) / 2.0f)) - f2;
            } else {
                float paddingTop2 = getPaddingTop();
                float f3 = fontMetrics2.descent;
                f = (paddingTop2 + (((height + f3) - fontMetrics2.ascent) / 2.0f)) - f3;
            }
            float paddingLeft = getPaddingLeft();
            if (!TextUtils.isEmpty(this.mPrefixText)) {
                float fMeasureText2 = this.mPrefixPaint.measureText(this.mPrefixText);
                canvas.drawText(this.mPrefixText, paddingLeft, f - 2.0f, this.mPrefixPaint);
                paddingLeft += fMeasureText2 + this.mPrefixSpaceSize;
            }
            if (!this.mHideYang && !TextUtils.isEmpty(this.mYangText)) {
                canvas.drawText(this.mYangText, paddingLeft, f, this.mYangPaint);
                paddingLeft += this.mYangWidth + this.mSpaceSize;
            }
            if (!TextUtils.isEmpty(this.mPriceIntegerText)) {
                canvas.drawText(this.mPriceIntegerText, paddingLeft, f, this.mPriceIntegerPaint);
                float fMeasureText3 = this.mPriceIntegerPaint.measureText(this.mPriceIntegerText);
                if (!TextUtils.isEmpty(this.mPriceDecimalText)) {
                    fMeasureText = this.mPriceDecimalPaint.measureText(this.mPriceDecimalText);
                } else {
                    fMeasureText = 0.0f;
                }
                if (!TextUtils.isEmpty(this.mPriceDecimalText)) {
                    canvas.drawText(this.mPriceDecimalText, paddingLeft + fMeasureText3, f, this.mPriceDecimalPaint);
                }
                if (!TextUtils.isEmpty(this.mMaxPriceIntegerText)) {
                    float f4 = paddingLeft + fMeasureText + fMeasureText3;
                    canvas.drawText(this.mMaxPriceIntegerText, f4, f, this.mPriceIntegerPaint);
                    if (!TextUtils.isEmpty(this.mMaxPriceDecimalText)) {
                        canvas.drawText(this.mMaxPriceDecimalText, f4 + this.mPriceIntegerPaint.measureText(this.mMaxPriceIntegerText), f, this.mPriceDecimalPaint);
                    }
                } else if (!TextUtils.isEmpty(this.mExtraText)) {
                    canvas.drawText(this.mExtraText, paddingLeft + fMeasureText + fMeasureText3, f - 2.0f, this.mPriceExtraPaint);
                }
            }
            if (this.mShowDeleteLine) {
                this.mDeleteLinePaint.setColor(this.mPriceTextColor);
                this.mDeleteLinePaint.setStrokeWidth(this.mDeleteLineWidth);
                canvas.drawLine(3.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth(), getMeasuredHeight() / 2.0f, this.mDeleteLinePaint);
            }
        }
    }

    public static /* synthetic */ Unit lambda$setDeleteLineWidth$0(float f, PriceBuilder priceBuilder) {
        priceBuilder.setStrikeThroughThickness(f);
        return null;
    }

    public static /* synthetic */ Unit lambda$setExtraText$16(String str, PriceBuilder priceBuilder) {
        priceBuilder.setSuffixText(str);
        return null;
    }

    public static /* synthetic */ Unit lambda$setExtraTextColor$17(int i, PriceBuilder priceBuilder) {
        priceBuilder.setSuffixTextColor(i);
        return null;
    }

    public static /* synthetic */ Unit lambda$setHideYang$8(boolean z, PriceBuilder priceBuilder) {
        priceBuilder.setHideYuanSymbol(z);
        return null;
    }

    public static /* synthetic */ Unit lambda$setPrefixText$14(String str, PriceBuilder priceBuilder) {
        priceBuilder.setPrefixText(str);
        return null;
    }

    public static /* synthetic */ Unit lambda$setPrefixTextColor$15(int i, PriceBuilder priceBuilder) {
        priceBuilder.setPrefixTextColor(i);
        return null;
    }

    public static /* synthetic */ Unit lambda$setPriceBold$6(boolean z, PriceBuilder priceBuilder) {
        priceBuilder.setPriceBold(z);
        return null;
    }

    public static /* synthetic */ Unit lambda$setPriceTextColor$12(int i, PriceBuilder priceBuilder) {
        priceBuilder.setPriceTextColor(i);
        priceBuilder.setStrikeThroughColor(i);
        return null;
    }

    public static /* synthetic */ Unit lambda$setPriceTextSize$5(float f, PriceBuilder priceBuilder) {
        priceBuilder.setBasePriceTextSize(f);
        return null;
    }

    public static /* synthetic */ Unit lambda$setShowDeleteLine$9(boolean z, PriceBuilder priceBuilder) {
        priceBuilder.setShowStrikeThrough(z);
        return null;
    }

    public static /* synthetic */ Unit lambda$setSpaceSize$13(float f, PriceBuilder priceBuilder) {
        priceBuilder.setYuanSymbolMarginRight((int) f);
        return null;
    }

    public static /* synthetic */ Unit lambda$setYangBold$7(boolean z, PriceBuilder priceBuilder) {
        priceBuilder.setYuanSymbolBold(z);
        return null;
    }

    public static /* synthetic */ Unit lambda$setMaxPriceText$3(String str, PriceBuilder priceBuilder) {
        priceBuilder.setPriceInFenMax(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(str)));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$setPriceDecimalTextSize$11(float f, PriceBuilder priceBuilder) {
        priceBuilder.setPriceDecimalTextSizeRatio(f / getTextSize());
        return null;
    }

    public static /* synthetic */ Unit lambda$setPriceText$2(String str, PriceBuilder priceBuilder) {
        priceBuilder.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(str)));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$setYangTextSize$4(float f, PriceBuilder priceBuilder) {
        priceBuilder.setYuanSymbolTextSizeRatio(f / getTextSize());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$setThinDecimal$10(boolean z, PriceBuilder priceBuilder) {
        if (z) {
            float f = this.mPriceDecimalTextSize;
            if (f == 0.0f) {
                priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
                return null;
            }
            priceBuilder.setPriceDecimalTextSizeRatio(f / this.mPriceTextSize);
            return null;
        }
        priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
        return null;
    }

    @Override // com.bytedance.android.ec.core.widget.price.PriceView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        if (enablePriceFeature()) {
            super.onMeasure(i, i2);
        } else {
            measureYangIcon();
            setMeasuredDimension(calculateViewWidth(i), calculateViewHeight(i2));
        }
    }

    public static boolean com_bytedance_android_ec_core_widget_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PriceView priceView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(priceView.com_bytedance_android_ec_core_widget_PriceView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, priceView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.PriceView", "com_bytedance_android_ec_core_widget_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PriceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDeleteLinePaint = new Paint();
        this.mPriceTextColor = -364470;
        this.mHideYang = false;
        this.mPriceTextSize = UIUtils.sp2px(getContext(), 20.0f);
        this.mSpaceSize = UIUtils.dip2Px(getContext(), 5.0f);
        this.mDeleteLineWidth = UIUtils.sp2px(getContext(), 1.0f);
        this.mYangWidth = 0.0f;
        this.mPrefixSpaceSize = UIUtils.sp2px(getContext(), 2.0f);
        this.mExtraTextSize = UIUtils.sp2px(getContext(), 10.0f);
        this.mExtraTextColor = -364470;
        this.mMaxWidth = 0.0f;
        this.mNeedPriceBorder = false;
        this.isPriceViewRefactor = null;
        init(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$init$1(Context context, PriceBuilder priceBuilder) {
        priceBuilder.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(this.mPriceIntegerText)));
        priceBuilder.setPriceTextColor(this.mPriceTextColor);
        setTextSize(this.mPriceTextSize);
        setTextSize(0, this.mPriceTextSize);
        priceBuilder.setBasePriceTextSize(this.mPriceTextSize);
        float f = this.mYangTextSize;
        if (f == 0.0f) {
            priceBuilder.setYuanSymbolTextSizeRatio(0.8f);
        } else {
            priceBuilder.setYuanSymbolTextSizeRatio(f / this.mPriceTextSize);
        }
        priceBuilder.setYuanSymbolBold(this.isYangBold);
        priceBuilder.setPriceBold(this.isPriceBold);
        if (this.mThinDecimal) {
            float f2 = this.mPriceDecimalTextSize;
            if (f2 == 0.0f) {
                priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
            } else {
                priceBuilder.setPriceDecimalTextSizeRatio(f2 / this.mPriceTextSize);
            }
        } else {
            priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
        }
        priceBuilder.setPrefixTextColor(this.mPriceTextColor);
        priceBuilder.setPrefixTextSizeRatio(this.mPrefixTextSize / this.mPriceTextSize);
        priceBuilder.setPrefixMarginRight((int) this.mPrefixSpaceSize);
        priceBuilder.setPrefixText(this.mPrefixText);
        priceBuilder.setHideYuanSymbol(this.mHideYang);
        priceBuilder.setYuanSymbolMarginRight((int) this.mSpaceSize);
        if (this.mShowDeleteLine) {
            priceBuilder.setShowStrikeThrough(true);
        }
        priceBuilder.setStrikeThroughColor(this.mPriceTextColor);
        priceBuilder.setStrikeThroughThickness(this.mDeleteLineWidth);
        priceBuilder.setSuffixText(this.mExtraText);
        priceBuilder.setSuffixTextColor(this.mExtraTextColor);
        priceBuilder.setSuffixTextSizeRatio(this.mExtraTextSize / this.mPriceTextSize);
        if (this.mNeedPriceBorder) {
            priceBuilder.setPriceShadow(new C321050CbU(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06192a)));
            return null;
        }
        return null;
    }

    private void init(final Context context, AttributeSet attributeSet) {
        readAttr(attributeSet);
        if (enablePriceFeature()) {
            updatePrice(new Function1() { // from class: X.0Dto
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.a.lambda$init$1(context, (PriceBuilder) obj);
                }
            });
            return;
        }
        setFocusable(true);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0Dtn
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (accessibilityNodeInfoCompat == null) {
                    return;
                }
                accessibilityNodeInfoCompat.setText(this.a.generateContentDescription());
            }
        });
        setPriceText(this.mPriceIntegerText);
        setWillNotDraw(false);
        if (this.mYangTextSize == 0.0f) {
            this.mYangTextSize = this.mPriceTextSize * 0.8f;
        }
        this.mYangText = context.getString(R.string.__res_0x7f116bb1);
        Paint paint = new Paint();
        this.mYangPaint = paint;
        paint.setTextSize(this.mYangTextSize);
        this.mYangPaint.setColor(this.mPriceTextColor);
        this.mYangPaint.setAntiAlias(true);
        if (this.isYangBold) {
            this.mYangPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint2 = new Paint();
        this.mPriceIntegerPaint = paint2;
        paint2.setTextSize(this.mPriceTextSize);
        this.mPriceIntegerPaint.setColor(this.mPriceTextColor);
        this.mPriceIntegerPaint.setAntiAlias(true);
        if (this.isPriceBold) {
            this.mPriceIntegerPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (this.mNeedPriceBorder) {
            this.mPriceIntegerPaint.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06192a));
        }
        Paint paint3 = new Paint();
        this.mPriceDecimalPaint = paint3;
        if (this.mThinDecimal) {
            if (this.mPriceDecimalTextSize == 0.0f) {
                this.mPriceDecimalTextSize = this.mPriceTextSize * 0.8f;
            }
        } else {
            this.mPriceDecimalTextSize = this.mPriceTextSize;
        }
        paint3.setTextSize(this.mPriceDecimalTextSize);
        this.mPriceDecimalPaint.setColor(this.mPriceTextColor);
        this.mPriceDecimalPaint.setAntiAlias(true);
        if (this.isPriceBold) {
            this.mPriceDecimalPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint4 = new Paint();
        this.mPrefixPaint = paint4;
        paint4.setColor(this.mPriceTextColor);
        this.mPrefixPaint.setAntiAlias(true);
        this.mPrefixPaint.setTextSize(this.mPrefixTextSize);
        if (this.isPriceBold) {
            this.mPrefixPaint.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint5 = new Paint();
        this.mPriceExtraPaint = paint5;
        paint5.setColor(this.mExtraTextColor);
        this.mPriceExtraPaint.setAntiAlias(true);
        this.mPriceExtraPaint.setTextSize(this.mExtraTextSize);
        if (!this.isPriceBold) {
            return;
        }
        this.mPriceExtraPaint.setTypeface(Typeface.DEFAULT_BOLD);
    }

    public PriceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDeleteLinePaint = new Paint();
        this.mPriceTextColor = -364470;
        this.mHideYang = false;
        this.mPriceTextSize = UIUtils.sp2px(getContext(), 20.0f);
        this.mSpaceSize = UIUtils.dip2Px(getContext(), 5.0f);
        this.mDeleteLineWidth = UIUtils.sp2px(getContext(), 1.0f);
        this.mYangWidth = 0.0f;
        this.mPrefixSpaceSize = UIUtils.sp2px(getContext(), 2.0f);
        this.mExtraTextSize = UIUtils.sp2px(getContext(), 10.0f);
        this.mExtraTextColor = -364470;
        this.mMaxWidth = 0.0f;
        this.mNeedPriceBorder = false;
        this.isPriceViewRefactor = null;
        init(context, attributeSet);
    }
}

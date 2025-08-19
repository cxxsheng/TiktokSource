package com.bytedance.android.ec.core.widget.price;

import X.C0XNL;
import X.C321000CbP;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.core.widget.IPriceView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class PriceView extends AppCompatTextView implements IPriceView {
    public final AttributeSet attrs;
    public final PriceBuilder builder;
    public final Paint deletePaint;
    public final Rect priceBound;

    public boolean com_bytedance_android_ec_core_widget_price_PriceView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean enablePriceFeature() {
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_price_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final PriceBuilder getBuilder() {
        return this.builder;
    }

    public final Long getPrice() {
        return this.builder.getPriceInFen();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toReadableText() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.widget.price.PriceView.toReadableText():java.lang.String");
    }

    public void setMaxWidth(final float f) {
        updatePrice(new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.ec.core.widget.price.PriceView.setMaxWidth.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder) {
                PriceBuilder it = priceBuilder;
                Intrinsics.checkNotNullParameter(it, "it");
                it.setMaxWidth((int) f);
                it.setAutoResize(true);
                return Unit.INSTANCE;
            }
        });
    }

    public final void updateBasePriceTextSize(float f) {
        this.builder.setBasePriceTextSize(UIUtils.dip2Px(getContext(), f));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceView(Context context) {
        this(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void updatePrice(Function1<? super PriceBuilder, Unit> modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (enablePriceFeature()) {
            modifier.invoke(this.builder);
            this.deletePaint.setStrokeWidth(this.builder.getStrikeThroughThickness());
            this.deletePaint.setColor(this.builder.getStrikeThroughColor());
            if (!this.builder.getAutoResize()) {
                setTextSize(0, this.builder.getBasePriceTextSize());
            }
            this.builder.build();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (enablePriceFeature() && this.builder.getShowStrikeThrough()) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            C321000CbP strikeRange = this.builder.getStrikeRange();
            if (strikeRange != null) {
                getPaint().measureText(getText(), 0, strikeRange.LIZ);
                paddingLeft = Math.max(paddingLeft, (int) getPaint().measureText(getText(), 0, strikeRange.LIZ));
                width = Math.min(width, (int) getPaint().measureText(getText(), 0, strikeRange.LIZIZ));
            }
            float f = 3;
            canvas.drawLine(paddingLeft, getPaddingTop() + ((((getHeight() - getPaddingTop()) - getPaddingBottom()) / 5.0f) * f), width, ((((getHeight() - getPaddingTop()) - getPaddingBottom()) / 5.0f) * f) + getPaddingTop(), this.deletePaint);
        }
    }

    private final void readAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040a69, R.attr.__res_0x7f040a6a, R.attr.__res_0x7f040a6b, R.attr.__res_0x7f040a6c, R.attr.__res_0x7f040a6d, R.attr.__res_0x7f040a6e, R.attr.__res_0x7f040a6f, R.attr.__res_0x7f040a70, R.attr.__res_0x7f040a71, R.attr.__res_0x7f040a72, R.attr.__res_0x7f040a73, R.attr.__res_0x7f040a74, R.attr.__res_0x7f040a75, R.attr.__res_0x7f040a76, R.attr.__res_0x7f040a77, R.attr.__res_0x7f040a78, R.attr.__res_0x7f040a79, R.attr.__res_0x7f040a7a, R.attr.__res_0x7f040a7b, R.attr.__res_0x7f040a7c, R.attr.__res_0x7f040a7d, R.attr.__res_0x7f040a7e, R.attr.__res_0x7f040a7f});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.builder.setBasePriceTextSize(getTextSize());
        this.builder.setPriceInFen(Long.valueOf(typedArrayObtainStyledAttributes.getInteger(9, 0)));
        this.builder.setPriceInFenMax(Long.valueOf(typedArrayObtainStyledAttributes.getInteger(10, 0)));
        this.builder.setPriceTextColor(typedArrayObtainStyledAttributes.getColor(11, -119723));
        this.builder.setPriceDecimalTextSizeRatio(typedArrayObtainStyledAttributes.getFloat(8, 0.6666667f));
        this.builder.setPriceBold(typedArrayObtainStyledAttributes.getBoolean(7, false));
        this.builder.setHideYuanSymbol(typedArrayObtainStyledAttributes.getBoolean(1, false));
        this.builder.setYuanSymbolTextSizeRatio(typedArrayObtainStyledAttributes.getFloat(22, 0.6666667f));
        this.builder.setYuanSymbolBold(typedArrayObtainStyledAttributes.getBoolean(20, false));
        PriceBuilder priceBuilder = this.builder;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        priceBuilder.setYuanSymbolMarginRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(21, DimensUtilKt.dp2Px(context, 2.0f)));
        this.builder.setShowStrikeThrough(typedArrayObtainStyledAttributes.getBoolean(12, false));
        PriceBuilder priceBuilder2 = this.builder;
        priceBuilder2.setStrikeThroughColor(typedArrayObtainStyledAttributes.getColor(13, priceBuilder2.getPriceTextColor()));
        PriceBuilder priceBuilder3 = this.builder;
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        priceBuilder3.setStrikeThroughThickness(typedArrayObtainStyledAttributes.getDimensionPixelSize(14, DimensUtilKt.dp2Px(r0, 1.0f)));
        PriceBuilder priceBuilder4 = this.builder;
        String string = typedArrayObtainStyledAttributes.getString(3);
        String str = "";
        if (string == null) {
            string = "";
        }
        priceBuilder4.setPrefixText(string);
        this.builder.setPrefixTextSizeRatio(typedArrayObtainStyledAttributes.getFloat(6, 1.0f));
        PriceBuilder priceBuilder5 = this.builder;
        priceBuilder5.setPrefixTextColor(typedArrayObtainStyledAttributes.getColor(5, priceBuilder5.getPriceTextColor()));
        PriceBuilder priceBuilder6 = this.builder;
        priceBuilder6.setPrefixTextBold(typedArrayObtainStyledAttributes.getBoolean(4, priceBuilder6.getPriceBold()));
        PriceBuilder priceBuilder7 = this.builder;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        priceBuilder7.setPrefixMarginRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, DimensUtilKt.dp2Px(context2, 4.0f)));
        PriceBuilder priceBuilder8 = this.builder;
        String string2 = typedArrayObtainStyledAttributes.getString(15);
        if (string2 != null) {
            str = string2;
        }
        priceBuilder8.setSuffixText(str);
        this.builder.setSuffixTextSizeRatio(typedArrayObtainStyledAttributes.getFloat(18, 1.0f));
        PriceBuilder priceBuilder9 = this.builder;
        priceBuilder9.setSuffixTextColor(typedArrayObtainStyledAttributes.getColor(16, priceBuilder9.getPriceTextColor()));
        PriceBuilder priceBuilder10 = this.builder;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        priceBuilder10.setSuffixTextMarginLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(17, DimensUtilKt.dp2Px(context3, 2.0f)));
        this.builder.setAutoResize(typedArrayObtainStyledAttributes.getBoolean(0, false));
        this.builder.setTwoDecimalPlaces(typedArrayObtainStyledAttributes.getBoolean(19, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ec_core_widget_price_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(PriceView priceView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(priceView.com_bytedance_android_ec_core_widget_price_PriceView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, priceView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.pri23.PriceView", "com_bytedance_android_ec_core_widget_price_PriceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final String formatPrice(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str != null && str.length() > 0) {
            sb.append(str);
        }
        if (str2 != null && str2.length() > 0) {
            if (sb.length() == 0) {
                sb.append("0");
            }
            sb.append(".");
            sb.append(str2);
        }
        if (sb.length() > 0) {
            sb.append("元");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int size;
        if (enablePriceFeature() && TextViewCompat.getAutoSizeTextType(this) != 1 && this.builder.getAutoResize()) {
            int mode = View.MeasureSpec.getMode(i);
            int maxWidth = this.builder.getMaxWidth();
            int size2 = UserPublishActiveness.INVALID_VALUE;
            if (mode == 0) {
                size = UserPublishActiveness.INVALID_VALUE;
            } else {
                size = View.MeasureSpec.getSize(i);
            }
            int iMin = Math.min(maxWidth, size);
            if (View.MeasureSpec.getMode(i2) != 0) {
                size2 = View.MeasureSpec.getSize(i2);
            }
            float basePriceTextSize = this.builder.getBasePriceTextSize();
            setTextSize(0, basePriceTextSize);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
            while (true) {
                if ((getMeasuredHeight() > size2 || getMeasuredWidth() > iMin) && basePriceTextSize > 0.0f) {
                    basePriceTextSize -= UIUtils.sp2px(getContext(), 1.0f);
                    setTextSize(0, basePriceTextSize);
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
                } else {
                    return;
                }
            }
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setTypeFace(String fontFamily, int i, boolean z) {
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        ECFontHelper eCFontHelper = ECFontHelper.LIZ;
        Typeface typefaceLIZIZ = ECFontHelper.LIZIZ(fontFamily, i, z);
        if (typefaceLIZIZ != null) {
            setTypeface(typefaceLIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        PriceBuilder.Companion.getClass();
        float fSp2px = UIUtils.sp2px(getContext(), 13.0f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDp2Px = DimensUtilKt.dp2Px(context2, 2.0f);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        float fDp2Px = DimensUtilKt.dp2Px(context3, 1.0f);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int iDp2Px2 = DimensUtilKt.dp2Px(context4, 4.0f);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        PriceBuilder priceBuilder = new PriceBuilder(this, fSp2px, null, null, -119723, 0.6666667f, false, false, 0.6666667f, false, iDp2Px, false, 0, fDp2Px, "", false, 1.0f, 0, iDp2Px2, 0.0f, "", false, 1.0f, DimensUtilKt.dp2Px(context5, 2.0f), 0, 0.0f, null, null, null, false, UserPublishActiveness.INVALID_VALUE, false, false, null, 0);
        this.builder = priceBuilder;
        Paint paint = new Paint();
        this.deletePaint = paint;
        this.priceBound = new Rect();
        if (enablePriceFeature()) {
            readAttrs(attributeSet);
            paint.setStrokeWidth(priceBuilder.getStrikeThroughThickness());
            paint.setColor(priceBuilder.getStrikeThroughColor());
            setMaxLines(1);
            setIncludeFontPadding(false);
            updatePrice(new Function1<PriceBuilder, Unit>() { // from class: com.bytedance.android.ec.core.widget.price.PriceView.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PriceBuilder priceBuilder2) {
                    PriceBuilder it = priceBuilder2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    PriceView.this.getBuilder();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static /* synthetic */ void setTypeFace$default(PriceView priceView, String str, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 400;
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            priceView.setTypeFace(str, i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTypeFace");
    }
}

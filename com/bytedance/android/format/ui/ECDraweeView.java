package com.bytedance.android.format.ui;

import X.C0OB7;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.format.ui.ECDraweeView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ECDraweeView extends GenericDraweeView {
    public static final C0OB7 Companion = new Object() { // from class: X.0OB7
    };
    public int adjustMode;
    public boolean autoPlayAnimation;
    public int borderColor;
    public float borderWidth;
    public float bottomLeftCornerRadius;
    public float bottomRightCornerRadius;
    public final ControllerListener<Object> controllerListener;
    public float cornerRadius;
    public ImageInfo imageInfo;
    public final RoundingParams roundingParams;
    public float topLeftCornerRadius;
    public float topRightCornerRadius;

    public void com_bytedance_android_format_ui_ECDraweeView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_android_format_ui_ECDraweeView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_format_ui_ECDraweeView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_format_ui_ECDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final int getAdjustMode() {
        return this.adjustMode;
    }

    public final boolean getAutoPlayAnimation() {
        return this.autoPlayAnimation;
    }

    public final int getBorderColor() {
        return this.borderColor;
    }

    public final float getBorderWidth() {
        return this.borderWidth;
    }

    public final float getBottomLeftCornerRadius() {
        return this.bottomLeftCornerRadius;
    }

    public final float getBottomRightCornerRadius() {
        return this.bottomRightCornerRadius;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final ImageInfo getImageInfo() {
        return this.imageInfo;
    }

    public final RoundingParams getRoundingParams() {
        return this.roundingParams;
    }

    public final float getTopLeftCornerRadius() {
        return this.topLeftCornerRadius;
    }

    public final float getTopRightCornerRadius() {
        return this.topRightCornerRadius;
    }

    private final void update() {
        float f = this.borderWidth;
        if (f > 0.0f) {
            this.roundingParams.setBorderWidth(f);
        }
        int i = this.borderColor;
        if (i != -1) {
            this.roundingParams.setBorderColor(i);
        }
        this.roundingParams.setCornersRadii(this.topLeftCornerRadius, this.topRightCornerRadius, this.bottomRightCornerRadius, this.bottomLeftCornerRadius);
        invalidate();
    }

    public final void setAutoPlayAnimation(boolean z) {
        this.autoPlayAnimation = z;
    }

    public final void setImageInfo(ImageInfo imageInfo) {
        this.imageInfo = imageInfo;
    }

    public static void com_bytedance_android_format_ui_ECDraweeView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ECDraweeView eCDraweeView) {
        eCDraweeView.com_bytedance_android_format_ui_ECDraweeView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(eCDraweeView);
    }

    public final void setBorderColor(int i) {
        this.borderColor = i;
        update();
    }

    public final void setBorderWidth(float f) {
        this.borderWidth = f;
        update();
    }

    public final void setBottomLeftCornerRadius(float f) {
        this.bottomLeftCornerRadius = f;
        update();
    }

    public final void setBottomRightCornerRadius(float f) {
        this.bottomRightCornerRadius = f;
        update();
    }

    public final void setTopLeftCornerRadius(float f) {
        this.topLeftCornerRadius = f;
        update();
    }

    public final void setTopRightCornerRadius(float f) {
        this.topRightCornerRadius = f;
        update();
    }

    private final void addControllerListener(DraweeController draweeController) {
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).addControllerListener(this.controllerListener);
        }
    }

    private final void removeControllerListener(DraweeController draweeController) {
        if (draweeController instanceof AbstractDraweeController) {
            ((AbstractDraweeController) draweeController).removeControllerListener(this.controllerListener);
        }
    }

    public final void setAdjustMode(int i) {
        this.adjustMode = i;
        if (i == 2000) {
            this.roundingParams.setRoundAsCircle(true);
        }
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECDraweeView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getDp(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        this.imageInfo = null;
        removeControllerListener(getController());
        addControllerListener(draweeController);
        super.setController(draweeController);
    }

    public final void setCornerRadius(float f) {
        setTopLeftCornerRadius(f);
        setTopRightCornerRadius(f);
        setBottomRightCornerRadius(f);
        setBottomLeftCornerRadius(f);
        this.cornerRadius = f;
        update();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setPlaceholderImage(int i, ScalingUtils.ScaleType scaleType) {
        getHierarchy().setPlaceholderImage(i, scaleType);
    }

    public static boolean com_bytedance_android_format_ui_ECDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECDraweeView eCDraweeView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCDraweeView.com_bytedance_android_format_ui_ECDraweeView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCDraweeView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.for.ui.ECDraweeView", "com_bytedance_android_format_ui_ECDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ImageInfo imageInfo = this.imageInfo;
        if (imageInfo != null && this.adjustMode != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int i3 = this.adjustMode;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 1000) {
                        switch (i3) {
                            case 30:
                                measuredHeight = imageInfo.getHeight();
                                measuredWidth = imageInfo.getWidth();
                                break;
                            case 31:
                                measuredHeight = getDp(Integer.valueOf(imageInfo.getHeight()));
                                measuredWidth = getDp(Integer.valueOf(imageInfo.getWidth()));
                                break;
                            case 32:
                                float f = 2;
                                measuredHeight = getDp(Float.valueOf(imageInfo.getHeight() / f));
                                measuredWidth = getDp(Float.valueOf(imageInfo.getWidth() / f));
                                break;
                            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                float f2 = 3;
                                measuredHeight = getDp(Float.valueOf(imageInfo.getHeight() / f2));
                                measuredWidth = getDp(Float.valueOf(imageInfo.getWidth() / f2));
                                break;
                        }
                    } else {
                        measuredHeight = measuredWidth;
                    }
                } else if (imageInfo.getWidth() != 0) {
                    measuredHeight = (int) ((imageInfo.getHeight() * (measuredWidth / imageInfo.getWidth())) + 0.5f);
                }
            } else if (imageInfo.getHeight() != 0) {
                measuredWidth = (int) ((imageInfo.getWidth() * (measuredHeight / imageInfo.getHeight())) + 0.5f);
            }
            setMeasuredDimension(measuredWidth, measuredHeight);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.borderColor = -1;
        RoundingParams roundingParams = new RoundingParams();
        this.roundingParams = roundingParams;
        getHierarchy().setRoundingParams(roundingParams);
        getHierarchy().setFadeDuration(0);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400ba, R.attr.__res_0x7f0401cd, R.attr.__res_0x7f0401d0, R.attr.__res_0x7f0402ad, R.attr.__res_0x7f0402b2, R.attr.__res_0x7f04034b, R.attr.__res_0x7f040650, R.attr.__res_0x7f040e0a, R.attr.__res_0x7f040e0d});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setAdjustMode(typedArrayObtainStyledAttributes.getInt(6, 0));
            this.autoPlayAnimation = typedArrayObtainStyledAttributes.getBoolean(0, false);
            setCornerRadius(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
            setTopLeftCornerRadius(typedArrayObtainStyledAttributes.getDimension(5, this.cornerRadius));
            setTopRightCornerRadius(typedArrayObtainStyledAttributes.getDimension(5, this.cornerRadius));
            setBottomRightCornerRadius(typedArrayObtainStyledAttributes.getDimension(5, this.cornerRadius));
            setBottomLeftCornerRadius(typedArrayObtainStyledAttributes.getDimension(5, this.cornerRadius));
            setBorderWidth(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(1, -1));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.controllerListener = new BaseControllerListener<Object>() { // from class: X.0OB5
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String id, Object obj) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onIntermediateImageSet(id, obj);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                ImageInfo imageInfo;
                Intrinsics.checkNotNullParameter(id, "id");
                if (!this.LIZ.getAutoPlayAnimation() && animatable != null) {
                    animatable.stop();
                }
                ECDraweeView eCDraweeView = this.LIZ;
                if (obj instanceof ImageInfo) {
                    imageInfo = (ImageInfo) obj;
                } else {
                    imageInfo = null;
                }
                eCDraweeView.setImageInfo(imageInfo);
                if (this.LIZ.getAdjustMode() != 0) {
                    if (ViewCompat.isInLayout(this.LIZ)) {
                        final ECDraweeView eCDraweeView2 = this.LIZ;
                        TimonTransmit.android_view_View_post(eCDraweeView2, new Runnable() { // from class: X.0OB6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                eCDraweeView2.requestLayout();
                            }
                        });
                    } else {
                        this.LIZ.requestLayout();
                    }
                }
            }
        };
    }

    public final void setCornerRadius(float f, float f2, float f3, float f4) {
        setTopLeftCornerRadius(f);
        setTopRightCornerRadius(f2);
        setBottomRightCornerRadius(f3);
        setBottomLeftCornerRadius(f4);
    }
}

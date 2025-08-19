package com.alibaba.gaiax.render.view.basic;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.GXIRelease;
import com.alibaba.gaiax.render.view.GXRoundBorderDelegate;
import com.alibaba.gaiax.template.GXCss;
import com.alibaba.gaiax.template.GXMode;
import com.alibaba.gaiax.utils.GXExtJsonKt;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class GXImageView extends AppCompatImageView implements GXIImageView, GXIRelease {
    public static final Companion Companion = new Companion();
    public GXRoundBorderDelegate delegate;
    public GXMode mode;
    public GXImageViewListener onImageDrawableListener;

    public static final class Companion {
    }

    public interface GXImageViewListener {
        void onDrawableChanged(GXImageView gXImageView);
    }

    public boolean com_alibaba_gaiax_render_view_basic_GXImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_render_view_basic_GXImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.alibaba.gaiax.render.view.GXIRelease
    public void release() {
        this.onImageDrawableListener = null;
    }

    public final GXMode getMode() {
        return this.mode;
    }

    public final GXImageViewListener getOnImageDrawableListener() {
        return this.onImageDrawableListener;
    }

    public void bindDefault() {
        setImageDrawable(null);
    }

    public final void setMode(GXMode gXMode) {
        this.mode = gXMode;
    }

    public final void setOnImageDrawableListener(GXImageViewListener gXImageViewListener) {
        this.onImageDrawableListener = gXImageViewListener;
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXIImageView, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) throws Exception {
        bindUri(jSONObject);
        bindDesc(jSONObject);
    }

    private final String getLocalUri(String str) {
        return StringsKt__StringsJVMKt.replace$default(str, "local:", "", false, 4, (Object) null);
    }

    private final boolean isLocalUri(String str) {
        return StringsKt__StringsJVMKt.startsWith$default(str, "local:", false, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean isNetUri(String str) {
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http:", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https:", false, 2, null)) {
            return false;
        }
        return true;
    }

    public void bindRes(String resUri) {
        Intrinsics.checkNotNullParameter(resUri, "resUri");
        try {
            setImageDrawable(getDrawableByResId(this, getResIdByUri(this, resUri)));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        GXRoundBorderDelegate gXRoundBorderDelegate;
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        GXRoundBorderDelegate gXRoundBorderDelegate2 = this.delegate;
        if (gXRoundBorderDelegate2 != null && gXRoundBorderDelegate2.isNeedRound(canvas, measuredWidth, measuredHeight) && (gXRoundBorderDelegate = this.delegate) != null) {
            gXRoundBorderDelegate.onDraw(canvas, measuredWidth, measuredHeight);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (this.onImageDrawableListener != null && (drawable instanceof BitmapDrawable)) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.alibaba.gaiax.render.view.basic.GXImageView.setImageDrawable.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GXImageViewListener onImageDrawableListener = GXImageView.this.getOnImageDrawableListener();
                    if (onImageDrawableListener != null) {
                        onImageDrawableListener.onDrawableChanged(GXImageView.this);
                    }
                }
            });
        }
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXIImageView, com.alibaba.gaiax.render.view.GXIRoundCorner
    public void setRoundCornerRadius(float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        if (this.delegate == null) {
            this.delegate = new GXRoundBorderDelegate();
        }
        GXRoundBorderDelegate gXRoundBorderDelegate = this.delegate;
        if (gXRoundBorderDelegate != null) {
            gXRoundBorderDelegate.setRoundCornerRadius(radius);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        GXRoundBorderDelegate gXRoundBorderDelegate = this.delegate;
        if (gXRoundBorderDelegate != null && gXRoundBorderDelegate.isNeedRound(canvas, measuredWidth, measuredHeight)) {
            GXRoundBorderDelegate gXRoundBorderDelegate2 = this.delegate;
            if (gXRoundBorderDelegate2 != null) {
                gXRoundBorderDelegate2.draw(canvas, measuredWidth, measuredHeight, new ALambdaS574S0200000_49(this, canvas, 0));
                return;
            }
            return;
        }
        super.draw(canvas);
    }

    public void bindDesc(JSONObject jSONObject) throws Exception {
        String strOptString = null;
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("accessibilityDesc", null);
            } catch (Exception e) {
                GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                if (extensionCompatibility$GaiaX != null && !extensionCompatibility$GaiaX.isPreventAccessibilityThrowException()) {
                    throw e;
                }
                return;
            }
        }
        if (strOptString != null && strOptString.length() > 0) {
            setContentDescription(strOptString);
            setImportantForAccessibility(1);
        } else {
            setImportantForAccessibility(2);
        }
        if (jSONObject != null) {
            if (jSONObject.optBoolean("accessibilityEnable")) {
                setImportantForAccessibility(1);
                if (strOptString == null || strOptString.length() == 0) {
                    setContentDescription("图片");
                    return;
                }
                return;
            }
            setImportantForAccessibility(2);
        }
    }

    public void bindUri(JSONObject jSONObject) {
        Object objOpt;
        if (jSONObject != null) {
            objOpt = jSONObject.opt("value");
        } else {
            objOpt = null;
        }
        if (objOpt instanceof JSONArray) {
            ArrayList arrayList = new ArrayList();
            GXExtJsonKt.forEach((JSONArray) objOpt, new ALambdaS924S0100000_40(arrayList, 0));
            bindNetUri(jSONObject, arrayList, jSONObject.optString("placeholder", null));
        } else {
            if (objOpt instanceof String) {
                String str = (String) objOpt;
                if (isNetUri(str)) {
                    bindNetUri(jSONObject, str, jSONObject.optString("placeholder", null));
                    return;
                } else if (isLocalUri(str)) {
                    bindRes(getLocalUri(str));
                    return;
                } else {
                    bindDefault();
                    return;
                }
            }
            bindDefault();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Drawable getDrawableByResId(ImageView imageView, int i) {
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "imageView.context");
        Resources.Theme theme = context.getTheme();
        Intrinsics.checkNotNullExpressionValue(theme, "imageView.context.theme");
        return ResourcesCompat.getDrawable(imageView.getResources(), i, theme);
    }

    public static boolean com_alibaba_gaiax_render_view_basic_GXImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXImageView gXImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXImageView.com_alibaba_gaiax_render_view_basic_GXImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXImageView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXIImageView
    public void setImageStyle(GXTemplateContext gxTemplateContext, GXCss gxCss) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxCss, "gxCss");
        if (gxCss.getStyle().getMode() != null) {
            this.mode = gxCss.getStyle().getMode();
            setScaleType(gxCss.getStyle().getMode().getScaleType());
        } else {
            setScaleType(ImageView.ScaleType.FIT_XY);
        }
        gxTemplateContext.initImageDrawableListener();
        this.onImageDrawableListener = gxTemplateContext.getOnImageDrawableListener();
    }

    private final int getResIdByUri(ImageView imageView, String str) {
        Integer numValueOf;
        try {
            Resources resources = imageView.getResources();
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "imageView.context");
            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, str, "drawable", context.getPackageName()));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (numValueOf.intValue() == 0 && 0 == 0) {
            Resources resources2 = imageView.getResources();
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "imageView.context");
            Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, str, "mipmap", context2.getPackageName()));
            if (numValueOf2.intValue() != 0) {
                return numValueOf2.intValue();
            }
            return 0;
        }
        return numValueOf.intValue();
    }

    private final void updateMatrix(ImageView imageView, Drawable drawable) {
        Matrix matrix;
        if (drawable != null && imageView.getScaleType() == ImageView.ScaleType.MATRIX) {
            int paddingLeft = (imageView.getLayoutParams().width - imageView.getPaddingLeft()) - imageView.getPaddingRight();
            int paddingTop = (imageView.getLayoutParams().height - imageView.getPaddingTop()) - imageView.getPaddingBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                GXMode gXMode = this.mode;
                if (gXMode != null) {
                    matrix = gXMode.getMatrix(paddingLeft, paddingTop, intrinsicWidth, intrinsicHeight);
                } else {
                    matrix = null;
                }
                imageView.setImageMatrix(matrix);
            }
        }
    }

    public void bindNetUri(JSONObject data, List<String> uriList, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uriList, "uriList");
        throw new IllegalArgumentException("GXImageView bindNetUri not implement");
    }

    @Override // com.alibaba.gaiax.render.view.basic.GXIImageView, com.alibaba.gaiax.render.view.GXIRoundCorner
    public void setRoundCornerBorder(int i, float f, float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        if (this.delegate == null) {
            this.delegate = new GXRoundBorderDelegate();
        }
        GXRoundBorderDelegate gXRoundBorderDelegate = this.delegate;
        if (gXRoundBorderDelegate != null) {
            gXRoundBorderDelegate.setRoundCornerBorder(i, f, radius);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void bindNetUri(JSONObject data, String uri, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new IllegalArgumentException("GXImageView bindNetUri not implement");
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        updateMatrix(this, getDrawable());
        return super.setFrame(i, i2, i3, i4);
    }

    public final void setRoundCornerRadius(float f, float f2, float f3, float f4) {
        if (this.delegate == null) {
            this.delegate = new GXRoundBorderDelegate();
        }
        GXRoundBorderDelegate gXRoundBorderDelegate = this.delegate;
        if (gXRoundBorderDelegate != null) {
            gXRoundBorderDelegate.setRoundCornerRadius(f, f2, f3, f4);
        }
    }

    public final void setRoundCornerBorder(int i, float f, float f2, float f3, float f4, float f5) {
        if (this.delegate == null) {
            this.delegate = new GXRoundBorderDelegate();
        }
        GXRoundBorderDelegate gXRoundBorderDelegate = this.delegate;
        if (gXRoundBorderDelegate != null) {
            gXRoundBorderDelegate.setRoundCornerBorder(i, f, f2, f3, f4, f5);
        }
    }
}

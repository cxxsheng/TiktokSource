package com.alibaba.gaiax.render.view.basic;

import X.C0XNL;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.render.view.GXIRoundCorner;
import com.alibaba.gaiax.render.view.GXIViewBindData;
import com.alibaba.gaiax.render.view.GXViewExtKt;
import com.alibaba.gaiax.render.view.basic.richtext.RichTextModel;
import com.alibaba.gaiax.render.view.drawable.GXColorGradientDrawable;
import com.alibaba.gaiax.render.view.drawable.GXRoundCornerBorderGradientDrawable;
import com.alibaba.gaiax.template.GXCss;
import com.alibaba.gaiax.template.GXSize;
import com.alibaba.gaiax.template.GXStyle;
import com.alibaba.gaiax.utils.SpanUtil;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class GXText extends AppCompatTextView implements GXIViewBindData, GXIRoundCorner {
    public boolean preview;
    public final LinkedList<Object> taskList;

    public boolean com_alibaba_gaiax_render_view_basic_GXText__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_render_view_basic_GXText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean getPreview() {
        return this.preview;
    }

    public final void clearTask() {
        this.taskList.clear();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.taskList.clear();
    }

    public final void setPreview(boolean z) {
        this.preview = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXText(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.taskList = new LinkedList<>();
    }

    public final void addTask(Object task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskList.add(task);
    }

    public final boolean containsTask(Object task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return this.taskList.contains(task);
    }

    @Override // com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) throws Exception {
        Object content = getContent(jSONObject);
        setText(content);
        bindDesc(this, String.valueOf(content), jSONObject);
    }

    public final void removeTask(Object task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskList.remove(task);
    }

    private final Object getContent(Object obj) {
        if (obj != null) {
            if (!(obj instanceof String) && !(obj instanceof CharSequence) && (obj instanceof JSONObject)) {
                return ((JSONObject) obj).opt("value");
            }
            return obj;
        }
        return null;
    }

    @Override // com.alibaba.gaiax.render.view.GXIRoundCorner
    public void setRoundCornerRadius(float[] radiusArray) {
        Intrinsics.checkNotNullParameter(radiusArray, "radiusArray");
        final float f = radiusArray[0];
        float f2 = radiusArray[2];
        if (f == f2) {
            float f3 = radiusArray[4];
            if (f2 == f3 && f3 == radiusArray[6] && f > 0) {
                setClipToOutline(true);
                setOutlineProvider(new ViewOutlineProvider() { // from class: com.alibaba.gaiax.render.view.basic.GXText.setRoundCornerRadius.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        if (GXText.this.getAlpha() >= 0.0f) {
                            outline.setAlpha(GXText.this.getAlpha());
                        }
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f);
                    }
                });
            }
        }
    }

    public final void setText(Object obj) {
        if (obj instanceof String) {
            setText((CharSequence) obj);
            return;
        }
        if (obj instanceof JSONObject) {
            SpanUtil.INSTANCE.buildSpanForTextView(this, RichTextModel.Companion.createByExtend((JSONObject) obj), this.preview);
        } else {
            if (obj == null) {
                return;
            }
            setText((CharSequence) obj.toString());
        }
    }

    public final void setTextStyle(GXCss css) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(css, "css");
        GXStyle style = css.getStyle();
        css.getFlexBox();
        GXViewExtKt.setFontPadding(this, style.getPadding());
        GXSize fontSize = style.getFontSize();
        if (fontSize != null) {
            fValueOf = Float.valueOf(fontSize.getValueFloat());
        } else {
            fValueOf = null;
        }
        GXViewExtKt.setFontSize(this, fValueOf);
        GXViewExtKt.setFontFamilyAndFontWeight(this, style);
        GXViewExtKt.setFontColor(this, style);
        GXViewExtKt.setFontBackgroundImage(this, style.getBackgroundImage());
        GXViewExtKt.setFontLines(this, style.getFontLines());
        GXViewExtKt.setFontTextOverflow(this, style);
        GXViewExtKt.setFontTextAlign(this, style);
        GXViewExtKt.setFontTextLineHeight(this, style);
        GXViewExtKt.setFontTextDecoration(this, style.getFontTextDecoration());
    }

    public void bindText(TextView textView, CharSequence content) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(content, "content");
        textView.setText(content);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.taskList = new LinkedList<>();
    }

    public static boolean com_alibaba_gaiax_render_view_basic_GXText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXText gXText, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXText.com_alibaba_gaiax_render_view_basic_GXText__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXText);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.taskList = new LinkedList<>();
    }

    @Override // com.alibaba.gaiax.render.view.GXIRoundCorner
    public void setRoundCornerBorder(int i, float f, float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        if (getBackground() instanceof GXColorGradientDrawable) {
            Drawable background = getBackground();
            if (background != null) {
                ((GradientDrawable) background).setStroke(MathKt__MathJVMKt.roundToInt(f), i);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.drawable.GXColorGradientDrawable");
        }
        GXRoundCornerBorderGradientDrawable gXRoundCornerBorderGradientDrawable = new GXRoundCornerBorderGradientDrawable();
        gXRoundCornerBorderGradientDrawable.setShape(0);
        gXRoundCornerBorderGradientDrawable.setCornerRadii(radius);
        gXRoundCornerBorderGradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(f), i);
        setBackground(gXRoundCornerBorderGradientDrawable);
    }

    private final void bindDesc(TextView textView, CharSequence charSequence, JSONObject jSONObject) throws Exception {
        Object objOpt;
        if (jSONObject == null) {
            objOpt = null;
        } else {
            try {
                objOpt = jSONObject.opt("accessibilityDesc");
            } catch (Exception e) {
                GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                if (extensionCompatibility$GaiaX != null && !extensionCompatibility$GaiaX.isPreventAccessibilityThrowException()) {
                    throw e;
                }
                return;
            }
        }
        if (!(objOpt instanceof String)) {
            objOpt = null;
        }
        String str = (String) objOpt;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            textView.setContentDescription(str);
            textView.setImportantForAccessibility(1);
        } else {
            textView.setContentDescription(null);
            if (charSequence.length() > 0) {
                textView.setImportantForAccessibility(1);
            } else {
                textView.setImportantForAccessibility(2);
            }
        }
        if (jSONObject != null) {
            if (jSONObject.optBoolean("accessibilityEnable")) {
                textView.setImportantForAccessibility(1);
            } else {
                textView.setImportantForAccessibility(2);
            }
        }
    }
}

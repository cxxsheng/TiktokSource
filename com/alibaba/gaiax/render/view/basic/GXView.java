package com.alibaba.gaiax.render.view.basic;

import X.C0XNL;
import X.C2279771E5c;
import X.C2279781E5d;
import X.InterfaceC2268781DkP;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.AbsoluteLayout;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.GXIRootView;
import com.alibaba.gaiax.render.view.GXIRoundCorner;
import com.alibaba.gaiax.render.view.GXIViewBindData;
import com.alibaba.gaiax.render.view.drawable.GXBlurBitmapDrawable;
import com.alibaba.gaiax.render.view.drawable.GXRoundCornerBorderGradientDrawable;
import com.alibaba.gaiax.template.GXBackdropFilter;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class GXView extends AbsoluteLayout implements GXIViewBindData, GXIRootView, GXIRoundCorner {
    public GXBackdropFilter gxBackdropFilter;
    public GXTemplateContext gxTemplateContext;

    public boolean com_alibaba_gaiax_render_view_basic_GXView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_render_view_basic_GXView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.alibaba.gaiax.render.view.GXIRootView
    public GXTemplateContext getTemplateContext() {
        return this.gxTemplateContext;
    }

    @Override // com.alibaba.gaiax.render.view.GXIRootView
    public void setTemplateContext(GXTemplateContext gXTemplateContext) {
        this.gxTemplateContext = gXTemplateContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.render.view.GXIRoundCorner
    public void setRoundCornerRadius(float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        if (radius.length == 8) {
            final float f = radius[0];
            float f2 = radius[2];
            float f3 = radius[4];
            float f4 = radius[6];
            if (f == f2 && f2 == f3 && f3 == f4 && f > 0) {
                setClipToOutline(true);
                setOutlineProvider(new ViewOutlineProvider() { // from class: com.alibaba.gaiax.render.view.basic.GXView.setRoundCornerRadius.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        if (GXView.this.getAlpha() >= 0.0f) {
                            outline.setAlpha(GXView.this.getAlpha());
                        }
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f);
                    }
                });
            } else {
                setClipToOutline(false);
                setOutlineProvider(null);
            }
        }
    }

    @Override // com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) throws Exception {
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
        int i = 2;
        if (strOptString != null && strOptString.length() > 0) {
            setContentDescription(strOptString);
            setImportantForAccessibility(1);
        } else {
            setImportantForAccessibility(2);
        }
        if (jSONObject != null) {
            if (jSONObject.optBoolean("accessibilityEnable")) {
                i = 1;
            }
            setImportantForAccessibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_alibaba_gaiax_render_view_basic_GXView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXView gXView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXView.com_alibaba_gaiax_render_view_basic_GXView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBackdropFilter(GXTemplateContext gxTemplateContext, GXBackdropFilter gXBackdropFilter) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        if (gXBackdropFilter instanceof GXBackdropFilter.Blur) {
            gxTemplateContext.initBlurViews();
            Set<GXView> blurViews = gxTemplateContext.getBlurViews();
            if (blurViews != null) {
                blurViews.add(this);
            }
            this.gxBackdropFilter = gXBackdropFilter;
            return;
        }
        if (!(gXBackdropFilter instanceof GXBackdropFilter.None)) {
            return;
        }
        Set<GXView> blurViews2 = gxTemplateContext.getBlurViews();
        if (blurViews2 != null) {
            blurViews2.remove(this);
        }
        setBackground(null);
        this.gxBackdropFilter = null;
    }

    public final void onBlurChanged(GXTemplateContext gxTemplateContext, View gxImageView) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxImageView, "gxImageView");
        View rootView = gxTemplateContext.getRootView();
        if (!(rootView instanceof ViewGroup)) {
            rootView = null;
        }
        final ViewGroup viewGroup = (ViewGroup) rootView;
        if (this.gxBackdropFilter != null && viewGroup != null) {
            final Rect rect = new Rect();
            getDrawingRect(rect);
            viewGroup.offsetDescendantRectToMyCoords(this, rect);
            Rect rect2 = new Rect();
            gxImageView.getDrawingRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(gxImageView, rect2);
            if (rect2.contains(rect)) {
                if (isAttachedToWindow()) {
                    blur(viewGroup, rect, this);
                } else {
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.alibaba.gaiax.render.view.basic.GXView.onBlurChanged.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GXView.this.blur(viewGroup, rect, this);
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.1E5a] */
    public final void blur(final ViewGroup viewGroup, Rect rect, final GXView gXView) {
        C2279771E5c c2279771E5c = new C2279771E5c(gXView.getContext());
        C2279781E5d c2279781E5d = c2279771E5c.LIZIZ;
        c2279781E5d.LIZJ = 25;
        c2279781E5d.LIZLLL = 8;
        c2279781E5d.LJFF = rect;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        final C2279781E5d c2279781E5d2 = c2279771E5c.LIZIZ;
        c2279781E5d2.LJ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        new Object(viewGroup, c2279781E5d2) { // from class: X.1E5a
            public final View LIZ;
            public final C2279781E5d LIZIZ;

            public final void LIZ(InterfaceC2268781DkP interfaceC2268781DkP) {
                this.LIZIZ.LIZ = this.LIZ.getMeasuredWidth();
                this.LIZIZ.LIZIZ = this.LIZ.getMeasuredHeight();
                C2279781E5d c2279781E5d3 = this.LIZIZ;
                if (c2279781E5d3.LIZ == 0 && c2279781E5d3.LIZIZ == 0) {
                    c2279781E5d3.LIZ = this.LIZ.getLayoutParams().width;
                    this.LIZIZ.LIZIZ = this.LIZ.getLayoutParams().height;
                }
                C2279791E5e.LJ.execute(new RunnableC2268771DkO(new C2279791E5e(this.LIZ, this.LIZIZ, interfaceC2268781DkP)));
            }

            {
                this.LIZ = viewGroup;
                this.LIZIZ = c2279781E5d2;
            }
        }.LIZ(new InterfaceC2268781DkP() { // from class: com.alibaba.gaiax.render.view.basic.GXView.blur.1
            @Override // X.InterfaceC2268781DkP
            public final void done(Bitmap bitmap) {
                if (bitmap != null) {
                    GXView gXView2 = gXView;
                    Resources resources = GXView.this.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "resources");
                    gXView2.setBackground(new GXBlurBitmapDrawable(resources, bitmap));
                }
            }
        });
    }

    @Override // com.alibaba.gaiax.render.view.GXIRoundCorner
    public void setRoundCornerBorder(int i, float f, float[] radius) {
        Intrinsics.checkNotNullParameter(radius, "radius");
        Drawable background = getBackground();
        if (background == null) {
            GXRoundCornerBorderGradientDrawable gXRoundCornerBorderGradientDrawable = new GXRoundCornerBorderGradientDrawable();
            gXRoundCornerBorderGradientDrawable.setShape(0);
            gXRoundCornerBorderGradientDrawable.setCornerRadii(radius);
            gXRoundCornerBorderGradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(f), i);
            setBackground(gXRoundCornerBorderGradientDrawable);
            return;
        }
        if (!(background instanceof GradientDrawable)) {
            return;
        }
        Drawable background2 = getBackground();
        if (background2 != null) {
            ((GradientDrawable) background2).setStroke(MathKt__MathJVMKt.roundToInt(f), i);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }
}

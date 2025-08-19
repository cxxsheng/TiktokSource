package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.MaskBlurLightTextView;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import defpackage.v2;
import java.util.Map;

/* renamed from: X.0lgQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371430lgQ extends FrameLayout implements InterfaceC1371330lgG {
    public final MaskBlurLightTextView a;
    public final SimpleDraweeView b;
    public final View c;
    public final ImageView d;
    public ObjectAnimator e;
    public C1371380lgL f;
    public InterfaceC1371330lgG g;
    public final Drawable h;
    public final Drawable i;
    public final TextFontTypeLayoutConfig j;

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
    }

    public C1371380lgL getFontData() {
        return this.f;
    }

    public final boolean LIZJ() {
        C1371380lgL c1371380lgL = this.f;
        if (c1371380lgL != null && c1371380lgL.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1371330lgG
    public final void onError() throws Resources.NotFoundException {
        C1371380lgL c1371380lgL = this.f;
        if (c1371380lgL != null) {
            c1371380lgL.LJIIL = 2;
            LIZIZ();
        }
        InterfaceC1371330lgG interfaceC1371330lgG = this.g;
        if (interfaceC1371330lgG != null) {
            interfaceC1371330lgG.onError();
        }
        Context context = getContext();
        String string = getContext().getResources().getString(R.string.__res_0x7f1132d1);
        CukaieToast.LJ.getClass();
        new CukaieToast(context, string, 1, 1).LIZ();
    }

    public final void LIZIZ() {
        C1371380lgL c1371380lgL = this.f;
        if (c1371380lgL == null) {
            return;
        }
        int i = c1371380lgL.LJIIL;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.d.setVisibility(0);
                    this.d.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f083440));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.d, "rotation", 0.0f, 360.0f);
                    this.e = objectAnimatorOfFloat;
                    objectAnimatorOfFloat.setDuration(800L);
                    this.e.setRepeatMode(1);
                    this.e.setRepeatCount(-1);
                    this.e.start();
                    return;
                }
                return;
            }
            this.d.setVisibility(0);
            ObjectAnimator objectAnimator = this.e;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.e = null;
            this.d.setRotation(0.0f);
            this.d.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f083182));
            return;
        }
        this.d.setVisibility(4);
    }

    public final void LIZLLL() {
        if (this.f == null) {
            return;
        }
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String str = this.f.LJ;
        c0t36LJIIIIZZ.getClass();
        Typeface typefaceLJIIJ = C0T36.LJIIJ(str);
        if (typefaceLJIIJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[TextFontTypeLayout:updateTextType] type: ");
            sb.append(this.f.LJ);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            this.a.setTypeface(typefaceLJIIJ);
            float fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
            Paint.FontMetrics fontMetrics = this.a.getPaint().getFontMetrics();
            float f = fontMetrics.bottom - fontMetrics.top;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
            if (f <= fDip2Px) {
                layoutParams.gravity = 17;
            } else {
                layoutParams.gravity = 48;
                layoutParams.topMargin = (int) ((fDip2Px - f) / 2.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        }
        if (this.f.LIZIZ()) {
            this.a.setMaskBlurColor(-6400);
        }
    }

    public void setDownloadCallback(InterfaceC1371330lgG interfaceC1371330lgG) {
        this.g = interfaceC1371330lgG;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextFontTypeLayout", "com_ss_android_ugc_aweme_editSticker_text_view_TextFontTypeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBackground(int i) {
        Drawable drawable;
        if (i != 1) {
            drawable = this.i;
            this.a.setSelected(false);
            TextFontTypeLayoutConfig textFontTypeLayoutConfig = this.j;
            if (textFontTypeLayoutConfig != null) {
                this.b.getHierarchy().setActualImageColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(textFontTypeLayoutConfig.getNormalDrawableConfig().getTextColor(), BlendModeCompat.SRC_ATOP));
            }
        } else {
            drawable = this.h;
            this.a.setSelected(true);
            TextFontTypeLayoutConfig textFontTypeLayoutConfig2 = this.j;
            if (textFontTypeLayoutConfig2 != null) {
                this.b.getHierarchy().setActualImageColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(textFontTypeLayoutConfig2.getSelectedDrawableConfig().getTextColor(), BlendModeCompat.SRC_ATOP));
            }
        }
        this.c.setBackground(drawable);
    }

    public void setFontData(C1371380lgL c1371380lgL) {
        Effect effect;
        if (c1371380lgL == null) {
            return;
        }
        this.f = c1371380lgL;
        if (!TextUtils.isEmpty(c1371380lgL.LIZIZ)) {
            this.a.setText(this.f.LIZIZ);
        }
        if (this.f.LJIILL) {
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f08314f).build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            GenericDraweeHierarchy hierarchy = this.b.getHierarchy();
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            this.b.setHierarchy(hierarchy);
            this.b.setController(abstractDraweeControllerBuild);
            this.a.setVisibility(4);
            return;
        }
        if (!C0T36.LJIIIIZZ().LJIILIIL() || (effect = this.f.LJIILIIL) == null) {
            return;
        }
        AVFrescoHelper.bindImage(this.b, effect.getIcon_url().getUrl_list().get(0), -1, -1, Bitmap.Config.RGB_565, (RequestListener) null, new BaseControllerListener() { // from class: X.0lgR
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                this.LIZ.a.setVisibility(4);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map) {
                super.onFinalImageSet(str, obj, animatable, imageRequest, map);
                this.LIZ.a.setVisibility(4);
            }
        });
    }

    @Override // X.InterfaceC1371330lgG
    public final void LIZ(C1371380lgL c1371380lgL, boolean z) throws Resources.NotFoundException {
        LIZIZ();
        if (!this.f.LIZJ()) {
            Context context = getContext();
            String string = getContext().getResources().getString(R.string.__res_0x7f1132d1);
            CukaieToast.LJ.getClass();
            new CukaieToast(context, string, 1, 1).LIZ();
            return;
        }
        InterfaceC1371330lgG interfaceC1371330lgG = this.g;
        if (interfaceC1371330lgG != null) {
            C1371380lgL c1371380lgL2 = this.f;
            interfaceC1371330lgG.LIZ(c1371380lgL2, c1371380lgL2.LIZJ());
        }
        LIZLLL();
    }

    public C1371430lgQ(Context context, TextFontTypeLayoutConfig textFontTypeLayoutConfig) {
        super(context, null);
        this.j = textFontTypeLayoutConfig;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fdd, this);
        this.a = (MaskBlurLightTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0q__res_0x7f0aae1a);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ujv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ol_res_0x7f0ac0a8);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.width = textFontTypeLayoutConfig.getItemWidth();
        layoutParams.height = textFontTypeLayoutConfig.getItemHeight();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(textFontTypeLayoutConfig.getPaddingStart(), 0, textFontTypeLayoutConfig.getPaddingEnd(), 0);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = textFontTypeLayoutConfig.getMarginInside();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        this.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7g);
        this.h = C674970QSu.LIZIZ(textFontTypeLayoutConfig.getSelectedDrawableConfig().getStrokeResColor(), textFontTypeLayoutConfig.getSelectedDrawableConfig().getFillResColor(), textFontTypeLayoutConfig.getSelectedDrawableConfig().getStrokeWidth(), textFontTypeLayoutConfig.getSelectedDrawableConfig().getBgRadius());
        this.i = C674970QSu.LIZIZ(textFontTypeLayoutConfig.getNormalDrawableConfig().getStrokeResColor(), textFontTypeLayoutConfig.getNormalDrawableConfig().getFillResColor(), textFontTypeLayoutConfig.getNormalDrawableConfig().getStrokeWidth(), textFontTypeLayoutConfig.getNormalDrawableConfig().getBgRadius());
    }
}

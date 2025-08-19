package X;

import Y.ARunnableS386S0100000_50;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import t.TimonTransmit;

/* renamed from: X.1FXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312531FXc implements C0RVH {
    public final Effect a;
    public final ExtraParams b;
    public View c;
    public FrameLayout d;
    public ConstraintLayout e;
    public TextView f;
    public final IStickerGuideMob g;
    public boolean h;
    public boolean i;
    public final ARunnableS386S0100000_50 j = new ARunnableS386S0100000_50(this, 4);
    public final ARunnableS386S0100000_50 k = new ARunnableS386S0100000_50(this, 5);

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.i;
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        Effect effect = this.a;
        if (effect != null && !TextUtils.isEmpty(effect.getExtra())) {
            this.f.clearAnimation();
            TimonTransmit.android_view_View_removeCallbacks(this.e, this.k);
            TimonTransmit.android_view_View_removeCallbacks(this.e, this.j);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.d, this.c);
            this.i = false;
        }
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) throws Throwable {
        ExtraParams extraParams;
        Context applicationContext;
        Effect effect = this.a;
        if (effect != null && !TextUtils.isEmpty(effect.getExtra()) && (extraParams = this.b) != null && extraParams.isGifValid()) {
            this.d = frameLayout;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d210a, frameLayout, false);
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.d.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.y41);
            String hint = this.a.getHint();
            if (TextUtils.isEmpty(hint)) {
                this.f.setVisibility(8);
            } else {
                this.f.setVisibility(0);
                this.f.setText(hint);
            }
            FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.y31);
            this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.iuq);
            if (2 == this.b.gifType) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(this.e);
                constraintSet.LJFF(R.id.y31, (int) UIUtils.dip2Px(frameLayout.getContext(), 192.0f));
                constraintSet.setDimensionRatio(R.id.y31, "3:4");
                constraintSet.applyTo(this.e);
            }
            int iDip2Px = (int) UIUtils.dip2Px(frameLayout.getContext(), 264.0f);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.e.getLayoutParams();
            layoutParams.height = (C706770RhA.LIZJ(frameLayout.getContext()) - iDip2Px) - ((int) UIUtils.dip2Px(frameLayout.getContext(), 112.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
            layoutParams2.height = C706770RhA.LIZJ(frameLayout.getContext()) - iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams2);
            TimonTransmit.android_view_View_post(this.e, this.j);
            this.i = true;
            Effect effect2 = this.a;
            if (effect2 != null) {
                if (effect2.getHintIcon() != null && this.a.getHintIcon().getUrlList() != null && !this.a.getHintIcon().getUrlList().isEmpty()) {
                    DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.y42);
                    UrlModel urlModelLIZ = C0RV1.LIZ(this.a.getHintIcon());
                    C2312551FXe c2312551FXe = new C2312551FXe(this, frameLayout2);
                    if (draweeView != null && urlModelLIZ.getUrlList() != null && urlModelLIZ.getUrlList().size() != 0) {
                        if (draweeView.getContext() != null) {
                            applicationContext = draweeView.getContext().getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                        ImageRequest[] imageRequestArrCreateImageRequests = AVFrescoHelper.createImageRequests(urlModelLIZ, null, null);
                        if (imageRequestArrCreateImageRequests != null && imageRequestArrCreateImageRequests.length != 0) {
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrCreateImageRequests);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                            AVFrescoHelper.createMonitorListener(c2312551FXe, imageRequestArrCreateImageRequests[0].getSourceUri(), applicationContext, urlModelLIZ);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c2312551FXe);
                            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                            return;
                        }
                        return;
                    }
                    return;
                }
                TimonTransmit.android_view_View_postDelayed(this.e, this.k, 5000L);
            }
        }
    }

    public C2312531FXc(Effect effect, ExtraParams extraParams, C702370Ra4 c702370Ra4) {
        this.a = effect;
        this.b = extraParams;
        this.g = c702370Ra4;
    }
}

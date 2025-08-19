package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0shb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1641240shb extends AbstractC1642150sj4 {
    public final TextView LJI;
    public final HSImageView LJII;
    public final HSImageView LJIIIIZZ;
    public ObjectAnimator LJIIIZ;

    public void LJIIIIZZ(int i, IImageModel imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
    }

    @Override // X.AbstractC1642150sj4, X.InterfaceC1642410sjU
    public final void LIZ() {
        this.LIZIZ.lambda$put$1("data_is_blind_box_banner_present", Boolean.TRUE);
    }

    @Override // X.AbstractC1642150sj4, X.InterfaceC1642410sjU
    public final void LIZIZ() {
        this.LIZIZ.lambda$put$1("data_is_blind_box_banner_present", Boolean.FALSE);
    }

    @Override // X.InterfaceC1642410sjU
    public final void LIZJ() {
        this.LJI.setText("");
        this.LJII.setController(null);
        this.LJIIIIZZ.setController(null);
        ObjectAnimator objectAnimator = this.LJIIIZ;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.LJIIIZ = null;
    }

    @Override // X.AbstractC1642150sj4
    public void LIZLLL() {
        String str;
        C0AYD c0ayd = this.LJFF;
        if (c0ayd != null && (str = c0ayd.e) != null) {
            try {
                InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                Context context = this.LIZJ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC824070WEg.S(context, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.top.gif13", "oclban", "java/lang/Throwable", ProfileManager.VERSION);
                C21223317um.LIZIZ("GiftBannerView", "failed to open uri ".concat(str), th);
            }
        }
    }

    @Override // X.AbstractC1642150sj4
    public final void LJI(C0AYD c0ayd) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.LJFF = c0ayd;
        if (c0ayd != null && c0ayd.d != null) {
            IText iText = c0ayd.a;
            if (iText != null) {
                this.LJI.setText(((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(iText, null));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            String str = c0ayd.b;
            if (str != null) {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.top.gif13", "ascolint3", "java/lang/Throwable", ProfileManager.VERSION);
                    C21223317um.LIZIZ("GiftBannerView", "error parsing color ".concat(str), th);
                }
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
            }
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            gradientDrawable.setCornerRadius(C1641050shI.LIZ(6));
            gradientDrawable.setShape(0);
            this.LJI.setBackground(gradientDrawable);
            LJII(this.LJII, c0ayd.d);
            LJII(this.LJIIIIZZ, c0ayd.c);
            return;
        }
        this.LJI.setText("");
        this.LJII.setController(null);
        this.LJIIIIZZ.setController(null);
        ObjectAnimator objectAnimator = this.LJIIIZ;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.LJIIIZ = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1641240shb(Context context, DataCenter dataCenter) {
        super(R.layout.__res_0x7f0d3844, context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ViewGroup viewGroup = this.LIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jdt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mn__res_0x7f0a5567);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIIZZ = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public final void LJII(HSImageView hSImageView, final IImageModel iImageModel) {
        if (iImageModel == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iImageModel));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0shd
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.LJIIIIZZ(1, iImageModel);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.LJIIIIZZ(0, iImageModel);
            }
        });
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}

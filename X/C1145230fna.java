package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ImageWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145230fna implements InterfaceC1144460fmL {
    public final Context LIZ;
    public final ImageWidget LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;

    @Override // X.InterfaceC1144460fmL
    public final void onDismiss() {
    }

    @Override // X.InterfaceC1144460fmL
    public final void onShow() {
    }

    @Override // X.InterfaceC1144460fmL
    public final View LIZ() {
        final ImageWidget imageWidget = this.LIZIZ;
        final RemoteImageView remoteImageView = new RemoteImageView(this.LIZ);
        remoteImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, new ViewGroup.LayoutParams(0, 0));
        if (imageWidget.getEnlarge()) {
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            float f = this.LIZLLL;
            float f2 = this.LJ;
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(f, f, f2, f2));
        }
        FrescoHelper.bindImage(remoteImageView, imageWidget.getImageUrl(), -1, -1, Bitmap.Config.ARGB_8888, new BaseControllerListener<ImageInfo>() { // from class: X.0fnb
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                int width;
                int iDip2Px;
                ImageInfo imageInfo = (ImageInfo) obj;
                int height = 1;
                if (imageInfo != null) {
                    width = imageInfo.getWidth();
                    height = imageInfo.getHeight();
                } else {
                    width = 1;
                }
                if (imageWidget.getEnlarge()) {
                    iDip2Px = this.LIZJ;
                } else {
                    C1145230fna c1145230fna = this;
                    iDip2Px = c1145230fna.LIZJ - (((int) UIUtils.dip2Px(c1145230fna.LIZ, 30)) * 2);
                }
                int iDip2Px2 = (height * this.LIZJ) / width;
                if (imageWidget.getWidth() != 0 && imageWidget.getHeight() != 0) {
                    iDip2Px = (int) UIUtils.dip2Px(this.LIZ, imageWidget.getWidth());
                    iDip2Px2 = (int) UIUtils.dip2Px(this.LIZ, imageWidget.getHeight());
                }
                ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                layoutParams.width = iDip2Px;
                layoutParams.height = iDip2Px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
            }
        });
        return remoteImageView;
    }

    public C1145230fna(Context context, ImageWidget imageWidget, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageWidget, "imageWidget");
        this.LIZ = context;
        this.LIZIZ = imageWidget;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = f2;
    }
}

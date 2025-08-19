package X;

import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeWebViewDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.15sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20699915sY implements InterfaceC1883700z0f {
    public final /* synthetic */ QRCodeWebViewDialog LIZ;

    @Override // X.InterfaceC1883700z0f
    public final void onLoadFinish() {
        this.LIZ.hideLoading();
        this.LIZ.mShareImageLoaded = true;
    }

    public C20699915sY(QRCodeWebViewDialog qRCodeWebViewDialog) {
        this.LIZ = qRCodeWebViewDialog;
    }

    @Override // X.InterfaceC1883700z0f
    public final void LIZ(ImageInfo imageInfo) {
        if (imageInfo == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this.LIZ.mShareImage, new Runnable() { // from class: X.15sd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        }, 1000L);
        if (imageInfo instanceof CloseableStaticBitmap) {
            this.LIZ.mBitmap = ((CloseableBitmap) imageInfo).getUnderlyingBitmap();
        }
        float width = imageInfo.getWidth();
        float height = imageInfo.getHeight();
        this.LIZ.actualHeight = imageInfo.getHeight();
        this.LIZ.actualWidth = imageInfo.getWidth();
        QRCodeWebViewDialog qRCodeWebViewDialog = this.LIZ;
        float f = width / height;
        qRCodeWebViewDialog.imageViewRatio = f;
        if (f > 1.0f) {
            qRCodeWebViewDialog.imageViewRatio = 1.0f;
            qRCodeWebViewDialog.mShareImage.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        } else if (f < 0.75f) {
            qRCodeWebViewDialog.imageViewRatio = 0.75f;
            qRCodeWebViewDialog.mShareImage.getHierarchy().setActualImageScaleType(C659690PnQ.LIZ);
        } else {
            qRCodeWebViewDialog.mShareImage.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        }
        float f2 = 280;
        QRCodeWebViewDialog qRCodeWebViewDialog2 = this.LIZ;
        float f3 = f2 / qRCodeWebViewDialog2.imageViewRatio;
        float fDip2Px = UIUtils.dip2Px(qRCodeWebViewDialog2.getContext(), f3);
        final LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.LIZ.mShareImage.getLayoutParams();
        layoutParams.height = Math.round(fDip2Px);
        final int iRound = Math.round(UIUtils.dip2Px(this.LIZ.getContext(), f3 - f2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        QRCodeWebViewDialog qRCodeWebViewDialog3 = this.LIZ;
        long j = qRCodeWebViewDialog3.qrImgLoadSucTimeStamp;
        long j2 = jCurrentTimeMillis - j;
        if (j == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(qRCodeWebViewDialog3.mShareImage, layoutParams);
        } else if (j2 > 250) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(qRCodeWebViewDialog3.mShareImage, layoutParams);
            this.LIZ.mShareContent.setTranslationY(-(iRound / 2));
        } else {
            TimonTransmit.android_view_View_postDelayed(qRCodeWebViewDialog3.mShareImage, new Runnable() { // from class: X.15sZ
                @Override // java.lang.Runnable
                public final void run() {
                    C20699915sY c20699915sY = this.a;
                    LinearLayout.LayoutParams layoutParams2 = layoutParams;
                    int i = iRound;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20699915sY.LIZ.mShareImage, layoutParams2);
                    c20699915sY.LIZ.mShareContent.setTranslationY(-(i / 2));
                }
            }, j2);
        }
    }
}

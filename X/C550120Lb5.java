package X;

import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;

/* renamed from: X.0Lb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550120Lb5 {
    public final ImageView LIZ;
    public final ImageView LIZIZ;
    public boolean LIZJ;

    public C550120Lb5(ImageView imageView, ImageView imageView2) {
        this.LIZ = imageView;
        this.LIZIZ = imageView2;
    }

    public final void LIZ(QRCodeTemplateConfig qRCodeTemplateConfig, UrlModel urlModel) {
        ScaleType scaleType;
        String templateQRCodeColor;
        if (urlModel != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            if (this.LIZJ) {
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0851e3);
            }
            lightenImageRequestBuilderLoad.intoImageView(this.LIZ);
            lightenImageRequestBuilderLoad.display();
        }
        if (qRCodeTemplateConfig == null) {
            return;
        }
        if (this.LIZJ && ((templateQRCodeColor = qRCodeTemplateConfig.getTemplateQRCodeColor()) == null || templateQRCodeColor.length() == 0)) {
            ImageView imageView = this.LIZ;
            if (imageView != null) {
                imageView.setBackgroundColor(0);
            }
        } else {
            String templateQRCodeColor2 = qRCodeTemplateConfig.getTemplateQRCodeColor();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(C019X.LIZ(ViewCompat.MEASURED_STATE_MASK, templateQRCodeColor2));
            ImageView imageView2 = this.LIZ;
            if (imageView2 != null) {
                imageView2.setBackground(gradientDrawable);
            }
        }
        if (this.LIZIZ != null) {
            String templateImageUrl = qRCodeTemplateConfig.getTemplateImageUrl();
            if (templateImageUrl != null && templateImageUrl.length() != 0) {
                if (qRCodeTemplateConfig.getTemplateContentMode() == 0) {
                    scaleType = ScaleType.FIT_XY;
                } else {
                    scaleType = ScaleType.CENTER_CROP;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(templateImageUrl);
                lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
                if (this.LIZJ) {
                    lightenImageRequestBuilderLoad2.placeholder(R.drawable.__res_0x7f0851e2);
                }
                lightenImageRequestBuilderLoad2.intoImageView(this.LIZIZ);
                lightenImageRequestBuilderLoad2.display();
            } else {
                this.LIZIZ.setImageDrawable(null);
            }
            this.LIZIZ.setBackgroundColor(C019X.LIZ(0, qRCodeTemplateConfig.getTemplateStartColor()));
        }
    }
}

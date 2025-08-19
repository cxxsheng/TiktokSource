package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.ProductShelfExperimentConfig;

/* renamed from: X.0oKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473310oKk extends AbstractC1469980oFN {
    public static final C1473310oKk LIZIZ = new C1473310oKk();
    public final ProductShelfExperimentConfig LIZ = new SSettingKey<ProductShelfExperimentConfig>() { // from class: X.0oKl
        {
            new ProductShelfExperimentConfig(false, false, false, false, false, false, false);
            new ProductShelfExperimentConfig(false, false, false, false, false, false, false);
        }
    }.getValue();

    @Override // X.AbstractC1469980oFN
    public final boolean LIZ() {
        return this.LIZ.getProductCourseNumShow();
    }

    @Override // X.AbstractC1469980oFN
    public final boolean LIZIZ() {
        return this.LIZ.getProductGiveawayShow();
    }

    @Override // X.AbstractC1469980oFN
    public final boolean LIZJ() {
        return this.LIZ.getProductImgShow();
    }

    @Override // X.AbstractC1469980oFN
    public final boolean LIZLLL() {
        return this.LIZ.getProductListShow();
    }

    @Override // X.AbstractC1469980oFN
    public final boolean LJ() {
        return this.LIZ.getProductPriceShow();
    }

    @Override // X.AbstractC1469980oFN
    public final boolean LJFF() {
        return this.LIZ.getProductTitleShow();
    }

    @Override // X.AbstractC1469980oFN
    public final boolean LJI() {
        return this.LIZ.getProductValidityShow();
    }
}

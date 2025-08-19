package X;

import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;

/* renamed from: X.0O6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618250O6q {
    public static final float[] LIZ(ECShopShareQrCodeInfo eCShopShareQrCodeInfo, ECUrlModel eCUrlModel, float f, float f2) {
        float[] fArr = {f, f2};
        if (eCShopShareQrCodeInfo != null && eCUrlModel != null && eCUrlModel.getWidth() > 0 && eCUrlModel.getHeight() > 0) {
            return new float[]{(eCUrlModel.getWidth() / eCUrlModel.getHeight()) * f2, f2};
        }
        return fArr;
    }
}

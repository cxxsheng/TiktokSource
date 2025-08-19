package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPublicBottomScreenDataType;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPublicBottomScreenProduct;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.15ZO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ZO extends ECApiData {

    @SerializedName("data_type")
    public int a = ECPublicBottomScreenDataType.PRODUCT.getType();

    @SerializedName("product")
    public ECPublicBottomScreenProduct b;

    public final ECPublicBottomScreenProduct LIZ() {
        return this.b;
    }
}

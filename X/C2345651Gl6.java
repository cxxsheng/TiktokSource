package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1Gl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345651Gl6 extends ECApiData {

    @SerializedName("categories")
    public final List<PromotionCategory> a;

    @SerializedName("promotion")
    public final ECPromotion b;

    @SerializedName("promotion_v2")
    public final C0OPG c;

    @SerializedName("server_time")
    public final long d;

    @SerializedName("log_id")
    public final String e;

    public final String LIZ() {
        return this.e;
    }

    public final List<PromotionCategory> LIZIZ() {
        return this.a;
    }

    public final C0OPG LIZJ() {
        return this.c;
    }

    public final ECPromotion getPromotion() {
        return this.b;
    }

    public final long getServerTime() {
        return this.d;
    }
}

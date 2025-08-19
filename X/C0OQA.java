package X;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0OQA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OQA extends ECApiData {

    @SerializedName("promotions")
    public final Map<String, ECPromotion> a;

    @SerializedName("promotions_v2")
    public final Map<String, C0OPG> b;

    @SerializedName("products")
    public final Map<String, ECPromotion> c;

    @SerializedName("products_v2")
    public final Map<String, C0OPG> d;

    @SerializedName("top_promotions")
    public final Map<String, C0OPG> e;

    @SerializedName("server_time")
    public final long f;

    @SerializedName("log_id")
    public final String g;

    public final String LIZ() {
        return this.g;
    }

    public final Map<String, ECPromotion> LIZIZ() {
        return this.c;
    }

    public final Map<String, C0OPG> LIZJ() {
        return this.d;
    }

    public final Map<String, ECPromotion> LIZLLL() {
        return this.a;
    }

    public final Map<String, C0OPG> LJ() {
        return this.b;
    }

    public final Map<String, C0OPG> LJFF() {
        return this.e;
    }

    public final long getServerTime() {
        return this.f;
    }
}

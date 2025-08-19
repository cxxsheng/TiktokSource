package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0A4X, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0A4X extends Extra {

    @SerializedName("coupon")
    public String a;

    @SerializedName("coupon_description")
    public String b;

    @SerializedName("coupon_detail")
    public List<C0A4W> c;

    @SerializedName("rebate_amount")
    public long d;

    @SerializedName("deduct_amount")
    public long e;

    @SerializedName("rebate_message")
    public String f;

    @SerializedName("status")
    public int g;

    @SerializedName("success_toast")
    public String h;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckOrderExtra{coupon='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", couponDescription='");
        sb.append(this.b);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

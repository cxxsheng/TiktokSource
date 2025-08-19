package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0oTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478990oTu {

    @SerializedName("order_id")
    public String LIZ;

    @SerializedName("params")
    public String LIZIZ;

    @SerializedName("pay_type")
    public String LIZJ;

    @IgnoreProtoFieldCheck
    @SerializedName("message")
    public String LIZLLL;

    @IgnoreProtoFieldCheck
    @SerializedName("prompts")
    public String LJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJOrderInfo{orderId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", params='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", payType='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", message='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", prompts='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

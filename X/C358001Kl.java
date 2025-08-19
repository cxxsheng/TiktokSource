package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358001Kl {

    @SerializedName("decode_before_mall")
    public Integer LIZ;

    @SerializedName("decode_in_mall")
    public Integer LIZIZ;

    @SerializedName("async_decode_cards")
    public List<ECHybridLynxPreDecodeConfigDTO> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358001Kl)) {
            return false;
        }
        C358001Kl c358001Kl = (C358001Kl) obj;
        return Intrinsics.areEqual(this.LIZ, c358001Kl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c358001Kl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c358001Kl.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<ECHybridLynxPreDecodeConfigDTO> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPreDecodeConfig(decodeBeforeMall=");
        sb.append(this.LIZ);
        sb.append(", decodeInMall=");
        sb.append(this.LIZIZ);
        sb.append(", async_decode_cards=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECHybridLynxPreDecodeConfigDTO> LIZ() {
        return this.LIZJ;
    }

    public C358001Kl() {
        this(null, null, null);
    }

    public C358001Kl(Integer num, Integer num2, List<ECHybridLynxPreDecodeConfigDTO> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
    }
}

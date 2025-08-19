package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966690b9c {

    @SerializedName("compose_params_page_key")
    public final List<String> LIZ;

    @SerializedName("block_rules_list")
    public final List<Map<String, String>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966690b9c)) {
            return false;
        }
        C966690b9c c966690b9c = (C966690b9c) obj;
        return Intrinsics.areEqual(this.LIZ, c966690b9c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966690b9c.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Map<String, String>> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliveryGoodsDetailCacheSettingInfo(composeParamsPageKey=");
        sb.append(this.LIZ);
        sb.append(", cacheBlockRulesList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Map<String, String>> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C966690b9c() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C966690b9c(List<String> list, List<? extends Map<String, String>> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}

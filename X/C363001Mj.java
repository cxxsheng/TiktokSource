package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363001Mj {

    @SerializedName("cache_card_impression")
    public final List<C01X9> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C363001Mj) && Intrinsics.areEqual(this.LIZ, ((C363001Mj) obj).LIZ);
    }

    public final int hashCode() {
        List<C01X9> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallRecommendComm(cacheCardImpression=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C363001Mj() {
        this(null);
    }

    public C363001Mj(List<C01X9> list) {
        this.LIZ = list;
    }
}

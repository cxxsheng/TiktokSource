package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Muo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587830Muo {
    public final Long LIZ;
    public final String LIZIZ;
    public final Map<String, ECHybridNetworkDTO> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587830Muo)) {
            return false;
        }
        C587830Muo c587830Muo = (C587830Muo) obj;
        return Intrinsics.areEqual(this.LIZ, c587830Muo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c587830Muo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c587830Muo.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridPrefetchApiConfigLoadResult(version=");
        sb.append(this.LIZ);
        sb.append(", minSupportAppVersion=");
        sb.append(this.LIZIZ);
        sb.append(", networkDtoMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C587830Muo(Long l, Map networkDtoMap, String str) {
        Intrinsics.checkNotNullParameter(networkDtoMap, "networkDtoMap");
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = networkDtoMap;
    }
}

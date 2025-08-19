package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587960Mv1 {
    public final String LIZ;
    public final Long LIZIZ;
    public final ECHybridConfigDTO LIZJ;
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587960Mv1)) {
            return false;
        }
        C587960Mv1 c587960Mv1 = (C587960Mv1) obj;
        return Intrinsics.areEqual(this.LIZ, c587960Mv1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c587960Mv1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c587960Mv1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c587960Mv1.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        ECHybridConfigDTO eCHybridConfigDTO = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCHybridConfigDTO == null ? 0 : eCHybridConfigDTO.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoConfigValidRes(from=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", configDto=");
        sb.append(this.LIZJ);
        sb.append(", extraParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C587960Mv1(String str, Long l, ECHybridConfigDTO eCHybridConfigDTO, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = eCHybridConfigDTO;
        this.LIZLLL = map;
    }
}

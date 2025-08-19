package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Np4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609750Np4 {

    @SerializedName("other_info")
    public final C609640Not LIZ;

    @SerializedName("sections")
    public final List<C0NP9> LIZIZ;

    @SerializedName("feed")
    public final ECHybridListDTO LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609750Np4)) {
            return false;
        }
        C609750Np4 c609750Np4 = (C609750Np4) obj;
        return Intrinsics.areEqual(this.LIZ, c609750Np4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609750Np4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609750Np4.LIZJ);
    }

    public final int hashCode() {
        C609640Not c609640Not = this.LIZ;
        int iHashCode = (c609640Not == null ? 0 : c609640Not.hashCode()) * 31;
        List<C0NP9> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ECHybridListDTO eCHybridListDTO = this.LIZJ;
        return iHashCode2 + (eCHybridListDTO != null ? eCHybridListDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowHeaderBffDataDTO(headerOtherInfo=");
        sb.append(this.LIZ);
        sb.append(", sections=");
        sb.append(this.LIZIZ);
        sb.append(", hybridListDTO=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C609640Not LIZ() {
        return this.LIZ;
    }

    public final ECHybridListDTO LIZIZ() {
        return this.LIZJ;
    }

    public final List<C0NP9> LIZJ() {
        return this.LIZIZ;
    }

    public C609750Np4() {
        this(null, null, null);
    }

    public C609750Np4(C609640Not c609640Not, List<C0NP9> list, ECHybridListDTO eCHybridListDTO) {
        this.LIZ = c609640Not;
        this.LIZIZ = list;
        this.LIZJ = eCHybridListDTO;
    }
}

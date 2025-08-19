package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964040b5L implements InterfaceC966000b8V {

    @SerializedName("left_cta_container_configs")
    public List<C2309121FJz> LIZ;

    @SerializedName("right_cta_container_configs")
    public List<C2309121FJz> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964040b5L)) {
            return false;
        }
        C964040b5L c964040b5L = (C964040b5L) obj;
        return Intrinsics.areEqual(this.LIZ, c964040b5L.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964040b5L.LIZIZ);
    }

    public final int hashCode() {
        List<C2309121FJz> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C2309121FJz> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CtaSpacingConfig(leftCtaContainerConfigs=");
        sb.append(this.LIZ);
        sb.append(", rightCtaContainerConfigs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2309121FJz> LIZ() {
        return this.LIZ;
    }

    public final List<C2309121FJz> LIZIZ() {
        return this.LIZIZ;
    }

    public C964040b5L() {
        this(null, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZ, this.LIZIZ);
    }

    public C964040b5L(List<C2309121FJz> list, List<C2309121FJz> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}

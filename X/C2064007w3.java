package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07w3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2064007w3 {

    @SerializedName("enable_use_biz")
    public final Boolean LIZ;

    @SerializedName("target_pages")
    public final List<C967690bBE> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2064007w3)) {
            return false;
        }
        C2064007w3 c2064007w3 = (C2064007w3) obj;
        return Intrinsics.areEqual(this.LIZ, c2064007w3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2064007w3.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<C967690bBE> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HunterBizConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", targetPageConfigs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<C967690bBE> LIZIZ() {
        return this.LIZIZ;
    }

    public C2064007w3() {
        this(null, null);
    }

    public C2064007w3(Boolean bool, List<C967690bBE> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }
}

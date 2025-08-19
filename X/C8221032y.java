package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8221032y {

    @SerializedName("match")
    public final List<C1886440z55> LIZ;

    @SerializedName("replace_domain")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8221032y)) {
            return false;
        }
        C8221032y c8221032y = (C8221032y) obj;
        return Intrinsics.areEqual(this.LIZ, c8221032y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c8221032y.LIZIZ);
    }

    public final int hashCode() {
        List<C1886440z55> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HostReplaceMatchConfig(match=");
        sb.append(this.LIZ);
        sb.append(", replaceDomain=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1886440z55> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C8221032y() {
        this(null, null);
    }

    public C8221032y(List<C1886440z55> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}

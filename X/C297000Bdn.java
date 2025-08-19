package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297000Bdn {

    @SerializedName("tab")
    public List<C0CY9> LIZ;

    @SerializedName("snackbar")
    public C296990Bdm LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C297000Bdn)) {
            return false;
        }
        C297000Bdn c297000Bdn = (C297000Bdn) obj;
        return Intrinsics.areEqual(this.LIZ, c297000Bdn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c297000Bdn.LIZIZ);
    }

    public final int hashCode() {
        List<C0CY9> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C296990Bdm c296990Bdm = this.LIZIZ;
        return iHashCode + (c296990Bdm != null ? c296990Bdm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigLegacy(tab=");
        sb.append(this.LIZ);
        sb.append(", snackbar=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0CY9> LIZ() {
        return this.LIZ;
    }

    public C297000Bdn() {
        this(null, null);
    }

    public C297000Bdn(List<C0CY9> list, C296990Bdm c296990Bdm) {
        this.LIZ = list;
        this.LIZIZ = c296990Bdm;
    }
}

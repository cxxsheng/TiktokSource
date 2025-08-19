package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366201Np {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("value")
    public final List<C01PN> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366201Np)) {
            return false;
        }
        C366201Np c366201Np = (C366201Np) obj;
        return Intrinsics.areEqual(this.LIZ, c366201Np.LIZ) && Intrinsics.areEqual(this.LIZIZ, c366201Np.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c366201Np.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C01PN> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoEntity(key=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C01PN> LIZJ() {
        return this.LIZJ;
    }

    public C366201Np() {
        this(null, null, null);
    }

    public C366201Np(String str, String str2, List<C01PN> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}

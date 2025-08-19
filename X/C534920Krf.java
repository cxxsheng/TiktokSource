package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Krf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534920Krf {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("asci_name")
    public final String LIZIZ;

    @SerializedName("local_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534920Krf)) {
            return false;
        }
        C534920Krf c534920Krf = (C534920Krf) obj;
        return Intrinsics.areEqual(this.LIZ, c534920Krf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534920Krf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534920Krf.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Location(name=");
        sb.append(this.LIZ);
        sb.append(", asciName=");
        sb.append(this.LIZIZ);
        sb.append(", localID=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C534920Krf() {
        this(null, null, null);
    }

    public C534920Krf(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

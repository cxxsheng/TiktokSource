package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Krd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534900Krd {

    @SerializedName("ASCIName")
    public final String LIZ;

    @SerializedName("Name")
    public final String LIZIZ;

    @SerializedName("LocalID")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534900Krd)) {
            return false;
        }
        C534900Krd c534900Krd = (C534900Krd) obj;
        return Intrinsics.areEqual(this.LIZ, c534900Krd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534900Krd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534900Krd.LIZJ);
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
        sb.append("Name(asciName=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", localID=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C534900Krd() {
        this(null, null, null);
    }

    public C534900Krd(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

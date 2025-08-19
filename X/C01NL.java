package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NL {

    @SerializedName("ios_1128")
    public final String LIZ;

    @SerializedName("ios_1112")
    public final String LIZIZ;

    @SerializedName("android_1128")
    public final String LIZJ;

    @SerializedName("android_1112")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01NL)) {
            return false;
        }
        C01NL c01nl = (C01NL) obj;
        return Intrinsics.areEqual(this.LIZ, c01nl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01nl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01nl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01nl.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinSupportVersion(iosForDY=");
        sb.append(this.LIZ);
        sb.append(", iosForHS=");
        sb.append(this.LIZIZ);
        sb.append(", androidForDY=");
        sb.append(this.LIZJ);
        sb.append(", androidForHS=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NL(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXT {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("sdk_key")
    public final String LIZIZ;

    @SerializedName("v_codec")
    public final String LIZJ;

    @SerializedName("resolution")
    public final String LIZLLL;

    @SerializedName("level")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AXT)) {
            return false;
        }
        C0AXT c0axt = (C0AXT) obj;
        return Intrinsics.areEqual(this.LIZ, c0axt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0axt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0axt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0axt.LIZLLL) && Intrinsics.areEqual(this.LJ, c0axt.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveQuality(name=");
        sb.append(this.LIZ);
        sb.append(", sdkKey=");
        sb.append(this.LIZIZ);
        sb.append(", vCodec=");
        sb.append(this.LIZJ);
        sb.append(", resolution=");
        sb.append(this.LIZLLL);
        sb.append(", level=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public C0AXT() {
        this(null, null, null, null, null);
    }

    public C0AXT(String str, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919770zwq {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("unshow")
    public final boolean LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    @SerializedName("dialog_width")
    public final int LIZLLL;

    @SerializedName("dialog_height")
    public final int LJ;

    @SerializedName("qr_config")
    public final C1919050zvg LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919770zwq)) {
            return false;
        }
        C1919770zwq c1919770zwq = (C1919770zwq) obj;
        return Intrinsics.areEqual(this.LIZ, c1919770zwq.LIZ) && this.LIZIZ == c1919770zwq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1919770zwq.LIZJ) && this.LIZLLL == c1919770zwq.LIZLLL && this.LJ == c1919770zwq.LJ && Intrinsics.areEqual(this.LJFF, c1919770zwq.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        C1919050zvg c1919050zvg = this.LJFF;
        return iHashCode2 + (c1919050zvg != null ? c1919050zvg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowInfo(url=");
        sb.append(this.LIZ);
        sb.append(", unShow=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", dialogWidth=");
        sb.append(this.LIZLLL);
        sb.append(", dialogHeight=");
        sb.append(this.LJ);
        sb.append(", qrConfig=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final C1919050zvg LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1919770zwq() {
        this(null, false, null, 0, 0, null);
    }

    public C1919770zwq(String str, boolean z, String str2, int i, int i2, C1919050zvg c1919050zvg) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = c1919050zvg;
    }
}

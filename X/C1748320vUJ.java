package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748320vUJ {

    @SerializedName("offset")
    public final int LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("polling")
    public final int LIZJ;

    @SerializedName("etag")
    public final String LIZLLL;

    @SerializedName("peer_sec_uid")
    public final String LJ;

    @SerializedName("test_panel")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748320vUJ)) {
            return false;
        }
        C1748320vUJ c1748320vUJ = (C1748320vUJ) obj;
        return this.LIZ == c1748320vUJ.LIZ && this.LIZIZ == c1748320vUJ.LIZIZ && this.LIZJ == c1748320vUJ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1748320vUJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1748320vUJ.LJ) && this.LJFF == c1748320vUJ.LJFF;
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloneXMultiRequest(offSet=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", polling=");
        sb.append(this.LIZJ);
        sb.append(", etag=");
        sb.append(this.LIZLLL);
        sb.append(", secUid=");
        sb.append(this.LJ);
        sb.append(", testPanel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1748320vUJ() {
        this(0, 50, 0, "", "", 0);
    }

    public C1748320vUJ(int i, int i2, int i3, String str, String str2, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i4;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748330vUK {

    @SerializedName("offset")
    public final int LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("polling")
    public final int LIZJ;

    @SerializedName("etag")
    public final String LIZLLL;

    @SerializedName("need_icon")
    public final int LJ;

    @SerializedName("test_panel")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748330vUK)) {
            return false;
        }
        C1748330vUK c1748330vUK = (C1748330vUK) obj;
        return this.LIZ == c1748330vUK.LIZ && this.LIZIZ == c1748330vUK.LIZIZ && this.LIZJ == c1748330vUK.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1748330vUK.LIZLLL) && this.LJ == c1748330vUK.LJ && this.LJFF == c1748330vUK.LJFF;
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloneXSelfRequest(offSet=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", polling=");
        sb.append(this.LIZJ);
        sb.append(", etag=");
        sb.append(this.LIZLLL);
        sb.append(", needIcon=");
        sb.append(this.LJ);
        sb.append(", testPanel=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1748330vUK() {
        this(0, 50, 0, "", 0, 0);
    }

    public C1748330vUK(int i, int i2, int i3, String str, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = i4;
        this.LJFF = i5;
    }
}

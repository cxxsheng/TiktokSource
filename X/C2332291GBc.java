package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332291GBc {

    @SerializedName("worker")
    public Boolean LIZ;

    @SerializedName("public_path")
    public String LIZIZ;

    @SerializedName("page_name")
    public String LIZJ;

    @SerializedName("snapshot")
    public Boolean LIZLLL;

    @SerializedName("nsr")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2332291GBc)) {
            return false;
        }
        C2332291GBc c2332291GBc = (C2332291GBc) obj;
        return Intrinsics.areEqual(this.LIZ, c2332291GBc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2332291GBc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2332291GBc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2332291GBc.LIZLLL) && Intrinsics.areEqual(this.LJ, c2332291GBc.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InlineManifest(worker=");
        sb.append(this.LIZ);
        sb.append(", publicPath=");
        sb.append(this.LIZIZ);
        sb.append(", pageName=");
        sb.append(this.LIZJ);
        sb.append(", snapshot=");
        sb.append(this.LIZLLL);
        sb.append(", nsr=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public C2332291GBc(Boolean bool, String str, String str2, Boolean bool2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool2;
        this.LJ = bool3;
    }
}

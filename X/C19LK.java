package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19LK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LK {

    @SerializedName("homepage_hot")
    public final C1760700voH LIZ;

    @SerializedName("others_homepage")
    public final C1760700voH LIZIZ;

    @SerializedName("homepage_hangout")
    public final C1760700voH LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19LK)) {
            return false;
        }
        C19LK c19lk = (C19LK) obj;
        return Intrinsics.areEqual(this.LIZ, c19lk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19lk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19lk.LIZJ);
    }

    public final int hashCode() {
        C1760700voH c1760700voH = this.LIZ;
        int iHashCode = (c1760700voH == null ? 0 : c1760700voH.hashCode()) * 31;
        C1760700voH c1760700voH2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1760700voH2 == null ? 0 : c1760700voH2.hashCode())) * 31;
        C1760700voH c1760700voH3 = this.LIZJ;
        return iHashCode2 + (c1760700voH3 != null ? c1760700voH3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBottomBtnExitConfig(homepageConfig=");
        sb.append(this.LIZ);
        sb.append(", othersHomepageConfig=");
        sb.append(this.LIZIZ);
        sb.append(", hangoutConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1760700voH LIZ() {
        return this.LIZJ;
    }

    public final C1760700voH LIZIZ() {
        return this.LIZ;
    }

    public final C1760700voH LIZJ() {
        return this.LIZIZ;
    }

    public C19LK() {
        this(null, null, null);
    }

    public C19LK(C1760700voH c1760700voH, C1760700voH c1760700voH2, C1760700voH c1760700voH3) {
        this.LIZ = c1760700voH;
        this.LIZIZ = c1760700voH2;
        this.LIZJ = c1760700voH3;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19LL, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LL {

    @SerializedName("homepage_hot")
    public final C1098510eaE LIZ;

    @SerializedName("others_homepage")
    public final C1098510eaE LIZIZ;

    @SerializedName("homepage_hangout")
    public final C1098510eaE LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19LL)) {
            return false;
        }
        C19LL c19ll = (C19LL) obj;
        return Intrinsics.areEqual(this.LIZ, c19ll.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19ll.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19ll.LIZJ);
    }

    public final int hashCode() {
        C1098510eaE c1098510eaE = this.LIZ;
        int iHashCode = (c1098510eaE == null ? 0 : c1098510eaE.hashCode()) * 31;
        C1098510eaE c1098510eaE2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1098510eaE2 == null ? 0 : c1098510eaE2.hashCode())) * 31;
        C1098510eaE c1098510eaE3 = this.LIZJ;
        return iHashCode2 + (c1098510eaE3 != null ? c1098510eaE3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBottomBtnFreqConfig(homepageConfig=");
        sb.append(this.LIZ);
        sb.append(", othersHomepageConfig=");
        sb.append(this.LIZIZ);
        sb.append(", hangoutConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1098510eaE LIZ() {
        return this.LIZJ;
    }

    public final C1098510eaE LIZIZ() {
        return this.LIZ;
    }

    public final C1098510eaE LIZJ() {
        return this.LIZIZ;
    }

    public C19LL() {
        this(null, null, null);
    }

    public C19LL(C1098510eaE c1098510eaE, C1098510eaE c1098510eaE2, C1098510eaE c1098510eaE3) {
        this.LIZ = c1098510eaE;
        this.LIZIZ = c1098510eaE2;
        this.LIZJ = c1098510eaE3;
    }
}

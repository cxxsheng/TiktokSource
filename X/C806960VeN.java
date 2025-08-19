package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806960VeN {

    @SerializedName("qzone_sns")
    public final C806950VeM LIZ;

    @SerializedName("weixin")
    public final C806950VeM LIZIZ;

    @SerializedName("weixin_fail")
    public final C806950VeM LIZJ;

    @SerializedName("learn_more_link")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C806960VeN)) {
            return false;
        }
        C806960VeN c806960VeN = (C806960VeN) obj;
        return Intrinsics.areEqual(this.LIZ, c806960VeN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c806960VeN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c806960VeN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c806960VeN.LIZLLL);
    }

    public final int hashCode() {
        C806950VeM c806950VeM = this.LIZ;
        int iHashCode = (c806950VeM == null ? 0 : c806950VeM.hashCode()) * 31;
        C806950VeM c806950VeM2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c806950VeM2 == null ? 0 : c806950VeM2.hashCode())) * 31;
        C806950VeM c806950VeM3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c806950VeM3 == null ? 0 : c806950VeM3.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdPartyLoginDialog(qqText=");
        sb.append(this.LIZ);
        sb.append(", weixinText=");
        sb.append(this.LIZIZ);
        sb.append(", weixinFailText=");
        sb.append(this.LIZJ);
        sb.append(", learnMoreLink=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C806950VeM LIZ() {
        return this.LIZ;
    }

    public final C806950VeM LIZIZ() {
        return this.LIZJ;
    }

    public final C806950VeM LIZJ() {
        return this.LIZIZ;
    }

    public C806960VeN() {
        this(null, null, null, null);
    }

    public C806960VeN(C806950VeM c806950VeM, C806950VeM c806950VeM2, C806950VeM c806950VeM3, String str) {
        this.LIZ = c806950VeM;
        this.LIZIZ = c806950VeM2;
        this.LIZJ = c806950VeM3;
        this.LIZLLL = str;
    }
}

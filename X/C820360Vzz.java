package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820360Vzz {

    @SerializedName("items")
    public final List<C778950UaI> LIZ;

    @SerializedName("top_desc")
    public final String LIZIZ;

    @SerializedName("top_desc_without_stranger")
    public final String LIZJ;

    @SerializedName("bottom_desc")
    public final String LIZLLL;

    @SerializedName("bottom_desc_without_stranger")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C820360Vzz)) {
            return false;
        }
        C820360Vzz c820360Vzz = (C820360Vzz) obj;
        return Intrinsics.areEqual(this.LIZ, c820360Vzz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c820360Vzz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c820360Vzz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c820360Vzz.LIZLLL) && Intrinsics.areEqual(this.LJ, c820360Vzz.LJ);
    }

    public final int hashCode() {
        List<C778950UaI> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyOneKeyGuardConfig(items=");
        sb.append(this.LIZ);
        sb.append(", topDesc=");
        sb.append(this.LIZIZ);
        sb.append(", topDescWithoutStranger=");
        sb.append(this.LIZJ);
        sb.append(", bottomDesc=");
        sb.append(this.LIZLLL);
        sb.append(", bottomDescWithoutStranger=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final List<C778950UaI> LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C820360Vzz() {
        this(null, null, null, null, null);
    }

    public C820360Vzz(List<C778950UaI> list, String str, String str2, String str3, String str4) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AddictionMaskStructList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317950kIA {

    @SerializedName("relax_day")
    public final AddictionMaskStructList LIZ;

    @SerializedName("relax_night")
    public final AddictionMaskStructList LIZIZ;

    @SerializedName("sleep")
    public final AddictionMaskStructList LIZJ;

    @SerializedName("block")
    public final AddictionMaskStructList LIZLLL;

    @SerializedName("block_night")
    public final AddictionMaskStructList LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317950kIA)) {
            return false;
        }
        C1317950kIA c1317950kIA = (C1317950kIA) obj;
        return Intrinsics.areEqual(this.LIZ, c1317950kIA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317950kIA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317950kIA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317950kIA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1317950kIA.LJ);
    }

    public final int hashCode() {
        AddictionMaskStructList addictionMaskStructList = this.LIZ;
        int iHashCode = (addictionMaskStructList == null ? 0 : addictionMaskStructList.hashCode()) * 31;
        AddictionMaskStructList addictionMaskStructList2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (addictionMaskStructList2 == null ? 0 : addictionMaskStructList2.hashCode())) * 31;
        AddictionMaskStructList addictionMaskStructList3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (addictionMaskStructList3 == null ? 0 : addictionMaskStructList3.hashCode())) * 31;
        AddictionMaskStructList addictionMaskStructList4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (addictionMaskStructList4 == null ? 0 : addictionMaskStructList4.hashCode())) * 31;
        AddictionMaskStructList addictionMaskStructList5 = this.LJ;
        return iHashCode4 + (addictionMaskStructList5 != null ? addictionMaskStructList5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalMaskAweme(relaxDayAwemesList=");
        sb.append(this.LIZ);
        sb.append(", relaxNightAwemesList=");
        sb.append(this.LIZIZ);
        sb.append(", sleepAwemesList=");
        sb.append(this.LIZJ);
        sb.append(", blockDayAwemesList=");
        sb.append(this.LIZLLL);
        sb.append(", blockNightAwemesList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AddictionMaskStructList LIZ() {
        return this.LIZLLL;
    }

    public final AddictionMaskStructList LIZIZ() {
        return this.LJ;
    }

    public final AddictionMaskStructList LIZJ() {
        return this.LIZ;
    }

    public final AddictionMaskStructList LIZLLL() {
        return this.LIZIZ;
    }

    public final AddictionMaskStructList LJ() {
        return this.LIZJ;
    }

    public C1317950kIA() {
        this(null, null, null, null, null);
    }

    public C1317950kIA(AddictionMaskStructList addictionMaskStructList, AddictionMaskStructList addictionMaskStructList2, AddictionMaskStructList addictionMaskStructList3, AddictionMaskStructList addictionMaskStructList4, AddictionMaskStructList addictionMaskStructList5) {
        this.LIZ = addictionMaskStructList;
        this.LIZIZ = addictionMaskStructList2;
        this.LIZJ = addictionMaskStructList3;
        this.LIZLLL = addictionMaskStructList4;
        this.LJ = addictionMaskStructList5;
    }
}

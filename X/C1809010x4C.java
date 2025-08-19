package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809010x4C {

    @SerializedName("items")
    public final List<C1808910x42> LIZ;

    @SerializedName("self_item")
    public final C1809020x4D LIZIZ;

    @SerializedName("page_num")
    public final int LIZJ;

    @SerializedName("total_num")
    public final int LIZLLL;

    @SerializedName("self_user_info")
    public final C1808980x49 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1809010x4C)) {
            return false;
        }
        C1809010x4C c1809010x4C = (C1809010x4C) obj;
        return Intrinsics.areEqual(this.LIZ, c1809010x4C.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1809010x4C.LIZIZ) && this.LIZJ == c1809010x4C.LIZJ && this.LIZLLL == c1809010x4C.LIZLLL && Intrinsics.areEqual(this.LJ, c1809010x4C.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1809020x4D c1809020x4D = this.LIZIZ;
        return ((((((iHashCode + (c1809020x4D == null ? 0 : c1809020x4D.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetRankListDataResponse(items=");
        sb.append(this.LIZ);
        sb.append(", selfItem=");
        sb.append(this.LIZIZ);
        sb.append(", pageNum=");
        sb.append(this.LIZJ);
        sb.append(", totalNum=");
        sb.append(this.LIZLLL);
        sb.append(", selfUserInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1808910x42> LIZ() {
        return this.LIZ;
    }

    public final C1809020x4D LIZIZ() {
        return this.LIZIZ;
    }

    public final C1808980x49 LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1809010x4C(List<C1808910x42> items, C1809020x4D c1809020x4D, int i, int i2, C1808980x49 selfUserInfo) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(selfUserInfo, "selfUserInfo");
        this.LIZ = items;
        this.LIZIZ = c1809020x4D;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = selfUserInfo;
    }
}

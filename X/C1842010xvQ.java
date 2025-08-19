package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842010xvQ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("recommend_thre")
    public final float LIZIZ;

    @SerializedName("insert_contact_list")
    public final List<C1841730xuy> LIZJ;

    @SerializedName("history_share_insert_min_day")
    public final int LIZLLL;

    @SerializedName("insert_start_index")
    public final int LJ;

    @SerializedName("low_share_relation_value")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1842010xvQ)) {
            return false;
        }
        C1842010xvQ c1842010xvQ = (C1842010xvQ) obj;
        return this.LIZ == c1842010xvQ.LIZ && Float.compare(this.LIZIZ, c1842010xvQ.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1842010xvQ.LIZJ) && this.LIZLLL == c1842010xvQ.LIZLLL && this.LJ == c1842010xvQ.LJ && this.LJFF == c1842010xvQ.LJFF;
    }

    public final int hashCode() {
        int iFloatToIntBits = (((this.LIZ ? 1231 : 1237) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        List<C1841730xuy> list = this.LIZJ;
        return ((((((iFloatToIntBits + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImShareCandidateReduceInfo(enable=");
        sb.append(this.LIZ);
        sb.append(", recommendThre=");
        sb.append(this.LIZIZ);
        sb.append(", insertContactList=");
        sb.append(this.LIZJ);
        sb.append(", historyShareInsertMinDay=");
        sb.append(this.LIZLLL);
        sb.append(", insertStartIndex=");
        sb.append(this.LJ);
        sb.append(", lowShareRelationValue=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C1841730xuy> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final float LJFF() {
        return this.LIZIZ;
    }

    public C1842010xvQ() {
        this(false, 0.0f, null, -1, 0, 0);
    }

    public C1842010xvQ(boolean z, float f, List<C1841730xuy> list, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = list;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
    }
}

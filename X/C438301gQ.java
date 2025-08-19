package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438301gQ {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("run_on_work_thread")
    public final boolean LIZJ;

    @SerializedName("subscribe_event_list")
    public final List<String> LIZLLL;

    @SerializedName("lifecycle_broadcast_list")
    public final List<String> LJ;

    @SerializedName("notice_type_list")
    public final List<Integer> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C438301gQ)) {
            return false;
        }
        C438301gQ c438301gQ = (C438301gQ) obj;
        return this.LIZ == c438301gQ.LIZ && Intrinsics.areEqual(this.LIZIZ, c438301gQ.LIZIZ) && this.LIZJ == c438301gQ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c438301gQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c438301gQ.LJ) && Intrinsics.areEqual(this.LJFF, c438301gQ.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJFF;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMJsRuntimeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", runOnWorkThread=");
        sb.append(this.LIZJ);
        sb.append(", subscribeEventList=");
        sb.append(this.LIZLLL);
        sb.append(", broadCastEventList=");
        sb.append(this.LJ);
        sb.append(", noticeTypeList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public C438301gQ() {
        this(0, null, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C438301gQ(int i, String str, boolean z, List<String> list, List<String> list2, List<Integer> list3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = list3;
    }
}

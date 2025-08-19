package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OJ {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("success_list")
    public final ArrayList<Long> LIZJ;

    @SerializedName("fail_list")
    public final ArrayList<Long> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OJ)) {
            return false;
        }
        C01OJ c01oj = (C01OJ) obj;
        return Intrinsics.areEqual(this.LIZ, c01oj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01oj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01oj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01oj.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<Long> arrayList = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<Long> arrayList2 = this.LIZLLL;
        return iHashCode3 + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadAppointmentAllResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", successList=");
        sb.append(this.LIZJ);
        sb.append(", failList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final ArrayList<Long> LIZIZ() {
        return this.LIZJ;
    }

    public C01OJ() {
        this(-1, null, null, null);
    }

    public C01OJ(Integer num, String str, ArrayList<Long> arrayList, ArrayList<Long> arrayList2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
        this.LIZLLL = arrayList2;
    }
}

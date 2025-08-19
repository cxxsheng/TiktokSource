package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OK {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("appointment_id")
    public final ArrayList<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OK)) {
            return false;
        }
        C01OK c01ok = (C01OK) obj;
        return Intrinsics.areEqual(this.LIZ, c01ok.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ok.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ok.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<String> arrayList = this.LIZJ;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadAppointmentAllLongVideoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", successList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZJ;
    }

    public C01OK() {
        this(-1, null, null);
    }

    public C01OK(Integer num, String str, ArrayList<String> arrayList) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
    }
}

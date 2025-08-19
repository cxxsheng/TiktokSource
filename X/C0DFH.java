package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFH {

    @SerializedName("group_id")
    public final String LIZ;

    @SerializedName("author_id")
    public final String LIZIZ;

    @SerializedName("trigger_mode")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DFH)) {
            return false;
        }
        C0DFH c0dfh = (C0DFH) obj;
        return Intrinsics.areEqual(this.LIZ, c0dfh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dfh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dfh.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaInflowAutoExpandModel(groupId=");
        sb.append(this.LIZ);
        sb.append(", authorId=");
        sb.append(this.LIZIZ);
        sb.append(", triggerMode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C0DFH() {
        this(null, null, null);
    }

    public C0DFH(String str, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
    }
}

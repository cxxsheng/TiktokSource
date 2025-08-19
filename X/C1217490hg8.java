package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217490hg8 {

    @SerializedName("action_name")
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    @SerializedName("enter_from")
    public final String LIZJ;

    @SerializedName("trigger_source")
    public final String LIZLLL;

    @SerializedName("pitaya_trace_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1217490hg8)) {
            return false;
        }
        C1217490hg8 c1217490hg8 = (C1217490hg8) obj;
        return Intrinsics.areEqual(this.LIZ, c1217490hg8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1217490hg8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1217490hg8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1217490hg8.LIZLLL) && Intrinsics.areEqual(this.LJ, c1217490hg8.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaButtonShowMessage(actionName=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", triggerSource=");
        sb.append(this.LIZLLL);
        sb.append(", pitayaTraceId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1217490hg8() {
        this(null, null, null, null, null);
    }

    public C1217490hg8(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}

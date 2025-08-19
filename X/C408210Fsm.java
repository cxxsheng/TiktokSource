package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408210Fsm {

    @SerializedName("action_name")
    public final String LIZ;

    @SerializedName("version")
    public final Long LIZIZ;

    @SerializedName("enter_from")
    public final String LIZJ;

    @SerializedName("pitaya_trace_id")
    public final String LIZLLL;

    @SerializedName("aweme_list")
    public final List<C20273914Ek> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408210Fsm)) {
            return false;
        }
        C408210Fsm c408210Fsm = (C408210Fsm) obj;
        return Intrinsics.areEqual(this.LIZ, c408210Fsm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408210Fsm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408210Fsm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408210Fsm.LIZLLL) && Intrinsics.areEqual(this.LJ, c408210Fsm.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C20273914Ek> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaToNativeMessage(actionName=");
        sb.append(this.LIZ);
        sb.append(", timeStamp=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", pitayaTraceId=");
        sb.append(this.LIZLLL);
        sb.append(", awemeList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C20273914Ek> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C408210Fsm() {
        this(null, null, null, null, null);
    }

    public C408210Fsm(String str, Long l, String str2, String str3, List<C20273914Ek> list) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list;
    }
}

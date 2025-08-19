package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.creama.PineappleTaskParams;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319200CWl {

    @SerializedName("pfp_activity_msg_map")
    public Map<String, PineappleTaskParams> LIZ;

    @SerializedName("pfp_activity_control_status")
    public final Map<String, Boolean> LIZIZ;

    @SerializedName("pfp_activity_uniqueId_msg")
    public final Map<String, List<String>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319200CWl)) {
            return false;
        }
        C319200CWl c319200CWl = (C319200CWl) obj;
        return Intrinsics.areEqual(this.LIZ, c319200CWl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319200CWl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319200CWl.LIZJ);
    }

    public final int hashCode() {
        Map<String, PineappleTaskParams> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Boolean> map2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<String>> map3 = this.LIZJ;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PFPActivityData(msgMap=");
        sb.append(this.LIZ);
        sb.append(", controlStatus=");
        sb.append(this.LIZIZ);
        sb.append(", uniqueIdToMsgId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Boolean> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, PineappleTaskParams> LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZJ() {
        return this.LIZJ;
    }

    public C319200CWl() {
        this(null, null, null);
    }

    public final void LIZLLL(Map<String, PineappleTaskParams> map) {
        this.LIZ = map;
    }

    public C319200CWl(Map<String, PineappleTaskParams> map, Map<String, Boolean> map2, Map<String, List<String>> map3) {
        this.LIZ = map;
        this.LIZIZ = map2;
        this.LIZJ = map3;
    }
}

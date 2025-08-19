package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.configdata.GetDataOpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21324518Qm {

    @SerializedName("op_type")
    public final int LIZ;

    @SerializedName("session_id")
    public final String LIZIZ;

    @SerializedName("enter_from")
    public final String LIZJ;

    @SerializedName("param_extra")
    public final Map<String, Object> LIZLLL;

    @SerializedName("ext")
    public final ExtRequestInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21324518Qm)) {
            return false;
        }
        C21324518Qm c21324518Qm = (C21324518Qm) obj;
        return this.LIZ == c21324518Qm.LIZ && Intrinsics.areEqual(this.LIZIZ, c21324518Qm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21324518Qm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21324518Qm.LIZLLL) && Intrinsics.areEqual(this.LJ, c21324518Qm.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        ExtRequestInfo extRequestInfo = this.LJ;
        return iHashCode3 + (extRequestInfo != null ? extRequestInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConfigDataRequest(opType=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", paramExtra=");
        sb.append(this.LIZLLL);
        sb.append(", ext=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21324518Qm() {
        this(GetDataOpType.HOME.getValue(), null, null, null, null);
    }

    public static C21324518Qm LIZ(C21324518Qm c21324518Qm, Map map) {
        return new C21324518Qm(c21324518Qm.LIZ, c21324518Qm.LIZIZ, c21324518Qm.LIZJ, map, c21324518Qm.LJ);
    }

    public C21324518Qm(int i, String str, String str2, Map<String, ? extends Object> map, ExtRequestInfo extRequestInfo) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = map;
        this.LJ = extRequestInfo;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NHK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHK {

    @SerializedName("native_net_start_time")
    public Long LIZ;

    @SerializedName("native_net_end_time")
    public Long LIZIZ;

    @SerializedName("native_config_read_start_time")
    public Long LIZJ;

    @SerializedName("native_config_read_end_time")
    public Long LIZLLL;

    @SerializedName("native_jsb_start_time")
    public Long LJ;

    @SerializedName("native_jsb_end_time")
    public Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NHK)) {
            return false;
        }
        C0NHK c0nhk = (C0NHK) obj;
        return Intrinsics.areEqual(this.LIZ, c0nhk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nhk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nhk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nhk.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nhk.LJ) && Intrinsics.areEqual(this.LJFF, c0nhk.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJFF;
        return iHashCode5 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchTimeData(netStartTime=");
        sb.append(this.LIZ);
        sb.append(", netEndTime=");
        sb.append(this.LIZIZ);
        sb.append(", configReadStartTime=");
        sb.append(this.LIZJ);
        sb.append(", configReadEndTime=");
        sb.append(this.LIZLLL);
        sb.append(", jsbStartTime=");
        sb.append(this.LJ);
        sb.append(", jsbEndTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NHK() {
        this(null, null, null, null, null, null);
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("native_net_start_time", this.LIZ);
        jSONObject.putOpt("native_net_end_time", this.LIZIZ);
        jSONObject.putOpt("native_jsb_start_time", this.LJ);
        jSONObject.putOpt("native_jsb_end_time", this.LJFF);
        return jSONObject;
    }

    public final void LIZIZ(Long l) {
        this.LIZLLL = l;
    }

    public final void LIZJ(Long l) {
        this.LJFF = l;
    }

    public final void LIZLLL(Long l) {
        this.LJ = l;
    }

    public final void LJ(Long l) {
        this.LIZIZ = l;
    }

    public final void LJFF(Long l) {
        this.LIZ = l;
    }

    public C0NHK(Long l, Long l2, Long l3, Long l4, Long l5, Long l6) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
    }
}

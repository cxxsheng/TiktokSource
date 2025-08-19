package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NHP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NHP {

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

    @SerializedName("na_prefetch_start_process")
    public Long LJI;

    @SerializedName("na_prefetch_start_request")
    public Long LJII;
    public transient JSONObject LJIIIIZZ;
    public final transient Integer LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NHP)) {
            return false;
        }
        C0NHP c0nhp = (C0NHP) obj;
        return Intrinsics.areEqual(this.LIZ, c0nhp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nhp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nhp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nhp.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nhp.LJ) && Intrinsics.areEqual(this.LJFF, c0nhp.LJFF) && Intrinsics.areEqual(this.LJI, c0nhp.LJI) && Intrinsics.areEqual(this.LJII, c0nhp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0nhp.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0nhp.LJIIIZ);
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
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l8 == null ? 0 : l8.hashCode())) * 31;
        JSONObject jSONObject = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativePrefetchTimeData(netStartTime=");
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
        sb.append(", prefetchStartProcess=");
        sb.append(this.LJI);
        sb.append(", prefetchStartRequest=");
        sb.append(this.LJII);
        sb.append(", netDetail=");
        sb.append(this.LJIIIIZZ);
        sb.append(", configFrom=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZ;
    }

    public C0NHP() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("native_net_start_time", this.LIZ);
        jSONObject.putOpt("native_net_end_time", this.LIZIZ);
        jSONObject.putOpt("native_jsb_start_time", this.LJ);
        jSONObject.putOpt("native_jsb_end_time", this.LJFF);
        jSONObject.putOpt("na_prefetch_start_process", this.LJI);
        jSONObject.putOpt("na_prefetch_start_request", this.LJII);
        return jSONObject;
    }

    public final void LIZLLL(Long l) {
        this.LJFF = l;
    }

    public final void LJ(Long l) {
        this.LJ = l;
    }

    public final void LJFF(Long l) {
        this.LIZIZ = l;
    }

    public final void LJI(Long l) {
        this.LIZ = l;
    }

    public final void LJII(Long l) {
        this.LJI = l;
    }

    public final void LJIIIIZZ(Long l) {
        this.LJII = l;
    }

    public C0NHP(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, JSONObject jSONObject, Integer num) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = l3;
        this.LIZLLL = l4;
        this.LJ = l5;
        this.LJFF = l6;
        this.LJI = l7;
        this.LJII = l8;
        this.LJIIIIZZ = jSONObject;
        this.LJIIIZ = num;
    }
}

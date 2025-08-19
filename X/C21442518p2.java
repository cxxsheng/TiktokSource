package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18p2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21442518p2 {

    @SerializedName("domain")
    public final String LIZ;

    @SerializedName("slice_retry_count")
    public final int LIZIZ;

    @SerializedName("file_retry_count")
    public final int LIZJ;

    @SerializedName("rw_timeout")
    public final int LIZLLL;

    @SerializedName("slice_size")
    public final int LJ;

    @SerializedName("socket_num")
    public final int LJFF;

    @SerializedName("max_fail_times")
    public final int LJI;

    @SerializedName("alive_max_fail_time")
    public final int LJII;

    @SerializedName("tran_time_out")
    public final int LJIIIIZZ;

    @SerializedName("tcp_open_timeout_ms")
    public final int LJIIIZ;

    @SerializedName("https_enable")
    public final int LJIIJ;

    @SerializedName("main_network_type")
    public final int LJIIJJI;

    @SerializedName("backup_network_type")
    public final int LJIIL;

    @SerializedName("need_vframe")
    public final boolean LJIILIIL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    public final int LIZJ() {
        return this.LJIIJ;
    }

    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJIIL;
    }

    public final boolean LJFF() {
        return this.LJIILIIL;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJ;
    }

    public final int LJIIJ() {
        return this.LJFF;
    }

    public final int LJIIJJI() {
        return this.LJI;
    }

    public final int LJIIL() {
        return this.LJII;
    }

    public final int LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21442518p2)) {
            return false;
        }
        C21442518p2 c21442518p2 = (C21442518p2) obj;
        return Intrinsics.areEqual(this.LIZ, c21442518p2.LIZ) && this.LIZIZ == c21442518p2.LIZIZ && this.LIZJ == c21442518p2.LIZJ && this.LIZLLL == c21442518p2.LIZLLL && this.LJ == c21442518p2.LJ && this.LJFF == c21442518p2.LJFF && this.LJI == c21442518p2.LJI && this.LJII == c21442518p2.LJII && this.LJIIIIZZ == c21442518p2.LJIIIIZZ && this.LJIIIZ == c21442518p2.LJIIIZ && this.LJIIJ == c21442518p2.LJIIJ && this.LJIIJJI == c21442518p2.LJIIJJI && this.LJIIL == c21442518p2.LJIIL && this.LJIILIIL == c21442518p2.LJIILIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "BDVideoConfig(domain=" + this.LIZ + ", sliceRetryCount=" + this.LIZIZ + ", fileRetryCount=" + this.LIZJ + ", rwTimeout=" + this.LIZLLL + ", sliceSize=" + this.LJ + ", socketNum=" + this.LJFF + ", maxFailTimes=" + this.LJI + ", aliveMaxFailTime=" + this.LJII + ", tranTimeOut=" + this.LJIIIIZZ + ", tcpOpenTimeout=" + this.LJIIIZ + ", httpsEnable=" + this.LJIIJ + ", mainNetworkType=" + this.LJIIJJI + ", backupNetworkType=" + this.LJIIL + ", needVframe=" + this.LJIILIIL + ')';
    }

    public C21442518p2() {
        this("vas-lf-x.douyin.com", 2, 1, 40, 524288, 2, 30, 6, 40, 10000, 1, 1, 0, true);
    }

    public final JSONObject LJIILJJIL() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("domain", this.LIZ);
            jSONObject.put("slice_retry_count", this.LIZIZ);
            jSONObject.put("file_retry_count", this.LIZJ);
            jSONObject.put("rw_timeout", this.LIZLLL);
            jSONObject.put("slice_size", this.LJ);
            jSONObject.put("socket_num", this.LJFF);
            jSONObject.put("max_fail_times", this.LJI);
            jSONObject.put("alive_max_fail_time", this.LJII);
            jSONObject.put("tran_time_out", this.LJIIIIZZ);
            jSONObject.put("tcp_open_timeout_ms", this.LJIIIZ);
            jSONObject.put("https_enable", this.LJIIJ);
            jSONObject.put("main_network_type", this.LJIIJJI);
            jSONObject.put("backup_network_type", this.LJIIL);
            jSONObject.put("need_vframe", this.LJIILIIL);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.bdv", "gj", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public C21442518p2(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = i11;
        this.LJIIL = i12;
        this.LJIILIIL = z;
    }
}

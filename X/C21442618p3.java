package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21442618p3 {

    @SerializedName("domain")
    public final String LIZ;

    @SerializedName("file_retry_count")
    public final int LIZIZ;

    @SerializedName("rw_timeout")
    public final int LIZJ;

    @SerializedName("https_enable")
    public final int LIZLLL;

    @SerializedName("socket_num")
    public final int LJ;

    @SerializedName("max_fail_times")
    public final int LJFF;

    @SerializedName("main_network_type")
    public final int LJI;

    @SerializedName("backup_network_type")
    public final int LJII;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJII;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21442618p3)) {
            return false;
        }
        C21442618p3 c21442618p3 = (C21442618p3) obj;
        return Intrinsics.areEqual(this.LIZ, c21442618p3.LIZ) && this.LIZIZ == c21442618p3.LIZIZ && this.LIZJ == c21442618p3.LIZJ && this.LIZLLL == c21442618p3.LIZLLL && this.LJ == c21442618p3.LJ && this.LJFF == c21442618p3.LJFF && this.LJI == c21442618p3.LJI && this.LJII == c21442618p3.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDImageConfig(domain=");
        sb.append(this.LIZ);
        sb.append(", fileRetryCount=");
        sb.append(this.LIZIZ);
        sb.append(", rwTimeout=");
        sb.append(this.LIZJ);
        sb.append(", httpsEnable=");
        sb.append(this.LIZLLL);
        sb.append(", socketNum=");
        sb.append(this.LJ);
        sb.append(", maxFailTimes=");
        sb.append(this.LJFF);
        sb.append(", mainNetworkType=");
        sb.append(this.LJI);
        sb.append(", backupNetworkType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21442618p3() {
        this("i.snssdk.com", 2, 10, 1, 2, 5, 1, 0);
    }

    public final JSONObject LJIIIIZZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("domain", this.LIZ);
            jSONObject.put("file_retry_count", this.LIZIZ);
            jSONObject.put("rw_timeout", this.LIZJ);
            jSONObject.put("https_enable", this.LIZLLL);
            jSONObject.put("socket_num", this.LJ);
            jSONObject.put("max_fail_times", this.LJFF);
            jSONObject.put("main_network_type", this.LJI);
            jSONObject.put("backup_network_type", this.LJII);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.bdi", "gj", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public C21442618p3(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
    }
}

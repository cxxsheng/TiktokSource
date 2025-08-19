package X;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18pW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21445518pW {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public String LJIILIIL;
    public long LJIILJJIL;
    public String LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final long LJIJJ;

    public final Object[] LIZ() {
        return new Object[]{this.LJIJ, this.LJIJI, Long.valueOf(this.LJIJJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21445518pW) {
            return CheckNpe.checkEqual(((C21445518pW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HttpRequestInfo:%s,%s,%s", LIZ());
    }

    public final void LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.LIZ)) {
            jSONObject.put("tt_trace_tag_id", this.LIZ);
        }
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            jSONObject.put("x_response_cache", this.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.LIZJ)) {
            jSONObject.put("client_ip", this.LIZJ);
        }
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            jSONObject.put("client_ip_version", this.LIZLLL);
        }
        if (!TextUtils.isEmpty(this.LJ)) {
            jSONObject.put("server_ip", this.LJ);
        }
        jSONObject.put("http_status", this.LJFF);
        if (this.LJFF != 200) {
            jSONObject.put("error_code", this.LJI);
        }
        jSONObject.put("timing_dns", this.LJII);
        jSONObject.put("timing_connect", this.LJIIIIZZ);
        jSONObject.put("timing_send", this.LJIIIZ);
        jSONObject.put("timing_ssl", this.LJIIJ);
        jSONObject.put("timing_wait", this.LJIIJJI);
        jSONObject.put("timing_proxy", 0L);
        jSONObject.put("timing_receive", this.LJIIL);
        if (!TextUtils.isEmpty(this.LJIILIIL)) {
            jSONObject.put("timing_isSocketReused", this.LJIILIIL);
        }
        jSONObject.put("timing_total", this.LJIILJJIL);
        if (!TextUtils.isEmpty(this.LJIILL)) {
            jSONObject.put("access", this.LJIILL);
        }
        jSONObject.put("download_duration", this.LJIILLIIL);
        jSONObject.put("cdn_domain", this.LJIJI);
        jSONObject.put("package_size", this.LJIJJ);
        jSONObject.put("url", this.LJIJ);
        C1559850qaK.LIZJ("geckosdk_cdn_stats", jSONObject);
    }

    public C21445518pW(String str, String str2, long j) {
        this.LJIJ = str;
        this.LJIJI = str2;
        this.LJIJJ = j;
    }
}

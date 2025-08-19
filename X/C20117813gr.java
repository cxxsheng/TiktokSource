package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20117813gr {
    public static final List<String> LJJJJJ = C20059413Tx.LIZIZ().redirectHosts();
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Long LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;
    public final Long LJIIJ;
    public final Integer LJIIJJI;
    public final Integer LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final Long LJIJ;
    public final Long LJIJI;
    public final Long LJIJJ;
    public final Long LJIJJLI;
    public final Long LJIL;
    public final Long LJJ;
    public final Long LJJI;
    public final Long LJJIFFI;
    public final int LJJII;
    public final int LJJIII;
    public final String LJJIIJ;
    public final int LJJIIJZLJL;
    public final int LJJIIZ;
    public final String LJJIIZI;
    public final String LJJIJ;
    public final String LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final String LJJIJIL;
    public final String LJJIJL;
    public final String LJJIJLIJ;
    public final String LJJIL;
    public final long LJJIZ;
    public final long LJJJ;
    public final Map<String, String> LJJJI;
    public final int LJJJIL;
    public final int LJJJJ;
    public final int LJJJJI;
    public final int LJJJJIZL;

    public C20117813gr() {
        this.LIZ = 1;
        this.LJFF = -1;
        this.LJI = -1L;
        this.LJII = -1L;
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = -1L;
        this.LJIIJ = -1L;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILL = -1;
        this.LJIILLIIL = -1;
        this.LJIIZILJ = -100;
        this.LJIJ = -1L;
        this.LJIJI = -1L;
        this.LJIJJ = -1L;
        this.LJIJJLI = -1L;
        this.LJIL = -1L;
        this.LJJ = -1L;
        this.LJJI = -1L;
        this.LJJIFFI = -1L;
        this.LJJII = -1;
        this.LJJIII = -1;
        this.LJJIIJZLJL = -1;
        this.LJJIIZ = -1;
        this.LJJJJ = -1;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            List<String> list = C20115913gY.LIZ;
            jSONObject.put("ip", C20115913gY.LIZIZ(15, this.LIZLLL));
            jSONObject.put("host", C20115913gY.LIZIZ(20, this.LJ));
            jSONObject.put("key", this.LIZJ);
            jSONObject.put("is_https", this.LJFF);
            jSONObject.put("dl_size", this.LJI);
            jSONObject.put("dl_offset", this.LJII);
            jSONObject.put("fbb_time", this.LJIIIIZZ);
            jSONObject.put("rsp_time", this.LJIIIZ);
            jSONObject.put("file_len", this.LJIIJ);
            jSONObject.put("hit_code", this.LJIIJJI);
            jSONObject.put("hit_code_l2", this.LJIIL);
            jSONObject.put("cdn_hit_str", this.LJIILIIL);
            jSONObject.put("http_code", this.LJIILL);
            jSONObject.put("err_code", this.LJIILLIIL);
            jSONObject.put("err_stage", this.LJIIZILJ);
            jSONObject.put("req_st", this.LJIJ);
            Long l = this.LJIJI;
            if (l != null && l.longValue() != -1) {
                Long l2 = this.LJIJI;
                Intrinsics.checkNotNull(l2);
                jSONObject.put("dns_st", l2.longValue());
            }
            Long l3 = this.LJIJJ;
            if (l3 != null && l3.longValue() != -1) {
                Long l4 = this.LJIJJ;
                Intrinsics.checkNotNull(l4);
                jSONObject.put("dns_et", l4.longValue());
            }
            Long l5 = this.LJIJJLI;
            if (l5 != null && l5.longValue() != -1) {
                Long l6 = this.LJIJJLI;
                Intrinsics.checkNotNull(l6);
                jSONObject.put("tcp_st", l6.longValue());
            }
            Long l7 = this.LJIL;
            if (l7 != null && l7.longValue() != -1) {
                Long l8 = this.LJIL;
                Intrinsics.checkNotNull(l8);
                jSONObject.put("tcp_et", l8.longValue());
            }
            Long l9 = this.LJJ;
            if (l9 != null && l9.longValue() != -1) {
                Long l10 = this.LJJ;
                Intrinsics.checkNotNull(l10);
                jSONObject.put("tls_st", l10.longValue());
            }
            Long l11 = this.LJJI;
            if (l11 != null && l11.longValue() != -1) {
                Long l12 = this.LJJI;
                Intrinsics.checkNotNull(l12);
                jSONObject.put("tls_et", l12.longValue());
            }
            jSONObject.put("cdn_hit", this.LJIILJJIL);
            jSONObject.put("tls_ver", this.LJJIIJ);
            jSONObject.put("fb_t", this.LJJIFFI);
            jSONObject.put("socket_reuse", this.LJJII);
            jSONObject.put("tls_resume", this.LJJIII);
            jSONObject.put("url_idx", this.LJJIIJZLJL);
            jSONObject.put("task_type", this.LJJIIZ);
            jSONObject.put("server_timing", this.LJJIIZI);
            jSONObject.put("isRedirect", this.LJJJJIZL);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.mo.RequestInfo", "gjsonob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final String toString() {
        return "RequestInfo(type=" + this.LIZ + ", key=" + this.LIZJ + ", ip=" + this.LIZLLL + ", host=" + this.LJ + ", is_https=" + this.LJFF + ", dl_size=" + this.LJI + ", dl_offset=" + this.LJII + ", fbb_time=" + this.LJIIIIZZ + ", rsp_time=" + this.LJIIIZ + ", file_len=" + this.LJIIJ + ", hit_code=" + this.LJIIJJI + ", hit_code_l2=" + this.LJIIL + ", cdn_hit_str=" + this.LJIILIIL + ", cdn_hit=" + this.LJIILJJIL + ", http_code=" + this.LJIILL + ", err_code=" + this.LJIILLIIL + ", err_stage=" + this.LJIIZILJ + ", req_st=" + this.LJIJ + ", dns_st=" + this.LJIJI + ", dns_et=" + this.LJIJJ + ", tcp_st=" + this.LJIJJLI + ", tcp_et=" + this.LJIL + ", tls_st=" + this.LJJ + ", tls_et=" + this.LJJI + ", fb_t=" + this.LJJIFFI + ", socket_reuse=" + this.LJJII + ", tls_resume=" + this.LJJIII + ", tls_ver=" + this.LJJIIJ + ", url_idx=" + this.LJJIIJZLJL + ", task_type=" + this.LJJIIZ + ", server_timing=" + this.LJJIIZI + ", dnsAddr=" + this.LJJIJ + ", hostName=" + this.LJJIJIIJI + ", originUrl=" + this.LJJIJIIJIL + ", finalUrl=" + this.LJJIJIL + ", localIp=" + this.LJJIJL + ", remoteIp=" + this.LJJIJLIJ + ", userAgent=" + this.LJJIL + ", duration=" + this.LJJIZ + ", size=" + this.LJJJ + ", headers=" + this.LJJJI + ", statusCode=" + this.LJJJIL + ", urlIndex=" + this.LJJJJ + ", urlCount=" + this.LJJJJI + ", ttfb=0, isRedirect=" + this.LJJJJIZL + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20117813gr(X.C20117913gs r8) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20117813gr.<init>(X.13gs):void");
    }
}

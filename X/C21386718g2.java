package X;

import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21386718g2<T> {
    public T LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public String LJ;
    public long LJFF;
    public final String LJI;
    public final String LJII;
    public C967900bBZ LJIIIIZZ;
    public C967930bBc LJIIIZ;
    public C1293220jeH LJIIJ;
    public C967910bBa LJIIJJI;
    public final Map<String, String> LJIIL;

    public C21386718g2() {
        this.LIZIZ = -1;
        this.LIZJ = -1;
        this.LJ = "";
        this.LJIIL = new HashMap();
        this.LIZJ = -1;
    }

    public static String LIZ(BaseHttpRequestInfo baseHttpRequestInfo) throws JSONException {
        if (baseHttpRequestInfo == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("remote_ip", baseHttpRequestInfo.remoteIp);
        jSONObject.put("appLevelRequestStart", baseHttpRequestInfo.appLevelRequestStart);
        jSONObject.put("beforeAllInterceptors", baseHttpRequestInfo.beforeAllInterceptors);
        jSONObject.put("requestStart", baseHttpRequestInfo.requestStart);
        jSONObject.put("responseBack", baseHttpRequestInfo.responseBack);
        jSONObject.put("completeReadResponse", baseHttpRequestInfo.completeReadResponse);
        jSONObject.put("requestEnd", baseHttpRequestInfo.requestEnd);
        jSONObject.put("recycleCount", baseHttpRequestInfo.recycleCount);
        jSONObject.put("timing_dns", baseHttpRequestInfo.dnsTime);
        jSONObject.put("timing_connect", baseHttpRequestInfo.connectTime);
        jSONObject.put("timing_ssl", baseHttpRequestInfo.sslTime);
        jSONObject.put("timing_send", baseHttpRequestInfo.sendTime);
        jSONObject.put("timing_waiting", baseHttpRequestInfo.ttfbMs);
        jSONObject.put("timing_receive", baseHttpRequestInfo.receiveTime);
        jSONObject.put("timing_total", baseHttpRequestInfo.totalTime);
        jSONObject.put("timing_isSocketReused", baseHttpRequestInfo.isSocketReused);
        jSONObject.put("timing_totalSendBytes", baseHttpRequestInfo.sentByteCount);
        jSONObject.put("timing_totalReceivedBytes", baseHttpRequestInfo.receivedByteCount);
        jSONObject.put("timing_remoteIP", baseHttpRequestInfo.remoteIp);
        jSONObject.put("native_post_task_start", baseHttpRequestInfo.nativePostTaskStartTime);
        jSONObject.put("native_request_start", baseHttpRequestInfo.nativeRequestStartTime);
        jSONObject.put("native_wait_ctx", baseHttpRequestInfo.nativeWaitContext);
        jSONObject.put("content_type", baseHttpRequestInfo.contentType);
        jSONObject.put("streaming", baseHttpRequestInfo.downloadFile);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C21386718g2(int r10, java.lang.String r11, java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13, com.bytedance.retrofit2.SsResponse<java.lang.String> r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21386718g2.<init>(int, java.lang.String, java.lang.String, java.util.Map, com.bytedance.retrofit2.SsResponse, boolean):void");
    }
}

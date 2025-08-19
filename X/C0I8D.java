package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0I8D, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8D {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, long j, String str, String str2, String str3) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - j));
        eventJsonBuilderNewBuilder.addValuePair("downloader_scene", str);
        eventJsonBuilderNewBuilder.addValuePair("request_log", str2);
        eventJsonBuilderNewBuilder.addValuePair("error_msg", str3);
        eventJsonBuilderNewBuilder.addValuePair("network_client", "ttnet");
        TerminalMonitor.monitorStatusRate("downloader_monitor", i, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(long r6, int r8, java.lang.String r9, com.bytedance.retrofit2.Call r10, com.bytedance.retrofit2.SsResponse r11, java.lang.String r12) {
        /*
            if (r10 == 0) goto L25
            if (r11 == 0) goto L25
            boolean r0 = r10 instanceof com.bytedance.retrofit2.IMetricsCollect
            if (r0 == 0) goto L25
            com.bytedance.retrofit2.IMetricsCollect r10 = (com.bytedance.retrofit2.IMetricsCollect) r10
            r10.doCollect()
            com.bytedance.retrofit2.client.Response r0 = r11.raw()
            java.lang.Object r1 = r0.getExtraInfo()
            boolean r0 = r1 instanceof com.bytedance.ttnet.http.HttpRequestInfo
            if (r0 == 0) goto L25
            com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo r1 = (com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo) r1
            java.lang.String r4 = r1.requestLog
        L1d:
            r5 = r12
            r3 = r9
            r0 = r8
            r1 = r6
            LIZ(r0, r1, r3, r4, r5)
            return
        L25:
            r4 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I8D.LIZIZ(long, int, java.lang.String, com.bytedance.retrofit2.Call, com.bytedance.retrofit2.SsResponse, java.lang.String):void");
    }
}

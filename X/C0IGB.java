package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.tencent.open.b.c;
import java.io.Serializable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IGB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGB {
    public static C0IGB LJI;
    public final PthreadHandlerThreadV2 LIZLLL;
    public final C0IGH LJ;
    public final C0IGK LJFF;
    public final Random LIZ = new SecureRandom();
    public final List<Serializable> LIZJ = Collections.synchronizedList(new ArrayList());
    public final List<Serializable> LIZIZ = Collections.synchronizedList(new ArrayList());

    public static synchronized C0IGB LIZ() {
        if (LJI == null) {
            LJI = new C0IGB();
        }
        return LJI;
    }

    public C0IGB() {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = C0IGM.LIZ;
        this.LJFF = new C0IGK();
        new C0IGK();
        if (this.LIZLLL == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("opensdk.report.handlerthread", 10);
            this.LIZLLL = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (ThreadMethodProxy.isAlive(this.LIZLLL) && this.LIZLLL.getLooper() != null) {
            final Looper looper = this.LIZLLL.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0IGH
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        int i = message.what;
                        if (i != 1000) {
                            if (i == 1001) {
                                C0IGB c0igb = this.r;
                                c0igb.getClass();
                                Context context = C0IFY.LIZ;
                                if (context == null) {
                                    context = null;
                                }
                                if (C467600IFf.LJIILJJIL(context)) {
                                    c0igb.LJFF.execute(new C0IGD(c0igb));
                                }
                            }
                        } else {
                            this.r.getClass();
                        }
                        super.handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "h_<init>_f");
            this.LJ = (C0IGH) transmitHandler;
        }
    }

    public final Map<String, String> LJFF() throws JSONException {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        if (listSynchronizedList != null) {
            this.LIZJ.addAll(listSynchronizedList);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->prepareViaData, mViaList size: ");
        sb.append(this.LIZJ.size());
        C0IFT.LIZIZ("openSDK_LOG.ReportManager", StringBuilderCache.release(sb));
        if (this.LIZJ.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Serializable serializable : this.LIZJ) {
            JSONObject jSONObject = new JSONObject();
            c cVar = (c) serializable;
            for (String str : cVar.a.keySet()) {
                try {
                    String str2 = cVar.a.get(str);
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put(str, str2);
                } catch (JSONException e) {
                    C0IFT.LIZLLL("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e);
                }
            }
            jSONArray.put(jSONObject);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("-->prepareViaData, JSONArray array: ");
        sb2.append(jSONArray.toString());
        C0IFT.LJII("openSDK_LOG.ReportManager", StringBuilderCache.release(sb2));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("data", jSONArray);
            HashMap map = new HashMap();
            map.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            return map;
        } catch (JSONException e2) {
            C0IFT.LIZLLL("openSDK_LOG.ReportManager", "-->prepareViaData, put bundle to json array exception", e2);
            return null;
        }
    }

    public static boolean LJ(int i) {
        Context context = C0IFY.LIZ;
        if (context == null) {
            context = null;
        }
        int iLIZ = C0IG0.LIZIZ(context, null).LIZ("Agent_ReportBatchCount");
        if (iLIZ == 0) {
            iLIZ = 5;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->availableCount, report: ");
        sb.append("report_via");
        sb.append(" | dataSize: ");
        sb.append(i);
        sb.append(" | maxcount: ");
        sb.append(iLIZ);
        C0IFT.LIZIZ("openSDK_LOG.ReportManager", StringBuilderCache.release(sb));
        if (i >= iLIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final android.os.Bundle r7, java.lang.String r8, final boolean r9) {
        /*
            r6 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "-->reportVia, bundle: "
            r1.append(r0)
            java.lang.String r0 = r7.toString()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "openSDK_LOG.ReportManager"
            X.C0IFT.LJII(r5, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "-->availableFrequency, report: "
            r2.append(r0)
            java.lang.String r1 = "report_via"
            r2.append(r1)
            java.lang.String r0 = " | ext: "
            r2.append(r0)
            r2.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C0IFT.LIZIZ(r5, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r4 = 0
            if (r0 != 0) goto L80
            android.content.Context r2 = X.C0IFY.LIZ
            r1 = 0
            if (r2 != 0) goto L83
            r0 = r1
        L45:
            r3 = 100
            if (r0 == 0) goto L58
            if (r2 != 0) goto L4c
            r2 = r1
        L4c:
            X.0IG0 r1 = X.C0IG0.LIZIZ(r2, r8)
            java.lang.String r0 = "Common_BusinessReportFrequency"
            int r2 = r1.LIZ(r0)
            if (r2 != 0) goto L5a
        L58:
            r2 = 100
        L5a:
            java.util.Random r0 = r6.LIZ
            int r0 = r0.nextInt(r3)
            if (r0 >= r2) goto L63
            r4 = 1
        L63:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "-->availableFrequency, result: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " | frequency: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0IFT.LIZIZ(r5, r0)
            if (r4 != 0) goto L85
        L80:
            if (r9 != 0) goto L85
            return
        L83:
            r0 = r2
            goto L45
        L85:
            X.0IGK r1 = r6.LJFF
            X.0IGA r0 = new X.0IGA
            r0.<init>()
            r1.execute(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IGB.LIZLLL(android.os.Bundle, java.lang.String, boolean):void");
    }

    public static void LIZIZ(int i, String str, long j, long j2, long j3) {
        LIZJ(j, j2, j3, str, "", i);
    }

    public static void LIZJ(long j, long j2, long j3, String str, String str2, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->reportCgi, command: ");
        sb.append(str);
        sb.append(" | startTime: ");
        sb.append(j);
        sb.append(" | reqSize:");
        sb.append(j2);
        sb.append(" | rspSize: ");
        sb.append(j3);
        sb.append(" | responseCode: ");
        sb.append(i);
        sb.append(" | detail: ");
        sb.append(str2);
        C0IFT.LJII("openSDK_LOG.ReportManager", StringBuilderCache.release(sb));
    }
}

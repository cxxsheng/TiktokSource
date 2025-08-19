package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.open.utils.HttpUtils;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IGD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0IGB a;

    @Override // java.lang.Runnable
    public final void run() {
        long jB;
        long jC;
        boolean z;
        try {
            Map<String, String> mapLJFF = this.a.LJFF();
            if (mapLJFF == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-->doReportVia, params: ");
            sb.append(mapLJFF.toString());
            C0IFT.LIZIZ("openSDK_LOG.ReportManager", StringBuilderCache.release(sb));
            Context context = C0IFY.LIZ;
            if (context == null) {
                context = null;
            }
            int iLIZ = C0IG0.LIZIZ(context, null).LIZ("Common_HttpRetryCount");
            if (iLIZ == 0) {
                iLIZ = 2;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = 0;
            int iLIZLLL = 0;
            do {
                i++;
                try {
                    try {
                        try {
                            C0IGS c0igsLIZJ = C0IGC.LIZ().LIZJ("https://appsupport.qq.com/cgi-bin/appstage/mstats_batch_report", mapLJFF);
                            int iD = c0igsLIZJ.d();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("-->reportVia: statusCode ");
                            sb2.append(iD);
                            C0IFT.LJFF("openSDK_LOG.ReportManager", StringBuilderCache.release(sb2));
                            JSONObject jSONObjectLJIJI = C467600IFf.LJIJI(c0igsLIZJ.a());
                            jC = c0igsLIZJ.c();
                            jB = c0igsLIZJ.b();
                            try {
                                if (c0igsLIZJ.d() != 200) {
                                    iLIZLLL = c0igsLIZJ.d();
                                    break;
                                }
                                if (JSONObjectProtectorUtils.getInt(jSONObjectLJIJI, "ret") != 0) {
                                    if (jB != 0) {
                                    }
                                }
                                z = true;
                                break;
                            } catch (IOException e) {
                                e = e;
                                jB = 0;
                                iLIZLLL = HttpUtils.LIZLLL(e);
                                jC = 0;
                            }
                        } catch (IOException e2) {
                            e = e2;
                        }
                    } catch (JSONException unused) {
                        jB = 0;
                        jC = 0;
                        iLIZLLL = -4;
                    }
                } catch (SocketTimeoutException unused2) {
                    jB = 0;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    iLIZLLL = -8;
                    jC = 0;
                } catch (Exception unused3) {
                    jB = 0;
                    iLIZLLL = -6;
                    i = iLIZ;
                    jC = 0;
                }
            } while (i < iLIZ);
            z = false;
            this.a.getClass();
            C0IGB.LIZJ(jElapsedRealtime, jC, jB, "mapp_apptrace_sdk", null, iLIZLLL);
            this.a.LIZJ.clear();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("-->doReportVia, uploadSuccess: ");
            sb3.append(z);
            sb3.append(" resultCode: ");
            sb3.append(iLIZLLL);
            C0IFT.LJFF("openSDK_LOG.ReportManager", StringBuilderCache.release(sb3));
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.ReportManager", "-->doReportVia, exception in serial executor.", th);
        }
    }

    public C0IGD(C0IGB c0igb) {
        this.a = c0igb;
    }
}

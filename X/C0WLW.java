package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.senseless.SenselessVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WLW, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WLW implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;
    public final String c;
    public final InterfaceC825830WLa d;
    public final long e;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Activity topActivity;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_type", this.b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("launch_time", EventReport.LIZIZ);
            jSONObject2.put("is_back_ground", C826090WMa.LIZJ().LIZIZ);
            long jCurrentTimeMillis = System.currentTimeMillis() - EventReport.LIZIZ;
            jSONObject2.put("runtime", jCurrentTimeMillis);
            BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
            if (bdTuringConfig != null && (topActivity = bdTuringConfig.getTopActivity()) != null) {
                jSONObject2.put("page_id", topActivity.getClass().getName());
            }
            C826090WMa.LIZJ().getClass();
            JSONArray jSONArrayLIZLLL = C826090WMa.LIZLLL();
            jSONObject2.put("page_history", jSONArrayLIZLLL);
            C826090WMa.LIZJ().getClass();
            jSONObject2.put("page_profile", C826090WMa.LJ());
            C826090WMa c826090WMaLIZJ = C826090WMa.LIZJ();
            List<C826110WMc> list = C826090WMa.LJIIIZ;
            c826090WMaLIZJ.getClass();
            jSONObject2.put("first_touch_event", C826090WMa.LJIIIZ(list));
            C826090WMa c826090WMaLIZJ2 = C826090WMa.LIZJ();
            List<C826110WMc> list2 = C826090WMa.LJIIIIZZ;
            c826090WMaLIZJ2.getClass();
            JSONArray jSONArrayLJIIIZ = C826090WMa.LJIIIZ(list2);
            jSONObject2.put("touch_event", jSONArrayLJIIIZ);
            if ("async_collect".equals(this.b)) {
                jSONArrayLIZLLL = jSONArrayLJIIIZ;
            }
            HashMap map = (HashMap) C0WLX.LIZ(jCurrentTimeMillis, jSONArrayLIZLLL, this.a, this.b);
            for (String str : map.keySet()) {
                jSONObject2.put(str, (Long) map.get(str));
            }
            jSONObject.put("common", jSONObject2);
            C826090WMa.LIZJ().getClass();
            jSONObject.put("data_profile", C826090WMa.LIZIZ());
            C826090WMa.LIZJ().getClass();
            jSONObject.put("sdk_runtime_info", C826090WMa.LJFF());
            jSONObject.put("nocaptcha", C0WLI.LIZ());
            if ("async_collect".equals(this.b)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("async_touch_event_start_time", this.e);
                jSONObject.put("async_collect_data", jSONObject3);
            }
            String strLIZJ = C444520HOl.LIZJ(this.c);
            String strLIZ = C444520HOl.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), strLIZJ);
            if (!TextUtils.isEmpty(strLIZJ) && !TextUtils.isEmpty(strLIZ)) {
                String strLIZIZ = C0WLM.LIZ().LIZIZ();
                HashMap map2 = new HashMap();
                map2.put("detail", this.c);
                map2.put("subtype", this.a);
                HashMap map3 = new HashMap();
                map3.put("data", strLIZ);
                HashMap map4 = new HashMap();
                map4.put("Content-Type", "application/json; charset=utf-8");
                C825890WLg c825890WLg = new C825890WLg(strLIZIZ, map2, map3, map4);
                EventReport.LJJIFFI(SenselessVerifyService.getInstance().getRiskRequest());
                c825890WLg.LIZJ(new InterfaceC825920WLj() { // from class: X.0WLV
                    @Override // X.InterfaceC825920WLj
                    public final void LIZ(C825910WLi c825910WLi) {
                        if (c825910WLi.LIZ == 200) {
                            InterfaceC825830WLa interfaceC825830WLa = this.LIZ.d;
                            if (interfaceC825830WLa != null) {
                                interfaceC825830WLa.onSuccess();
                                return;
                            }
                            return;
                        }
                        if (this.LIZ.d == null) {
                            return;
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        C01ZZ.LIZIZ("message", c825910WLi.LIZJ, jSONObject4);
                        C01ZZ.LIZIZ("sec_message", c825910WLi.LIZLLL, jSONObject4);
                        this.LIZ.d.onFail(jSONObject4);
                    }

                    @Override // X.InterfaceC825920WLj
                    public final void onError(Throwable th) {
                        if (this.LIZ.d != null) {
                            JSONObject jSONObject4 = new JSONObject();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("net work error:");
                            sb.append(th);
                            C01ZZ.LIZIZ("errorMsg", StringBuilderCache.release(sb), jSONObject4);
                            this.LIZ.d.LIZ(1, jSONObject4);
                        }
                    }
                });
                return;
            }
            if (this.d != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("errorMsg", "params error");
                this.d.LIZ(-1, jSONObject4);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.senseless.TraceDataManager$DataUploadTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (this.d != null) {
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("error", e.getMessage());
                    this.d.LIZ(1, jSONObject5);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.bdt.senseless.TraceDataManager$DataUploadTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
    }

    public C0WLW(String str, long j, String str2, String str3, InterfaceC825830WLa interfaceC825830WLa) {
        this.a = str;
        this.e = j;
        this.b = str2;
        this.c = str3;
        this.d = interfaceC825830WLa;
    }
}

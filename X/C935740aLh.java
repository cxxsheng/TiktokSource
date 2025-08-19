package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.diagnose.DiagnoseEngine;
import com.bytedance.android.livesdk.diagnose.DiagnoseResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935740aLh {
    public static boolean LIZ(DiagnoseEngine diagnoseEngine, Map map, DiagnoseResult diagnoseResult) throws JSONException, NumberFormatException {
        boolean z;
        LinkedList linkedList;
        double d;
        double d2;
        try {
            C935770aLk c935770aLk = diagnoseEngine.LJI;
            if (c935770aLk != null) {
                HashMap map2 = (HashMap) map;
                if ((map2.get("performanceData") instanceof LinkedList) && (linkedList = (LinkedList) map2.get("performanceData")) != null && linkedList.size() > 0) {
                    boolean z2 = C935320aL1.LIZIZ().b;
                    int size = linkedList.size();
                    if (z2) {
                        d = c935770aLk.LJFF;
                        d2 = c935770aLk.LJII;
                    } else {
                        d = c935770aLk.LJIIIIZZ;
                        d2 = c935770aLk.LJIIJ;
                    }
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb4 = new StringBuilder();
                    Iterator it = linkedList.iterator();
                    double d3 = 0.0d;
                    double d4 = 0.0d;
                    int i = 0;
                    int i2 = 0;
                    while (it.hasNext()) {
                        JSONObject jSONObject = (JSONObject) it.next();
                        if (jSONObject.opt("diagnoseDataBasicPerformance") instanceof Map) {
                            Map map3 = (Map) jSONObject.opt("diagnoseDataBasicPerformance");
                            if (!map3.isEmpty()) {
                                if (!TextUtils.isEmpty((CharSequence) map3.get("cpu_rate"))) {
                                    double d5 = Double.parseDouble((String) map3.get("cpu_rate"));
                                    if (d5 <= 0.0d && d5 > 1.0d) {
                                        sb2.append(d5);
                                        sb2.append("#");
                                        d5 = 0.0d;
                                    }
                                    d3 += d5;
                                    if (d5 > d) {
                                        i2++;
                                        sb.append(d5);
                                        sb.append("#");
                                    }
                                }
                                if (!TextUtils.isEmpty((CharSequence) map3.get("gpu_usage"))) {
                                    double d6 = Double.parseDouble((String) map3.get("gpu_usage"));
                                    if (d6 <= 0.0d) {
                                        sb4.append(d6);
                                        sb4.append("#");
                                        d6 = 0.0d;
                                    }
                                    d4 += d6;
                                    if (d6 > d2) {
                                        i++;
                                        sb3.append(d6);
                                        sb3.append("#");
                                    }
                                }
                            }
                        }
                    }
                    if (size > 0) {
                        double d7 = size;
                        d3 /= d7;
                        d4 /= d7;
                    }
                    if (d3 <= d && d4 <= d2) {
                        z = false;
                    } else {
                        z = true;
                        try {
                            JSONObject jSONObjectOptJSONObject = diagnoseResult.monitorInfo.optJSONObject("assistant_performance_info");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            jSONObjectOptJSONObject.put("cpu_rate_over_list", sb.toString());
                            jSONObjectOptJSONObject.put("cpu_rate_error_list", sb2.toString());
                            jSONObjectOptJSONObject.put("gpu_over_list", sb3.toString());
                            jSONObjectOptJSONObject.put("gpu_error_list", sb4.toString());
                            diagnoseResult.monitorInfo.put("assistant_performance_info", jSONObjectOptJSONObject);
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.dia31", "att5", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return z;
                        }
                    }
                    diagnoseResult.monitorInfo.put("cp_cpu_rate_over_count", i2);
                    diagnoseResult.monitorInfo.put("cp_cpu_rate_avg", d3);
                    diagnoseResult.monitorInfo.put("cp_gpu_over_count", i);
                    diagnoseResult.monitorInfo.put("cp_gpu_usage_avg", d4);
                    return z;
                }
                return false;
            }
            return false;
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
    }
}

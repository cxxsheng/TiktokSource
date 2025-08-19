package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.monitor.IMonitor;
import com.ss.android.ttve.monitor.TEMonitorInvoker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEConfigCenter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vtY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763970vtY {
    public static WeakReference<IMonitor> LIZ = null;
    public static String LIZIZ = "";
    public static boolean LIZJ;

    public static void LIZ(int i) {
        if (LIZJ) {
            return;
        }
        TEMonitorInvoker.nativeReset(i);
    }

    public static void LJIIIZ(int i) {
        if (LIZJ) {
            return;
        }
        TEMonitorInvoker.nativeMonitorPerfWithType(i);
    }

    public static void LIZJ(int i) {
        if (i == 0) {
            LJFF(0, 0L, "te_record_err_code");
        } else {
            if (i != 1) {
                return;
            }
            LJFF(1, 0L, "te_edit_err_code");
            LJFF(1, 0L, "te_composition_err_code");
        }
    }

    public static void LJ(String str, double d) {
        if (LIZJ) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LJIIIIZZ("TEMonitor", "perfDouble: key is null");
        } else {
            TEMonitorInvoker.nativePerfDouble(0, str, d);
        }
    }

    public static void LIZIZ(Context context, final String str) {
        boolean zBooleanValue = VEConfigCenter.getInstance().getValue("ve_applog_opt", false).booleanValue();
        LIZJ = zBooleanValue;
        if (zBooleanValue) {
            C1763960vtX.LIZ = false;
            return;
        }
        TEMonitorInvoker.nativeInit();
        final Context applicationContext = context.getApplicationContext();
        if (C1763960vtX.LIZ) {
            SDKMonitorUtils.setConfigUrl("1357", new ArrayList(Arrays.asList("", "", "")));
            SDKMonitorUtils.setDefaultReportUrl("1357", new ArrayList(Arrays.asList("", "", "", "")));
            if (C1763960vtX.LJ) {
                if (!C1763960vtX.LIZJ && C1763960vtX.LIZIZ == null) {
                    TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.0vtZ
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ String c = null;
                        public final /* synthetic */ String d = null;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object obj = C1763960vtX.LIZLLL;
                            synchronized (obj) {
                                C1770670w4M.LIZIZ(applicationContext, str, this.c, this.d);
                                C1763960vtX.LIZJ = true;
                                obj.notifyAll();
                            }
                        }
                    });
                    C1763960vtX.LIZIZ = transmitThread;
                    ThreadMethodProxy.start(transmitThread);
                    return;
                }
                return;
            }
            C1770670w4M.LIZIZ(applicationContext, str, null, null);
            C1763960vtX.LIZJ = true;
        }
    }

    public static void LJFF(int i, long j, String str) {
        if (LIZJ || TextUtils.isEmpty(str)) {
            return;
        }
        TEMonitorInvoker.nativePerfLong(i, str, j);
    }

    public static void LJI(int i, String str, String str2) {
        if (LIZJ) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LJIIIIZZ("TEMonitor", "perfString: key is null");
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        TEMonitorInvoker.nativePerfString(i, str, str2);
    }

    public static boolean LIZLLL(String str, String str2, Map map) {
        int iLIZ;
        if (LIZJ) {
            return false;
        }
        WeakReference<IMonitor> weakReference = LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("service", str2);
            }
            if (!str2.equals("iesve_veeditor_record_finish") && !str2.equals("iesve_veeditor_composition_finish") && !str2.equals("iesve_veeditor_edit") && !str2.equals("iesve_veeditor_cut") && !str2.equals("iesve_veeditor_frame_report")) {
                if (!LIZJ) {
                    for (String str3 : map.keySet()) {
                        if (str3.startsWith("iesve_")) {
                            iLIZ = C1763850vtM.LIZ(str3);
                        } else {
                            iLIZ = C1763850vtM.LIZ(str3);
                        }
                        if (iLIZ == 1) {
                            try {
                                jSONObject.put(str3, Integer.parseInt(String.valueOf(map.get(str3))));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.TEMonitor", "pual", "java/lang/Exception", ProfileManager.VERSION);
                                C1765120vvP.LIZJ("TEMonitor", "Parse int error:" + map.get(str3));
                            }
                        } else if (iLIZ == 2) {
                            try {
                                jSONObject.put(str3, Float.parseFloat(String.valueOf(map.get(str3))));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mon.TEMonitor", "pual", "java/lang/Exception", ProfileManager.VERSION);
                                C1765120vvP.LIZJ("TEMonitor", "Parse float error");
                            }
                        } else {
                            jSONObject.put(str3, map.get(str3));
                        }
                    }
                }
            } else {
                LJII(str2, map, jSONObject);
            }
            LJIIIIZZ(weakReference, str, jSONObject);
            return true;
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttve.mon.TEMonitor", "monitorTELog", "org/json/JSONException", ProfileManager.VERSION);
            C1765120vvP.LIZ("TEMonitor", "No monitor callback, skip");
            return false;
        }
    }

    public static void LJII(String str, Map map, JSONObject jSONObject) throws JSONException {
        int iLIZ;
        if (LIZJ) {
            return;
        }
        for (String str2 : map.keySet()) {
            if (str.equals("iesve_veeditor_record_finish") || str.equals("iesve_veeditor_composition_finish") || str.equals("iesve_veeditor_edit") || !str.equals("iesve_veeditor_cut")) {
                iLIZ = C1763850vtM.LIZ(str2);
            } else {
                iLIZ = C1763850vtM.LIZ(str2);
            }
            if (iLIZ == 1) {
                try {
                    jSONObject.put(str2, Integer.parseInt(String.valueOf(map.get(str2))));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.TEMonitor", "pual", "java/lang/Exception", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("TEMonitor", "Parse int error:" + map.get(str2));
                }
            } else if (iLIZ == 2) {
                try {
                    jSONObject.put(str2, Float.parseFloat(String.valueOf(map.get(str2))));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mon.TEMonitor", "pual", "java/lang/Exception", ProfileManager.VERSION);
                    C1765120vvP.LIZJ("TEMonitor", "Parse float error");
                }
            } else {
                jSONObject.put(str2, map.get(str2));
            }
        }
    }

    public static void LJIIIIZZ(WeakReference<IMonitor> weakReference, String str, JSONObject jSONObject) throws JSONException, NumberFormatException {
        String strLIZIZ;
        if (LIZJ) {
            return;
        }
        int i = 0;
        String string = "sdk_video_edit_compose";
        if (jSONObject != null) {
            try {
                if (jSONObject.has("completed")) {
                    i = JSONObjectProtectorUtils.getInt(jSONObject, "completed");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.TEMonitor", "getIsComplete", "org/json/JSONException", ProfileManager.VERSION);
                C1765120vvP.LIZJ("TEMonitor", "get complete filed error!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                if (jSONObject.has("service")) {
                    string = JSONObjectProtectorUtils.getString(jSONObject, "service");
                }
                if (string.equals("iesve_veeditor_record_finish") || string.equals("iesve_veeditor_composition_finish")) {
                    if ("".equals(LIZIZ)) {
                        StringBuilder sb = new StringBuilder();
                        if (!C1763960vtX.LIZ) {
                            strLIZIZ = null;
                        } else {
                            strLIZIZ = C1763960vtX.LIZIZ("device_id");
                        }
                        sb.append(strLIZIZ);
                        sb.append("_");
                        sb.append(System.currentTimeMillis());
                        LIZIZ = sb.toString();
                    }
                    jSONObject.put("te_record_compose_vid", LIZIZ);
                }
                if (string.equals("iesve_veeditor_composition_finish")) {
                    LIZIZ = "";
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ttve.mon.TEMonitor", "rmo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        C1763960vtX.LIZLLL(string, i, jSONObject);
        if (weakReference != null && weakReference.get() != null) {
            try {
                weakReference.get().monitorLog(str, jSONObject);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.ttve.mon.TEMonitor", "rmo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}

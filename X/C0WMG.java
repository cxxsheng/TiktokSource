package X;

import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.livedetect.LiveDetectService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WMG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WMG {
    public static volatile C0WMG LIZIZ;
    public final List<C0WMH> LIZ = new ArrayList();

    public static C0WMG LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C0WMG.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0WMG();
                }
            }
        }
        return LIZIZ;
    }

    public final synchronized void LIZ() {
        try {
            List<C0WMH> list = this.LIZ;
            if (list != null && ((ArrayList) list).size() > 0) {
                ((ArrayList) this.LIZ).clear();
            }
        } finally {
        }
    }

    public final synchronized void LIZLLL() {
        try {
            List<C0WMH> list = this.LIZ;
            if (list != null && ((ArrayList) list).size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
                    C0WMH c0wmh = (C0WMH) ((ArrayList) this.LIZ).get(i);
                    JSONObject jSONObject = new JSONObject();
                    if (c0wmh != null) {
                        jSONObject.put("eventName", c0wmh.LIZ);
                        jSONObject.put("msg", c0wmh.LIZJ);
                        jSONObject.put("ts", c0wmh.LIZIZ);
                    }
                    jSONArray.put(jSONObject);
                }
                EventReport.LJIILJJIL(LiveDetectService.getInstance().getRequest(), jSONArray.toString());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.cam1.CameraStateMonitor", "reportCameraState", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final synchronized void LIZJ(String str, String str2) {
        try {
            List<C0WMH> list = this.LIZ;
            if (list != null && ((ArrayList) list).size() < 100) {
                C0WMH c0wmh = new C0WMH();
                c0wmh.LIZ = str;
                c0wmh.LIZIZ = System.currentTimeMillis();
                if (str2 == null) {
                    str2 = "";
                }
                c0wmh.LIZJ = str2;
                ((ArrayList) this.LIZ).add(c0wmh);
            }
        } finally {
        }
    }
}

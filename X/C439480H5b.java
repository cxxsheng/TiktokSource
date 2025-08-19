package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.data.type.UIActionData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439480H5b {
    public static void LIZJ(final String str, final String str2, final JSONObject jSONObject) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284700jQX.LJI().LIZIZ(new UIActionData(str, str2, jSONObject, null));
            }
        });
    }

    public static void LIZIZ(long j, long j2, final JSONObject jSONObject) throws JSONException {
        try {
            final JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("begin_time", j);
            jSONObject2.put("end_time", j2);
            jSONObject2.put("from", "monitor-plugin");
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1284700jQX.LJI().LIZIZ(new PerfData("start", "", jSONObject, null, jSONObject2));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.mon.MonitorTool", "most", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1284700jQX.LJI().LIZIZ(new PerfData(str, "", jSONObject, jSONObject2, jSONObject3));
            }
        });
    }
}

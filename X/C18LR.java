package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.18LR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18LR {
    public static JSONObject LIZ(C18LK c18lk) {
        JSONObject jSONObject = new JSONObject();
        if (c18lk != null) {
            try {
                jSONObject.put("client_error_code", c18lk.LIZ);
                jSONObject.put("client_error_msg", c18lk.LIZIZ);
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge", "convertCalendarRemindResult", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    @BridgeMethod("luckycatCheckCalendarEvent")
    public void checkCalendarEvent(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("remind_title") String str) {
        C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatCheckCalendarEvent");
        Activity activity = iBridgeContext.getActivity();
        if (activity != null) {
            InterfaceC21308518Ki calendarManager = LuckyCatConfigManager.getInstance().getCalendarManager();
            if (calendarManager != null) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "using host ability");
                RunnableC436420GxB.LIZ(new C18LW(this, str, iBridgeContext, calendarManager));
                return;
            } else {
                C1160410gC4.LIZJ("LuckyCatBridge3", "using sdk ability");
                C818880Vxb.LIZ.LJIIL(activity, str, new InterfaceC817480VvL() { // from class: X.18LT
                    @Override // X.InterfaceC817480VvL
                    public final void LIZ(C18LK c18lk) {
                        if (c18lk != null && c18lk.LIZ()) {
                            IBridgeContext iBridgeContext2 = iBridgeContext;
                            this.LIZIZ.getClass();
                            iBridgeContext2.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk), "success"));
                        } else {
                            IBridgeContext iBridgeContext3 = iBridgeContext;
                            this.LIZIZ.getClass();
                            iBridgeContext3.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk), "failed"));
                        }
                    }
                });
                return;
            }
        }
        iBridgeContext.callback(C1151830fyE.LIZ(0, null, "failed"));
    }

    @BridgeMethod("luckycatAddCalendarEvent")
    public void addCalendarEvent(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("data") JSONObject jSONObject) {
        C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatAddCalendarEvent");
        Activity activity = iBridgeContext.getActivity();
        C816680Vu3 c816680Vu3 = new C816680Vu3();
        if (jSONObject != null) {
            c816680Vu3.LIZ = jSONObject.optString("remind_title", "");
            c816680Vu3.LIZIZ = jSONObject.optInt("remind_time", 0);
            c816680Vu3.LIZJ = jSONObject.optInt("remind_time_minute", 0);
            c816680Vu3.LJ = jSONObject.optInt("duration_minutes", 0);
            c816680Vu3.LIZLLL = jSONObject.optInt("remind_count", 0);
            c816680Vu3.LJFF = jSONObject.optLong("remind_start_time", 0L) * 1000;
            c816680Vu3.LJII = jSONObject.optBoolean("is_title_repeated", false);
            c816680Vu3.LJIIIIZZ = jSONObject.optString(MiPushMessage.KEY_DESC, "");
            c816680Vu3.LJI = jSONObject.optBoolean("is_request_permission", true);
        }
        if (activity != null) {
            InterfaceC21308518Ki calendarManager = LuckyCatConfigManager.getInstance().getCalendarManager();
            if (calendarManager != null) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "using host ability");
                RunnableC436420GxB.LIZ(new C18LV(this, c816680Vu3, calendarManager, iBridgeContext, activity));
                return;
            } else {
                C1160410gC4.LIZJ("LuckyCatBridge3", "using sdk ability");
                C818880Vxb.LIZ.LJIIJJI(activity, c816680Vu3, new InterfaceC817480VvL() { // from class: X.18LS
                    @Override // X.InterfaceC817480VvL
                    public final void LIZ(C18LK c18lk) {
                        if (c18lk != null && c18lk.LIZ()) {
                            IBridgeContext iBridgeContext2 = iBridgeContext;
                            this.LIZIZ.getClass();
                            iBridgeContext2.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk), "success"));
                        } else {
                            IBridgeContext iBridgeContext3 = iBridgeContext;
                            this.LIZIZ.getClass();
                            iBridgeContext3.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk), "failed"));
                        }
                    }
                });
                return;
            }
        }
        iBridgeContext.callback(C1151830fyE.LIZ(0, null, "failed"));
    }

    @BridgeMethod("luckycatDeleteCalendarEvent")
    public void deleteCalendarEvent(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("remind_title") String str, @BridgeParam(defaultBoolean = true, value = "is_full_match") boolean z) {
        C1160410gC4.LIZJ("LuckyCatBridge3", "3.0: luckycatDeleteCalendarEvent");
        Activity activity = iBridgeContext.getActivity();
        if (activity != null) {
            InterfaceC21308518Ki calendarManager = LuckyCatConfigManager.getInstance().getCalendarManager();
            if (calendarManager != null) {
                C1160410gC4.LIZJ("LuckyCatBridge3", "using host ability");
                RunnableC436420GxB.LIZ(new C18LL(this, str, iBridgeContext, z, calendarManager, activity));
                return;
            } else {
                C1160410gC4.LIZJ("LuckyCatBridge3", "using sdk ability");
                C818880Vxb.LIZ.LJIILIIL(activity, str, new InterfaceC817480VvL() { // from class: X.18LU
                    @Override // X.InterfaceC817480VvL
                    public final void LIZ(C18LK c18lk) {
                        if (c18lk != null && c18lk.LIZ()) {
                            IBridgeContext iBridgeContext2 = iBridgeContext;
                            this.LIZIZ.getClass();
                            iBridgeContext2.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk), "success"));
                        } else {
                            IBridgeContext iBridgeContext3 = iBridgeContext;
                            this.LIZIZ.getClass();
                            iBridgeContext3.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk), "failed"));
                        }
                    }
                }, z);
                return;
            }
        }
        iBridgeContext.callback(C1151830fyE.LIZ(0, null, "failed"));
    }
}

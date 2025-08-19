package X;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.text.DateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC446570HWi implements WeakHandler.IHandler {
    public final Context a;
    public String b;
    public final WeakHandler c;

    public abstract void LIZIZ(Message message);

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        int i = message.what;
        if (i == 1 || i == 2 || i == 5) {
            LIZIZ(message);
        }
    }

    public AbstractC446570HWi(Context context, String str) {
        this.a = context;
        this.b = str;
        WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler, "AbsWakeup_<init>_mHandler");
        this.c = weakHandler;
    }

    public final void LIZ(C446690HWu c446690HWu, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("partner_name", c446690HWu.LIZLLL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.str.AbsWakeup", "doWakeUp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("alliance_wakeup_partner", "拉活partner", jSONObject);
        if (TextUtils.isEmpty(this.b)) {
            this.b = Utils.LIZJ(this.a);
        }
        if (c446690HWu != null && Utils.LJIILIIL(this.a, c446690HWu.LIZ)) {
            C0HTH.LIZ("BDAlliance", "partner.useComposeData=" + c446690HWu.LJIILJJIL);
            C0HTH.LIZ("BDAlliance", "strategy=" + i + ", " + c446690HWu.LIZLLL + " wakeup at = " + DateFormat.getDateTimeInstance().format(new Date(ToolUtils.LJFF())));
            if (c446690HWu.LJIILJJIL == 2) {
                TextUtils.isEmpty(Utils.LIZJ(this.a));
                try {
                    ThreadPlus.submitRunnable(new C0HLM(this.a, new JSONObject(c446690HWu.LJIILIIL).optJSONObject("inactive_local_push"), true));
                    return;
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.all.str.AbsWakeup", "doWakeUp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            }
            ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJ(i, c446690HWu, null, false);
            return;
        }
        C0HTH.LIZ("BDAlliance", "AbsWakeup doWakeUp return for partner is null or app is not installed or is self");
    }
}

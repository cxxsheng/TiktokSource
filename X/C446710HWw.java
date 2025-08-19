package X;

import O.O;
import android.content.Context;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446710HWw extends AbstractC446570HWi {
    public static volatile C446710HWw h;
    public List<C446690HWu> d;
    public final int e;
    public long f;
    public final int g;

    public final void LIZJ() throws JSONException {
        List<C446690HWu> list = this.d;
        if (list != null && !list.isEmpty()) {
            QmiHandler.removeMessages2(this.c, 5);
            for (C446690HWu c446690HWu : this.d) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 5;
                messageObtain.obj = c446690HWu;
                long jLJFF = ToolUtils.LJFF();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("partner_name", c446690HWu.LIZLLL);
                    jSONObject.put("delay_duration", this.f);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.all.str.FlexibleStrategy", "doScheduleWakeUp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("alliance_delay_wakeup_partner", "延迟拉活partner", jSONObject);
                this.c.sendMessageDelayed(messageObtain, this.f);
                this.f += TimeUnit.SECONDS.toMillis(this.e);
                C0HTH.LIZ("BDAlliance", O.C("FlexibleStrategy ", c446690HWu.LIZLLL, " wakeup time = ", DateFormat.getDateTimeInstance().format(new Date(jLJFF + this.f))));
            }
        }
    }

    @Override // X.AbstractC446570HWi
    public final void LIZIZ(Message message) throws JSONException {
        if (message != null && message.what == 5) {
            Object obj = message.obj;
            if (obj instanceof C446690HWu) {
                LIZ((C446690HWu) obj, 3);
            }
        }
    }

    public C446710HWw(Context context, String str) {
        super(context, str);
        C0HWX c0hwx = C443700HLh.LIZ;
        this.e = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LJJL();
        this.g = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LJJJ();
    }
}

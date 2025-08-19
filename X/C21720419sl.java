package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21720419sl {
    public static final String LIZ = C21720419sl.class.getCanonicalName();
    public static final HandlerC21720519sm LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.19sm
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }

            public final void LJI(Message message) {
                super.handleMessage(message);
                if (message.what == 37) {
                    Object obj = message.obj;
                    if ((obj instanceof String) && "deep_link_settings_id".equals(obj.toString())) {
                        String str = C21720419sl.LIZ;
                        C462740HyX.LIZ(str, "updating settings regularly");
                        C462740HyX.LIZ(str, "start to update Settings");
                        C462750HyY.LIZIZ(new Runnable() { // from class: X.19sn
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ String a = "interval";

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                C21720719so.LIZ(this.a);
                            }
                        });
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ZlinkSettingsManager_<clinit>_POLLING_HANDLER");
        LIZIZ = (HandlerC21720519sm) transmitHandler;
        LIZJ = 0;
        LIZLLL = false;
    }

    public static void LIZIZ(long j) {
        C462740HyX.LIZJ(LIZ, "postDelayUpdateTask()....");
        HandlerC21720519sm handlerC21720519sm = LIZIZ;
        QmiHandler.removeMessages2(handlerC21720519sm, 37, "deep_link_settings_id");
        Message messageObtain = Message.obtain();
        messageObtain.obj = "deep_link_settings_id";
        messageObtain.what = 37;
        handlerC21720519sm.sendMessageDelayed(messageObtain, j * 1000);
    }

    public static void LIZ(int i) {
        if (!LIZLLL) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result", i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.EventUtil", "sendFirstSettingResultEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C21721319su.LIZ("zlink_first_setting_result", jSONObject);
            LIZLLL = true;
        }
    }
}

package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC815840Vsh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ InterfaceC537170KvI c;
    public final /* synthetic */ C815790Vsc d;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i;
        int i2;
        final int i3 = 63;
        final int i4 = 0;
        try {
            String string = JSONObjectProtectorUtils.getString(this.a, "user_id");
            String strOptString = this.a.optString("sec_user_id");
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            long j = c19512111Fk.queryUser(c19512111Fk.userUrl(strOptString, string, null, 0), false, null).roomId;
            if (j == 0) {
                i2 = 47;
                i = 0;
            } else {
                i = 1;
                i2 = 31;
            }
            this.a.put("room_id", String.valueOf(j));
            i4 = i;
            i3 = i2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.OpenAwemeMethodV3$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.com.OpenAwemeMethodV3$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        Worker.postMain(new Runnable() { // from class: X.0Vsg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (i3 != 47) {
                    RunnableC815840Vsh runnableC815840Vsh = this.c;
                    runnableC815840Vsh.d.LIZLLL(runnableC815840Vsh.b);
                }
                C815790Vsc c815790Vsc = this.c.d;
                JSONObject jSONObject = c815790Vsc.a;
                int i5 = i4;
                c815790Vsc.getClass();
                try {
                    jSONObject.put("code", i5);
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.br.com.ope8", "seres18js", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                RunnableC815840Vsh runnableC815840Vsh2 = this.c;
                runnableC815840Vsh2.c.onRawSuccess(runnableC815840Vsh2.a);
            }
        });
    }

    public RunnableC815840Vsh(C815790Vsc c815790Vsc, JSONObject jSONObject, JSONObject jSONObject2, InterfaceC537170KvI interfaceC537170KvI) {
        this.d = c815790Vsc;
        this.a = jSONObject;
        this.b = jSONObject2;
        this.c = interfaceC537170KvI;
    }
}

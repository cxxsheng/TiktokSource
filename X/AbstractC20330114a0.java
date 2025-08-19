package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.net.NetTrace;
import com.bytedance.sync.v4.protocal.Flag;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.14a0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20330114a0 implements C14ZD {
    public final Context a;

    public abstract int LJLJJLL();

    public AbstractC20330114a0(Context context) {
        this.a = context;
    }

    public final void LJLJL(C14Z7 c14z7) {
        String str;
        try {
            if (c14z7.LJ != 3) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            C1756960viF.LIZJ("ev_name", C20330414a3.LIZIZ(c14z7.LIZ), jSONObject);
            String str2 = "http";
            if (LJLJJLL() != 1) {
                str = "http";
            } else {
                str = "frontier";
            }
            C1756960viF.LIZJ("ev_channel", str, jSONObject);
            C1756960viF.LIZJ("src", "client", jSONObject);
            int i = c14z7.LJ;
            if (i == 1) {
                str2 = "cold";
            } else if (i == 2) {
                str2 = "timer";
            } else if (i == 3) {
                str2 = "switch";
            } else if (i == 4) {
                str2 = "reconnect";
            } else if (i == 5) {
                str2 = "data";
            } else if (i != 7) {
                if (i != 8) {
                    str2 = "";
                } else {
                    str2 = "biz";
                }
            }
            C1756960viF.LIZJ(MiPushCommandMessage.KEY_REASON, str2, jSONObject);
            C1756960viF.LIZIZ(System.currentTimeMillis(), "start_ms", jSONObject);
            if (!C0H7W.LJII(this.a)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("process", C0H7W.LJ(this.a));
                C1756960viF.LIZJ(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), jSONObject);
            }
            C14ZG.onEvent("sync_sdk_event_send", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ne.BaseMsgSender", "onEventSendMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJLJLJ(C14Z7 c14z7, int i, int i2, boolean z) {
        NetTrace netTrace = c14z7.LIZLLL;
        if (netTrace != null) {
            netTrace.LIZ = LJLJJLL();
            netTrace.LIZIZ = i;
            netTrace.LIZJ = i2;
            netTrace.LIZLLL = z ? 1 : 0;
            netTrace.LIZ();
        }
        try {
            if (Flag.Sync.getValue() == i2) {
                ((InterfaceC20327714Zc) C0HKM.LIZ(InterfaceC20327714Zc.class)).LJJI(LJLJJLL(), System.currentTimeMillis());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.pro27", "isSyncMsg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}

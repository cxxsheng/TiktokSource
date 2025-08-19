package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import org.json.JSONObject;

/* renamed from: X.0Iow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482270Iow implements BdpAppEvent.EventSender {
    public static final C482270Iow LIZ = new C482270Iow();

    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.EventSender
    public final void sendEvent(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (str != null) {
            if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            HostProcessBridge.LIZJ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}

package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.excitingvideo.model.LiveAd;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import org.json.JSONObject;

/* renamed from: X.19E1, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19E1 implements C192K {
    public String LIZ = "";
    public String LIZIZ = "";
    public Boolean LIZJ = Boolean.FALSE;
    public int LIZLLL = -1;

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final boolean isLivePluginEnable() {
        return C0JH0.LIZ.isLivePluginEnable();
    }

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final void openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        if (liveAd == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(liveAd.getAdJsonObject());
        }
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        AdIpcBridge.startLive(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, this.LIZ, this.LIZIZ, this.LIZLLL, this.LIZJ);
    }
}

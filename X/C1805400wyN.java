package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805400wyN {
    public final BdpAppContext LIZ;
    public String LIZIZ;
    public JSONObject LIZJ;

    public final void LIZ() {
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            ((AdContextService) this.LIZ.getService(AdContextService.class)).sendEvent(this.LIZIZ, this.LIZJ);
        }
    }

    public C1805400wyN(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    public final void LIZIZ(Object obj, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.LIZJ == null) {
            this.LIZJ = BdpAppEventHelper.getCommonParamsJSON(this.LIZ.getAppInfo());
        }
        try {
            this.LIZJ.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.ev.ade3", "kv", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

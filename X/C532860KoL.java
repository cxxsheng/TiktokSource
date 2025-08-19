package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532860KoL extends C0RQ2 {
    public final List<InterfaceC532870KoM> b = new ArrayList();

    @Override // X.C0RQ2
    public final void LJ() {
        Iterator<InterfaceC532870KoM> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        String extra = session.LIZ.getExtra();
        if ((extra == null || extra.length() == 0) && session.LIZ.getSdkExtra().length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        try {
            String extra = session.LIZ.getExtra();
            JSONObject jSONObject2 = null;
            if (extra != null && extra.length() > 0) {
                jSONObject = new JSONObject(extra);
            } else {
                jSONObject = null;
            }
            String sdkExtra = session.LIZ.getSdkExtra();
            if (sdkExtra.length() > 0) {
                jSONObject2 = new JSONObject(sdkExtra);
            }
            for (InterfaceC532870KoM interfaceC532870KoM : this.b) {
                List<String> listLIZ = interfaceC532870KoM.LIZ();
                if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
                    for (String str : listLIZ) {
                        if ((jSONObject == null || !jSONObject.has(str)) && (jSONObject2 == null || !jSONObject2.has(str))) {
                        }
                        interfaceC532870KoM.LIZJ(session);
                    }
                }
                interfaceC532870KoM.LIZIZ();
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pre.ha.sti28", "usesti", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

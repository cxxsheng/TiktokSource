package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624240OTr extends C0OXR {
    public static final /* synthetic */ int c = 0;

    @JvmStatic
    public static final C624240OTr LJJIJIL() {
        return ControllerCenter.LIZJ(null, null).LJJJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C624240OTr(InterfaceC625260OXp roomResources) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
    }

    @JvmStatic
    public static final C624240OTr LJJIJL(String str, String str2) {
        return ControllerCenter.LIZJ(str, str2).LJJJ();
    }

    public final void LJJIJLIJ(String str, String str2, long j, String str3) {
        InterfaceC2351731Guu interfaceC2351731GuuLJJLIIIJL = LJJIIJ().LJJIIJZLJL().LJJLIIIJL();
        if (interfaceC2351731GuuLJJLIIIJL != null) {
            if (str2 == null) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", LJJII());
                if (C624970OWm.LJ()) {
                    jSONObject.put("anchor_open_id", LJJII());
                }
                jSONObject.put("room_id", LJJIIJZLJL());
                jSONObject.put("commodity_id", str);
                jSONObject.put("commodity_type", str2);
                jSONObject.put("commodity_price", j);
                jSONObject.put("enter_from", "live");
                jSONObject.put("source_page", str3);
                jSONObject.put("action_type", C622130OLo.LJIIJJI("action_type"));
                jSONObject.put("enter_from_merge", C622130OLo.LJIIJJI("enter_from_merge"));
                jSONObject.put("enter_method", C622130OLo.LJIIJJI("enter_method"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.sku40", "oclbuy", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            interfaceC2351731GuuLJJLIIIJL.onClickPromotion("live_ad", "click_confirm", "", jSONObject);
        }
    }
}

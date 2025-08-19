package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qDF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545540qDF implements InterfaceC1545570qDI {
    public final Bundle LIZ;

    @Override // X.InterfaceC1545570qDI
    public final void LIZ() {
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0qY6] */
    @Override // X.InterfaceC1545570qDI
    public final C1558470qY6 LIZIZ(ContextProviderFactory contextProviderFactory) {
        final Bundle bundle = this.LIZ;
        return new C19555711We(bundle) { // from class: X.0qY6
            public final Bundle LJJIJIIJIL;
            public boolean LJJIJIL;

            {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                this.LJJIJIIJIL = bundle;
            }

            @Override // X.C19555711We
            public final void LJFF(AdDownloadEventConfig.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                boolean z = this.LJJIJIIJIL.getBoolean("is_ad");
                if (this.LJJIJIL) {
                    builder.setRefer("landing_page");
                    builder.setExtraJson(this.LJIIJJI);
                }
                if (this.LJJIJIL && !z) {
                    builder.setIsEnableV3Event(true);
                }
            }

            @Override // X.C19555711We
            public final void LJI(AdDownloadEventConfig.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                boolean z = this.LJJIJIIJIL.getBoolean("is_ad");
                if (this.LJJIJIL) {
                    builder.setRefer("landing_page");
                    builder.setExtraJson(this.LJIIJJI);
                }
                if (this.LJJIJIL && !z) {
                    builder.setIsEnableV3Event(true);
                }
            }

            @Override // X.C19555711We
            public final void LIZJ(C1548480qHz c1548480qHz, C1545410qD2 c1545410qD2) throws JSONException {
                super.LIZJ(c1548480qHz, c1545410qD2);
                boolean z = this.LJJIJIIJIL.getBoolean("live_download_card");
                this.LJJIJIL = z;
                if (z) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("room_id", String.valueOf(this.LJJIJIIJIL.getLong("room_id")));
                        jSONObject.put("anchor_id", String.valueOf(this.LJJIJIIJIL.getLong("anchor_id")));
                        jSONObject.put("enter_from_merge", this.LJJIJIIJIL.getString("enter_from_merge"));
                        jSONObject.put("enter_method", this.LJJIJIIJIL.getString("enter_method"));
                        jSONObject.put("card_id", this.LJJIJIIJIL.getString("card_id"));
                        this.LJIIJJI = jSONObject;
                        this.LJIIIIZZ = "live_ad";
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.hy.im.do.adh6", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        };
    }

    public C1545540qDF(Bundle params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessHomedLiveFloatPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0zsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916950zsI implements InterfaceC950760ajv {
    public final /* synthetic */ PoiBusinessHomedLiveFloatPlugin LIZ;
    public final /* synthetic */ PoiBundle LIZIZ;

    public final HashMap<String, String> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_life", ProfileManager.VERSION), TuplesKt.to("is_homed", ProfileManager.VERSION));
    }

    @Override // X.InterfaceC950760ajv
    public final void onClick() {
        PoiBundle poiBundle = this.LIZIZ;
        C1909230zfq c1909230zfq = new C1909230zfq();
        this.LIZ.LJJIIJZLJL(c1909230zfq);
        c1909230zfq.LIZLLL("click_position", "confirm");
        C1908660zev.LIZIZ(poiBundle, "j_position_click", c1909230zfq);
    }

    @Override // X.InterfaceC950760ajv
    public final void onShow() {
        if (!this.LIZ.l) {
            PoiBundle poiBundle = this.LIZIZ;
            C1909230zfq c1909230zfq = new C1909230zfq();
            this.LIZ.LJJIIJZLJL(c1909230zfq);
            C1908660zev.LIZIZ(poiBundle, "j_element_show", c1909230zfq);
            this.LIZ.l = true;
        }
    }

    @Override // X.InterfaceC950760ajv
    public final void onClose(boolean z) {
        if (z) {
            this.LIZ.j = true;
            PoiBundle poiBundle = this.LIZIZ;
            C1909230zfq c1909230zfq = new C1909230zfq();
            this.LIZ.LJJIIJZLJL(c1909230zfq);
            c1909230zfq.LIZLLL("click_position", "close");
            C1908660zev.LIZIZ(poiBundle, "j_position_click", c1909230zfq);
        }
    }

    @Override // X.InterfaceC950760ajv
    public final void onMuteButtonClick(boolean z) {
        String str;
        PoiBundle poiBundle = this.LIZIZ;
        C1909230zfq c1909230zfq = new C1909230zfq();
        this.LIZ.LJJIIJZLJL(c1909230zfq);
        c1909230zfq.LIZLLL("click_position", "sound");
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c1909230zfq.LIZLLL("is_close", str);
        C1908660zev.LIZIZ(poiBundle, "j_position_click", c1909230zfq);
    }

    public C1916950zsI(PoiBusinessHomedLiveFloatPlugin poiBusinessHomedLiveFloatPlugin, PoiBundle poiBundle) {
        this.LIZ = poiBusinessHomedLiveFloatPlugin;
        this.LIZIZ = poiBundle;
    }
}

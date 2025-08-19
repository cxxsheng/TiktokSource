package X;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595470NHa {
    public long LIZ;
    public String LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final /* synthetic */ MallPopupPageStraightOutHandler LJ;

    public final String LIZ() {
        if (this.LJ.LJIILLIIL.length() > 0) {
            return this.LJ.LJIILLIIL;
        }
        if (this.LJ.LJIILJJIL.length() > 0) {
            return this.LJ.LJIILJJIL;
        }
        return "unknown";
    }

    public final void LIZJ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        LIZIZ("ec_mall_lazy_load", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, this.LIZIZ), TuplesKt.to("delivery_channel_tag", LIZ()), TuplesKt.to("delivery_page_type", Integer.valueOf(this.LJ.LJIJJLI))));
    }

    public C595470NHa(MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler) {
        this.LJ = mallPopupPageStraightOutHandler;
    }

    public final void LIZLLL(String schema) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("fe_flag", "native.open_popup");
        pairArr[1] = TuplesKt.to("api_path", LIZ());
        pairArr[2] = TuplesKt.to("delivery_page_type", Integer.valueOf(this.LJ.LJIJJLI));
        pairArr[3] = TuplesKt.to("delivery_channel_tag", LIZ());
        pairArr[4] = TuplesKt.to("area_type", this.LJ.LJIILL);
        pairArr[5] = TuplesKt.to("new_source_type", schema);
        pairArr[6] = TuplesKt.to("time_interval", Long.valueOf(System.currentTimeMillis() - Long.parseLong(this.LJ.LJFF)));
        Object obj = this.LJ.LIZIZ.get("ecom_cf_track");
        String str = "";
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        pairArr[7] = TuplesKt.to("ecom_cf_track", string);
        Object obj2 = this.LJ.LIZIZ.get("ecom_cf_report");
        if (obj2 != null && (string2 = obj2.toString()) != null) {
            str = string2;
        }
        pairArr[8] = TuplesKt.to("ecom_cf_report", str);
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
        mapMutableMapOf.putAll(C0NGB.LIZJ());
        LIZIZ("ecommerce_tect_stat", mapMutableMapOf);
    }

    public final void LIZIZ(String str, Map<String, Object> map) {
        map.put("enter_from", this.LJ.LIZLLL);
        map.put("page_name", this.LJ.LJ);
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("is_native_mall", ProfileManager.VERSION);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, ECHybridGsonUtilKt.toJSONObject(map), "com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler", "com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler$Tracker", "report", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}

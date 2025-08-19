package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0OQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623350OQg extends AbstractC621950OKw {
    @Override // com.bytedance.android.livesdk.livecommerce.event.ECEventV3
    public final ECEventV3 LJ(Map map) {
        super.LJ(map);
        return this;
    }

    public final void LJIIL(Map map) {
        super.LJ(map);
    }

    public final void LJIILJJIL(boolean z) {
        String str;
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZLLL("screen_type", str);
    }

    public final void LJIIJJI(Map map) {
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            try {
                String json = C19871112iA.LIZ.toJson(map);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
                Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
                String strTake = StringsKt___StringsKt.take(json, ec_live_report_platform_max_length.intValue());
                if (strTake.length() > 0) {
                    LIZLLL("live_room_params", strTake);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ECProductEntranceShowEvent", "appendLiveRoomParams", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    public /* synthetic */ C623350OQg(String str, String str2) {
        this(str, str2, "live_cart_tag", null);
    }

    public C623350OQg(String str, String str2, String str3, C0OV6 c0ov6) {
        super(c0ov6, "livesdk_product_entrance_show");
        LIZLLL("anchor_id", str);
        LIZLLL("room_id", str2);
        LIZLLL("ecom_entrance_form", str3);
    }

    public final void LJIILIIL(String str, String str2, String str3, Map map, Map map2) {
        super.LJ(map);
        super.LJ(map2);
        LIZLLL("commodity_id", str);
        LIZLLL("commodity_type", str2);
        LIZLLL("product_id", str3);
    }
}

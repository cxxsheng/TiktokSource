package X;

import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0OIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621440OIx extends AbstractC621950OKw {
    public final void LJIIJJI(String str) {
        String strTake;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            if (str != null) {
                Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
                Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
                strTake = StringsKt___StringsKt.take(str, ec_live_report_platform_max_length.intValue());
            } else {
                strTake = null;
            }
            LIZLLL("schema", strTake);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C621440OIx(boolean z) {
        String str;
        if (z) {
            str = "show_search";
        } else {
            str = "search_box_click";
        }
        super(str);
        LIZLLL("source_page", C622130OLo.LJIILLIIL());
        LIZLLL("enter_from", "search_live_product");
        LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
        LIZLLL("enter_from_method", C622130OLo.LJIIJJI("enter_method"));
        LIZLLL("enter_from_second", C622130OLo.LJFF());
        LIZLLL("author_id", C622130OLo.LJIIJJI("anchor_id"));
        if (!z) {
            LIZLLL("is_search_button", ProfileManager.VERSION);
            LIZLLL("page_name", "live_product_detail");
        }
        LIZLLL("group_id", C622130OLo.LJIIJJI("room_id"));
    }
}

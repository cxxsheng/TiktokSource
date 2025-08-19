package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21317118Nq {
    @JvmStatic
    public static void LIZ(Aweme aweme, Map extraData) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (creativeIdStr == null) {
                creativeIdStr = "0";
            }
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("component_monitor", "show_result", creativeIdStr, logExtra, string, null, "electricity_coupon", 32));
            if (CommonAdDataBaseUtils.LJJJ(aweme)) {
                str = "40071";
            } else {
                str = "40001";
            }
            c1570200qr1LIZ.LJIILIIL.LIZLLL(str, "ad_rit");
            c1570200qr1LIZ.LJIILIIL.LIZ(extraData);
            c1570200qr1LIZ.LIZIZ();
        }
    }
}

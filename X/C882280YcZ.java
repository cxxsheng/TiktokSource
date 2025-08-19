package X;

import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882280YcZ {
    public static final boolean LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Object obj;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "<this>");
        Map<String, Object> cardBizInfo = searchAggregateCommodity.getCardBizInfo();
        if (cardBizInfo == null || (obj = cardBizInfo.get("is_real_time_push_doc")) == null || C901830ZJi.LIZLLL(0, obj) != 1) {
            return false;
        }
        return true;
    }

    public static final Map<String, Object> LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "<this>");
        Map<String, Object> cardBizInfo = searchAggregateCommodity.getCardBizInfo();
        if (cardBizInfo == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        Object obj = cardBizInfo.get("client_alg_data");
        if (obj != null && (obj instanceof Map)) {
            Map<String, Object> map = (Map) obj;
            if (map == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return map;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}

package X;

import android.text.TextUtils;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0CxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334620CxN {
    public static final C334620CxN LIZ = new C334620CxN();

    public static void LIZIZ(ECAdLogExtra eCAdLogExtra, String str, Integer num, Long l, long j, String pageSource) {
        int iIntValue;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        if (eCAdLogExtra == null) {
            return;
        }
        C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
        if (str == null) {
            str = "";
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 999;
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        Long lValueOf2 = Long.valueOf(j);
        c334460Cx7.getClass();
        HashMap map = new HashMap();
        map.put("commodity_id", str);
        map.put("commodity_type", String.valueOf(iIntValue));
        if (lValueOf != null) {
            map.put("commodity_price", Long.valueOf(lValueOf.longValue()));
        }
        if (lValueOf2 != null) {
            map.put("commodity_duration", Long.valueOf(lValueOf2.longValue()));
        }
        if (!TextUtils.isEmpty(pageSource)) {
            map.put("page_source", pageSource);
        }
        C0DCU c0dcu = C0DCU.LIZ;
        String creativeId = eCAdLogExtra.getCreativeId();
        creativeId.toString();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(eCAdLogExtra.getGroupId());
        if (longOrNull != null) {
            jLongValue2 = longOrNull.longValue();
        } else {
            jLongValue2 = 0;
        }
        String logExtra = eCAdLogExtra.getLogExtra();
        String adExtraData = eCAdLogExtra.getAdExtraData();
        c0dcu.getClass();
        C0DCU.LJ(jLongValue2, "click_confirm", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
    }

    public static void LIZJ(boolean z, ECAdLogExtra eCAdLogExtra, String promotionId, Integer num, Long l, long j) {
        int iIntValue;
        long jLongValue;
        if (z || eCAdLogExtra == null) {
            return;
        }
        C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 999;
        }
        Long lValueOf = Long.valueOf(j);
        c334460Cx7.getClass();
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        HashMap map = new HashMap();
        map.put("commodity_id", promotionId);
        map.put("commodity_type", String.valueOf(iIntValue));
        if (l != null) {
            map.put("commodity_price", Long.valueOf(l.longValue()));
        }
        if (lValueOf != null) {
            map.put("commodity_duration", Long.valueOf(lValueOf.longValue()));
        }
        if (!TextUtils.isEmpty("large_stabilization")) {
            map.put("page_source", "large_stabilization");
        }
        C0DCU c0dcu = C0DCU.LIZ;
        String creativeId = eCAdLogExtra.getCreativeId();
        creativeId.toString();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(eCAdLogExtra.getGroupId());
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String logExtra = eCAdLogExtra.getLogExtra();
        String adExtraData = eCAdLogExtra.getAdExtraData();
        c0dcu.getClass();
        C0DCU.LJ(jLongValue, "click_consult", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
    }

    public static void LIZ(boolean z, ECAdLogExtra eCAdLogExtra, long j, String str, boolean z2, Long l, Long l2) {
        long type;
        long type2;
        if (z || eCAdLogExtra == null) {
            return;
        }
        long jLongValue = -1;
        String str2 = "";
        if (z2) {
            C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
            if (str != null) {
                str2 = str;
            }
            if (l != null) {
                type2 = l.longValue();
            } else {
                type2 = SourceType.UNKNOWN.getType();
            }
            int i = (int) type2;
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            c334460Cx7.getClass();
            C334460Cx7.LIZ(eCAdLogExtra, str2, i, jLongValue, j, "live_click_buy_right_now");
            return;
        }
        C334460Cx7 c334460Cx72 = C334460Cx7.LIZ;
        if (str != null) {
            str2 = str;
        }
        if (l != null) {
            type = l.longValue();
        } else {
            type = SourceType.UNKNOWN.getType();
        }
        int i2 = (int) type;
        if (l2 != null) {
            jLongValue = l2.longValue();
        }
        c334460Cx72.getClass();
        C334460Cx7.LIZ(eCAdLogExtra, str2, i2, jLongValue, j, "click_buy_right_now");
    }
}

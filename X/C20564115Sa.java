package X;

import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.commentv3.data.StatIdEnum;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.15Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20564115Sa {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(CommentParams commentParams, long j, long j2, boolean z, long j3, String extra, boolean z2, int i, int i2, long j4, String previousPage) {
        long jLongValue;
        long id;
        String shopId;
        Long longOrNull;
        long jLongValue2;
        String referKolId;
        Long longOrNull2;
        String referKolId2;
        Long longOrNull3;
        String productId;
        Long longOrNull4;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C15SO c15so = new C15SO();
        c15so.LIZIZ();
        c15so.LIZ(Boolean.FALSE);
        int showOrderStat = 0;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c15so);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jLongValue3 = 0;
        if (commentParams != null && (productId = commentParams.getProductId()) != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(productId)) != null) {
            jLongValue = longOrNull4.longValue();
        } else {
            jLongValue = 0;
        }
        linkedHashMap.put("product_id", Long.valueOf(jLongValue));
        linkedHashMap.put("cursor", Long.valueOf(j3));
        linkedHashMap.put("count", Long.valueOf(j));
        if (z) {
            id = j2;
        } else {
            id = StatIdEnum.INVALID.getId();
        }
        linkedHashMap.put("stat_id", Long.valueOf(id));
        if (z) {
            j2 = StatIdEnum.INVALID.getId();
        }
        linkedHashMap.put("tag_id", Long.valueOf(j2));
        linkedHashMap.put("sort_type", Integer.valueOf(i));
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("tag_filters", SerializeUtilKt.toJsonTree(listMutableListOf));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("filter", string);
        linkedHashMap.put("need_adapt_addr", 1);
        linkedHashMap.put("need_page", Integer.valueOf(i2));
        linkedHashMap.put("context_info", "");
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, extra);
        linkedHashMap.put("tag_version", Long.valueOf(j4));
        linkedHashMap.put("previous_page", previousPage);
        C0DMN.LIZ.getClass();
        if (C0DMN.LIZIZ()) {
            linkedHashMap.put("from_scene", "");
            if (commentParams != null && (referKolId2 = commentParams.getReferKolId()) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(referKolId2)) != null) {
                jLongValue2 = longOrNull3.longValue();
            } else {
                jLongValue2 = 0;
            }
            linkedHashMap.put("kol_id", Long.valueOf(jLongValue2));
            if (commentParams != null && (referKolId = commentParams.getReferKolId()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(referKolId)) != null) {
                jLongValue3 = longOrNull2.longValue();
            }
            linkedHashMap.put("from_kol_id", Long.valueOf(jLongValue3));
            linkedHashMap.put("is_similar_data", Integer.valueOf(z2 ? 1 : 0));
            if (commentParams != null) {
                showOrderStat = commentParams.getShowOrderStat();
            }
            linkedHashMap.put("show_order_stat", Integer.valueOf(showOrderStat));
            return linkedHashMap;
        }
        if (commentParams != null && (shopId = commentParams.getShopId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(shopId)) != null) {
            jLongValue3 = longOrNull.longValue();
        }
        linkedHashMap.put("shop_id", Long.valueOf(jLongValue3));
        return linkedHashMap;
    }
}

package X;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.google.gson.internal.LinkedTreeMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0D3C, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3C {
    public static final C0D3C LIZ = new C0D3C();

    public static void LIZ(CommentParams commentParams) {
        CommentLogParams logParams;
        ECAdLogExtra adLogExtra;
        long jLongValue;
        if (commentParams != null && commentParams.isLuban() && commentParams.getProductId() != null && (logParams = commentParams.getLogParams()) != null && (adLogExtra = logParams.getAdLogExtra()) != null) {
            HashMap map = new HashMap();
            map.put("product_id", commentParams.getProductId());
            C0DCU c0dcu = C0DCU.LIZ;
            String creativeId = adLogExtra.getCreativeId();
            creativeId.toString();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String logExtra = adLogExtra.getLogExtra();
            String adExtraData = adLogExtra.getAdExtraData();
            c0dcu.getClass();
            C0DCU.LIZLLL(jLongValue, "click_comment_like", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
        }
    }

    public static void LIZJ(CommentParams commentParams) {
        String productId;
        CommentLogParams logParams;
        ECAdLogExtra adLogExtra;
        long jLongValue;
        if (commentParams != null && commentParams.isLuban() && (productId = commentParams.getProductId()) != null && (logParams = commentParams.getLogParams()) != null && (adLogExtra = logParams.getAdLogExtra()) != null) {
            HashMap map = new HashMap();
            map.put("product_id", productId);
            C0DCU c0dcu = C0DCU.LIZ;
            String creativeId = adLogExtra.getCreativeId();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String logExtra = adLogExtra.getLogExtra();
            String adExtraData = adLogExtra.getAdExtraData();
            c0dcu.getClass();
            C0DCU.LIZLLL(jLongValue, "comment_key_word_show", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
        }
    }

    public static void LIZLLL(String label, AnchorV4VM vm, Map map) {
        CommonMeta commonMetaBl1;
        ECAdLogExtra adLogExtra;
        String productId;
        long jLongValue;
        Object obj;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(map, "map");
        CommonMeta commonMetaBl12 = vm.bl1();
        if (commonMetaBl12 != null && commonMetaBl12.isLuban() && (commonMetaBl1 = vm.bl1()) != null && (adLogExtra = commonMetaBl1.getAdLogExtra()) != null) {
            CommonMeta commonMetaBl13 = vm.bl1();
            if (commonMetaBl13 == null || (productId = commonMetaBl13.getProductId()) == null) {
                productId = "";
            }
            map.put("product_id", productId);
            LinkedTreeMap<String, Object> linkedTreeMapIm1 = vm.im1();
            if (linkedTreeMapIm1 != null && (obj = linkedTreeMapIm1.get("button_status")) != null) {
                map.put("button_status", obj);
            }
            map.put("duration", Long.valueOf(vm.kl1()));
            C0DCU c0dcu = C0DCU.LIZ;
            String creativeId = adLogExtra.getCreativeId();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String logExtra = adLogExtra.getLogExtra();
            String adExtraData = adLogExtra.getAdExtraData();
            c0dcu.getClass();
            C0DCU.LIZLLL(jLongValue, label, creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
        }
    }

    public static void LIZIZ(boolean z, ECAdLogExtra eCAdLogExtra, String str, String duration, String entrance, String commentTag) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(commentTag, "commentTag");
        if (eCAdLogExtra == null || str == null || !z) {
            return;
        }
        HashMap map = new HashMap();
        map.put("product_id", str);
        map.put("comment_entrance", entrance);
        map.put("comment_tag", commentTag);
        map.put("duration", duration);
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
        C0DCU.LIZLLL(jLongValue, "comment_card_duration", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
    }
}

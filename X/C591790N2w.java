package X;

import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.AdDislikeApi;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.live.NativeLiveCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591790N2w {
    public static final long LIZJ(BaseViewHolder baseViewHolder) {
        Object obj;
        Double d;
        Map map;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        Object obj2 = null;
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            obj = trackCommonData.get("ad_common_data");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            obj2 = map.get("creative_id");
        }
        if ((obj2 instanceof Double) && (d = (Double) obj2) != null) {
            return (long) d.doubleValue();
        }
        return 0L;
    }

    public static final String LIZLLL(BaseViewHolder baseViewHolder) {
        Object obj;
        String str;
        Map map;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        Object obj2 = null;
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            obj = trackCommonData.get("ad_common_data");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            obj2 = map.get("log_extra");
        }
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            return "";
        }
        return str;
    }

    public static final void LIZIZ(C591710N2o c591710N2o, String str, Map<String, ? extends Object> map) {
        LiveCardData liveCardData = c591710N2o.y;
        if (liveCardData != null && Intrinsics.areEqual(liveCardData.isAd(), Boolean.TRUE)) {
            LIZ(c591710N2o, str, map);
        }
    }

    public static final void LIZ(BaseViewHolder baseViewHolder, String actionName, Map<String, ? extends Object> map) {
        ECTrackDataVO trackData;
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null && itemData.v) {
            return;
        }
        ECHybridListItemVO itemData2 = baseViewHolder.getItemData();
        InterfaceC587680MuZ interfaceC587680MuZ = null;
        if (itemData2 != null) {
            trackData = itemData2.getTrackData();
        } else {
            trackData = null;
        }
        AbilityManager abilityManager = baseViewHolder.getAbilityManager();
        if (abilityManager != null) {
            interfaceC587680MuZ = (InterfaceC587680MuZ) abilityManager.getAbility(InterfaceC587680MuZ.class);
        }
        LJFF(trackData, actionName, map, interfaceC587680MuZ);
    }

    public static final void LJI(NativeLiveCard nativeLiveCard, boolean z, long j) {
        Intrinsics.checkNotNullParameter(nativeLiveCard, "<this>");
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", Long.valueOf(j)));
        if (z) {
            LIZIZ(nativeLiveCard, "feed_ad_realtime_click_card", mapMapOf);
            LIZIZ(nativeLiveCard, "feed_ad_live_click_source_card", mapMapOf);
        } else {
            LIZIZ(nativeLiveCard, "feed_ad_realtime_click_video", mapMapOf);
            LIZIZ(nativeLiveCard, "feed_ad_live_click_source_video", mapMapOf);
        }
    }

    public static final void LJ(BaseViewHolder baseViewHolder, int i, String text, String dislikeAdType) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(dislikeAdType, "dislikeAdType");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("creative_id", Long.valueOf(LIZJ(baseViewHolder)));
        jsonObject.addProperty("log_extra", LIZLLL(baseViewHolder));
        jsonObject.addProperty("dislike_ad_type", dislikeAdType);
        jsonObject.addProperty("dislike_name", text);
        JsonArray jsonArray = new JsonArray();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("4:");
        sb.append(i + 10000);
        jsonArray.add(StringBuilderCache.release(sb));
        jsonObject.add("dislike_id", jsonArray);
        jsonObject.addProperty("enter_method", ToolsKt.LJIIIIZZ(baseViewHolder));
        ((AdDislikeApi) C591800N2x.LIZIZ.create("https://ad.zijieapi.com", AdDislikeApi.class, null)).postAdDislike(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("Content-Type", "application/json")), jsonObject, 4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO r22, java.lang.String r23, java.util.Map<java.lang.String, ? extends java.lang.Object> r24, X.InterfaceC587680MuZ r25) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C591790N2w.LJFF(com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO, java.lang.String, java.util.Map, X.0MuZ):void");
    }
}

package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.ecomsearch.aliencard.event.AlienCardVirTrendingShowEvent;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.ecomsearch.aliencard.event.AlienCardVirTrendingWordsShowEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171310gTe {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("v21", "v23", "v24");

    public static boolean LIZ(Aweme aweme) {
        JSONObject jSONObjectOrNull;
        JSONObject jSONObject;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        String str;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        String str2 = null;
        if (feedEventCardInfo != null && (feedCardTemplateInfo2 = feedEventCardInfo.feedCardTemplate) != null) {
            str2 = feedCardTemplateInfo2.serverData;
        }
        int i = 0;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2) || (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str2)) == null) {
            return false;
        }
        if (!LIZ.contains(jSONObjectOrNull.optString("style")) || !jSONObjectOrNull.optBoolean("is_virtual_show")) {
            return false;
        }
        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
        if (feedEventCardInfo2 == null || (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) == null || (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) == null || (str = feedCardEventTrackInfo.businessInfo) == null || (jSONObject = StringExt_androidKt.toJSONObjectOrNull(str)) == null) {
            jSONObject = new JSONObject();
        }
        ArrayList arrayList = new ArrayList();
        String strOptString = jSONObjectOrNull.optString("feed_search_keyword");
        if (StringExtKt.isNotNullOrEmpty(strOptString)) {
            Intrinsics.checkNotNull(strOptString);
            arrayList.add(strOptString);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOrNull.optJSONArray("products");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                String strOptString2 = jSONObject2.optString("product_name");
                if (StringExtKt.isNotNullOrEmpty(strOptString2)) {
                    Intrinsics.checkNotNull(strOptString2);
                    arrayList.add(strOptString2);
                }
            }
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            ecommerceServiceLIZIZ.LJJZZIII();
            C1171150gTO c1171150gTO = C1171150gTO.LIZ;
            if (c1171150gTO != null) {
                c1171150gTO.LIZIZ("masked_ecom_special_card", CollectionsKt__CollectionsKt.mutableListOf("ecom", "general"), arrayList);
            }
        }
        String strOptString3 = jSONObject.optString("impr_id");
        String strOptString4 = jSONObject.optString("enter_from");
        String strOptString5 = jSONObject.optString("query_id");
        Intrinsics.checkNotNull(strOptString4);
        Intrinsics.checkNotNull(strOptString3);
        Intrinsics.checkNotNull(strOptString5);
        AlienCardVirTrendingShowEvent alienCardVirTrendingShowEvent = new AlienCardVirTrendingShowEvent();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        alienCardVirTrendingShowEvent.LJ("enter_from", strOptString4, c8398039t);
        alienCardVirTrendingShowEvent.LJ("page_name", "special_card", c8398039t);
        alienCardVirTrendingShowEvent.LJ("impr_id", strOptString3, c8398039t);
        alienCardVirTrendingShowEvent.LJ("words_num", String.valueOf(arrayList.size()), c8398039t);
        alienCardVirTrendingShowEvent.LJ("words_source", "feed_product", c8398039t);
        alienCardVirTrendingShowEvent.post();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AlienCardVirTrendingWordsShowEvent alienCardVirTrendingWordsShowEvent = new AlienCardVirTrendingWordsShowEvent();
            C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
            alienCardVirTrendingWordsShowEvent.LJ("enter_from", strOptString4, c8398039t2);
            alienCardVirTrendingWordsShowEvent.LJ("page_name", "special_card", c8398039t2);
            alienCardVirTrendingWordsShowEvent.LJ("impr_id", strOptString3, c8398039t2);
            alienCardVirTrendingWordsShowEvent.LJ("words_source", "feed_product", c8398039t2);
            alienCardVirTrendingWordsShowEvent.LJ("group_id", strOptString5, c8398039t2);
            alienCardVirTrendingWordsShowEvent.LJ("words_content", (String) next, c8398039t2);
            alienCardVirTrendingWordsShowEvent.LJ("words_position", String.valueOf(i), c8398039t2);
            alienCardVirTrendingWordsShowEvent.post();
            i = i3;
        }
        return true;
    }
}

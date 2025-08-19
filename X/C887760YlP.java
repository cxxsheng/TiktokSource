package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONObject;

/* renamed from: X.0YlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887760YlP {
    public static final /* synthetic */ int LIZ = 0;

    public static C890590Ypy LIZ(SearchMixFeed searchMixFeed) {
        int iHashCode;
        JSONObject jSONObject;
        Integer numValueOf;
        boolean zIsSingleRange;
        String str;
        String desc;
        Aweme aweme;
        SearchCardUiInfo searchCardUiInfo;
        JSONObject jSONObject2 = new JSONObject();
        int iHashCode2 = 0;
        if (searchMixFeed != null) {
            iHashCode = searchMixFeed.hashCode();
        } else {
            iHashCode = 0;
        }
        jSONObject2.put("aweme_id", String.valueOf(iHashCode));
        if (searchMixFeed == null || (jSONObject = searchMixFeed.itemPitayaParam) == null) {
            jSONObject = new JSONObject();
        }
        jSONObject2.put("item_pitaya_param", jSONObject);
        Long lValueOf = null;
        if (searchMixFeed != null) {
            numValueOf = Integer.valueOf(searchMixFeed.getDocType());
        } else {
            numValueOf = null;
        }
        jSONObject2.put("doc_type", numValueOf);
        if (searchMixFeed != null) {
            lValueOf = Long.valueOf(searchMixFeed.providerDocId);
        }
        jSONObject2.put("provider_doc_id", lValueOf);
        if (searchMixFeed != null && (searchCardUiInfo = searchMixFeed.uiInfo) != null) {
            zIsSingleRange = searchCardUiInfo.isSingleRange();
        } else {
            zIsSingleRange = false;
        }
        jSONObject2.put("is_single_range", zIsSingleRange);
        JSONObject jSONObject3 = new JSONObject();
        if (searchMixFeed != null) {
            iHashCode2 = searchMixFeed.hashCode();
        }
        if (searchMixFeed == null || (str = searchMixFeed.inFeedAwemeId) == null) {
            str = "0";
        }
        if (searchMixFeed == null || (aweme = searchMixFeed.getAweme()) == null || (desc = aweme.getDesc()) == null) {
            desc = "";
        }
        return new C890590Ypy(iHashCode2, str, 3, jSONObject2, jSONObject3, desc, 32);
    }
}

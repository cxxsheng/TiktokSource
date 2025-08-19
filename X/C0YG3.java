package X;

import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0YG3, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YG3 {
    void appendAdParam(AbstractC20793016Ib<?> abstractC20793016Ib, Aweme aweme);

    JSONObject constructEntranceInfoParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd);

    JSONObject constructImageEntranceInfoParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd);

    JSONObject constructMetaEntranceInfoParamsForCommodity(String str, AwemeRawAd awemeRawAd, String str2, String str3);

    JSONObject constructSearchParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd);

    JSONObject constructShopEntranceInfoParams(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd);

    Map<String, Object> getAdExtraData(String str);

    long getLiveRoomAnchorIdLongOuter(Aweme aweme);

    String getLiveRoomAnchorIdOuter(Aweme aweme);

    Long getLiveRoomIdOuter(Aweme aweme);

    void handleBrandAdTag(AwemeRawAd awemeRawAd, TextView textView);

    void logAdOuter(Aweme aweme, String str, String str2, boolean z, int i, long j, boolean z2, boolean z3);

    void logBrandClickOuter(AwemeRawAd awemeRawAd, String str, int i);

    void logSearchResultClickOuter(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String str, String str2);

    void logSearchResultShowOuter(Context context, ItemMobParam itemMobParam, AwemeRawAd awemeRawAd, String str);

    void sendThirdLogOuter(AwemeRawAd awemeRawAd, boolean z);
}

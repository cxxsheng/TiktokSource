package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YBH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YBH {
    public final void LIZ(AwemeRawAd awemeRawAd, SearchLiveMobEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C876050YIe.LIZ(awemeRawAd, event, true);
    }

    public final void LIZIZ(AwemeRawAd awemeRawAd, JSONObject searchParams, ItemMobParam itemMob) throws JSONException {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(itemMob, "itemMob");
        if (awemeRawAd != null && awemeRawAd.isSearchFirstLocalLiveAd()) {
            searchParams.putOpt("enter_from", itemMob.LJII);
            searchParams.putOpt("search_keyword", itemMob.LJFF);
            searchParams.putOpt("token_type", C877410YNk.LJIIJJI(awemeRawAd));
            searchParams.putOpt("is_other_channel", "effective_ad");
            searchParams.putOpt("search_enter_from_merge", itemMob.LJII);
            searchParams.putOpt("value", awemeRawAd.getCreativeIdStr());
        }
    }
}

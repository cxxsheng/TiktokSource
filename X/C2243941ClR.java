package X;

import Y.AConsumerS135S0100000_48;
import Y.AFunctionS7S1100100_48;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.mention.api.MentionFriendApi;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S1100100_29;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1ClR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243941ClR {
    public final Observable LIZ(String keyword, SummonFriendList summonFriendList, String discoverFrom) throws JSONException {
        String str;
        Observable observableLIZ;
        List<SummonFriendItem> items;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(discoverFrom, "discoverFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(discoverFrom, "profile_user")) {
            str = "30065";
        } else {
            str = "30054";
        }
        if (Intrinsics.areEqual(discoverFrom, "publish")) {
            if (summonFriendList != null) {
                items = summonFriendList.getItems();
            } else {
                items = null;
            }
            MentionFriendApi.SugFriendsService sugFriendsService = MentionFriendApi.LIZ;
            observableLIZ = MentionFriendApi.LIZ.searchSugFriendsForPublishRx(keyword, C2244151Clm.LIZJ(items), 20L).map(new AFunctionS7S1100100_48(items, keyword, 0));
            Intrinsics.checkNotNull(observableLIZ);
        } else {
            observableLIZ = MentionFriendApi.LIZ(keyword, summonFriendList, str);
            Intrinsics.checkNotNull(observableLIZ);
        }
        Observable observableDoOnError = observableLIZ.doOnNext(new AConsumerS135S0100000_48((Function1) new ALambdaS23S1100100_29(this, jCurrentTimeMillis, keyword, 1), 38)).doOnError(new AConsumerS135S0100000_48((Function1) new ALambdaS888S0100000_4(this, 304), 38));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}

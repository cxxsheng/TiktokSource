package X;

import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.085c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21017085c {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(FeedAvatarEntranceIdentify feedAvatarEntranceIdentify, VideoItemParams videoItemParams) {
        String uid;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("bussiness_type", feedAvatarEntranceIdentify.getBussinessType());
        pairArr[1] = TuplesKt.to("enter_from", videoItemParams.getEventType());
        pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(videoItemParams.getAweme().getAwemeType()));
        String aid = videoItemParams.getAweme().getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        pairArr[3] = TuplesKt.to("group_id", aid);
        User author = videoItemParams.getAweme().getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str = uid;
        }
        pairArr[4] = TuplesKt.to("author_id", str);
        pairArr[5] = TuplesKt.to("log_pb", C1972707hK.LIZ.LIZIZ(videoItemParams.getAweme().getRequestId()));
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}

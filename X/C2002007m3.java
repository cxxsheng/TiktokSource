package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.07m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2002007m3 {
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        User author = aweme.getAuthor();
        Integer numValueOf = null;
        if (author == null || author.getUid() == null || aweme.isAd() || C21629519e6.LJJJJLL(aweme)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fromFriend,newFriendType: ");
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            numValueOf = Integer.valueOf(author2.newFriendType);
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log("DislikeAction4FriendExperiment", StringBuilderCache.release(sb));
        User author3 = aweme.getAuthor();
        if (author3 == null || author3.newFriendType != 1) {
            return false;
        }
        return true;
    }
}

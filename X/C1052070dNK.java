package X;

import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dNK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052070dNK extends GroupDataAccessor<C1052040dNH> {
    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final User getGroupAuthor() {
        Aweme aweme;
        C1052040dNH groupData = getGroupData();
        if (groupData != null && (aweme = groupData.LIZ) != null) {
            return aweme.getAuthor();
        }
        return null;
    }

    public C1052070dNK(C1052040dNH c1052040dNH) {
        super(c1052040dNH);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final long getCommentCount(long j) {
        Aweme aweme;
        AwemeStatistics statistics;
        C1052040dNH groupData = getGroupData();
        if (groupData != null && (aweme = groupData.LIZ) != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getCommentCount();
        }
        return j;
    }
}

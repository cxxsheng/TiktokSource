package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050820dLJ {
    public static final CommentRoot<?> LIZ(final Aweme aweme) {
        boolean z;
        String aid;
        String aid2;
        if (aweme != null && MusicCardExtKt.LIZIZ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (aweme == null || (aid2 = aweme.getAid()) == null || aid2.length() == 0) {
                return null;
            }
            CommentRoot<?> commentRoot = new CommentRoot<>(aid2, "8478");
            commentRoot.setGroupData(aweme);
            commentRoot.setGroupDataAccessor(new GroupDataAccessor<Aweme>(aweme) { // from class: X.0dLK
                @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                public final boolean isSelf() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                public final User getGroupAuthor() {
                    Aweme groupData = getGroupData();
                    if (groupData != null) {
                        return groupData.getAuthor();
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                public final long getCommentCount(long j) {
                    AwemeStatistics statistics;
                    Aweme groupData = getGroupData();
                    if (groupData != null && (statistics = groupData.getStatistics()) != null) {
                        return statistics.getCommentCount();
                    }
                    return j;
                }
            });
            return commentRoot;
        }
        if (aweme == null || (aid = aweme.getAid()) == null || aid.length() == 0) {
            return null;
        }
        CommentRoot<?> commentRoot2 = new CommentRoot<>(aid, "0");
        commentRoot2.setGroupData(aweme);
        commentRoot2.setGroupDataAccessor(new GroupDataAccessor<Aweme>(aweme) { // from class: X.0dLI
            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final User getGroupAuthor() {
                Aweme groupData = getGroupData();
                if (groupData != null) {
                    return groupData.getAuthor();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final boolean isSelf() {
                return C21629519e6.LJJJJLL(getGroupData());
            }

            @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
            public final long getCommentCount(long j) {
                AwemeStatistics statistics;
                Aweme groupData = getGroupData();
                if (groupData != null && (statistics = groupData.getStatistics()) != null) {
                    return statistics.getCommentCount();
                }
                return j;
            }
        });
        return commentRoot2;
    }
}

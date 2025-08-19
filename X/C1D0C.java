package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;

/* renamed from: X.1D0C, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0C {
    public final Aweme LIZ;
    public final UserItem LIZIZ;
    public C1D04 LIZJ;
    public boolean LIZLLL;

    public final long LIZ() {
        Story24BlurStruct story24BlurStructLIZIZ;
        Long lValueOf;
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            return aweme.getCreateTime() * 1000;
        }
        C1D04 c1d04 = this.LIZJ;
        if (c1d04 != null) {
            return c1d04.LIZLLL;
        }
        UserItem userItem = this.LIZIZ;
        if (userItem != null && (story24BlurStructLIZIZ = userItem.LIZIZ()) != null && (lValueOf = Long.valueOf(story24BlurStructLIZIZ.getCreateTime() * 1000)) != null) {
            return lValueOf.longValue();
        }
        return System.currentTimeMillis();
    }

    public final String LIZIZ() {
        Story24BlurStruct story24BlurStructLIZIZ;
        String awemeId;
        String aid;
        Aweme aweme = this.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            C1D04 c1d04 = this.LIZJ;
            if (c1d04 != null) {
                return c1d04.LIZ;
            }
            UserItem userItem = this.LIZIZ;
            if (userItem != null && (story24BlurStructLIZIZ = userItem.LIZIZ()) != null && (awemeId = story24BlurStructLIZIZ.getAwemeId()) != null) {
                return awemeId;
            }
            return "";
        }
        return aid;
    }

    public final String toString() {
        String aid;
        String str;
        Story24BlurStruct story24BlurStructLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{aid:");
        Aweme aweme = this.LIZ;
        String awemeId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", pid:");
        C1D04 c1d04 = this.LIZJ;
        if (c1d04 != null) {
            str = c1d04.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("} userItem: ");
        UserItem userItem = this.LIZIZ;
        if (userItem != null && (story24BlurStructLIZIZ = userItem.LIZIZ()) != null) {
            awemeId = story24BlurStructLIZIZ.getAwemeId();
        }
        sb.append(awemeId);
        return StringBuilderCache.release(sb);
    }

    public C1D0C(Aweme aweme, UserItem userItem) {
        this.LIZ = aweme;
        this.LIZIZ = userItem;
    }
}

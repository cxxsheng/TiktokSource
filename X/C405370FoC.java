package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0FoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405370FoC implements InterfaceC19710211xJ {
    public final Aweme LIZ;

    @Override // X.InterfaceC19710211xJ
    public final int LIZJ() {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            return aweme.getUserDigg();
        }
        return 0;
    }

    @Override // X.InterfaceC19710211xJ
    public final boolean LJII() {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            return aweme.isDisableCollect();
        }
        return false;
    }

    @Override // X.InterfaceC19710211xJ
    public final String getAid() {
        String aid;
        Aweme aweme = this.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.InterfaceC19710211xJ
    public final int getAwemeType() {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            return aweme.getAwemeType();
        }
        return 0;
    }

    @Override // X.InterfaceC19710211xJ
    public final int getCollectState() {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            return aweme.getCollectStatus();
        }
        return 0;
    }

    @Override // X.InterfaceC19710211xJ
    public final long getCreateTime() {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            return aweme.getCreateTime();
        }
        return 0L;
    }

    @Override // X.InterfaceC19710211xJ
    public final String getDesc() {
        String desc;
        Aweme aweme = this.LIZ;
        if (aweme == null || (desc = aweme.getDesc()) == null) {
            return "";
        }
        return desc;
    }

    @Override // X.InterfaceC19710211xJ
    public final String getMixId() {
        String mixId;
        Aweme aweme = this.LIZ;
        if (aweme == null || (mixId = aweme.getMixId()) == null) {
            return "";
        }
        return mixId;
    }

    @Override // X.InterfaceC19710211xJ
    public final long LIZIZ() {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getCollectCount();
        }
        return 0L;
    }

    @Override // X.InterfaceC19710211xJ
    public final long LIZLLL() {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getShareCount();
        }
        return 0L;
    }

    @Override // X.InterfaceC19710211xJ
    public final String getAuthorNickName() {
        User author;
        String nickname;
        Aweme aweme = this.LIZ;
        if (aweme == null || (author = aweme.getAuthor()) == null || (nickname = author.getNickname()) == null) {
            return "";
        }
        return nickname;
    }

    @Override // X.InterfaceC19710211xJ
    public final long getCommentCount() {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getCommentCount();
        }
        return 0L;
    }

    @Override // X.InterfaceC19710211xJ
    public final long getDiggCount() {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            return statistics.getDiggCount();
        }
        return 0L;
    }

    public C405370FoC(Aweme aweme) {
        this.LIZ = aweme;
    }

    @Override // X.InterfaceC19710211xJ
    public final void LJ(int i) {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aweme.setUserDigg(i);
        }
    }

    @Override // X.InterfaceC19710211xJ
    public final void LJI(int i) {
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aweme.setCollectStatus(i);
        }
    }

    @Override // X.InterfaceC19710211xJ
    public final void LIZ(long j) {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            statistics.setCollectCount(j);
        }
    }

    @Override // X.InterfaceC19710211xJ
    public final void LJFF(long j) {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            statistics.setDiggCount(j);
        }
    }

    @Override // X.InterfaceC19710211xJ
    public final void setCommentCount(long j) {
        AwemeStatistics statistics;
        Aweme aweme = this.LIZ;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            statistics.setCommentCount(j);
        }
    }
}

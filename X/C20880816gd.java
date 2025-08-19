package X;

import com.bytedance.android.livesdk.link.model.IBattleDataScore;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20880816gd {
    public static final String LIZ(IBattleDataScore iBattleDataScore) {
        boolean z;
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(iBattleDataScore, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleDataScore{userId=");
        sb.append(iBattleDataScore.getUserId());
        sb.append(", score=");
        sb.append(iBattleDataScore.getScore());
        if (iBattleDataScore.getScoreRelativeText().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String strRelease3 = "";
        if (!z) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", scoreRelative='");
            sb2.append(iBattleDataScore.getScoreRelativeText());
            sb2.append('\'');
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append(", isHuge=");
        sb.append(iBattleDataScore.isHugeRewardPk());
        sb.append(", battleRank=");
        sb.append(iBattleDataScore.getBattleRank());
        if (iBattleDataScore.getMultiPkTeamScore() == 0) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", teamPkScore=");
            sb3.append(iBattleDataScore.getMultiPkTeamScore());
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        if (iBattleDataScore.getMultiPkTeamRank() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", teamPkRank=");
            sb4.append(iBattleDataScore.getMultiPkTeamRank());
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

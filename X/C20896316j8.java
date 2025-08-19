package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20896316j8 {
    public final InterfaceC20899116ja LIZ;
    public final IBaseUser LIZIZ;
    public final IBattleBarConfig LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20896316j8)) {
            return false;
        }
        C20896316j8 c20896316j8 = (C20896316j8) obj;
        return Intrinsics.areEqual(this.LIZ, c20896316j8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20896316j8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20896316j8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20896316j8.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IBaseUser iBaseUser = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31;
        IBattleBarConfig iBattleBarConfig = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iBattleBarConfig == null ? 0 : iBattleBarConfig.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleScoreWrapper(battleScore=");
        sb.append(this.LIZ);
        sb.append(", fromUser=");
        sb.append(this.LIZIZ);
        sb.append(", battleBarConfig=");
        sb.append(this.LIZJ);
        sb.append(", fromUserId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20896316j8(InterfaceC20899116ja battleScore, IBaseUser iBaseUser, IBattleBarConfig iBattleBarConfig, String str) {
        Intrinsics.checkNotNullParameter(battleScore, "battleScore");
        this.LIZ = battleScore;
        this.LIZIZ = iBaseUser;
        this.LIZJ = iBattleBarConfig;
        this.LIZLLL = str;
        this.LJ = C20884216hB.LIZIZ(battleScore);
        this.LJFF = battleScore.getScoreText();
        this.LJI = C20884216hB.LIZ(battleScore);
        battleScore.isHugeRewardPk();
        battleScore.getNewScoreOpen();
    }
}

package X;

import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308580BwT {
    public final ILinkMicTeamFightInfo LIZ;
    public final AbstractC308590BwU LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C308580BwT)) {
            return false;
        }
        C308580BwT c308580BwT = (C308580BwT) obj;
        return Intrinsics.areEqual(this.LIZ, c308580BwT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c308580BwT.LIZIZ);
    }

    public final int hashCode() {
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.LIZ;
        return ((iLinkMicTeamFightInfo == null ? 0 : iLinkMicTeamFightInfo.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBattleReportInfo(teamFightInfo=");
        sb.append(this.LIZ);
        sb.append(", fightState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C308580BwT(ILinkMicTeamFightInfo iLinkMicTeamFightInfo, AbstractC308590BwU fightState) {
        Intrinsics.checkNotNullParameter(fightState, "fightState");
        this.LIZ = iLinkMicTeamFightInfo;
        this.LIZIZ = fightState;
    }
}

package X;

import com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20927116o6 {
    public final long LIZ;
    public final int LIZIZ;
    public final PlayMode LIZJ;
    public final BattleInviteType LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final List<String> LJI;
    public final int LJII;
    public final IBattleConfigSetting LJIIIIZZ;

    public C20927116o6() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20927116o6)) {
            return false;
        }
        C20927116o6 c20927116o6 = (C20927116o6) obj;
        return this.LIZ == c20927116o6.LIZ && this.LIZIZ == c20927116o6.LIZIZ && this.LIZJ == c20927116o6.LIZJ && this.LIZLLL == c20927116o6.LIZLLL && Intrinsics.areEqual(this.LJ, c20927116o6.LJ) && Intrinsics.areEqual(this.LJFF, c20927116o6.LJFF) && Intrinsics.areEqual(this.LJI, c20927116o6.LJI) && this.LJII == c20927116o6.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c20927116o6.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        PlayMode playMode = this.LIZJ;
        int iHashCode = (((((((i + (playMode == null ? 0 : playMode.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        List<String> list = this.LJI;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJII) * 31;
        IBattleConfigSetting iBattleConfigSetting = this.LJIIIIZZ;
        return iHashCode2 + (iBattleConfigSetting != null ? iBattleConfigSetting.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonParams(duration=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", playMode=");
        sb.append(this.LIZJ);
        sb.append(", inviteType=");
        sb.append(this.LIZLLL);
        sb.append(", theme=");
        sb.append(this.LJ);
        sb.append(", token=");
        sb.append(this.LJFF);
        sb.append(", selectAnchorIds=");
        sb.append(this.LJI);
        sb.append(", anchorListSize=");
        sb.append(this.LJII);
        sb.append(", battleConfigSetting=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20927116o6(long j, int i, PlayMode playMode, BattleInviteType inviteType, String theme, String token, List list, IBattleConfigSetting iBattleConfigSetting, int i2) {
        i = (i2 & 2) != 0 ? 1 : i;
        playMode = (i2 & 4) != 0 ? null : playMode;
        inviteType = (i2 & 8) != 0 ? BattleInviteType.UNKNOWN : inviteType;
        theme = (i2 & 16) != 0 ? "" : theme;
        token = (i2 & 32) != 0 ? "" : token;
        list = (i2 & 64) != 0 ? null : list;
        iBattleConfigSetting = (i2 & 256) != 0 ? null : iBattleConfigSetting;
        Intrinsics.checkNotNullParameter(inviteType, "inviteType");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = playMode;
        this.LIZLLL = inviteType;
        this.LJ = theme;
        this.LJFF = token;
        this.LJI = list;
        this.LJII = 0;
        this.LJIIIIZZ = iBattleConfigSetting;
    }
}

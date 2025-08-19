package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.BattleConfigSetting;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20990416yJ {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final BattleConfigSetting LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final LinkerInviteContent LJIIJJI;

    public C20990416yJ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20990416yJ)) {
            return false;
        }
        C20990416yJ c20990416yJ = (C20990416yJ) obj;
        return this.LIZ == c20990416yJ.LIZ && this.LIZIZ == c20990416yJ.LIZIZ && this.LIZJ == c20990416yJ.LIZJ && this.LIZLLL == c20990416yJ.LIZLLL && Intrinsics.areEqual(this.LJ, c20990416yJ.LJ) && this.LJFF == c20990416yJ.LJFF && this.LJI == c20990416yJ.LJI && this.LJII == c20990416yJ.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c20990416yJ.LJIIIIZZ) && this.LJIIIZ == c20990416yJ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c20990416yJ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20990416yJ.LJIIJJI);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        BattleConfigSetting battleConfigSetting = this.LJ;
        int iHashCode = (((((((((((((i + (battleConfigSetting == null ? 0 : battleConfigSetting.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31;
        LinkerInviteContent linkerInviteContent = this.LJIIJJI;
        return iHashCode + (linkerInviteContent != null ? linkerInviteContent.hashCode() : 0);
    }

    public final String toString() {
        return "AnchorReplyParams(matchType=" + this.LIZ + ", inviteType=" + this.LIZIZ + ", inviteSource=" + this.LIZJ + ", multiPkMode=" + this.LIZLLL + ", battleConfigSetting=" + this.LJ + ", isFromNpkInvite=" + this.LJFF + ", isMultiReply=" + this.LJI + ", isMatchAutoReply=" + this.LJII + ", reqSrc=" + this.LJIIIIZZ + ", pkSwitchMode=" + this.LJIIIZ + ", inviteUserId=" + this.LJIIJ + ", inviteContent=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C20990416yJ(int i) {
        this(0, 0, 0, 0, null, false, false, false, "", 0, "0", null);
    }

    public C20990416yJ(int i, int i2, int i3, int i4, BattleConfigSetting battleConfigSetting, boolean z, boolean z2, boolean z3, String reqSrc, int i5, String inviteUserId, LinkerInviteContent linkerInviteContent) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = battleConfigSetting;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = reqSrc;
        this.LJIIIZ = i5;
        this.LJIIJ = inviteUserId;
        this.LJIIJJI = linkerInviteContent;
    }
}

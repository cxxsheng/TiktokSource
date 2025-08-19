package X;

import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941516qQ {
    public int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final IBattleConfigSettingBridge LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public String LJII;
    public int LJIIIIZZ;
    public final String LJIIIZ;
    public final ILinkerInviteContentBridge LJIIJ;
    public final String LJIIJJI;

    public C20941516qQ() {
        this(0, 0, 0, null, false, false, false, null, 0, null, null, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20941516qQ)) {
            return false;
        }
        C20941516qQ c20941516qQ = (C20941516qQ) obj;
        return this.LIZ == c20941516qQ.LIZ && this.LIZIZ == c20941516qQ.LIZIZ && this.LIZJ == c20941516qQ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20941516qQ.LIZLLL) && this.LJ == c20941516qQ.LJ && this.LJFF == c20941516qQ.LJFF && this.LJI == c20941516qQ.LJI && Intrinsics.areEqual(this.LJII, c20941516qQ.LJII) && this.LJIIIIZZ == c20941516qQ.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c20941516qQ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20941516qQ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20941516qQ.LJIIJJI);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        IBattleConfigSettingBridge iBattleConfigSettingBridge = this.LIZLLL;
        int iHashCode = (((((((((((i + (iBattleConfigSettingBridge == null ? 0 : iBattleConfigSettingBridge.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31;
        String str = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ILinkerInviteContentBridge iLinkerInviteContentBridge = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (iLinkerInviteContentBridge == null ? 0 : iLinkerInviteContentBridge.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorReplyParams{matchType=");
        sb.append(this.LIZ);
        sb.append(", inviteType=");
        sb.append(this.LIZIZ);
        sb.append(", inviteSource=");
        sb.append(this.LIZJ);
        sb.append(", isMultiReply=");
        sb.append(this.LJFF);
        sb.append(", reqSrc=");
        sb.append(this.LJII);
        sb.append(", pkSwitchMode=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20941516qQ(int i, int i2, int i3, IBattleConfigSettingBridge iBattleConfigSettingBridge, boolean z, boolean z2, boolean z3, String reqSrc, int i4, String str, ILinkerInviteContentBridge iLinkerInviteContentBridge, String str2, int i5) {
        i = (i5 & 1) != 0 ? 0 : i;
        i2 = (i5 & 2) != 0 ? 0 : i2;
        i3 = (i5 & 4) != 0 ? 0 : i3;
        iBattleConfigSettingBridge = (i5 & 8) != 0 ? null : iBattleConfigSettingBridge;
        z = (i5 & 16) != 0 ? false : z;
        z2 = (i5 & 32) != 0 ? false : z2;
        z3 = (i5 & 64) != 0 ? false : z3;
        reqSrc = (i5 & 128) != 0 ? "" : reqSrc;
        int i6 = (i5 & 256) == 0 ? i4 : 0;
        str = (i5 & 512) != 0 ? null : str;
        iLinkerInviteContentBridge = (i5 & 1024) != 0 ? null : iLinkerInviteContentBridge;
        String str3 = (i5 & 2048) == 0 ? str2 : null;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = iBattleConfigSettingBridge;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = reqSrc;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = str;
        this.LJIIJ = iLinkerInviteContentBridge;
        this.LJIIJJI = str3;
    }
}

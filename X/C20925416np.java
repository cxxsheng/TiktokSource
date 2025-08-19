package X;

import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20925416np {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final ISwitchSceneData LJII;
    public final boolean LJIIIIZZ;
    public final long LJIIIZ;
    public final boolean LJIIJ;
    public final C2517209mx LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20925416np)) {
            return false;
        }
        C20925416np c20925416np = (C20925416np) obj;
        return this.LIZ == c20925416np.LIZ && this.LIZIZ == c20925416np.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20925416np.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20925416np.LIZLLL) && this.LJ == c20925416np.LJ && Intrinsics.areEqual(this.LJFF, c20925416np.LJFF) && Intrinsics.areEqual(this.LJI, c20925416np.LJI) && Intrinsics.areEqual(this.LJII, c20925416np.LJII) && this.LJIIIIZZ == c20925416np.LJIIIIZZ && this.LJIIIZ == c20925416np.LJIIIZ && this.LJIIJ == c20925416np.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c20925416np.LJIIJJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        int i = this.LJIIIIZZ ? 1231 : 1237;
        long j2 = this.LJIIIZ;
        int i2 = (((((iHashCode2 + i) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        C2517209mx c2517209mx = this.LJIIJJI;
        return i2 + (c2517209mx != null ? c2517209mx.hashCode() : 0);
    }

    public final String toString() {
        return "PkToMultiLinkParams(channelID=" + this.LIZ + ", matchType=" + this.LIZIZ + ", linkerID=" + this.LIZJ + ", guestLinkMicId=" + this.LIZLLL + ", inviteType=" + this.LJ + ", linkConnectionType=" + this.LJFF + ", rtcInfo=" + this.LJI + ", switchSceneData=" + this.LJII + ", isRealOrgnizer=" + this.LJIIIIZZ + ", linkStartTime=" + this.LJIIIZ + ", linkFromPkMultiInvite=" + this.LJIIJ + ", linkPunishInfo=" + this.LJIIJJI + ')';
    }

    public C20925416np(long j, int i, String linkerID, String guestLinkMicId, int i2, String linkConnectionType, String str, ISwitchSceneData switchSceneData, boolean z, long j2, boolean z2, C2517209mx c2517209mx) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(guestLinkMicId, "guestLinkMicId");
        Intrinsics.checkNotNullParameter(linkConnectionType, "linkConnectionType");
        Intrinsics.checkNotNullParameter(switchSceneData, "switchSceneData");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = linkerID;
        this.LIZLLL = guestLinkMicId;
        this.LJ = i2;
        this.LJFF = linkConnectionType;
        this.LJI = str;
        this.LJII = switchSceneData;
        this.LJIIIIZZ = z;
        this.LJIIIZ = j2;
        this.LJIIJ = z2;
        this.LJIIJJI = c2517209mx;
    }
}

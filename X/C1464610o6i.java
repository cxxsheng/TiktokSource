package X;

import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464610o6i {
    public final Context LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final XplayScene LJFF;
    public final String LJI;
    public final C1464310o6E LJII;
    public final DataCenter LJIIIIZZ;
    public C1465740o8X LJIIIZ;
    public final C1464380o6L LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1464610o6i)) {
            return false;
        }
        C1464610o6i c1464610o6i = (C1464610o6i) obj;
        return Intrinsics.areEqual(this.LIZ, c1464610o6i.LIZ) && this.LIZIZ == c1464610o6i.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1464610o6i.LIZJ) && this.LIZLLL == c1464610o6i.LIZLLL && Intrinsics.areEqual(this.LJ, c1464610o6i.LJ) && this.LJFF == c1464610o6i.LJFF && Intrinsics.areEqual(this.LJI, c1464610o6i.LJI) && Intrinsics.areEqual(this.LJII, c1464610o6i.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1464610o6i.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1464610o6i.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1464610o6i.LJIIJ) && this.LJIIJJI == c1464610o6i.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJII.hashCode()) * 31;
        DataCenter dataCenter = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (dataCenter == null ? 0 : dataCenter.hashCode())) * 31;
        C1465740o8X c1465740o8X = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (c1465740o8X == null ? 0 : c1465740o8X.hashCode())) * 31;
        C1464380o6L c1464380o6L = this.LJIIJ;
        return ((iHashCode5 + (c1464380o6L != null ? c1464380o6L.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "XplayNewEnv(context=" + this.LIZ + ", roomId=" + this.LIZIZ + ", roomOwnerUserId=" + this.LIZJ + ", isAnchor=" + this.LIZLLL + ", userId=" + this.LJ + ", scene=" + this.LJFF + ", openId=" + this.LJI + ", xplayGameItem=" + this.LJII + ", dataCenter=" + this.LJIIIIZZ + ", startExtra=" + this.LJIIIZ + ", alogExtra=" + this.LJIIJ + ", showSeiDelay=" + this.LJIIJJI + ')';
    }

    public C1464610o6i(Context context, long j, String roomOwnerUserId, boolean z, String userId, XplayScene scene, String str, C1464310o6E xplayGameItem, DataCenter dataCenter, C1465740o8X c1465740o8X, C1464380o6L c1464380o6L, boolean z2, int i) {
        boolean z3 = z2;
        str = (i & 64) != 0 ? "" : str;
        c1465740o8X = (i & 512) != 0 ? null : c1465740o8X;
        C1464380o6L c1464380o6L2 = (i & 1024) == 0 ? c1464380o6L : null;
        z3 = (i & 2048) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomOwnerUserId, "roomOwnerUserId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(xplayGameItem, "xplayGameItem");
        this.LIZ = context;
        this.LIZIZ = j;
        this.LIZJ = roomOwnerUserId;
        this.LIZLLL = z;
        this.LJ = userId;
        this.LJFF = scene;
        this.LJI = str;
        this.LJII = xplayGameItem;
        this.LJIIIIZZ = dataCenter;
        this.LJIIIZ = c1465740o8X;
        this.LJIIJ = c1464380o6L2;
        this.LJIIJJI = z3;
    }
}

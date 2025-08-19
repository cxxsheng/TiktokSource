package X;

import com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent;

/* renamed from: X.16hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20888416hr implements IMultiAnchorEvent {
    public boolean LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public C20888716hu LJIIIZ;
    public C20888716hu LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;

    @Override // com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent
    public final int LIZ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent
    public final int LIZIZ() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent
    public final int LIZJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent
    public final int getBottom() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent
    public final boolean getTransForPkBar() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.datacenter.model.IMultiAnchorEvent
    public final boolean getTransForTopReserve() {
        return this.LIZJ;
    }

    public final String toString() {
        return "RevMultiAnchorEvent(transForPkBar=" + this.LIZ + ", pkBarHeight=" + this.LIZIZ + ", transForTopReserve=" + this.LIZJ + ", topReserveHeight=" + this.LIZLLL + ", what=" + this.LJ + ", windowsTop=" + this.LJFF + ", windowsBottom=" + this.LJI + ", windowsLeft=" + this.LJII + ", windowsRight=0, left=" + this.LJII + ", right=0, bottom=" + this.LJI + ", top=" + this.LJFF + ", multiAnchorCount=" + this.LJIIIIZZ + ", data=" + this.LJIIIZ + ", renderP=" + this.LJIIJ + " isSingleView=" + this.LJIIJJI + ", multiUILayout=" + this.LJIIL + ", marginForPublicScreen=" + this.LJIILIIL + ')';
    }
}

package X;

import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593870NAw {
    public final C593900NAz LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public C0NBY LJFF;
    public C0NBG LJI;
    public ECJsEventSubscriber LJII;
    public C0NB3 LJIIIIZZ;
    public ECLynxAnnieXBridgeRegistry LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593870NAw)) {
            return false;
        }
        C593870NAw c593870NAw = (C593870NAw) obj;
        return Intrinsics.areEqual(this.LIZ, c593870NAw.LIZ) && this.LIZIZ == c593870NAw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c593870NAw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c593870NAw.LIZLLL) && Intrinsics.areEqual(this.LJ, c593870NAw.LJ) && Intrinsics.areEqual(this.LJFF, c593870NAw.LJFF) && Intrinsics.areEqual(this.LJI, c593870NAw.LJI) && Intrinsics.areEqual(this.LJII, c593870NAw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c593870NAw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c593870NAw.LJIIIZ) && this.LJIIJ == c593870NAw.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        C0NBY c0nby = this.LJFF;
        int iHashCode3 = (iHashCode2 + (c0nby == null ? 0 : c0nby.hashCode())) * 31;
        C0NBG c0nbg = this.LJI;
        int iHashCode4 = (iHashCode3 + (c0nbg == null ? 0 : c0nbg.hashCode())) * 31;
        ECJsEventSubscriber eCJsEventSubscriber = this.LJII;
        int iHashCode5 = (iHashCode4 + (eCJsEventSubscriber == null ? 0 : eCJsEventSubscriber.hashCode())) * 31;
        C0NB3 c0nb3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (c0nb3 == null ? 0 : c0nb3.hashCode())) * 31;
        ECLynxAnnieXBridgeRegistry eCLynxAnnieXBridgeRegistry = this.LJIIIZ;
        return ((iHashCode6 + (eCLynxAnnieXBridgeRegistry != null ? eCLynxAnnieXBridgeRegistry.hashCode() : 0)) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "ECLynxPreLoadExtraParams(ecLoadSession=" + this.LIZ + ", itemType=" + this.LIZIZ + ", itemId=" + this.LIZJ + ", sceneId=" + this.LIZLLL + ", schema=" + this.LJ + ", annieXLifecycle=" + this.LJFF + ", lifecycleAdapter=" + this.LJI + ", ecJsEventSubscriber=" + this.LJII + ", lynxViewProvider=" + this.LJIIIIZZ + ", bridgeRegistry=" + this.LJIIIZ + ", screenWidth=" + this.LJIIJ + ')';
    }

    public C593870NAw(C593900NAz ecLoadSession, int i, String str, String sceneId, String schema, int i2) {
        Intrinsics.checkNotNullParameter(ecLoadSession, "ecLoadSession");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = ecLoadSession;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = sceneId;
        this.LJ = schema;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = i2;
        this.LJIIJJI = String.valueOf(hashCode());
    }
}

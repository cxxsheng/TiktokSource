package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.lynx.hybrid.base.IKitView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593850NAu {
    public IKitView LIZ;
    public final Uri LIZIZ;
    public final C593900NAz LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public C0NBG LJII;
    public boolean LJIIIIZZ;
    public ECJsEventSubscriber LJIIIZ;
    public ECBridgeMethodFinder LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593850NAu)) {
            return false;
        }
        C593850NAu c593850NAu = (C593850NAu) obj;
        return Intrinsics.areEqual(this.LIZ, c593850NAu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c593850NAu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c593850NAu.LIZJ) && this.LIZLLL == c593850NAu.LIZLLL && this.LJ == c593850NAu.LJ && this.LJFF == c593850NAu.LJFF && this.LJI == c593850NAu.LJI && Intrinsics.areEqual(this.LJII, c593850NAu.LJII) && this.LJIIIIZZ == c593850NAu.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c593850NAu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c593850NAu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c593850NAu.LJIIJJI) && this.LJIIL == c593850NAu.LJIIL;
    }

    public final int hashCode() {
        IKitView iKitView = this.LIZ;
        int iHashCode = (((((((((((((iKitView == null ? 0 : iKitView.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        C0NBG c0nbg = this.LJII;
        int iHashCode2 = (((iHashCode + (c0nbg == null ? 0 : c0nbg.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        ECJsEventSubscriber eCJsEventSubscriber = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (eCJsEventSubscriber == null ? 0 : eCJsEventSubscriber.hashCode())) * 31;
        ECBridgeMethodFinder eCBridgeMethodFinder = this.LJIIJ;
        return ((((iHashCode3 + (eCBridgeMethodFinder != null ? eCBridgeMethodFinder.hashCode() : 0)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "LynxCardTemplateCache(kitView=" + this.LIZ + ", schemaUri=" + this.LIZIZ + ", ecLoadSession=" + this.LIZJ + ", enableJSRuntime=" + this.LIZLLL + ", enableStrictMode=" + this.LJ + ", lynxThreadStrategy=" + this.LJFF + ", itemType=" + this.LJI + ", lifeCycleAdapter=" + this.LJII + ", result=" + this.LJIIIIZZ + ", ecJsEventSubscriber=" + this.LJIIIZ + ", methodFinder=" + this.LJIIJ + ", originSchema=" + this.LJIIJJI + ", screenWidth=" + this.LJIIL + ')';
    }

    public C593850NAu(Uri schemaUri, boolean z, boolean z2, int i, int i2, String originSchema, int i3) {
        C593900NAz c593900NAz = new C593900NAz();
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        this.LIZ = null;
        this.LIZIZ = schemaUri;
        this.LIZJ = c593900NAz;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = null;
        this.LJIIIIZZ = false;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = originSchema;
        this.LJIIL = i3;
        this.LJIILIIL = String.valueOf(hashCode());
    }
}

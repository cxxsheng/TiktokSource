package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.vesdk.VEImage;
import com.ss.android.vesdk.VESurfaceCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wFS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777550wFS {
    public C1777560wFT LIZ;
    public final C1777480wFL LIZIZ = new InterfaceC1777590wFW() { // from class: X.0wFL
        @Override // X.InterfaceC1777590wFW
        public final void onSurfaceCreated() {
        }

        @Override // X.InterfaceC1777590wFW
        public final void onSurfaceDestroy() {
        }

        @Override // X.InterfaceC1777590wFW
        public final void onSurfaceChanged(int i, int i2) {
            this.LIZ.LIZIZ();
            InterfaceC1777520wFP interfaceC1777520wFP = this.LIZ.LIZJ;
            if (interfaceC1777520wFP != null) {
                interfaceC1777520wFP.onSurfaceChanged();
            }
        }
    };
    public InterfaceC1777520wFP LIZJ;

    public final void LIZIZ() {
        VEImage vEImage;
        C1777560wFT c1777560wFT = this.LIZ;
        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null) {
            vEImage.LJ(null, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wFL] */
    public C1777550wFS(boolean z) {
        try {
            this.LIZ = new C1777560wFT(z);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.throwException(e);
        }
    }

    public final void LIZLLL(String layerId) {
        VEImage vEImage;
        TEImageInterface tEImageInterface;
        Intrinsics.checkNotNullParameter(layerId, "layerId");
        C1777560wFT c1777560wFT = this.LIZ;
        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null && (tEImageInterface = vEImage.LJIIIZ) != null) {
            tEImageInterface.selectWithIndex(layerId);
        }
    }

    public final C1777440wFH LIZJ(boolean z, boolean z2) {
        VEImage vEImage;
        C721660SCj c721660SCjLJIIIIZZ;
        C1777560wFT c1777560wFT = this.LIZ;
        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null && (c721660SCjLJIIIIZZ = vEImage.LJIIIIZZ(z, z2)) != null) {
            String str = c721660SCjLJIIIIZZ.LJIIIZ;
            if (str == null) {
                str = "";
            }
            float f = c721660SCjLJIIIIZZ.LJI;
            float f2 = c721660SCjLJIIIIZZ.LJII;
            C721750SCs c721750SCs = c721660SCjLJIIIIZZ.LJ;
            float f3 = c721750SCs.LIZ;
            float f4 = c721750SCs.LIZIZ;
            C721750SCs c721750SCs2 = c721660SCjLJIIIIZZ.LJFF;
            return new C1777440wFH(str, f, f2, f3, f4, c721750SCs2.LIZ, c721750SCs2.LIZIZ);
        }
        return null;
    }

    public final void LIZ(int i, int i2, final InterfaceC1777530wFQ addNewLayer) {
        VEImage vEImage;
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        C1777560wFT c1777560wFT = this.LIZ;
        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null) {
            InterfaceC1777660wFd interfaceC1777660wFd = new InterfaceC1777660wFd() { // from class: X.0wFR
                @Override // X.InterfaceC1777660wFd
                public final void LJFF() {
                    addNewLayer.LJFF();
                }
            };
            if (vEImage.LIZJ.d != VESurfaceCallback.SurfaceState.Changed) {
                TEImageInterface tEImageInterface = vEImage.LJIIIZ;
                if (tEImageInterface != null) {
                    tEImageInterface.addTransparentLayer(i, i2);
                }
                interfaceC1777660wFd.LJFF();
                vEImage.LJ(null, false);
                return;
            }
            TEImageInterface tEImageInterface2 = vEImage.LJIIIZ;
            if (tEImageInterface2 != null) {
                tEImageInterface2.addTransparentLayer(i, i2);
            }
            interfaceC1777660wFd.LJFF();
            vEImage.LJ(null, false);
        }
    }
}

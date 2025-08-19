package X;

import android.app.Application;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.core.view.ViewCompat;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.vesdk.VEImage;
import com.ss.android.vesdk.VEImageInitializer;
import com.ss.android.vesdk.VESDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wFT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777560wFT {
    public final boolean LIZ;
    public VEImage LIZIZ;

    public C1777560wFT(boolean z) {
        this.LIZ = z;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wFV] */
    public final void LIZ(Application application, SurfaceView surfaceView, final C1777480wFL c1777480wFL, String workSpace, final Function0 function0) {
        VEImage.VEImageInstanceType vEImageInstanceType;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        C2317371Fga.LJ();
        VEImageInitializer.INSTANCE.init(application);
        VESDK.setEnableStickerAmazing(true);
        if (this.LIZ) {
            vEImageInstanceType = VEImage.VEImageInstanceType.VEImageInstanceTypeNormalDisplay;
        } else {
            vEImageInstanceType = VEImage.VEImageInstanceType.VEImageInstanceTypeNormalPublish;
        }
        if (surfaceView == null) {
            VEImage vEImage = new VEImage(null, null, 7);
            TEImageInterface.enableOpenGL3(true);
            VEImage.LJII(vEImage, 0, 0, false, vEImageInstanceType, null, 44);
            TEImageInterface tEImageInterface = vEImage.LJIIIZ;
            if (tEImageInterface != null) {
                tEImageInterface.setBackgroundColor(-1);
            }
            this.LIZIZ = vEImage;
            return;
        }
        final VEImage vEImage2 = new VEImage(surfaceView, new InterfaceC1777640wFb() { // from class: X.0wFV
            @Override // X.InterfaceC1777640wFb
            public final void LLIIIL() {
                InterfaceC1777590wFW interfaceC1777590wFW = c1777480wFL;
                if (interfaceC1777590wFW != null) {
                    interfaceC1777590wFW.onSurfaceDestroy();
                }
            }

            @Override // X.InterfaceC1777640wFb
            public final void onSurfaceCreated(SurfaceHolder surfaceHolder) {
                InterfaceC1777590wFW interfaceC1777590wFW = c1777480wFL;
                if (interfaceC1777590wFW != null) {
                    interfaceC1777590wFW.onSurfaceCreated();
                }
            }

            @Override // X.InterfaceC1777640wFb
            public final void onSurfaceChanged(int i, int i2) {
                InterfaceC1777590wFW interfaceC1777590wFW = c1777480wFL;
                if (interfaceC1777590wFW != null) {
                    interfaceC1777590wFW.onSurfaceChanged(i, i2);
                }
            }
        }, 4);
        TEImageInterface.enableOpenGL3(true);
        VEImage.LJII(vEImage2, 0, 0, false, vEImageInstanceType, null, 47);
        TEImageInterface tEImageInterface2 = vEImage2.LJIIIZ;
        if (tEImageInterface2 != null) {
            tEImageInterface2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        vEImage2.LIZLLL = new InterfaceC1777650wFc() { // from class: X.0wFU
            @Override // X.InterfaceC1777650wFc
            public final void LIZ() {
                vEImage2.LIZLLL = null;
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
        this.LIZIZ = vEImage2;
    }
}

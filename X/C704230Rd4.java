package X;

import android.content.Context;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;

/* renamed from: X.0Rd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704230Rd4 implements InterfaceC704180Rcz {
    public final Context LIZ;
    public final BasicWideCameraOperation LIZIZ;

    @Override // X.InterfaceC704180Rcz
    public final void LIZ() {
        this.LIZIZ.getClass();
    }

    @Override // X.InterfaceC704180Rcz
    public final void LIZJ() {
        this.LIZIZ.getClass();
    }

    @Override // X.InterfaceC704180Rcz
    public final int LJ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC704180Rcz
    public final void LJFF() {
        this.LIZIZ.getClass();
    }

    @Override // X.InterfaceC704180Rcz
    public final int LJI() {
        this.LIZIZ.LIZIZ();
        return 1;
    }

    @Override // X.InterfaceC704180Rcz
    public final boolean O5() {
        return this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC704180Rcz
    public final boolean wb() {
        return this.LIZIZ.LIZIZ;
    }

    @Override // X.InterfaceC704180Rcz
    public final boolean Rc() {
        if (this.LIZIZ.LIZIZ && LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC704180Rcz
    public final boolean LJIIIIZZ() {
        if (!O5()) {
            LIZLLL(false);
            return false;
        }
        int i = C704430RdO.LIZ(this.LIZ).LIZ.getInt("key_camera_wide_mode", 0);
        if (i == 0) {
            this.LIZIZ.getClass();
            C704300RdB.LIZJ().getClass();
            LIZLLL(false);
            return false;
        }
        if (i != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC704180Rcz
    public final float LIZIZ(float f) {
        this.LIZIZ.getClass();
        return f;
    }

    @Override // X.InterfaceC704180Rcz
    public final boolean Ob(boolean z) {
        return this.LIZIZ.LIZLLL(z);
    }

    @Override // X.InterfaceC704180Rcz
    public final void LJII(Cert cert) {
        this.LIZIZ.LJFF(C704300RdB.LIZIZ(), cert);
    }

    public static boolean LJIIJ(Context context) {
        if (C704430RdO.LIZ(context).LIZ.getInt("key_camera_wide_mode", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC704180Rcz
    public final void LIZLLL(boolean z) {
        int i;
        C704430RdO c704430RdOLIZ = C704430RdO.LIZ(this.LIZ);
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        c704430RdOLIZ.LIZ.edit().putInt("key_camera_wide_mode", i).apply();
    }

    @Override // X.InterfaceC704180Rcz
    public final boolean LJIIIZ(boolean z) {
        if (this.LIZIZ.LIZLLL(z) && LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    public C704230Rd4(Context context, ICameraController iCameraController, BasicWideCameraOperation basicWideCameraOperation) {
        this.LIZ = context;
        if (basicWideCameraOperation != null) {
            this.LIZIZ = basicWideCameraOperation;
        } else {
            this.LIZIZ = new BasicWideCameraOperation();
        }
        this.LIZIZ.getClass();
        BasicWideCameraOperation basicWideCameraOperation2 = this.LIZIZ;
        basicWideCameraOperation2.LIZ = iCameraController;
        basicWideCameraOperation2.LIZJ(LJIIIIZZ());
    }
}

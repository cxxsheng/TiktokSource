package X;

import android.content.Context;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703800RcN {
    public final boolean LIZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Rd0] */
    public final C704190Rd0 LIZ() {
        if (this.LIZ && C0RE1.LIZ.LIZ()) {
            return new BasicWideCameraOperation() { // from class: X.0Rd0
                @Override // com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation
                public final void LIZIZ() {
                }

                @Override // com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation
                public final int LIZ() {
                    if (this.LIZJ) {
                        return 2;
                    }
                    return 0;
                }

                @Override // com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation
                public final boolean LJ() {
                    ICameraController mCameraService = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(mCameraService, "mCameraService");
                    return C705110ReU.LIZIZ(mCameraService);
                }

                @Override // com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation
                public final void LIZJ(boolean z) {
                    this.LIZIZ = true;
                    this.LIZJ = z;
                }

                @Override // com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation
                public final boolean LIZLLL(boolean z) {
                    if (!z && LJ()) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation
                public final void LJFF(Context context, Cert cert) {
                    int i;
                    Intrinsics.checkNotNullParameter(context, "context");
                    ICameraController iCameraController = this.LIZ;
                    if (this.LIZJ) {
                        i = 0;
                    } else {
                        i = 2;
                    }
                    iCameraController.LLJJJJ(i, new InterfaceC704500RdV() { // from class: X.0RdS
                        public final /* synthetic */ InterfaceC704500RdV LIZ = null;

                        @Override // X.InterfaceC704500RdV
                        public final void LIZIZ(int i2) {
                            InterfaceC704500RdV interfaceC704500RdV = this.LIZ;
                            if (interfaceC704500RdV != null) {
                                interfaceC704500RdV.LIZIZ(i2);
                            }
                        }

                        @Override // X.InterfaceC704500RdV
                        public final void LIZ(int i2, int i3, String info) {
                            Intrinsics.checkNotNullParameter(info, "info");
                            InterfaceC704500RdV interfaceC704500RdV = this.LIZ;
                            if (interfaceC704500RdV != null) {
                                interfaceC704500RdV.LIZ(i2, i3, info);
                            }
                        }
                    }, cert);
                    this.LIZJ = !this.LIZJ;
                    this.LIZ.LLILLL().LIZLLL(this.LIZJ);
                }
            };
        }
        return null;
    }

    public C703800RcN(boolean z) {
        this.LIZ = z;
    }
}

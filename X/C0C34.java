package X;

import com.bytedance.android.live.liveinteract.plantform.camera.SwitchCameraContext;

/* renamed from: X.0C34, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C34 {
    public static final /* synthetic */ C0C34 LIZ = new C0C34();

    public static C0C1Q LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("ISwitchCameraManager");
        if (!(c1627510sLSLJFF instanceof SwitchCameraContext)) {
            c1627510sLSLJFF = null;
        }
        SwitchCameraContext switchCameraContext = (SwitchCameraContext) c1627510sLSLJFF;
        if (switchCameraContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) switchCameraContext.b.LIZ(switchCameraContext, SwitchCameraContext.c[0])) == null) {
            return null;
        }
        return (C0C1Q) interfaceC1702506eq.getValue();
    }
}

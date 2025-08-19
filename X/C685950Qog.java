package X;

import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685950Qog extends AbstractC686040Qop {
    public final CameraShootMode LIZ;
    public Function0<? extends CameraShootMode> LIZIZ;

    @Override // X.InterfaceC687120QqZ
    public final CameraShootMode LIZLLL() {
        return CameraShootMode.SHOOT_MODE_SNAP;
    }

    @Override // X.InterfaceC687120QqZ
    public final String LJ() {
        return C592302Co.LIZ();
    }

    @Override // X.InterfaceC687120QqZ
    public final CameraShootMode LIZIZ() {
        CameraShootMode cameraShootModeInvoke;
        Function0<? extends CameraShootMode> function0 = this.LIZIZ;
        if (function0 == null || (cameraShootModeInvoke = function0.invoke()) == null) {
            return this.LIZ;
        }
        return cameraShootModeInvoke;
    }

    public C685950Qog(CameraShootMode defaultMode) {
        Intrinsics.checkNotNullParameter(defaultMode, "defaultMode");
        this.LIZ = defaultMode;
    }
}

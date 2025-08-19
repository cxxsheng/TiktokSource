package X;

import com.bytedance.helios.sdk.HeliosEnvImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248000iTL {
    public static final InterfaceC1247890iTA LIZ;

    static {
        InterfaceC1247890iTA interfaceC1247890iTALIZ;
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        InterfaceC1248140iTZ interfaceC1248140iTZ = heliosEnvImpl.LJIJJ;
        if (interfaceC1248140iTZ != null) {
            interfaceC1247890iTALIZ = interfaceC1248140iTZ.LIZ("sky_eye_repo");
        } else {
            interfaceC1247890iTALIZ = null;
        }
        LIZ = interfaceC1247890iTALIZ;
    }
}

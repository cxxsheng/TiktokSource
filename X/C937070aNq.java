package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937070aNq {
    public static volatile boolean LIZ;

    @JvmStatic
    public static final void LIZ(C937060aNp builder) {
        C937740aOv c937740aOv;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (!LIZ) {
            InterfaceC937080aNr interfaceC937080aNr = builder.LIZ;
            C937100aNt.LIZ = interfaceC937080aNr;
            if (interfaceC937080aNr != null) {
                interfaceC937080aNr.LIZJ();
            }
            C937100aNt.LIZIZ = false;
            InterfaceC937080aNr interfaceC937080aNr2 = C937100aNt.LIZ;
            if (interfaceC937080aNr2 == null || (c937740aOv = interfaceC937080aNr2.LIZIZ()) == null) {
                c937740aOv = new C937740aOv(255);
            }
            C937100aNt.LIZJ = c937740aOv;
            LIZ = true;
        }
    }
}

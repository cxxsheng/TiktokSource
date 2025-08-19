package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20992116ya {
    public static final C316830CNi LIZ(C20991916yY rtcData) {
        C20993716yq c20993716yq;
        Intrinsics.checkNotNullParameter(C316830CNi.LJFF, "<this>");
        Intrinsics.checkNotNullParameter(rtcData, "rtcData");
        InterfaceC20991516yU interfaceC20991516yU = rtcData.LIZ;
        InterfaceC20989816yD interfaceC20989816yD = rtcData.LIZLLL;
        C20993716yq c20993716yq2 = null;
        if (interfaceC20991516yU != null) {
            c20993716yq = new C20993716yq(interfaceC20991516yU);
        } else {
            c20993716yq = null;
        }
        boolean z = rtcData.LIZIZ;
        C406270Fpe c406270Fpe = new C406270Fpe(rtcData.LIZJ);
        if (interfaceC20989816yD != null) {
            c20993716yq2 = new C20993716yq(interfaceC20989816yD);
        }
        return new C316830CNi(c20993716yq, z, c406270Fpe, c20993716yq2, rtcData.LJ);
    }
}

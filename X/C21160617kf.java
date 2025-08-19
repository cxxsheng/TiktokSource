package X;

import com.bytedance.android.livesdkapi.depend.model.IOneKeyPay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21160617kf {
    public static final boolean LIZIZ(InterfaceC21156717k2 interfaceC21156717k2) {
        IOneKeyPay iOneKeyPayLJIIJ;
        if (interfaceC21156717k2 == null || (iOneKeyPayLJIIJ = interfaceC21156717k2.LJIIJ()) == null || !iOneKeyPayLJIIJ.getSupportOneKeyPay()) {
            return false;
        }
        return true;
    }

    public static C21165317lQ LIZ(InterfaceC21156717k2 interfaceC21156717k2, long j, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(interfaceC21156717k2, "<this>");
        C21165317lQ c21165317lQLIZ = C21176617nF.LIZ(interfaceC21156717k2.LJIILIIL(), j, z, false);
        if (c21165317lQLIZ != null) {
            c21165317lQLIZ.LIZ(interfaceC21156717k2);
            return c21165317lQLIZ;
        }
        return null;
    }
}

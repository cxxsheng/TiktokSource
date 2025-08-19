package X;

import android.util.SparseArray;

/* renamed from: X.0ccl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023200ccl {
    public static final C1023200ccl LIZIZ = new C1023200ccl();
    public final SparseArray<InterfaceC1241480iIp> LIZ;

    public final InterfaceC1241480iIp LIZ() {
        InterfaceC1241480iIp interfaceC1241480iIp = this.LIZ.get(4);
        if (interfaceC1241480iIp == null) {
            return null;
        }
        return interfaceC1241480iIp;
    }

    public C1023200ccl() {
        SparseArray<InterfaceC1241480iIp> sparseArray = new SparseArray<>();
        this.LIZ = sparseArray;
        sparseArray.put(4, new C1241700iJB());
    }
}

package X;

import com.ss.android.account.TTAccountInit;

/* renamed from: X.0VWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803310VWk {
    public static InterfaceC803320VWl LIZ() {
        InterfaceC803320VWl interfaceC803320VWlLIZIZ = TTAccountInit.getConfig().LIZIZ();
        if (interfaceC803320VWlLIZIZ != null) {
            interfaceC803320VWlLIZIZ.LIZIZ();
            C0VYC.LJ("BdTruingInitHelper", "force disable IBdTruing is not recommend");
            return interfaceC803320VWlLIZIZ;
        }
        throw new RuntimeException("please provide IBdTruing implementation");
    }
}

package X;

import com.ss.android.account.TTAccountInit;

/* renamed from: X.0VTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802550VTm {
    public static InterfaceC802560VTn LIZ() {
        InterfaceC802560VTn interfaceC802560VTnLIZJ = TTAccountInit.getConfig().LIZJ();
        if (interfaceC802560VTnLIZJ != null) {
            TTAccountInit.getConfig().getApplicationContext();
            interfaceC802560VTnLIZJ.init();
            return interfaceC802560VTnLIZJ;
        }
        throw new RuntimeException("please provide IAccountSec implementation");
    }
}

package X;

import android.os.Build;
import com.bytedance.android.xr.utils.SystemInteractManager;
import java.util.Iterator;
import kotlin.Lazy;

/* renamed from: X.0xLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819980xLt {
    public static final C1819980xLt LIZ = new C1819980xLt();

    public static boolean LIZ() {
        Iterator it = C303400zl.LIZ().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C455150HmI.LIZ.getClass();
            if (C455140HmH.LIZ(str)) {
                return false;
            }
        }
        return !C303400zl.LIZ().contains(Build.BRAND);
    }

    public static InterfaceC1819480xL5 LIZIZ() {
        C455150HmI.LIZ.getClass();
        if (C455140HmH.LIZJ()) {
            return new InterfaceC1819480xL5() { // from class: X.0xM2
                @Override // X.InterfaceC1819480xL5
                public final boolean LIZ() {
                    return false;
                }
            };
        }
        if (C455140HmH.LIZ("MIUI")) {
            return new InterfaceC1819480xL5() { // from class: X.0xM3
                @Override // X.InterfaceC1819480xL5
                public final boolean LIZ() {
                    return false;
                }
            };
        }
        if (C455140HmH.LIZ("VIVO")) {
            return new InterfaceC1819480xL5() { // from class: X.0xLs
                @Override // X.InterfaceC1819480xL5
                public final boolean LIZ() {
                    Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                    C1812620xA1.LIZ().getClass();
                    if (SystemInteractManager.LJ()) {
                        return true;
                    }
                    return false;
                }
            };
        }
        if (C455140HmH.LIZ("OPPO")) {
            return new InterfaceC1819480xL5() { // from class: X.0xLr
                @Override // X.InterfaceC1819480xL5
                public final boolean LIZ() {
                    Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                    C1812620xA1.LIZ().getClass();
                    if (SystemInteractManager.LJ()) {
                        return true;
                    }
                    return false;
                }
            };
        }
        return new InterfaceC1819480xL5() { // from class: X.0xM1
            @Override // X.InterfaceC1819480xL5
            public final boolean LIZ() {
                return false;
            }
        };
    }
}

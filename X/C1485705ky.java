package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.05ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1485705ky {
    public int LIZ = 1;

    public static boolean LIZ() {
        if (C1485805kz.LIZ.LIZ == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(Context context) {
        if (C1485805kz.LIZ.LIZ != 0) {
            Context baseContext = context;
            while (baseContext != null) {
                if (!(baseContext instanceof Activity)) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                } else {
                    break;
                }
            }
            baseContext = null;
            if (!(baseContext instanceof InterfaceC1485605kx) || ((InterfaceC1485605kx) context).getColorMode() != 0) {
                return false;
            }
        }
        return true;
    }
}

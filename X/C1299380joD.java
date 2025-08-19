package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;

/* renamed from: X.0joD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299380joD {
    public static boolean LIZ() {
        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
        if (c2396821IlR.LJIIIIZZ()) {
            return IPadMultiScreenDelegate.INSTANCE.LJIIJ(null);
        }
        if (c2396821IlR.LJI() && AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }
}

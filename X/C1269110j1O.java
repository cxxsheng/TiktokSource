package X;

import android.app.Application;
import android.content.Context;
import kotlin.TypeCastException;
import leakcanary.internal.InternalAppWatcher;

/* renamed from: X.0j1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269110j1O {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        C1269180j1V.LIZ = new C439240H4d();
        InternalAppWatcher.LJII.getClass();
        if (InternalAppWatcher.LIZLLL != null) {
            InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
            if (interfaceC1269410j1s != null) {
                interfaceC1269410j1s.d("LeakCanary has been installed");
                return;
            }
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            InternalAppWatcher.LIZ((Application) applicationContext);
            InterfaceC1269410j1s interfaceC1269410j1s2 = C1269180j1V.LIZ;
            if (interfaceC1269410j1s2 != null) {
                interfaceC1269410j1s2.d("LeakCanary install success");
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }
}

package X;

import android.app.Service;
import android.content.ComponentCallbacks2;
import dagger.internal.Preconditions;

/* renamed from: X.1BfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214741BfR {
    public static void LIZ(Service service) {
        Preconditions.LIZIZ(service, "service");
        ComponentCallbacks2 application = service.getApplication();
        if (application instanceof InterfaceC2214751BfS) {
            InterfaceC2214751BfS interfaceC2214751BfS = (InterfaceC2214751BfS) application;
            InterfaceC777600UVn<Object> interfaceC777600UVnAndroidInjector = interfaceC2214751BfS.androidInjector();
            Preconditions.LIZ(interfaceC777600UVnAndroidInjector, interfaceC2214751BfS.getClass());
            interfaceC777600UVnAndroidInjector.LJIILIIL();
            return;
        }
        throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), InterfaceC2214751BfS.class.getCanonicalName()));
    }
}

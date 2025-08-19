package X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class ComponentCallbacks2C1451680nlr implements ComponentCallbacks2 {
    public static final ComponentCallbacks2C1451680nlr a = new ComponentCallbacks2C1451680nlr();
    public static WeakReference<InterfaceC1451670nlq> b;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        InterfaceC1451670nlq interfaceC1451670nlq;
        WeakReference<InterfaceC1451670nlq> weakReference = b;
        if (weakReference != null && (interfaceC1451670nlq = weakReference.get()) != null) {
            interfaceC1451670nlq.onLowMemory();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        WeakReference<InterfaceC1451670nlq> weakReference;
        InterfaceC1451670nlq interfaceC1451670nlq;
        if ((i != 5 && i != 10 && i != 15) || (weakReference = b) == null || (interfaceC1451670nlq = weakReference.get()) == null) {
            return;
        }
        interfaceC1451670nlq.onLowMemory();
    }
}

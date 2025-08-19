package X;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ComponentCallbacks2C1887407Kr implements ComponentCallbacks2 {
    public static final ComponentCallbacks2C1887407Kr a = new ComponentCallbacks2C1887407Kr();
    public static Function0<Unit> b;

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        Function0<Unit> function0 = b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        Function0<Unit> function0;
        if ((i != 5 && i != 10 && i != 15) || (function0 = b) == null) {
            return;
        }
        function0.invoke();
    }
}

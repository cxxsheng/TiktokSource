package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029E, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C029E implements C0OLA {
    public final WeakReference<C1EGP> LIZ;

    @Override // X.C0OLA
    public void destory() {
        this.LIZ.clear();
    }

    public final String LJJLIIIJ() {
        C1EGP c1egp = this.LIZ.get();
        if (c1egp != null) {
            return c1egp.LJ();
        }
        return null;
    }

    public C029E(WeakReference<C1EGP> blenderContext) {
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZ = blenderContext;
    }
}

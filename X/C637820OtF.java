package X;

import java.lang.ref.WeakReference;

/* renamed from: X.0OtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C637820OtF {
    public InterfaceC638400OuB LIZ;
    public WeakReference<InterfaceC631630OjG> LIZIZ;
    public boolean LIZJ = true;
    public boolean LIZLLL;

    public final C630360OhD LJIIJ() {
        WeakReference<InterfaceC631630OjG> weakReference;
        if (!this.LIZJ || !this.LIZLLL || (weakReference = this.LIZIZ) == null || weakReference.get() == null) {
            return null;
        }
        return this.LIZIZ.get().getHandler();
    }
}

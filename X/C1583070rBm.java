package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583070rBm {
    public final List<InterfaceC1583060rBl> LIZ;
    public boolean LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1583070rBm(List<? extends InterfaceC1583060rBl> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.LIZ = listeners;
    }

    public final void LIZ(boolean z) {
        this.LIZIZ = z;
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1583060rBl) it.next()).onUpdate(z);
        }
    }
}

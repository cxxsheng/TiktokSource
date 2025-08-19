package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869450ydg implements InterfaceC1869520ydn {
    public final List<InterfaceC1869520ydn> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1869450ydg(List<? extends InterfaceC1869520ydn> callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.LIZ = callbacks;
    }

    @Override // X.InterfaceC1869520ydn
    public final void LIZ(Throwable th) {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1869520ydn) it.next()).LIZ(th);
        }
    }
}

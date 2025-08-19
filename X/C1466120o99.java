package X;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o99, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466120o99 implements InterfaceC1466240o9L {
    public final LinkedList<Long> LIZ = new LinkedList<>();

    @Override // X.InterfaceC1466240o9L
    public final boolean LIZ(InterfaceC1390105Pk message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof C1466100o97) {
            long j = ((C1466100o97) message).LIZLLL;
            if (j != -1 && j != 1) {
                if (this.LIZ.contains(Long.valueOf(j))) {
                    return true;
                }
                synchronized (this) {
                    if (this.LIZ.size() == 1024) {
                        this.LIZ.removeFirst();
                    }
                    this.LIZ.add(Long.valueOf(j));
                }
                return false;
            }
            return false;
        }
        return false;
    }
}

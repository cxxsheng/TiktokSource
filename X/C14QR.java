package X;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;

/* renamed from: X.14QR, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QR<V> {
    public final AtomicReference<V> LIZ;

    public C14QR(Lazy lazy) {
        this.LIZ = new AtomicReference<>(lazy);
    }
}

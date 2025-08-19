package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0775, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0775 {
    public static boolean LIZIZ;
    public final ConcurrentHashMap<Integer, AnonymousClass0776> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(int i, AnonymousClass0776 sender) {
        boolean z;
        Intrinsics.checkNotNullParameter(sender, "sender");
        boolean z2 = false;
        if (this.LIZ.contains(Integer.valueOf(i))) {
            AnonymousClass0776 anonymousClass0776Remove = this.LIZ.remove(Integer.valueOf(i));
            if (anonymousClass0776Remove != null) {
                anonymousClass0776Remove.onClose();
            }
            if (this.LIZ.size() <= 1) {
                z = true;
            } else {
                z = false;
            }
            LIZIZ = z;
        }
        this.LIZ.put(Integer.valueOf(i), sender);
        if (this.LIZ.size() <= 1) {
            z2 = true;
        }
        LIZIZ = z2;
    }
}

package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tnr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761880Tnr {
    public static C761870Tnq LIZ() {
        C761880Tnr c761880Tnr = C761870Tnq.LIZJ;
        LifecycleCoroutineScope coroutineScope = LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get());
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        C761870Tnq c761870Tnq = C761870Tnq.LIZLLL;
        if (c761870Tnq == null) {
            synchronized (c761880Tnr) {
                c761870Tnq = C761870Tnq.LIZLLL;
                if (c761870Tnq == null) {
                    c761870Tnq = new C761870Tnq(coroutineScope);
                    C761870Tnq.LIZLLL = c761870Tnq;
                }
            }
        }
        return c761870Tnq;
    }
}

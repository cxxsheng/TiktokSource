package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* renamed from: X.0XAZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAZ {
    public final Mutex LIZ;
    public Object LIZIZ;
    public boolean LIZJ;

    public C0XAZ(Mutex mutex) {
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        this.LIZ = mutex;
        this.LIZIZ = null;
        this.LIZJ = false;
    }
}

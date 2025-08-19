package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* renamed from: X.0LUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547960LUh {
    public final Mutex LIZ;
    public int LIZIZ;

    public C547960LUh() {
        this(0);
    }

    public C547960LUh(int i) {
        Mutex mutex = MutexKt.Mutex$default(false, 1, null);
        Intrinsics.checkNotNullParameter(mutex, "mutex");
        this.LIZ = mutex;
        this.LIZIZ = 0;
    }
}

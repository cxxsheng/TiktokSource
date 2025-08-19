package X;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HEx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442040HEx {
    public static final C441750HDu LIZ = C441750HDu.LIZ;
    public static final C441330HCe LIZIZ = C441330HCe.LIZ;

    public static void LIZ(AtomicInteger lock, Function0 block) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(block, "block");
        while (lock.get() < 2) {
            if (lock.compareAndSet(0, 1)) {
                block.invoke();
                lock.compareAndSet(1, 2);
                return;
            } else if (lock.get() > 1) {
                return;
            }
        }
    }
}

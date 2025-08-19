package X;

import android.graphics.Paint;
import android.os.Build;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552880LfX {
    public static final List<String> LIZ;
    public static final Paint LIZIZ;
    public static final LockC568300MAn LIZJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0MAn] */
    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098"});
        LIZ = listListOf;
        LIZIZ = new Paint(6);
        listListOf.contains(Build.MODEL);
        LIZJ = new Lock() { // from class: X.0MAn
            @Override // java.util.concurrent.locks.Lock
            public final void lock() {
            }

            @Override // java.util.concurrent.locks.Lock
            public final void lockInterruptibly() {
            }

            @Override // java.util.concurrent.locks.Lock
            public final boolean tryLock() {
                return true;
            }

            @Override // java.util.concurrent.locks.Lock
            public final boolean tryLock(long j, TimeUnit unit) {
                Intrinsics.checkNotNullParameter(unit, "unit");
                return true;
            }

            @Override // java.util.concurrent.locks.Lock
            public final void unlock() {
            }

            @Override // java.util.concurrent.locks.Lock
            public final Condition newCondition() {
                throw new UnsupportedOperationException("Should not be called");
            }
        };
    }
}

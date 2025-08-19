package X;

import com.bytedance.oscar.threads.DispatchType;
import com.bytedance.oscar.threads.OscarDispatcher;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.0WST, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WST {
    public static final CoroutineDispatcher LIZ(DispatchType dispatchType) {
        switch (C0WSU.LIZ[dispatchType.ordinal()]) {
            case 1:
                return OscarDispatcher.LIZIZ;
            case 2:
                return OscarDispatcher.LIZIZ;
            case 3:
                return OscarDispatcher.LIZLLL;
            case 4:
                return OscarDispatcher.LJ;
            case 5:
                return OscarDispatcher.LIZJ;
            case 6:
                return OscarDispatcher.LIZIZ.getImmediate();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

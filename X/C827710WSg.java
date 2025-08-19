package X;

import com.bytedance.qss.threads.DispatchType;
import com.bytedance.qss.threads.QssDispatcher;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineDispatcher;

/* renamed from: X.0WSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827710WSg {
    public static final CoroutineDispatcher LIZ(DispatchType dispatchType) {
        switch (C0WT0.LIZ[dispatchType.ordinal()]) {
            case 1:
                return QssDispatcher.LIZ;
            case 2:
                return QssDispatcher.LIZ;
            case 3:
                return QssDispatcher.LIZJ;
            case 4:
                return QssDispatcher.LIZLLL;
            case 5:
                return QssDispatcher.LIZIZ;
            case 6:
                return QssDispatcher.LIZ.getImmediate();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}

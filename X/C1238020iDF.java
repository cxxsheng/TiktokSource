package X;

import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Executor;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0iDF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238020iDF {
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0iDG] */
    public static final C1238030iDG LIZ(int i, int i2) {
        int iLIZ;
        final int iCoerceAtLeast;
        final Executor iOExecutor;
        if (i == 1) {
            iLIZ = LiveInitOptNewAB.LIZIZ().LJ();
        } else {
            iLIZ = LiveInitOptNewAB.LIZIZ().LIZ();
        }
        if (i2 >= 9) {
            iCoerceAtLeast = 1;
        } else {
            for (int i3 = 0; i3 < i2; i3++) {
                iLIZ /= 10;
            }
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iLIZ % 10, 1);
        }
        if ((LiveInitOptNewAB.LIZIZ().LIZLLL() & 8) > 0) {
            iOExecutor = C1237890iD2.LIZIZ(iCoerceAtLeast, 100L);
        } else {
            iOExecutor = ThreadPoolHelper.getIOExecutor();
        }
        return new InterfaceExecutorC1238370iDo() { // from class: X.0iDG
            @Override // X.InterfaceExecutorC1238370iDo
            public final int LJ() {
                return iCoerceAtLeast;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                iOExecutor.execute(runnable);
            }
        };
    }
}

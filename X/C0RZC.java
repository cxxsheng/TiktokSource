package X;

import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RZC, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RZC {
    public static final int LIZ(TENativeLibsLoader.LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        int i = C0RZD.LIZ[loadStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return 1;
                }
                throw new NoWhenBranchMatchedException();
            }
            return 0;
        }
        return -1;
    }
}

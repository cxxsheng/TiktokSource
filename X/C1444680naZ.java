package X;

import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0naZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444680naZ {
    public static AbstractC1444760nah LIZ(AudioInteractMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C1443680nYx.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return C1444790nak.LIZIZ;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return C1444800nal.LIZIZ;
                }
                return C1444810nam.LIZIZ;
            }
            return C1444780naj.LIZIZ;
        }
        return C1444820nan.LIZIZ;
    }
}

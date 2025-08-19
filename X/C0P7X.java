package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisLevelEnumParam;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P7X, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P7X {
    public static C0P7Y LIZ(IAudioDiagnosisLevelEnumParam type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0P7Z.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return C0P7Y.d;
                }
                throw new NoWhenBranchMatchedException();
            }
            return C0P7Y.c;
        }
        return C0P7Y.b;
    }
}

package X;

import com.bytedance.live.layout.SDKAlign;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.17FB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17FB {
    public static float LIZ(float f, float f2, SDKAlign sDKAlign, boolean z) {
        int i = C17FA.LIZ[sDKAlign.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (f <= f2 || !z) {
                        return f - f2;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else if (f <= f2 || !z) {
            return 0.0f;
        }
        return (f - f2) / 2;
    }
}

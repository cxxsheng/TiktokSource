package X;

import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

/* renamed from: X.0RA7, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RA7 {
    public static final Pair<Integer, Integer> LIZ(PreviewRatio previewRatio, int i) {
        int i2;
        int i3 = C0RA6.LIZ[previewRatio.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    i2 = (i / 9) * 16;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = (i / 3) * 4;
            }
        } else {
            i2 = i;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }
}

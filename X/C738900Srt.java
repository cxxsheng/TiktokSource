package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Srt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738900Srt {
    public static final /* synthetic */ int LIZ = 0;

    public static int[] LIZ(int i, int i2, int[] outputResolution) {
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(outputResolution, "outputResolution");
        if (i > 1 && i2 > 1 && (i3 = outputResolution[0]) >= 1080 && (i4 = outputResolution[1]) >= 1080 && i3 >= i4) {
            if (i3 < i && i4 < i2) {
                return outputResolution;
            }
            return new int[]{i, (int) ((i / i3) * i4)};
        }
        return outputResolution;
    }
}

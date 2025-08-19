package X;

import android.graphics.Canvas;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390060FAz {
    public static final C0FJN LIZ = C0FEF.LIZ();

    public static final C0EV3 LIZ(C0EV3 c0ev3, int i, int i2) {
        Intrinsics.checkNotNullParameter(c0ev3, "<this>");
        if (c0ev3.getWidth() == i) {
            return c0ev3;
        }
        C382540EsT c382540EsTLIZ = C0FB3.LIZ(i, i2, 0, 28);
        Canvas canvas = C0FB8.LIZ;
        C392700FLd c392700FLd = new C392700FLd();
        c392700FLd.LIZ = new Canvas(C0FB2.LIZ(c382540EsTLIZ));
        long jLIZ = C386400Eyh.LIZ(i, i2);
        C0FJN c0fjn = LIZ;
        long j = C387380F0r.LIZIZ;
        c392700FLd.LJI(c0ev3, j, C386400Eyh.LIZ(c0ev3.getWidth(), c0ev3.getHeight()), j, jLIZ, c0fjn);
        return c382540EsTLIZ;
    }
}

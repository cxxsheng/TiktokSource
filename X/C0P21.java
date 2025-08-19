package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P21, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P21 {
    public static final C642530P2a LIZIZ(C641800Ozf c641800Ozf) {
        Intrinsics.checkNotNullParameter(c641800Ozf, "<this>");
        return new C642530P2a(c641800Ozf.LIZ, c641800Ozf.LIZIZ, c641800Ozf.LIZJ);
    }

    public static final C0P2U LIZ(C641840Ozj c641840Ozj) {
        Intrinsics.checkNotNullParameter(c641840Ozj, "<this>");
        C641810Ozg position = c641840Ozj.LIZ;
        Intrinsics.checkNotNullExpressionValue(position, "position");
        C642650P2m c642650P2m = new C642650P2m(position.LIZ, position.LIZIZ, position.LIZJ);
        C641880Ozn orientation = c641840Ozj.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(orientation, "orientation");
        C641800Ozf forward = orientation.LIZ;
        Intrinsics.checkNotNullExpressionValue(forward, "forward");
        C642530P2a c642530P2aLIZIZ = LIZIZ(forward);
        C641800Ozf right = orientation.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(right, "right");
        C642530P2a c642530P2aLIZIZ2 = LIZIZ(right);
        C641800Ozf up = orientation.LIZJ;
        Intrinsics.checkNotNullExpressionValue(up, "up");
        return new C0P2U(c642650P2m, new C0P2W(c642530P2aLIZIZ, c642530P2aLIZIZ2, LIZIZ(up)));
    }
}

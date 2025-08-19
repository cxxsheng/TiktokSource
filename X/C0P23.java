package X;

import com.ss.bytertc.engine.data.HumanOrientation;
import com.ss.bytertc.engine.data.Orientation;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.data.PositionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P23, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P23 {
    public static final PositionInfo LIZ(C0P2U c0p2u) {
        Intrinsics.checkNotNullParameter(c0p2u, "<this>");
        C642530P2a c642530P2a = c0p2u.LIZIZ.LIZ;
        Orientation orientation = new Orientation(c642530P2a.LIZ, c642530P2a.LIZIZ, c642530P2a.LIZJ);
        C642530P2a c642530P2a2 = c0p2u.LIZIZ.LIZIZ;
        Orientation orientation2 = new Orientation(c642530P2a2.LIZ, c642530P2a2.LIZIZ, c642530P2a2.LIZJ);
        C642530P2a c642530P2a3 = c0p2u.LIZIZ.LIZJ;
        HumanOrientation humanOrientation = new HumanOrientation(orientation, orientation2, new Orientation(c642530P2a3.LIZ, c642530P2a3.LIZIZ, c642530P2a3.LIZJ));
        C642650P2m c642650P2m = c0p2u.LIZ;
        return new PositionInfo(new Position(c642650P2m.LIZ, c642650P2m.LIZIZ, c642650P2m.LIZJ), humanOrientation);
    }
}

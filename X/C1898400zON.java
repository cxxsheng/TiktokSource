package X;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898400zON {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final C659350Pms LIZJ;

    public C1898400zON(PointF startPoint, PointF endPoint, C659350Pms pathEvaluator) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(pathEvaluator, "pathEvaluator");
        this.LIZ = startPoint;
        this.LIZIZ = endPoint;
        this.LIZJ = pathEvaluator;
    }
}

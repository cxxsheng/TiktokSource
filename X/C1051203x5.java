package X;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1051203x5 {
    public final PointF LIZ;
    public final PointF LIZIZ;
    public final PointF LIZJ;

    public C1051203x5(PointF startPosition, PointF endPosition, PointF controlPosition) {
        Intrinsics.checkNotNullParameter(startPosition, "startPosition");
        Intrinsics.checkNotNullParameter(endPosition, "endPosition");
        Intrinsics.checkNotNullParameter(controlPosition, "controlPosition");
        this.LIZ = startPosition;
        this.LIZIZ = endPosition;
        this.LIZJ = controlPosition;
    }
}

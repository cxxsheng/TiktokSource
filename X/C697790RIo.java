package X;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697790RIo {
    public static float LIZ(PointF imageSize, PointF veSize) {
        Intrinsics.checkNotNullParameter(imageSize, "imageSize");
        Intrinsics.checkNotNullParameter(veSize, "veSize");
        float f = imageSize.y / imageSize.x;
        float f2 = veSize.y / veSize.x;
        if (f > f2) {
            return f / f2;
        }
        return 1.0f;
    }
}

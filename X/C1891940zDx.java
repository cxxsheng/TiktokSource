package X;

import android.graphics.PointF;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891940zDx {
    public static final EPointF LIZIZ(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<this>");
        return new EPointF(pointF.x, pointF.y);
    }

    public static final boolean LIZ(EPointF ePointF) {
        Intrinsics.checkNotNullParameter(ePointF, "<this>");
        if (((PointF) ePointF).x == 0.0f && ((PointF) ePointF).y == 0.0f) {
            return true;
        }
        return false;
    }
}

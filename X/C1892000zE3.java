package X;

import android.graphics.PointF;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892000zE3 {
    public static final float LIZ(EPointF p1, EPointF p2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        double d = 360;
        return (float) (((((((float) Math.atan2(((PointF) p1).y - ((PointF) p2).y, ((PointF) p1).x - ((PointF) p2).x)) * 180) / 3.141592653589793d) - 90) + d) % d);
    }
}

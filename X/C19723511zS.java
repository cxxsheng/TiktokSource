package X;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11zS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19723511zS {
    public static final float LIZ = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final float LIZIZ = ViewConfiguration.getScrollFriction();
    public static float LIZJ;

    public C19723511zS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ = context.getResources().getDisplayMetrics().density * 9.80665f * 160.0f * 39.37f * 0.84f;
    }

    public static double LIZ(int i) {
        float fAbs = Math.abs(i) * 0.35f;
        float f = LIZIZ;
        double dLog = Math.log(fAbs / (LIZJ * f));
        double d = LIZ;
        return Math.exp(dLog * (d / (d - 1.0d))) * f * LIZJ;
    }
}

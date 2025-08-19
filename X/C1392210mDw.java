package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392210mDw {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(C1392110mDm item, float f) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LIZ()) {
            if (f >= 0.0f) {
                fLIZJ = (f / item.LIZIZ()) * 50.0f;
            } else {
                return -(((f / item.LIZJ()) * 50.0f) + 0.5f);
            }
        } else {
            fLIZJ = ((f - item.LIZJ()) / (item.LIZIZ() - item.LIZJ())) * 100.0f;
        }
        return fLIZJ + 0.5f;
    }

    public static float LIZIZ(C1392110mDm item, float f) {
        float f2;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LIZ()) {
            if (f >= 0.0f) {
                f2 = f / 50.0f;
                iLIZJ = item.LIZIZ();
            } else {
                f2 = f / (-50.0f);
                iLIZJ = item.LIZJ();
            }
            return f2 * iLIZJ;
        }
        return (((item.LIZIZ() - item.LIZJ()) / 100.0f) * f) + item.LIZJ();
    }
}

package X;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* renamed from: X.0Ezz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387200Ezz {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZIZ(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0F01.LIZ.LIZIZ(edgeEffect);
        }
        return 0.0f;
    }

    public static EdgeEffect LIZ(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0F01.LIZ.LIZ(context, null);
        }
        return new C0F00(context);
    }

    public static void LIZJ(EdgeEffect edgeEffect, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i);
        }
    }

    public static void LJ(EdgeEffect edgeEffect, float f) {
        if (edgeEffect instanceof C0F00) {
            C0F00 c0f00 = (C0F00) edgeEffect;
            float f2 = c0f00.LIZIZ + f;
            c0f00.LIZIZ = f2;
            if (Math.abs(f2) > c0f00.LIZ) {
                c0f00.onRelease();
                return;
            }
            return;
        }
        edgeEffect.onRelease();
    }

    public static float LIZLLL(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0F01.LIZ.LIZJ(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }
}

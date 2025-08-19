package X;

import android.content.Context;
import com.im.platform.PlatformAbility;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745020vOz {
    @JvmStatic
    public static final void LIZ(int i, Context context) {
        LIZIZ(context, i, 0, 12);
    }

    @JvmStatic
    public static final void LJFF(Context context, int i) {
        LJII(context, i, 0, 12);
    }

    @JvmStatic
    public static final void LJI(Context context, String str) {
        LJIIIIZZ(context, str, 0, 12);
    }

    public static void LIZLLL(Context context, int i) {
        PlatformAbility.LIZIZ.getAwemeWidget().LIZIZ(context, i, 1, 0);
    }

    public static void LJ(Context context, String str) {
        PlatformAbility.LIZIZ.getAwemeWidget().LIZ(1, context, str);
    }

    public static void LIZJ(Context context, String str, int i) {
        int i2;
        if ((i & 4) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        PlatformAbility.LIZIZ.getAwemeWidget().LIZ(i2, context, str);
    }

    public static void LIZIZ(Context context, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        PlatformAbility.LIZIZ.getAwemeWidget().LIZIZ(context, i, i2, 0);
    }

    public static void LJII(Context context, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        PlatformAbility.LIZIZ.getAwemeWidget().LIZIZ(context, i, i2, 0);
    }

    public static void LJIIIIZZ(Context context, String str, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 1;
        }
        PlatformAbility.LIZIZ.getAwemeWidget().LIZ(i, context, str);
    }
}

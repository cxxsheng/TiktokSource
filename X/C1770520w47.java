package X;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w47, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770520w47 {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;

    @JvmStatic
    public static final float LIZ(float f, float f2, float f3, float f4, boolean z) {
        if (f <= 0.0f || f2 <= 0.0f) {
            return 1.0f;
        }
        return (!z ? f * f4 >= f2 * f3 : f * f4 < f2 * f3) ? f4 / f2 : f3 / f;
    }

    static {
        int iLIZJ = (int) (C706790RhC.LIZJ(C2317371Fga.LIZ) * 0.9145f);
        LIZ = iLIZJ;
        int i = (int) (iLIZJ * 0.5625f);
        LIZIZ = i;
        int iLIZIZ = (int) (C706790RhC.LIZIZ(C2317371Fga.LIZ) * 0.466f);
        LIZJ = iLIZIZ;
        float f = iLIZIZ;
        LIZLLL = (int) (f / 1.618123f);
        LJ = (int) (i * 0.7539f);
        LJFF = (int) (f * 0.27f);
    }

    @JvmStatic
    public static final C1777180wEr LIZIZ(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        if (!TextUtils.isEmpty(imagePath)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imagePath, options);
            if (!z) {
                int i = LJFF;
                int i2 = LIZJ;
                float f = i2;
                float f2 = 1.2f * f;
                return new C1777180wEr(C706790RhC.LIZJ(C2317371Fga.LIZ), (int) f2, (int) (i - ((f2 - f) / 2)), LIZLLL, i2, i, options.outWidth, options.outHeight);
            }
            int i3 = LJ;
            int i4 = LIZIZ;
            float f3 = i4;
            float f4 = 1.5f * f3;
            return new C1777180wEr(C706790RhC.LIZJ(C2317371Fga.LIZ), (int) f4, (int) (i3 - ((f4 - f3) / 2)), LIZ, i4, i3, options.outWidth, options.outHeight);
        }
        return new C1777180wEr(0);
    }
}

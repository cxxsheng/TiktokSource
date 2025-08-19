package X;

import android.graphics.Bitmap;
import android.os.Build;

/* renamed from: X.0FB2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FB2 {
    public static final Bitmap LIZ(C0EV3 c0ev3) {
        if (c0ev3 instanceof C382540EsT) {
            return ((C382540EsT) c0ev3).LIZIZ;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final Bitmap.Config LIZIZ(int i) {
        if (i == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (i == 3) {
                return Bitmap.Config.RGBA_F16;
            }
            if (i == 4) {
                return Bitmap.Config.HARDWARE;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }
}

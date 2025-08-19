package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.imageformat.ImageFormat;
import java.util.Locale;

/* renamed from: X.0zCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1891050zCW {
    public static AbstractC1891050zCW DEFAULT = new AbstractC1891050zCW() { // from class: X.0zCY
        @Override // X.AbstractC1891050zCW
        public Bitmap.Config getBitmapConfig(String str, int i, int i2, int i3, int i4, boolean z, ImageFormat imageFormat) {
            return Bitmap.Config.ARGB_8888;
        }
    };
    public static AbstractC1891050zCW MEMORY_AT_LEAST = new AbstractC1891050zCW() { // from class: X.0zCX
        @Override // X.AbstractC1891050zCW
        public Bitmap.Config getBitmapConfig(String str, int i, int i2, int i3, int i4, boolean z, ImageFormat imageFormat) {
            if (z || (AbstractC1891050zCW.isMeizu15() && Build.VERSION.SDK_INT == 25)) {
                return Bitmap.Config.ARGB_8888;
            }
            return Bitmap.Config.RGB_565;
        }
    };
    public static AbstractC1891050zCW LIZ = DEFAULT;

    public abstract Bitmap.Config getBitmapConfig(String str, int i, int i2, int i3, int i4, boolean z, ImageFormat imageFormat);

    public static AbstractC1891050zCW getStrategy() {
        return LIZ;
    }

    public static boolean isMeizu15() {
        String str = Build.BRAND;
        if (str != null && str.toLowerCase(Locale.ENGLISH).indexOf("meizu") > -1) {
            String str2 = Build.DEVICE;
            if (!TextUtils.isEmpty(str2)) {
                return str2.contains("15");
            }
        }
        return false;
    }

    public static void setStrategy(AbstractC1891050zCW abstractC1891050zCW) {
        LIZ = abstractC1891050zCW;
    }
}

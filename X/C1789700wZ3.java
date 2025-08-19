package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0wZ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1789700wZ3 {
    public static IconCompat LIZ(Object obj) {
        obj.getClass();
        int iLIZLLL = LIZLLL(obj);
        if (iLIZLLL != 2) {
            if (iLIZLLL != 4) {
                if (iLIZLLL != 6) {
                    IconCompat iconCompat = new IconCompat(-1);
                    iconCompat.mObj1 = obj;
                    return iconCompat;
                }
                return IconCompat.createWithAdaptiveBitmapContentUri(LJ(obj));
            }
            return IconCompat.createWithContentUri(LJ(obj));
        }
        return IconCompat.createWithResource(null, LIZJ(obj), LIZIZ(obj));
    }

    public static int LIZIZ(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return C1789710wZ4.LIZ(obj);
        }
        try {
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getMethod("getResId", new Class[0]), obj, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return 0;
        }
    }

    public static String LIZJ(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return C1789710wZ4.LIZIZ(obj);
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getMethod("getResPackage", new Class[0]), obj, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static int LIZLLL(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return C1789710wZ4.LIZJ(obj);
        }
        try {
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getMethod("getType", new Class[0]), obj, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return -1;
        }
    }

    public static Uri LJ(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return C1789710wZ4.LIZLLL(obj);
        }
        try {
            return (Uri) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getMethod("getUri", new Class[0]), obj, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Drawable LJFF(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    public static Icon LJI(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        switch (iconCompat.mType) {
            case -1:
                return (Icon) iconCompat.mObj1;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.mObj1);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(iconCompat.getResPackage(), iconCompat.mInt1);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.mObj1, iconCompat.mInt1, iconCompat.mInt2);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.mObj1);
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 26) {
                    iconCreateWithBitmap = C1789220wYH.LIZIZ((Bitmap) iconCompat.mObj1);
                    break;
                } else {
                    iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.createLegacyIconFromAdaptiveIcon((Bitmap) iconCompat.mObj1, false));
                    break;
                }
            case 6:
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    iconCreateWithBitmap = C1789720wZ5.LIZ(iconCompat.getUri());
                    break;
                } else if (context != null) {
                    InputStream uriInputStream = iconCompat.getUriInputStream(context);
                    if (uriInputStream != null) {
                        if (i >= 26) {
                            iconCreateWithBitmap = C1789220wYH.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(uriInputStream));
                            break;
                        } else {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.createLegacyIconFromAdaptiveIcon(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(uriInputStream), false));
                            break;
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Cannot load adaptive icon from uri: ");
                        sb.append(iconCompat.getUri());
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Context is required to resolve the file uri of the icon: ");
                    sb2.append(iconCompat.getUri());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
        }
        ColorStateList colorStateList = iconCompat.mTintList;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.mTintMode;
        if (mode != IconCompat.DEFAULT_TINT_MODE) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }
}

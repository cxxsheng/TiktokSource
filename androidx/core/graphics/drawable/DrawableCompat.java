package androidx.core.graphics.drawable;

import X.C1CIS;
import X.C1CIT;
import X.C1CIU;
import X.InterfaceC846030X0s;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes43.dex */
public final class DrawableCompat {
    public static Method sGetLayoutDirectionMethod;
    public static boolean sGetLayoutDirectionMethodFetched;
    public static Method sSetLayoutDirectionMethod;
    public static boolean sSetLayoutDirectionMethodFetched;

    public static Drawable wrap(Drawable drawable) {
        return drawable;
    }

    public static void clearColorFilter(Drawable drawable) {
        drawable.clearColorFilter();
    }

    public static void jumpToCurrentState(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static boolean canApplyTheme(Drawable drawable) {
        return C1CIS.LIZIZ(drawable);
    }

    public static int getAlpha(Drawable drawable) {
        return C1CIT.LIZ(drawable);
    }

    public static ColorFilter getColorFilter(Drawable drawable) {
        return C1CIS.LIZJ(drawable);
    }

    public static int getLayoutDirection(Drawable drawable) {
        return C1CIU.LIZ(drawable);
    }

    public static boolean isAutoMirrored(Drawable drawable) {
        return C1CIT.LIZLLL(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T unwrap(Drawable drawable) {
        if (drawable instanceof InterfaceC846030X0s) {
            return (T) ((InterfaceC846030X0s) drawable).LIZIZ();
        }
        return drawable;
    }

    public static void applyTheme(Drawable drawable, Resources.Theme theme) {
        C1CIS.LIZ(drawable, theme);
    }

    public static void setAutoMirrored(Drawable drawable, boolean z) {
        C1CIT.LJ(drawable, z);
    }

    public static void setTint(Drawable drawable, int i) {
        C1CIS.LJI(drawable, i);
    }

    public static void setTintList(Drawable drawable, ColorStateList colorStateList) {
        C1CIS.LJII(drawable, colorStateList);
    }

    public static void setTintMode(Drawable drawable, PorterDuff.Mode mode) {
        C1CIS.LJIIIIZZ(drawable, mode);
    }

    public static boolean setLayoutDirection(Drawable drawable, int i) {
        return C1CIU.LIZIZ(drawable, i);
    }

    public static void setHotspot(Drawable drawable, float f, float f2) {
        C1CIS.LJ(drawable, f, f2);
    }

    public static void inflate(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C1CIS.LIZLLL(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    public static void setHotspotBounds(Drawable drawable, int i, int i2, int i3, int i4) {
        C1CIS.LJFF(drawable, i, i2, i3, i4);
    }
}

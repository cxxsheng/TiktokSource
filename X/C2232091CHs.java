package X;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.1CHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2232091CHs {
    public static boolean LJI(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return true;
        }
        return false;
    }

    public static int LJ(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!LJI(xmlPullParser, str)) {
            return 0;
        }
        return typedArray.getResourceId(i, 0);
    }

    public static String LJFF(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (!LJI(xmlPullParser, str)) {
            return null;
        }
        return typedArray.getString(i);
    }

    public static TypedArray LJII(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static boolean LIZ(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, boolean z) {
        if (!LJI(xmlPullParser, str)) {
            return z;
        }
        return typedArray.getBoolean(i, z);
    }

    public static float LIZJ(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        if (!LJI(xmlPullParser, str)) {
            return f;
        }
        return typedArray.getFloat(i, f);
    }

    public static int LIZLLL(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        if (!LJI(xmlPullParser, str)) {
            return i2;
        }
        return typedArray.getInt(i, i2);
    }

    public static C1CI6 LIZIZ(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        if (LJI(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new C1CI6(null, null, typedValue.data);
            }
            try {
                C1CI6 c1ci6LIZ = C1CI6.LIZ(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                if (c1ci6LIZ != null) {
                    return c1ci6LIZ;
                }
            } catch (Exception unused) {
            }
        }
        return new C1CI6(null, null, 0);
    }
}

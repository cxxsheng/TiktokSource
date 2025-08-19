package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123113hi {
    public static String LIZ(Context context) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, C1IJ0> map = C1IJ0.LJFF;
        float f = context.getResources().getConfiguration().fontScale;
        Map<String, C1IJ0> map2 = C1IJ0.LJFF;
        String str = Build.MANUFACTURER;
        if (str != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        C1IJ0 c1ij0 = (C1IJ0) ((LinkedHashMap) map2).get(lowerCase);
        if (c1ij0 == null) {
            c1ij0 = new C1IJ0() { // from class: X.13hj
            };
        }
        float fAbs = Math.abs(f - c1ij0.LIZ);
        float fAbs2 = Math.abs(f - c1ij0.LIZIZ);
        float fAbs3 = Math.abs(f - c1ij0.LIZJ);
        float fAbs4 = Math.abs(f - c1ij0.LIZLLL);
        float fAbs5 = Math.abs(f - c1ij0.LJ);
        float fMin = Math.min(Math.min(Math.min(Math.min(fAbs, fAbs2), fAbs3), fAbs4), fAbs5);
        if (fMin == fAbs) {
            return ProfileManager.VERSION;
        }
        if (fMin != fAbs2) {
            if (fMin == fAbs3) {
                return "3";
            }
            if (fMin == fAbs4) {
                return "4";
            }
            if (fMin == fAbs5) {
                return "5";
            }
            return "2";
        }
        return "2";
    }
}

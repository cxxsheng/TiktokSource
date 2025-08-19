package X;

import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20641515j8 {
    public static final boolean LIZIZ(int i) {
        String string;
        if (i < 0) {
            return false;
        }
        String strValueOf = String.valueOf(i);
        if (!(!StringUtils.isEmpty(strValueOf)) || strValueOf == null || (string = Character.valueOf(strValueOf.charAt(0)).toString()) == null || Integer.parseInt(string) <= 0) {
            return false;
        }
        return true;
    }

    public static final int LIZJ(int i) {
        if (i < 0) {
            return 0;
        }
        String strValueOf = String.valueOf(i);
        if (StringUtils.isEmpty(strValueOf) || strValueOf.length() <= 1) {
            return 0;
        }
        String strSubstring = strValueOf.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Integer.parseInt(strSubstring);
    }

    public static final ColorEffectType LIZ(int i) {
        Object objValueOf;
        String string;
        if (i < 0) {
            return ColorEffectType.EFFECT_ORIGIN_COLOR;
        }
        String strValueOf = String.valueOf(i);
        if ((!StringUtils.isEmpty(strValueOf)) && strValueOf != null && (string = Character.valueOf(strValueOf.charAt(0)).toString()) != null) {
            objValueOf = Integer.valueOf(Integer.parseInt(string));
        } else {
            objValueOf = ColorEffectType.EFFECT_ORIGIN_COLOR;
        }
        if (Intrinsics.areEqual(objValueOf, (Object) 1)) {
            return ColorEffectType.EFFECT_RED_WEAK;
        }
        if (Intrinsics.areEqual(objValueOf, (Object) 2)) {
            return ColorEffectType.EFFECT_GREEN_WEAK;
        }
        if (Intrinsics.areEqual(objValueOf, (Object) 3)) {
            return ColorEffectType.EFFECT_BLUE_WEAK;
        }
        return ColorEffectType.EFFECT_ORIGIN_COLOR;
    }
}

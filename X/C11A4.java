package X;

import android.text.Spannable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeUiConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11A4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11A4 {
    public static final String LIZIZ(SkyEyeParam skyEyeParam) {
        String strLIZIZ;
        String strLJ;
        Intrinsics.checkNotNullParameter(skyEyeParam, "<this>");
        String strLIZIZ2 = skyEyeParam.LIZIZ();
        boolean z = true;
        if ((strLIZIZ2 != null && StringsKt__StringsKt.indexOf$default((CharSequence) strLIZIZ2, "user/profile", 0, false, 6, (Object) null) == -1) || (strLIZIZ = skyEyeParam.LIZIZ()) == null || StringsKt__StringsKt.indexOf$default((CharSequence) strLIZIZ, "open_block", 0, false, 6, (Object) null) != -1) {
            String strLIZIZ3 = skyEyeParam.LIZIZ();
            if (strLIZIZ3 == null || StringsKt__StringsKt.indexOf$default((CharSequence) strLIZIZ3, "system/phone", 0, false, 6, (Object) null) != -1) {
                z = false;
            }
            if (!z || !IMExtensionsKt.isNonNullOrEmpty(skyEyeParam.LIZJ()) || (strLJ = C194978119x.LJ(skyEyeParam.LIZJ())) == null) {
                return "";
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLJ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return "homepage";
    }

    public static final Spannable LIZ(SkyEyeUiConfig skyEyeUiConfig, String str, Function1<? super SkyEyeParam, Unit> function1) {
        String strLIZJ;
        String key;
        String strReplace$default = str;
        List<SkyEyeParam> listLJFF = skyEyeUiConfig.LJFF();
        if (listLJFF != null) {
            for (SkyEyeParam skyEyeParam : listLJFF) {
                if (skyEyeParam != null && (key = skyEyeParam.getKey()) != null) {
                    String strLIZJ2 = skyEyeParam.LIZJ();
                    if (strLIZJ2 == null) {
                        strLIZJ2 = "";
                    }
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, key, strLIZJ2, false, 4, (Object) null);
                }
            }
        }
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strReplace$default);
        if (listLJFF != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
            for (SkyEyeParam skyEyeParam2 : listLJFF) {
                if (skyEyeParam2 != null && (strLIZJ = skyEyeParam2.LIZJ()) != null) {
                    for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, strLIZJ, 0, false, 4, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, strLIZJ, iIndexOf$default + strLIZJ.length(), false, 4, (Object) null)) {
                        spannableNewSpannable.setSpan(new C2207808e9(skyEyeParam2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, function1), iIndexOf$default, strLIZJ.length() + iIndexOf$default, 33);
                    }
                }
            }
        }
        Intrinsics.checkNotNull(spannableNewSpannable);
        return spannableNewSpannable;
    }
}

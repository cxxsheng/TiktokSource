package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0c64, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002930c64 {
    public static final Pattern LIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("rgba\\(([\\d]+),[\\s]*([\\d]+),[\\s]*([\\d]+),[\\s]*((0?.)?[\\d]+)\\)", 0);
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    public static final String LIZIZ(Integer num) {
        if (num != null) {
            num.intValue();
            String hexString = Integer.toHexString(num.intValue());
            if (hexString.length() == 2) {
                Intrinsics.checkNotNull(hexString);
                return hexString;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(hexString);
            return StringBuilderCache.release(sb);
        }
        return "00";
    }

    public static final String LIZ(String str) {
        String strDrop;
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        double dDoubleValue;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() < 3) {
            return str;
        }
        if (str.charAt(0) == '#') {
            strDrop = StringsKt___StringsKt.drop(str, 1);
        } else {
            strDrop = str;
        }
        int length = strDrop.length();
        if (length != 3) {
            if (length != 4) {
                if (length != 6) {
                    if (length != 8) {
                        try {
                            objCreateFailure = LIZ.matcher(strDrop);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.ColorUtilKt", "rgb1arg2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Integer numValueOf3 = null;
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Matcher matcher = (Matcher) objCreateFailure;
                        if (matcher != null && matcher.matches()) {
                            String strGroup = matcher.group(1);
                            if (strGroup != null) {
                                numValueOf = Integer.valueOf(Integer.parseInt(strGroup));
                            } else {
                                numValueOf = null;
                            }
                            String strGroup2 = matcher.group(2);
                            if (strGroup2 != null) {
                                numValueOf2 = Integer.valueOf(Integer.parseInt(strGroup2));
                            } else {
                                numValueOf2 = null;
                            }
                            String strGroup3 = matcher.group(3);
                            if (strGroup3 != null) {
                                numValueOf3 = Integer.valueOf(Integer.parseInt(strGroup3));
                            }
                            String strGroup4 = matcher.group(4);
                            if (strGroup4 != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(strGroup4)) != null) {
                                dDoubleValue = doubleOrNull.doubleValue();
                            } else {
                                dDoubleValue = 1.0d;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(LIZIZ(Integer.valueOf((int) StrictMath.floor(dDoubleValue * 255))));
                            sb.append(LIZIZ(numValueOf));
                            sb.append(LIZIZ(numValueOf2));
                            sb.append(LIZIZ(numValueOf3));
                            return StringBuilderCache.release(sb);
                        }
                        return str;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('#');
                    sb2.append(StringsKt___StringsKt.takeLast(strDrop, 2));
                    sb2.append(StringsKt___StringsKt.dropLast(strDrop, 2));
                    return StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#FF");
                sb3.append(strDrop);
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = new StringBuilder("#");
            String strTakeLast = StringsKt___StringsKt.takeLast(strDrop, 1);
            for (int i = 0; i < strTakeLast.length(); i++) {
                char cCharAt = strTakeLast.charAt(i);
                for (int i2 = 0; i2 < 2; i2++) {
                    sb4.append(cCharAt);
                }
            }
            String strDropLast = StringsKt___StringsKt.dropLast(strDrop, 1);
            for (int i3 = 0; i3 < strDropLast.length(); i3++) {
                char cCharAt2 = strDropLast.charAt(i3);
                for (int i4 = 0; i4 < 2; i4++) {
                    sb4.append(cCharAt2);
                }
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        StringBuilder sb5 = new StringBuilder("#FF");
        for (int i5 = 0; i5 < strDrop.length(); i5++) {
            char cCharAt3 = strDrop.charAt(i5);
            for (int i6 = 0; i6 < 2; i6++) {
                sb5.append(cCharAt3);
            }
        }
        String string2 = sb5.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}

package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0c63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002920c63 {
    public static final Pattern LIZ;
    public static final Regex LIZIZ;
    public static final Pattern LIZJ;
    public static final Pattern LIZLLL;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("#([0-9a-fA-F]{3}|[0-9a-fA-F]{6}|[0-9a-fA-F]{8})", 0);
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
        LIZIZ = new Regex("(([\\d]+fr)|repeat\\(([\\d]+,[\\s]*[\\d]+fr)\\))([\\s]+|$)");
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("rgba\\(([\\d]+),[\\s]*([\\d]+),[\\s]*([\\d]+),[\\s]*((0?.)?[\\d]+)\\)", 0);
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(...)");
        LIZJ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linear-gradient\\((([\\w\\s]+),\\s*)?((");
        sb.append(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
        sb.append('|');
        sb.append(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2);
        sb.append("),)\\s*(");
        sb.append(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
        sb.append('|');
        sb.append(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2);
        sb.append(")\\)");
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb), 0);
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile3, "compile(...)");
        LIZLLL = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile3;
    }

    public static final boolean LIZ(View view) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || view.getAlpha() <= 0.0f || !view.getLocalVisibleRect(new Rect()) || !view.isShown() || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public static final String LIZJ(Integer num) {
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

    public static final String LIZIZ(String str) {
        String strDrop;
        Object objCreateFailure;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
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
                            objCreateFailure = LIZJ.matcher(strDrop);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.sha1.api.mo.ele1", "rgb1arg2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Double doubleOrNull = null;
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
                            } else {
                                numValueOf3 = null;
                            }
                            String strGroup4 = matcher.group(4);
                            if (strGroup4 != null) {
                                doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(strGroup4);
                            }
                            Double dValueOf = Double.valueOf(1.0d);
                            if (doubleOrNull == null) {
                                doubleOrNull = dValueOf;
                            }
                            double dDoubleValue = doubleOrNull.doubleValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(LIZJ(Integer.valueOf((int) StrictMath.floor(dDoubleValue * 255))));
                            sb.append(LIZJ(numValueOf));
                            sb.append(LIZJ(numValueOf2));
                            sb.append(LIZJ(numValueOf3));
                            return StringBuilderCache.release(sb);
                        }
                        "convert color failed! ".concat(str);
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

    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Integer LIZLLL(java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "safpargcol"
            java.lang.String r3 = "c.s.a.u.aw.bas2.sha1.api.mo.ele1"
            r2 = 0
            if (r7 == 0) goto Lc
            goto Le
        Lc:
            r1 = r2
            goto L1c
        Le:
            java.lang.String r0 = LIZIZ(r7)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto Lc
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)     // Catch: java.lang.Throwable -> L20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L20
        L1c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L20
            goto L2b
        L20:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L2b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L32
            r1 = r2
        L32:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L5b
            if (r8 != 0) goto L3a
            r1 = r2
            goto L42
        L3a:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r8)     // Catch: java.lang.Throwable -> L46
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L46
        L42:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L46
            goto L51
        L46:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L51:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L58
            r2 = r1
        L58:
            r1 = r2
            java.lang.Integer r1 = (java.lang.Integer) r1
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1002920c63.LIZLLL(java.lang.String, java.lang.String):java.lang.Integer");
    }
}

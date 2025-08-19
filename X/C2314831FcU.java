package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314831FcU {
    public static boolean LIZ;
    public static final Map<String, String> LIZIZ = new LinkedHashMap();

    public static String LIZ(ModelInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(info.getName());
        sb.append("_v");
        sb.append(info.getVersion());
        sb.append("_size");
        sb.append(info.getType());
        sb.append("_md5");
        sb.append((Object) C2314681FcF.LIZ(info));
        sb.append(".model");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String sourceStr) {
        Intrinsics.checkNotNullParameter(sourceStr, "sourceStr");
        if (!StringsKt__StringsKt.contains$default((CharSequence) sourceStr, (CharSequence) "md5", false, 2, (Object) null)) {
            return null;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) sourceStr, "md5", 0, false, 6, (Object) null) + 3;
        try {
            String strSubstring = sourceStr.substring(iIndexOf$default, iIndexOf$default + 32);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.ModelNameProcessor", "getMD5OfModel", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LIZLLL(String sourceStr) {
        Intrinsics.checkNotNullParameter(sourceStr, "sourceStr");
        if (LIZ) {
            Map<String, String> map = LIZIZ;
            String str = (String) ((LinkedHashMap) map).get(sourceStr);
            if (str != null && str.length() != 0) {
                return str;
            }
            String strLIZJ = LIZJ(sourceStr, "_v[0-9]+[\\._][0-9]+[\\._](size[0-9]+_md5[a-z0-9]+_)?(model|dat|bin|bytenn|zip)");
            map.put(sourceStr, strLIZJ);
            return strLIZJ;
        }
        return LIZJ(sourceStr, "_v[0-9]");
    }

    public static String LJFF(String sourceStr) {
        Intrinsics.checkNotNullParameter(sourceStr, "sourceStr");
        StringsKt__StringsKt.lastIndexOf$default((CharSequence) sourceStr, "/", 0, false, 6, (Object) null);
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) sourceStr, "_v", 0, false, 6, (Object) null);
        int iLIZ = C1007250cD2.LIZ(sourceStr, "\\.model|_model|\\.dat");
        if (iLastIndexOf$default > 0) {
            String strSubstring = sourceStr.substring(iLastIndexOf$default + 2, iLIZ);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        return "1.0";
    }

    public static int LJ(String sourceStr) throws NumberFormatException {
        int iLIZ;
        Intrinsics.checkNotNullParameter(sourceStr, "sourceStr");
        if (!StringsKt__StringsKt.contains$default((CharSequence) sourceStr, (CharSequence) "size", false, 2, (Object) null)) {
            return 0;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) sourceStr, "size", 0, false, 6, (Object) null);
        if (StringsKt__StringsKt.contains$default((CharSequence) sourceStr, (CharSequence) "md5", false, 2, (Object) null)) {
            iLIZ = C1007250cD2.LIZ(sourceStr, "_md5");
        } else {
            iLIZ = C1007250cD2.LIZ(sourceStr, "\\.model|_model|\\.dat");
        }
        int i = -1;
        if (iLastIndexOf$default >= iLIZ) {
            return -1;
        }
        String strSubstring = sourceStr.substring(iLastIndexOf$default + 4, iLIZ);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        try {
            i = Integer.parseInt(strSubstring);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.ModelNameProcessor", "getSizeOfModel", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static String LIZJ(String str, String str2) {
        boolean z;
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        int iLIZ = C1007250cD2.LIZ(str, str2);
        int i = iLastIndexOf$default + 1;
        Intrinsics.checkNotNullParameter(str, "str");
        if (!C1020003s3.LIZIZ(str) && i >= 0 && iLIZ >= 0 && i < iLIZ && i < str.length() && iLIZ <= str.length()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strSubstring = str.substring(i, iLIZ);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        int iLIZ2 = C1007250cD2.LIZ(str, "\\.model|_model|\\.dat");
        if (iLIZ2 > 0 && iLIZ2 > iLastIndexOf$default) {
            String strSubstring2 = str.substring(i, iLIZ2);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring2;
        }
        String strSubstring3 = str.substring(i, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring3;
    }
}

package com.bytedance.android.ad.sheo.utils;

import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class VersionUtil {
    public static final VersionUtil INSTANCE = new VersionUtil();

    public final boolean checkVersion(String string) throws NumberFormatException {
        int i;
        Intrinsics.checkNotNullParameter(string, "string");
        if (string.length() == 0) {
            return false;
        }
        String strSubstring = string.substring(0, 23);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "version", false, 2, (Object) null)) {
            SHLogger.INSTANCE.alogW("模板缺少version");
            return false;
        }
        String strSubstring2 = strSubstring.substring(StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, Constants.COLON_SEPARATOR, 0, false, 6, (Object) null) + 2, StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, Constants.COLON_SEPARATOR, 0, false, 6, (Object) null) + 5);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        int i2 = Integer.parseInt("2");
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdk main version is ");
        sb.append(i2);
        sHLogger.alogD(StringBuilderCache.release(sb));
        if (StringsKt__StringsJVMKt.startsWith$default(strSubstring2, "00", false, 2, null)) {
            String strSubstring3 = strSubstring2.substring(2, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            i = Integer.parseInt(strSubstring3);
        } else if (StringsKt__StringsJVMKt.startsWith$default(strSubstring2, "0", false, 2, null)) {
            String strSubstring4 = strSubstring2.substring(1, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
            i = Integer.parseInt(strSubstring4);
        } else {
            String strSubstring5 = strSubstring2.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
            i = Integer.parseInt(strSubstring5);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("template main version is ");
        sb2.append(i);
        sHLogger.alogD(StringBuilderCache.release(sb2));
        if (i == i2) {
            return true;
        }
        return false;
    }
}

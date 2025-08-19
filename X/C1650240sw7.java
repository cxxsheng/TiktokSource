package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650240sw7 {
    public static String LIZIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "https://p", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "~tplv-obj.image", false, 2, null)) {
            int iIndexOf$default = (StringsKt__StringsKt.indexOf$default((CharSequence) str, "-webcast.douyinpic.com/img/webcast/", 0, false, 6, (Object) null) + 35) - 8;
            int length = str.length() - 15;
            if (iIndexOf$default >= 0 && iIndexOf$default < length) {
                String strSubstring = str.substring(iIndexOf$default, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return null;
    }

    public static String LIZ(String str, String imageSuffix) {
        Intrinsics.checkNotNullParameter(imageSuffix, "imageSuffix");
        if (str != null && StringsKt__StringsJVMKt.endsWith$default(str, imageSuffix, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, str.length() - imageSuffix.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("~tplv-obj.webp");
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}

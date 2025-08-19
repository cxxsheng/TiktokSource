package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IEU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IEU {
    public final ArrayList<C0IEY> LIZ = new ArrayList<>();
    public final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[\\d{1,2}:\\d{1,2}([\\.:]\\d{1,3})?\\]");

    public static void LIZ(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\[(offset):[^\\]]+\\]").matcher(line);
        while (matcher.find()) {
            String strGroup = matcher.group();
            Intrinsics.checkNotNull(strGroup);
            String strSubstring = strGroup.substring(1, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Intrinsics.areEqual(strSubstring, "offset");
        }
    }

    public final String LIZJ(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        StringBuffer stringBuffer = new StringBuffer();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) line, new String[]{"]"}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            String strRelease = (String) listSplit$default.get(i);
            if (i == listSplit$default.size() - 1) {
                if (StringsKt__StringsJVMKt.endsWith$default(strRelease, "]", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(']');
                    strRelease = StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(']');
                strRelease = StringBuilderCache.release(sb2);
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(strRelease, "]", false, 2, null)) {
                if (this.LIZIZ.matcher(strRelease).find()) {
                    stringBuffer.append(strRelease);
                } else {
                    return "";
                }
            } else {
                stringBuffer.append(strRelease);
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IEU.LIZIZ(java.lang.String):void");
    }
}

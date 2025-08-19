package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.026t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5772026t {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (r3 != null) goto L27;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(android.net.Uri r10) {
        /*
            boolean r0 = r10.isHierarchical()
            if (r0 == 0) goto L37
            java.lang.String r0 = r10.toString()
            android.net.Uri r1 = android.net.Uri.parse(r0)
        Le:
            java.lang.String r0 = "finalUri"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r3 = r1.getHost()
            r9 = 0
            if (r3 == 0) goto L90
            java.lang.String r5 = r1.getEncodedAuthority()
            if (r5 == 0) goto L90
            r6 = 0
            r4 = 0
            r2 = 0
        L23:
            int r1 = r5.length()
            r0 = 1
            if (r4 >= r1) goto L39
            char r1 = r5.charAt(r4)
            r0 = 64
            if (r1 != r0) goto L34
            int r2 = r2 + 1
        L34:
            int r4 = r4 + 1
            goto L23
        L37:
            r1 = r10
            goto Le
        L39:
            if (r2 <= r0) goto L6a
            java.lang.String r4 = r10.getEncodedAuthority()
            if (r4 == 0) goto L8f
            r5 = 64
            r8 = 6
            r7 = r6
            int r3 = kotlin.text.StringsKt.lastIndexOf$default(r4, r5, r6, r7, r8, r9)
            int r0 = r4.length()
            int r2 = r0 + (-1)
        L4f:
            if (r2 < 0) goto L83
            char r1 = r4.charAt(r2)
            r0 = 58
            if (r0 != r1) goto L78
            int r0 = r3 + 1
            java.lang.String r1 = r4.substring(r0, r2)
            java.lang.String r0 = "(this as java.lang.Strin…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
        L64:
            java.lang.String r3 = android.net.Uri.decode(r1)
            if (r3 == 0) goto L8f
        L6a:
            r2 = 92
            r1 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r2, r6, r1, r9)
            if (r0 == 0) goto L77
            java.lang.String r3 = kotlin.text.StringsKt.substringBefore$default(r3, r2, r9, r1, r9)
        L77:
            return r3
        L78:
            r0 = 48
            if (r1 < r0) goto L83
            r0 = 57
            if (r1 > r0) goto L83
            int r2 = r2 + (-1)
            goto L4f
        L83:
            int r0 = r3 + 1
            java.lang.String r1 = r4.substring(r0)
            java.lang.String r0 = "(this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            goto L64
        L8f:
            return r9
        L90:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5772026t.LIZ(android.net.Uri):java.lang.String");
    }

    @JvmStatic
    public static final boolean LIZIZ(String str, List<String> list) {
        String strLIZ;
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(uri)");
        if (((!Intrinsics.areEqual(uri.getScheme(), "http")) && (!Intrinsics.areEqual(uri.getScheme(), "https"))) || (strLIZ = LIZ(uri)) == null || strLIZ.length() == 0) {
            return false;
        }
        for (String str2 : list) {
            if (str2.length() != 0) {
                if (!Intrinsics.areEqual(str2, strLIZ)) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, ".", false, 2, null)) {
                        String strSubstring = str2.substring(1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        if (Intrinsics.areEqual(strSubstring, strLIZ) || StringsKt__StringsJVMKt.endsWith$default(strLIZ, str2, false, 2, null)) {
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('.');
                        sb.append(str2);
                        if (StringsKt__StringsJVMKt.endsWith$default(strLIZ, StringBuilderCache.release(sb), false, 2, null)) {
                            return true;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }
}

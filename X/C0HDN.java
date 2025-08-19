package X;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HDN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) throws NoSuchAlgorithmException {
        String schemaOriStr = str;
        Intrinsics.checkNotNullParameter(schemaOriStr, "schemaOriStr");
        if (TextUtils.isEmpty(schemaOriStr)) {
            return "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) schemaOriStr, (CharSequence) "://", false, 2, (Object) null)) {
            String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) schemaOriStr, new String[]{"://"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length < 2) {
                return "";
            }
            schemaOriStr = strArr[1];
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = schemaOriStr.substring(0, 10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        sb.append("bytetimordance");
        String strSubstring2 = schemaOriStr.substring(10);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        String strMd5Hex = CharacterUtils.md5Hex(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(strMd5Hex)) {
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        Intrinsics.checkNotNull(strMd5Hex);
        String strSubstring3 = strMd5Hex.substring(2, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb2.append(strSubstring3);
        String strSubstring4 = strMd5Hex.substring(20, 23);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        sb2.append(strSubstring4);
        return StringBuilderCache.release(sb2);
    }
}

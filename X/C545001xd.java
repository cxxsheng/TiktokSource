package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C545001xd {
    public static Map LIZ(Uri uri) {
        String encodedQuery;
        String str;
        HashMap map = new HashMap();
        if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null && encodedQuery.length() != 0) {
            for (String str2 : (String[]) StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                StringBuilder sb = new StringBuilder();
                if (strArr.length == 2) {
                    str = strArr[0];
                    sb.append(strArr[1]);
                } else {
                    str = "";
                }
                if (strArr.length > 2) {
                    str = strArr[0];
                    int length = strArr.length;
                    for (int i = 1; i < length; i++) {
                        sb.append(strArr[i]);
                        sb.append("=");
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
        }
        return map;
    }
}

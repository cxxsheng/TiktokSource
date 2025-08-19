package X;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C545201xf {
    @JvmStatic
    public static final Map<String, String> LIZ(Uri uri) {
        String encodedQuery;
        String str;
        HashMap map = new HashMap();
        if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                StringBuilder sb = new StringBuilder();
                if (listSplit$default.size() > 1) {
                    str = (String) listSplit$default.get(0);
                    sb.append((String) listSplit$default.get(1));
                    if (listSplit$default.size() > 2) {
                        int size = listSplit$default.size();
                        for (int i = 2; i < size; i++) {
                            sb.append("=");
                            sb.append((String) listSplit$default.get(i));
                        }
                    }
                } else {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
        }
        return map;
    }
}

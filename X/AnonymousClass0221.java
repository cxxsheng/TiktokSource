package X;

import android.net.Uri;
import java.util.HashMap;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0221, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0221 {
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final HashMap<String, String> LIZIZ = new HashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        HashMap<String, String> map = LIZIZ;
        if (map.containsKey(str)) {
            return (String) map.get(str);
        }
        String queryParameter = Uri.parse(str).getQueryParameter("bundle");
        if (queryParameter == null) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        map.put(str, listSplit$default.get(0));
        return (String) listSplit$default.get(0);
    }
}

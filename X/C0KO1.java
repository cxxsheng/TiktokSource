package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KO1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KO1 {
    public static final Map<String, Map<String, Map<String, Aweme>>> LIZ = new LinkedHashMap();

    public static Map LIZ(String str, String str2) {
        Map<String, Map<String, Map<String, Aweme>>> map = LIZ;
        C20224513y4.LIZJ(map, str, new LinkedHashMap());
        Map map2 = (Map) ((LinkedHashMap) map).get(str);
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            str2 = "default";
        }
        if (map2 != null) {
            C20224513y4.LIZJ(map2, str2, new LinkedHashMap());
            return (Map) map2.get(str2);
        }
        return null;
    }
}

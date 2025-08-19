package X;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V1H {
    public static final List<C0VB7> LIZ = new ArrayList();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();

    public static String LIZ(String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        String str = (String) ((LinkedHashMap) LIZIZ).get(logId);
        if (str == null) {
            return "";
        }
        return str;
    }
}

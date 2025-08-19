package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.021j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5632021j {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String url) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
            try {
                queryParameter = Uri.parse(url).getQueryParameter("url");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.ann1.MapUtils", "getCompatUrl", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (queryParameter == null) {
                return "";
            }
            return queryParameter;
        }
        return url;
    }

    public static Map LIZIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                map2.put(entry.getKey(), value);
            }
        }
        return map2;
    }
}

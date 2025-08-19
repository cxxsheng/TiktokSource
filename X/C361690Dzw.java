package X;

import android.net.Uri;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361690Dzw {
    public static C0E05 LIZ(String str) {
        if (str == null) {
            return null;
        }
        return (C0E05) ((LinkedHashMap) C0E05.LJFF).get(str);
    }

    public static C0E05 LIZIZ(String sessionId, String yataBizCode, MonitorScenes fpsMonitorScenes, Uri uri) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(yataBizCode, "yataBizCode");
        Intrinsics.checkNotNullParameter(fpsMonitorScenes, "fpsMonitorScenes");
        Intrinsics.checkNotNullParameter(uri, "uri");
        C0E05 c0e05 = new C0E05(yataBizCode, fpsMonitorScenes, uri);
        C0E05.LJFF.put(sessionId, c0e05);
        return c0e05;
    }
}

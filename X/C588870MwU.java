package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588870MwU {
    public static C588860MwT LIZ(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async_inflate_native_view");
        sb.append('-');
        sb.append(sceneId);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, C588860MwT> map = C588860MwT.LIZJ;
        C588860MwT c588860MwT = (C588860MwT) ((LinkedHashMap) map).get(strRelease);
        if (c588860MwT != null) {
            return c588860MwT;
        }
        C588860MwT c588860MwT2 = new C588860MwT();
        map.put(strRelease, c588860MwT2);
        return c588860MwT2;
    }
}

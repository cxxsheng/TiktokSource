package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.093H, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C093H {
    public static final Map<String, C093O> LIZ = new LinkedHashMap();
    public static final C093O LIZIZ = new Object() { // from class: X.093O
        {
            new AtomicBoolean(false);
        }
    };

    public static C093O LIZ() {
        Map<String, C093O> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("related_video_page_monitor");
        C093O c093o = (C093O) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c093o == null) {
            return LIZIZ;
        }
        return c093o;
    }

    public static C093O LIZIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Map<String, C093O> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aid);
        sb.append("related_video_page_monitor");
        C093O c093o = (C093O) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c093o == null) {
            return LIZIZ;
        }
        return c093o;
    }
}

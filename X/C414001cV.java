package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.01cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C414001cV {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme, String str) {
        if (aweme == null || str == null) {
            return false;
        }
        Map<String, Boolean> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        sb.append(aid);
        sb.append(str);
        Boolean bool = (Boolean) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void LIZ(Aweme aweme, String str, boolean z) {
        if (aweme == null || str == null) {
            return;
        }
        Map<String, Boolean> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        sb.append(aid);
        sb.append(str);
        map.put(StringBuilderCache.release(sb), Boolean.valueOf(z));
    }
}

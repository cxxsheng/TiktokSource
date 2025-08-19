package X;

import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IO5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IO5 {
    public static final ConcurrentHashMap<String, NearbyOpenSubPageStruct> LIZ = new ConcurrentHashMap<>();

    public static String LIZ(NearbyOpenSubPageStruct subPageStruct) {
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        for (Map.Entry<String, NearbyOpenSubPageStruct> entry : LIZ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), subPageStruct)) {
                return entry.getKey();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nearby_subpage_");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        LIZ.put(strRelease, subPageStruct);
        return strRelease;
    }
}

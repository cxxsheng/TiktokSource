package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OED, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OED {
    public static final C0OED LIZ = new C0OED();
    public static Map<String, Object> LIZIZ = new LinkedHashMap();

    public final synchronized void LIZIZ() {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncAllWorldState:");
        sb.append(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", LIZIZ)));
        sb.append(' ');
        LogUtil.LIZ("WorldState", StringBuilderCache.release(sb));
        Map state = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("state", LIZIZ));
        Intrinsics.checkNotNullParameter(state, "state");
        C12QL.LIZ("syncAllWorldState", state, null);
    }

    public final synchronized void LIZ(Map<String, ? extends Object> map) {
        String str;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStateSync:");
        sb.append(map);
        LogUtil.LIZ("WorldState", StringBuilderCache.release(sb));
        if (map != null && !map.isEmpty()) {
            for (String str2 : map.keySet()) {
                if (!Intrinsics.areEqual(((LinkedHashMap) LIZIZ).get(str2), map.get(str2))) {
                    Map<String, Object> map2 = LIZIZ;
                    Object obj = map.get(str2);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
                    map2.put(str2, obj);
                }
                if (Intrinsics.areEqual(str2, "unity_state")) {
                    Object obj2 = map.get(str2);
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else {
                        str = null;
                    }
                    C12EG.LIZ(str);
                }
            }
            LIZIZ();
            return;
        }
        LogUtil.LIZ("WorldState", "params state not valid");
    }
}

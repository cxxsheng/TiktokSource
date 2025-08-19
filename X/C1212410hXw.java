package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1212410hXw {
    public final String LIZ;
    public final String LIZIZ;
    public Map<String, Object> LIZJ;

    public final String toString() {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("biz_tag", this.LIZ), TuplesKt.to("scene_tag", this.LIZIZ));
        mapMutableMapOf.putAll(this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommoditySearchFrescoCallerContext ");
        sb.append(mapMutableMapOf);
        return StringBuilderCache.release(sb);
    }

    public C1212410hXw(String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        this.LIZ = bizTag;
        this.LIZIZ = sceneTag;
        this.LIZJ = new LinkedHashMap();
    }
}

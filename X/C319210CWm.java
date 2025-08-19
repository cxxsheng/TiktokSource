package X;

import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319210CWm {
    public final Map<String, List<ResourceConfig>> LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319210CWm)) {
            return false;
        }
        C319210CWm c319210CWm = (C319210CWm) obj;
        return Intrinsics.areEqual(this.LIZ, c319210CWm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319210CWm.LIZIZ);
    }

    public final int hashCode() {
        Map<String, List<ResourceConfig>> map = this.LIZ;
        return ((map == null ? 0 : map.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForestPreloadConfig(forestSubRes=");
        sb.append(this.LIZ);
        sb.append(", preloadUrls=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C319210CWm(Map<String, ? extends List<ResourceConfig>> map, List<String> preloadUrls) {
        Intrinsics.checkNotNullParameter(preloadUrls, "preloadUrls");
        this.LIZ = map;
        this.LIZIZ = preloadUrls;
    }
}

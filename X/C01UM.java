package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.impl.route_out.components_config.SingleIntentComponentConfig;
import java.util.List;
import java.util.Map;

/* renamed from: X.01UM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01UM {
    public final Map<String, SingleIntentComponentConfig> LIZ;
    public final Map<String, List<String>> LIZIZ;

    public C01UM() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{intentActionComponentMap=");
        sb.append(this.LIZ);
        sb.append(", packageNameComponentMap=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01UM(Map<String, SingleIntentComponentConfig> map, Map<String, ? extends List<String>> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}

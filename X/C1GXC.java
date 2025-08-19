package X;

import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GXC, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXC {
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;

    public C1GXC(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        ContainerDataCache containerDataCache = ContainerDataCache.INSTANCE;
        this.LIZ = containerDataCache.ensureContainerBase(monitorId);
        this.LIZIZ = containerDataCache.ensureContainerInfo(monitorId);
    }

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.LIZIZ.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}

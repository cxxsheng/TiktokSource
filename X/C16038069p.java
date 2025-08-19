package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16038069p {
    public final Map<Class<InterfaceC16039069q<LayerContext>>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> LIZ;
    public final String LIZIZ;
    public final LayerContext LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<InterfaceC16039069q<LayerContext>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> LIZ(LayerDescriptor<LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.LIZ.isEmpty() || !(descriptor instanceof InterfaceC16039069q)) {
            return null;
        }
        InterfaceC16039069q interfaceC16039069q = (InterfaceC16039069q) descriptor;
        if (!interfaceC16039069q.LJI(this.LIZJ)) {
            return null;
        }
        for (Map.Entry<Class<InterfaceC16039069q<LayerContext>>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> entry : this.LIZ.entrySet()) {
            if (entry.getKey().isAssignableFrom(interfaceC16039069q.getClass())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(descriptor.LJIILLIIL(this.LIZJ));
                sb.append(" should be pending.");
                ALogger.i("Layer", StringBuilderCache.release(sb));
                return new Pair<>(interfaceC16039069q, entry.getValue());
            }
        }
        return null;
    }

    public C16038069p(C069J config, Map handlerMap) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(handlerMap, "handlerMap");
        this.LIZ = handlerMap;
        this.LIZIZ = "PendingFlagFilter";
        this.LIZJ = config.LIZIZ;
    }
}

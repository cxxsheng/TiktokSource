package X;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833800WgZ implements TimonSystem {
    public static final C833800WgZ LIZ = new C833800WgZ();
    public static volatile List<? extends TimonSystem> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ReadCalendarWrapperSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        while (true) {
            boolean z = true;
            for (TimonSystem timonSystem : LIZIZ) {
                if (!z || !timonSystem.preInvoke(entity)) {
                    z = false;
                }
            }
            return z;
        }
    }
}

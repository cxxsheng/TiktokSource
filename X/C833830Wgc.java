package X;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833830Wgc implements TimonSystem {
    public static final C833830Wgc LIZ = new C833830Wgc();
    public static volatile List<? extends TimonSystem> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new C1249370iVY(true, true, true, true, false, false));

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ContentObserverWrapperSystem";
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

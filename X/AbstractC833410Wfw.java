package X;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.0Wfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC833410Wfw implements TimonSystem {
    public static final Set<Integer> LIZ = SetsKt__SetsJVMKt.setOf(-100);

    public abstract Set<Integer> LIZ();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public boolean preInvoke(TimonEntity timonEntity) {
        return true;
    }
}

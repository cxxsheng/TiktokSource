package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06L2, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06L2 {
    public final LayerType LIZ;
    public final LayerIndex LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C06L2) {
            return CheckNpe.checkEqual(((C06L2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentManager$LayerKey:%s,%s", LIZ());
    }

    public C06L2(LayerType layerType, LayerIndex layerIndex) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        this.LIZ = layerType;
        this.LIZIZ = layerIndex;
    }
}

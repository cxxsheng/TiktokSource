package X;

import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06L1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06L1 {
    public final int LIZ;
    public final LayerIndex LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C06L1) {
            return CheckNpe.checkEqual(((C06L1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayoutManager$IdAndLayerIndexPair:%s,%s", LIZ());
    }

    public C06L1(int i, LayerIndex layerIndex) {
        Intrinsics.checkNotNullParameter(layerIndex, "layerIndex");
        this.LIZ = i;
        this.LIZIZ = layerIndex;
    }
}

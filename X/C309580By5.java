package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0By5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309580By5 {
    public final C1989507k2 LIZ;
    public final ILayerControl.ILayer LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C309580By5) {
            return CheckNpe.checkEqual(((C309580By5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractGuestLayerData:%s,%s", LIZ());
    }

    public C309580By5(C1989507k2 data, ILayerControl.ILayer layer) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.LIZ = data;
        this.LIZIZ = layer;
    }
}

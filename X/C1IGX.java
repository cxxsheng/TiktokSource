package X;

import com.bytedance.ies.nleimage.jni.Layer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGX, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGX {
    public final AbstractC1371610lgi LIZ;
    public final Layer LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1IGX) {
            return CheckNpe.checkEqual(((C1IGX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayerInfo:%s,%s,%s,%s", LIZ());
    }

    public C1IGX(AbstractC1371610lgi nleLayer, Layer nativeLayer, boolean z, int i) {
        Intrinsics.checkNotNullParameter(nleLayer, "nleLayer");
        Intrinsics.checkNotNullParameter(nativeLayer, "nativeLayer");
        this.LIZ = nleLayer;
        this.LIZIZ = nativeLayer;
        this.LIZJ = z;
        this.LIZLLL = i;
    }
}

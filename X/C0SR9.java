package X;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.OperationType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SR9, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SR9 {
    public final String LIZ;
    public final OperationType LIZIZ;
    public final Map<String, Object> LIZJ;

    public C0SR9() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SR9) {
            return CheckNpe.checkEqual(((C0SR9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OperationContext:%s,%s,%s", LIZ());
    }

    public C0SR9(String scene, OperationType type) {
        Map<String, Object> extraMap = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        this.LIZ = scene;
        this.LIZIZ = type;
        this.LIZJ = extraMap;
    }
}

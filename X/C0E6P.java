package X;

import com.bytedance.android.ec.yata.store.core.RenderTreeStruct;
import com.bytedance.android.ec.yata.store.core.StructType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0E6P, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6P {
    public final StructType LIZ;
    public final List<RenderTreeStruct> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E6P) {
            return CheckNpe.checkEqual(((C0E6P) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StructGroup:%s,%s", LIZ());
    }

    public C0E6P(StructType structType, List<RenderTreeStruct> list) {
        this.LIZ = structType;
        this.LIZIZ = list;
    }
}

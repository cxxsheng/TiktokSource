package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1631306Ke {
    public final List<Class<? extends C1528505rs>> LIZ;
    public final InterfaceC1631406Kf LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1631306Ke) {
            return CheckNpe.checkEqual(((C1631306Ke) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LayerEventDispatcher$EventPair:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1631306Ke(List<? extends Class<? extends C1528505rs>> list, InterfaceC1631406Kf resolver) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.LIZ = list;
        this.LIZIZ = resolver;
    }
}

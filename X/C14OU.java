package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14OU, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OU {
    public final Class<?> LIZ;
    public final List<Class<? extends InterfaceC383470Ety>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14OU) {
            return CheckNpe.checkEqual(((C14OU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LazyComponentInfo:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14OU(Class<?> componentClass, List<? extends Class<? extends InterfaceC383470Ety>> totalApiClassList) {
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        Intrinsics.checkNotNullParameter(totalApiClassList, "totalApiClassList");
        this.LIZ = componentClass;
        this.LIZIZ = totalApiClassList;
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14P0, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P0 {
    public final Class<? extends InterfaceC383470Ety> LIZ;
    public final List<Class<? extends InterfaceC383470Ety>> LIZIZ;
    public final List<Class<? extends InterfaceC383470Ety>> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14P0) {
            return CheckNpe.checkEqual(((C14P0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentApiInfo:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14P0(Class<? extends InterfaceC383470Ety> apiComponentClass, List<? extends Class<? extends InterfaceC383470Ety>> parentApiComponentClassList, List<? extends Class<? extends InterfaceC383470Ety>> totalTrackClassList) {
        Intrinsics.checkNotNullParameter(apiComponentClass, "apiComponentClass");
        Intrinsics.checkNotNullParameter(parentApiComponentClassList, "parentApiComponentClassList");
        Intrinsics.checkNotNullParameter(totalTrackClassList, "totalTrackClassList");
        this.LIZ = apiComponentClass;
        this.LIZIZ = parentApiComponentClassList;
        this.LIZJ = totalTrackClassList;
    }
}

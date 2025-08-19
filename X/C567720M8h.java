package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567720M8h {
    public final Class<? extends InterfaceC567750M8k> LIZ;
    public final List<Class<? extends InterfaceC567750M8k>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C567720M8h) {
            return CheckNpe.checkEqual(((C567720M8h) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupStrategyClazzWrapper:%s,%s", LIZ());
    }

    public C567720M8h(Class<? extends InterfaceC567750M8k> currentClazz, List<Class<? extends InterfaceC567750M8k>> clazzList) {
        Intrinsics.checkNotNullParameter(currentClazz, "currentClazz");
        Intrinsics.checkNotNullParameter(clazzList, "clazzList");
        this.LIZ = currentClazz;
        this.LIZIZ = clazzList;
    }
}

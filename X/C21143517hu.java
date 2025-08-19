package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21143517hu {
    public final String LIZ;
    public final String LIZIZ;
    public final C21075617St LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21143517hu) {
            return CheckNpe.checkEqual(((C21143517hu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SessionEvent:%s,%s,%s", LIZ());
    }

    public C21143517hu(String group, String name, C21075617St time) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(time, "time");
        this.LIZ = group;
        this.LIZIZ = name;
        this.LIZJ = time;
    }
}

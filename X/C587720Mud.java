package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587720Mud {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C587720Mud) {
            return CheckNpe.checkEqual(((C587720Mud) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallSaasPrefetchParams:%s,%s", LIZ());
    }

    public C587720Mud(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
        this.LIZIZ = true;
    }
}

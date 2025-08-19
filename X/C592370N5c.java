package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592370N5c {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C592370N5c) {
            return CheckNpe.checkEqual(((C592370N5c) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxCardGroupParams:%s,%s", LIZ());
    }

    public C592370N5c(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.LIZ = groupName;
        this.LIZIZ = true;
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTS {
    public final List<C0QTQ> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QTS) {
            return CheckNpe.checkEqual(((C0QTS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AcbAnnounceState:%s,%s", LIZ());
    }

    public C0QTS(List<C0QTQ> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = dataList;
        this.LIZIZ = z;
    }
}

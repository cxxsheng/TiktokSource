package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595080NFn {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C595080NFn) {
            return CheckNpe.checkEqual(((C595080NFn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallDeliveryParams:%s,%s", LIZ());
    }

    public C595080NFn(String process, String uuid) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = process;
        this.LIZIZ = uuid;
    }
}

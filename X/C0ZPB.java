package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPB, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPB {
    public final boolean LIZ;
    public final DataCenter LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZPB) {
            return CheckNpe.checkEqual(((C0ZPB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnpinContext:%s,%s", LIZ());
    }

    public C0ZPB(boolean z, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = z;
        this.LIZIZ = dataCenter;
    }
}

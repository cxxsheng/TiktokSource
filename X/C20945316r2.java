package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16r2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20945316r2 {
    public final int LIZ;
    public final ILinkerMessage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20945316r2) {
            return CheckNpe.checkEqual(((C20945316r2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PKLinkDataContext$ReceiveCancelEvent:%s,%s", LIZ());
    }

    public C20945316r2(int i, ILinkerMessage linkerMessage) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        this.LIZ = i;
        this.LIZIZ = linkerMessage;
    }
}

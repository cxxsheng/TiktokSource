package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21134617gT extends AbstractC21135017gX {
    public final String LIZ;

    @Override // X.AbstractC21135017gX
    public final String LIZ() {
        throw new UnsupportedOperationException();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Operation$RegisterService:%s", this.LIZ);
    }

    public C21134617gT(String interfaceId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        this.LIZ = interfaceId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21134617gT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21134617gT) obj).LIZ}, new Object[]{this.LIZ});
    }
}

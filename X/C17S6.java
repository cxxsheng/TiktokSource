package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17S6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17S6 extends C17SA implements C17SD {
    public final C17SF LIZ;

    @Override // X.C17SD
    public final C17SF LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPacketViewModel$ViewState$Available:%s", this.LIZ);
    }

    public C17S6(C17SF packet) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        this.LIZ = packet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17S6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C17S6) obj).LIZ}, new Object[]{this.LIZ});
    }
}

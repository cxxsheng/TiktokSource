package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BF4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BF4 implements InterfaceC534800KrT {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdatePhotosPlayablePosEvent:%s", this.LIZ);
    }

    public C1BF4(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BF4)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1BF4) obj).LIZ}, new Object[]{this.LIZ});
    }
}

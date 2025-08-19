package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384370EvQ {
    public final String LIZ;

    public C384370EvQ() {
        this("REFRESH_AUTO");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshInfo:%s", this.LIZ);
    }

    public C384370EvQ(String refreshMethod) {
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        this.LIZ = refreshMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384370EvQ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C384370EvQ) obj).LIZ}, new Object[]{this.LIZ});
    }
}

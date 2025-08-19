package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340250DFk {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseProductFeedPageEvent:%s", this.LIZ);
    }

    public C340250DFk(String closeMethod) {
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        this.LIZ = closeMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C340250DFk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C340250DFk) obj).LIZ}, new Object[]{this.LIZ});
    }
}

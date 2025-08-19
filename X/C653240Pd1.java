package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pd1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653240Pd1 {
    public final AbstractC653280Pd5 LIZ;

    public static C653240Pd1 LIZ(AbstractC653280Pd5 pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        return new C653240Pd1(pageState);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PracticeSongPageUIState:%s", this.LIZ);
    }

    public C653240Pd1(AbstractC653280Pd5 pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        this.LIZ = pageState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653240Pd1)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C653240Pd1) obj).LIZ}, new Object[]{this.LIZ});
    }
}

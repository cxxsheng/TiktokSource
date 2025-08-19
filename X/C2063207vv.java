package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2063207vv extends AbstractC2063307vw {
    public final Throwable LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecUserResponseState$Error:%s", this.LIZ);
    }

    public C2063207vv(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.LIZ = t2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2063207vv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2063207vv) obj).LIZ}, new Object[]{this.LIZ});
    }
}

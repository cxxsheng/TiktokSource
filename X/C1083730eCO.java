package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eCO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083730eCO {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeShareSuccessEvent:%s", this.LIZ);
    }

    public C1083730eCO(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1083730eCO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1083730eCO) obj).LIZ}, new Object[]{this.LIZ});
    }
}

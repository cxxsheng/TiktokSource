package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPN {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2FullPageClickEvent:%s", this.LIZ);
    }

    public C0UPN(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UPN)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0UPN) obj).LIZ}, new Object[]{this.LIZ});
    }
}

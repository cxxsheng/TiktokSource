package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ujl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784820Ujl {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnDrawStartParams:%s", this.LIZ);
    }

    public C784820Ujl(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784820Ujl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C784820Ujl) obj).LIZ}, new Object[]{this.LIZ});
    }
}

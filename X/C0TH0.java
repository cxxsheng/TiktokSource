package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TH0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TH0 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RetryEvent:%s", this.LIZ);
    }

    public C0TH0(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        this.LIZ = publishId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TH0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0TH0) obj).LIZ}, new Object[]{this.LIZ});
    }
}

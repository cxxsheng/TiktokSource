package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ph2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525570ph2 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForestSessionId:%s", this.LIZ);
    }

    public C1525570ph2(String forestSessionId) {
        Intrinsics.checkNotNullParameter(forestSessionId, "forestSessionId");
        this.LIZ = forestSessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1525570ph2)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1525570ph2) obj).LIZ}, new Object[]{this.LIZ});
    }
}

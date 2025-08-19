package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L1R, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L1R {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LongImageRenderData:%s", this.LIZ);
    }

    public C0L1R(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L1R)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0L1R) obj).LIZ}, new Object[]{this.LIZ});
    }
}

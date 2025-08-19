package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376470loY extends AbstractC1376480loZ {
    public final C1993807kj LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceAipResult$Success:%s", this.LIZ);
    }

    public C1376470loY(C1993807kj resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.LIZ = resource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376470loY)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1376470loY) obj).LIZ}, new Object[]{this.LIZ});
    }
}

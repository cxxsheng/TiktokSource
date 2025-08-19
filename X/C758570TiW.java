package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758570TiW extends AbstractC758630Tic {
    public final Map<String, C758240Thz> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverPrefetchData:%s", this.LIZ);
    }

    public C758570TiW(Map<String, C758240Thz> packCovers) {
        Intrinsics.checkNotNullParameter(packCovers, "packCovers");
        this.LIZ = packCovers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C758570TiW)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C758570TiW) obj).LIZ}, new Object[]{this.LIZ});
    }
}

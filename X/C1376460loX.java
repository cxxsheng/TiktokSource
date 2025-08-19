package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.exception.AigcException;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376460loX extends AbstractC1376480loZ {
    public final AigcException LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEnhanceAipResult$Error:%s", this.LIZ);
    }

    public C1376460loX(AigcException throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZ = throwable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376460loX)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1376460loX) obj).LIZ}, new Object[]{this.LIZ});
    }
}

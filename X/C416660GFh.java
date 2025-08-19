package X;

import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416660GFh {
    public final boolean LIZ;
    public final LocalAigcProcessResponse LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C416660GFh) {
            return CheckNpe.checkEqual(((C416660GFh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcUpdateTaskInfoInput:%s,%s", LIZ());
    }

    public C416660GFh(boolean z, LocalAigcProcessResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = z;
        this.LIZIZ = result;
    }
}

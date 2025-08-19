package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470740IRh {
    public final int LIZ;
    public final C19948512ue LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470740IRh) {
            return CheckNpe.checkEqual(((C470740IRh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DelayRunBody:%s,%s,%s", LIZ());
    }

    public C470740IRh(int i, C19948512ue params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = i;
        this.LIZIZ = params;
        this.LIZJ = 0L;
    }
}

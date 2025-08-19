package X;

import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972650bJE {
    public long LIZ;
    public int LIZIZ;
    public SsResponse<?> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C972650bJE) {
            return CheckNpe.checkEqual(((C972650bJE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoryCache$CacheRecord:%s,%s", LIZ());
    }

    public C972650bJE(int i, SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZIZ = i;
        this.LIZJ = response;
        this.LIZ = System.currentTimeMillis() + this.LIZIZ;
    }
}

package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786480UmR {
    public final String LIZ;
    public final CountDownLatch LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786480UmR) {
            return CheckNpe.checkEqual(((C786480UmR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HunterLatchData:%s,%s,%s", LIZ());
    }

    public C786480UmR(CountDownLatch latch) {
        Intrinsics.checkNotNullParameter(latch, "latch");
        this.LIZ = "template_bundle_decode";
        this.LIZIZ = latch;
        this.LIZJ = 60000L;
    }
}

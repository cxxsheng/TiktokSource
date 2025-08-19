package X;

import android.os.SystemClock;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5O, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5O {
    public final long LIZ;
    public final long LIZIZ;

    public C0T5O() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T5O) {
            return CheckNpe.checkEqual(((C0T5O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HappenTime:%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public /* synthetic */ C0T5O(int i) {
        this(System.currentTimeMillis(), SystemClock.uptimeMillis());
    }

    public final C0T5O LIZJ(C0T5O beforeTime) {
        Intrinsics.checkNotNullParameter(beforeTime, "beforeTime");
        return new C0T5O(this.LIZ - beforeTime.LIZ, this.LIZIZ - beforeTime.LIZIZ);
    }

    public C0T5O(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}

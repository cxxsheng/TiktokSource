package X;

import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502800Jgx {
    public final Callback LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C502800Jgx) {
            return CheckNpe.checkEqual(((C502800Jgx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CallbackServiceImpl$CallbackInfo:%s,%s", LIZ());
    }

    public C502800Jgx(Callback callback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = jCurrentTimeMillis;
    }
}

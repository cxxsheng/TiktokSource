package X;

import com.bytedance.ies.android.loki_base.dev.model.Level;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5739025m {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Level LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5739025m) {
            return CheckNpe.checkEqual(((C5739025m) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C5739025m(long j, String threadName, String tag, Level level, String msg) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = j;
        this.LIZIZ = threadName;
        this.LIZJ = tag;
        this.LIZLLL = level;
        this.LJ = msg;
    }
}

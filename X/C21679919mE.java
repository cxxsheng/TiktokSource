package X;

import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.original.DatabasePool;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21679919mE {
    public final DatabasePool LIZ;
    public final PriorityCallback LIZIZ;
    public final InterfaceC21679819mD LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21679919mE) {
            return CheckNpe.checkEqual(((C21679919mE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Model$PriorityContext:%s,%s,%s,%s,%s", LIZ());
    }

    public C21679919mE(DatabasePool databasePool, PriorityCallback callback, InterfaceC21679819mD logger, String defaultReportHost, String defaultReportPath) {
        Intrinsics.checkNotNullParameter(databasePool, "databasePool");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(defaultReportHost, "defaultReportHost");
        Intrinsics.checkNotNullParameter(defaultReportPath, "defaultReportPath");
        this.LIZ = databasePool;
        this.LIZIZ = callback;
        this.LIZJ = logger;
        this.LIZLLL = defaultReportHost;
        this.LJ = defaultReportPath;
    }
}

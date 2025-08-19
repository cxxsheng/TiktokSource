package X;

import com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.log.Level;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868610ycK {
    public IModulesCollectorService LIZ;
    public boolean LIZIZ;

    public final IModulesCollectorService LIZ() {
        IModulesCollectorService iModulesCollectorService = this.LIZ;
        if (iModulesCollectorService == null) {
            iModulesCollectorService = (IModulesCollectorService) ServiceManager.get().getServiceForReal(IModulesCollectorService.class);
        }
        this.LIZ = iModulesCollectorService;
        return iModulesCollectorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ycL] */
    public final void LIZIZ(final long j, final Level level, final String tag, final String msg, final String threadName, final String threadId) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        IModulesCollectorService iModulesCollectorServiceLIZ = LIZ();
        if (iModulesCollectorServiceLIZ != 0) {
            iModulesCollectorServiceLIZ.LIZ(new Object(j, level, threadName, threadId, tag, msg) { // from class: X.0ycL
                public final long LIZ;
                public final String LIZIZ;
                public final String LIZJ;
                public final String LIZLLL;
                public final Level LJ;
                public final String LJFF;

                public final Object[] LIZ() {
                    return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C1868620ycL) {
                        return CheckNpe.checkEqual(((C1868620ycL) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("LogInfo:%s,%s,%s,%s,%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(threadName, "threadName");
                    Intrinsics.checkNotNullParameter(threadId, "threadId");
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(level, "level");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    this.LIZ = j;
                    this.LIZIZ = threadName;
                    this.LIZJ = threadId;
                    this.LIZLLL = tag;
                    this.LJ = level;
                    this.LJFF = msg;
                }
            });
        }
    }
}

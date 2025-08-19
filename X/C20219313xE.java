package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20219313xE {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20219313xE) {
            return CheckNpe.checkEqual(((C20219313xE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MonitorCache$Item:%s,%s,%s,%s", LIZ());
    }

    public C20219313xE(String aid, long j, String requestId) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = aid;
        this.LIZIZ = requestId;
        this.LIZJ = false;
        this.LIZLLL = j;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973590bKk<ReqParams> {
    public final C973600bKl LIZ;
    public final boolean LIZIZ;
    public final ReqParams LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973590bKk)) {
            return false;
        }
        C973590bKk c973590bKk = (C973590bKk) obj;
        return Intrinsics.areEqual(this.LIZ, c973590bKk.LIZ) && this.LIZIZ == c973590bKk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c973590bKk.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        ReqParams reqparams = this.LIZJ;
        return iHashCode + (reqparams == null ? 0 : reqparams.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshParams(event=");
        sb.append(this.LIZ);
        sb.append(", isLoadMore=");
        sb.append(this.LIZIZ);
        sb.append(", reqParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973590bKk(C973600bKl event, boolean z, ReqParams reqparams) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = z;
        this.LIZJ = reqparams;
    }
}

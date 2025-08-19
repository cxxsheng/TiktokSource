package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.mob.copytask.infiniclipscopytask.CopyTaskResCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752110TVm {
    public final CopyTaskResCode LIZ;
    public final Exception LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C752110TVm)) {
            return false;
        }
        C752110TVm c752110TVm = (C752110TVm) obj;
        return this.LIZ == c752110TVm.LIZ && Intrinsics.areEqual(this.LIZIZ, c752110TVm.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Exception exc = this.LIZIZ;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopyTaskRes(resCode=");
        sb.append(this.LIZ);
        sb.append(", e=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C752110TVm(CopyTaskResCode resCode, Exception exc) {
        Intrinsics.checkNotNullParameter(resCode, "resCode");
        this.LIZ = resCode;
        this.LIZIZ = exc;
    }
}

package X;

import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912690ZkW extends AbstractC912750Zkc {
    public final ServiceError LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C912690ZkW)) {
            return false;
        }
        C912690ZkW c912690ZkW = (C912690ZkW) obj;
        return this.LIZ == c912690ZkW.LIZ && Intrinsics.areEqual(this.LIZIZ, c912690ZkW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c912690ZkW.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Throwable th = this.LIZJ;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failure(error=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", throwable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C912690ZkW(ServiceError error, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = error;
        this.LIZIZ = message;
        this.LIZJ = th;
    }
}

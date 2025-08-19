package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.miniluna.base.exitreason.ExitReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19908312oA {
    public final ExitReason LIZ;
    public final MiniLunaPlayParams LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19908312oA() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19908312oA)) {
            return false;
        }
        C19908312oA c19908312oA = (C19908312oA) obj;
        return Intrinsics.areEqual(this.LIZ, c19908312oA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19908312oA.LIZIZ);
    }

    public final int hashCode() {
        ExitReason exitReason = this.LIZ;
        int iHashCode = (exitReason == null ? 0 : exitReason.hashCode()) * 31;
        MiniLunaPlayParams miniLunaPlayParams = this.LIZIZ;
        return iHashCode + (miniLunaPlayParams != null ? miniLunaPlayParams.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaExitInfo(exitReason=");
        sb.append(this.LIZ);
        sb.append(", playParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19908312oA(ExitReason exitReason, MiniLunaPlayParams miniLunaPlayParams) {
        this.LIZ = exitReason;
        this.LIZIZ = miniLunaPlayParams;
    }

    public /* synthetic */ C19908312oA(ExitReason exitReason, MiniLunaPlayParams miniLunaPlayParams, int i) {
        this((i & 1) != 0 ? null : exitReason, (i & 2) != 0 ? null : miniLunaPlayParams);
    }
}

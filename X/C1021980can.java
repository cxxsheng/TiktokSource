package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0can, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021980can {
    public final AbstractC1007290cD6 LIZ;
    public final int LIZIZ;
    public final MsgReachHandler.MsgReachNextSignal LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021980can)) {
            return false;
        }
        C1021980can c1021980can = (C1021980can) obj;
        return Intrinsics.areEqual(this.LIZ, c1021980can.LIZ) && this.LIZIZ == c1021980can.LIZIZ && this.LIZJ == c1021980can.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1021980can.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckFailReason(failReason=");
        sb.append(this.LIZ);
        sb.append(", blockType=");
        sb.append(this.LIZIZ);
        sb.append(", signal=");
        sb.append(this.LIZJ);
        sb.append(", desc=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1021980can(AbstractC1007290cD6 failReason, int i, MsgReachHandler.MsgReachNextSignal signal, String str) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.LIZ = failReason;
        this.LIZIZ = i;
        this.LIZJ = signal;
        this.LIZLLL = str;
    }
}

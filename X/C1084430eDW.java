package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.forward.share.DisableReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eDW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084430eDW {
    public final boolean LIZ;
    public final DisableReason LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1084430eDW)) {
            return false;
        }
        C1084430eDW c1084430eDW = (C1084430eDW) obj;
        return this.LIZ == c1084430eDW.LIZ && this.LIZIZ == c1084430eDW.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1084430eDW.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareToDailyEnableResult(enable=");
        sb.append(this.LIZ);
        sb.append(", disableReason=");
        sb.append(this.LIZIZ);
        sb.append(", logDetail=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1084430eDW(boolean z, DisableReason disableReason, String str) {
        Intrinsics.checkNotNullParameter(disableReason, "disableReason");
        this.LIZ = z;
        this.LIZIZ = disableReason;
        this.LIZJ = str;
    }

    public /* synthetic */ C1084430eDW(boolean z, DisableReason disableReason, String str, int i) {
        this(z, (i & 2) != 0 ? DisableReason.DEFAULT : disableReason, (i & 4) != 0 ? null : str);
    }
}

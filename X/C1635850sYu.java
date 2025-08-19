package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635850sYu {
    public C1635840sYt LIZ;
    public C1635840sYt LIZIZ;

    public C1635850sYu() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1635850sYu)) {
            return false;
        }
        C1635850sYu c1635850sYu = (C1635850sYu) obj;
        return Intrinsics.areEqual(this.LIZ, c1635850sYu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1635850sYu.LIZIZ);
    }

    public final int hashCode() {
        C1635840sYt c1635840sYt = this.LIZ;
        int iHashCode = (c1635840sYt == null ? 0 : c1635840sYt.hashCode()) * 31;
        C1635840sYt c1635840sYt2 = this.LIZIZ;
        return iHashCode + (c1635840sYt2 != null ? c1635840sYt2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftSendInfo(sendDetailForFirstScreen=");
        sb.append(this.LIZ);
        sb.append(", sendDetail=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1635850sYu(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}

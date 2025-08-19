package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2079207yV {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2079207yV)) {
            return false;
        }
        C2079207yV c2079207yV = (C2079207yV) obj;
        return Intrinsics.areEqual(this.LIZ, c2079207yV.LIZ) && this.LIZIZ == c2079207yV.LIZIZ && this.LIZJ == c2079207yV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2079207yV.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedBottomGenericButtonUpdateEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", btnIndex=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", hideBtn=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2079207yV(int i, Boolean bool, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = 0;
        this.LIZJ = i;
        this.LIZLLL = bool;
    }
}

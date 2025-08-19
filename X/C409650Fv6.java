package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409650Fv6 {
    public final Pair<String, Boolean> LIZ;
    public final Pair<String, Boolean> LIZIZ;
    public final Pair<String, Boolean> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409650Fv6)) {
            return false;
        }
        C409650Fv6 c409650Fv6 = (C409650Fv6) obj;
        return Intrinsics.areEqual(this.LIZ, c409650Fv6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409650Fv6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409650Fv6.LIZJ);
    }

    public final int hashCode() {
        Pair<String, Boolean> pair = this.LIZ;
        int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
        Pair<String, Boolean> pair2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        Pair<String, Boolean> pair3 = this.LIZJ;
        return iHashCode2 + (pair3 != null ? pair3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProtoExposureItem(callbackJSFunction=");
        sb.append(this.LIZ);
        sb.append(", threshold=");
        sb.append(this.LIZIZ);
        sb.append(", disable=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409650Fv6(Pair<String, Boolean> pair, Pair<String, Boolean> pair2, Pair<String, Boolean> pair3) {
        this.LIZ = pair;
        this.LIZIZ = pair2;
        this.LIZJ = pair3;
    }
}

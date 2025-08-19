package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122108Cy {
    public final Pair<String, Boolean> LIZ;
    public final Pair<String, Boolean> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2122108Cy)) {
            return false;
        }
        C2122108Cy c2122108Cy = (C2122108Cy) obj;
        return Intrinsics.areEqual(this.LIZ, c2122108Cy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2122108Cy.LIZIZ);
    }

    public final int hashCode() {
        Pair<String, Boolean> pair = this.LIZ;
        int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
        Pair<String, Boolean> pair2 = this.LIZIZ;
        return iHashCode + (pair2 != null ? pair2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProtoDisExposureItem(callbackJSFunction=");
        sb.append(this.LIZ);
        sb.append(", disable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2122108Cy(Pair<String, Boolean> pair, Pair<String, Boolean> pair2) {
        this.LIZ = pair;
        this.LIZIZ = pair2;
    }
}

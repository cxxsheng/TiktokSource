package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984020bbZ {
    public final int LIZ;
    public final String LIZIZ;
    public final C994410bsK LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C984020bbZ)) {
            return false;
        }
        C984020bbZ c984020bbZ = (C984020bbZ) obj;
        return this.LIZ == c984020bbZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c984020bbZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c984020bbZ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C994410bsK c994410bsK = this.LIZJ;
        return iHashCode + (c994410bsK == null ? 0 : c994410bsK.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowPopViewEvent(cardType=");
        sb.append(this.LIZ);
        sb.append(", showName=");
        sb.append(this.LIZIZ);
        sb.append(", popViewParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C984020bbZ(int i, String showName, C994410bsK c994410bsK) {
        Intrinsics.checkNotNullParameter(showName, "showName");
        this.LIZ = i;
        this.LIZIZ = showName;
        this.LIZJ = c994410bsK;
    }
}

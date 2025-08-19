package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134810fWm {
    public final int LIZ;
    public final C1135710fYE LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134810fWm)) {
            return false;
        }
        C1134810fWm c1134810fWm = (C1134810fWm) obj;
        return this.LIZ == c1134810fWm.LIZ && Intrinsics.areEqual(this.LIZIZ, c1134810fWm.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1135710fYE c1135710fYE = this.LIZIZ;
        return i + (c1135710fYE == null ? 0 : c1135710fYE.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantAnimationData(viewType=");
        sb.append(this.LIZ);
        sb.append(", animationData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1134810fWm(int i, C1135710fYE c1135710fYE) {
        this.LIZ = i;
        this.LIZIZ = c1135710fYE;
    }
}

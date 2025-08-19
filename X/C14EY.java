package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14EY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EY {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Float LIZLLL;
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14EY)) {
            return false;
        }
        C14EY c14ey = (C14EY) obj;
        return Intrinsics.areEqual(this.LIZ, c14ey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14ey.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14ey.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c14ey.LIZLLL) && Intrinsics.areEqual(this.LJ, c14ey.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Float f = this.LIZLLL;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabGuideButtonBaseInfo(componentId=");
        sb.append(this.LIZ);
        sb.append(", targetTabId=");
        sb.append(this.LIZIZ);
        sb.append(", clientExtra=");
        sb.append(this.LIZJ);
        sb.append(", btnCtr=");
        sb.append(this.LIZLLL);
        sb.append(", playPctEvent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14EY(String componentId, String targetTabId, String clientExtra, Float f) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(targetTabId, "targetTabId");
        Intrinsics.checkNotNullParameter(clientExtra, "clientExtra");
        this.LIZ = componentId;
        this.LIZIZ = targetTabId;
        this.LIZJ = clientExtra;
        this.LIZLLL = f;
        this.LJ = null;
    }
}

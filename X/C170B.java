package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.170B, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C170B {
    public final String LIZ;
    public final C170M LIZIZ;
    public final IRegion LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C170B)) {
            return false;
        }
        C170B c170b = (C170B) obj;
        return Intrinsics.areEqual(this.LIZ, c170b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c170b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c170b.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IRegion iRegion = this.LIZJ;
        return iHashCode + (iRegion == null ? 0 : iRegion.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiWrap(linkerID=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", rtcRegion=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C170B(String linkerID, C170M position, IRegion iRegion) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = linkerID;
        this.LIZIZ = position;
        this.LIZJ = iRegion;
    }
}

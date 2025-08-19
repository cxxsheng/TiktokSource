package X;

import android.view.View;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588980rLJ {
    public final long LIZ;
    public final View LIZIZ;
    public final DataCenter LIZJ;
    public final C1588990rLK LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1588980rLJ)) {
            return false;
        }
        C1588980rLJ c1588980rLJ = (C1588980rLJ) obj;
        return this.LIZ == c1588980rLJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1588980rLJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1588980rLJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1588980rLJ.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C1588990rLK c1588990rLK = this.LIZLLL;
        return iHashCode + (c1588990rLK == null ? 0 : c1588990rLK.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinContext(duration=");
        sb.append(this.LIZ);
        sb.append(", view=");
        sb.append(this.LIZIZ);
        sb.append(", dataCenter=");
        sb.append(this.LIZJ);
        sb.append(", textConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1588980rLJ(long j, View view, DataCenter dataCenter, C1588990rLK c1588990rLK) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = j;
        this.LIZIZ = view;
        this.LIZJ = dataCenter;
        this.LIZLLL = c1588990rLK;
    }
}

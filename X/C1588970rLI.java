package X;

import android.view.View;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588970rLI {
    public final AbstractC1587520rIx<?> LIZ;
    public final View LIZIZ;
    public final DataCenter LIZJ;
    public final C1588990rLK LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1588970rLI)) {
            return false;
        }
        C1588970rLI c1588970rLI = (C1588970rLI) obj;
        return Intrinsics.areEqual(this.LIZ, c1588970rLI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1588970rLI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1588970rLI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1588970rLI.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C1588990rLK c1588990rLK = this.LIZLLL;
        return iHashCode + (c1588990rLK == null ? 0 : c1588990rLK.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatePinContext(message=");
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

    public C1588970rLI(AbstractC1587520rIx<?> message, View view, DataCenter dataCenter, C1588990rLK c1588990rLK) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = message;
        this.LIZIZ = view;
        this.LIZJ = dataCenter;
        this.LIZLLL = c1588990rLK;
    }
}

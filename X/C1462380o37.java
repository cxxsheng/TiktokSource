package X;

import android.content.Context;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462380o37 extends C1462420o3B {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final C078V LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1462380o37)) {
            return false;
        }
        C1462380o37 c1462380o37 = (C1462380o37) obj;
        return Intrinsics.areEqual(this.LIZ, c1462380o37.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1462380o37.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1462380o37.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C078V c078v = this.LIZJ;
        return iHashCode + (c078v == null ? 0 : c078v.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeaturePanelBehaviorExtra(context=");
        sb.append(this.LIZ);
        sb.append(", dataCenter=");
        sb.append(this.LIZIZ);
        sb.append(", toolbarManager=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1462380o37(Context context, DataCenter dataCenter, C06RT c06rt) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = c06rt;
    }
}

package X;

import android.view.View;
import com.bytedance.android.live.broadcast.dialog.PreviewToolbarButton;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nWZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442200nWZ {
    public final PreviewToolbarButton LIZ;
    public final C1442210nWa LIZIZ;
    public final Function1<View, Unit> LIZJ;
    public final boolean LIZLLL;

    public C1442200nWZ() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1442200nWZ)) {
            return false;
        }
        C1442200nWZ c1442200nWZ = (C1442200nWZ) obj;
        return this.LIZ == c1442200nWZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1442200nWZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1442200nWZ.LIZJ) && this.LIZLLL == c1442200nWZ.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Function1<View, Unit> function1 = this.LIZJ;
        return ((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewToolbarDialogItemData(itemInfo=");
        sb.append(this.LIZ);
        sb.append(", itemConfig=");
        sb.append(this.LIZIZ);
        sb.append(", onClick=");
        sb.append(this.LIZJ);
        sb.append(", clickEnable=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1442200nWZ(PreviewToolbarButton itemInfo, C1442210nWa c1442210nWa, Function1 function1, boolean z, int i) {
        C1442210nWa itemConfig = c1442210nWa;
        itemConfig = (i & 2) != 0 ? new C1442210nWa(0, 0, null, null, 31) : itemConfig;
        function1 = (i & 4) != 0 ? null : function1;
        z = (i & 8) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
        Intrinsics.checkNotNullParameter(itemConfig, "itemConfig");
        this.LIZ = itemInfo;
        this.LIZIZ = itemConfig;
        this.LIZJ = function1;
        this.LIZLLL = z;
    }
}

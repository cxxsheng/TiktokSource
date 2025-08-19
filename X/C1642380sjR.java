package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642380sjR {
    public final View LIZ;
    public final FrameLayout.LayoutParams LIZIZ;
    public final InterfaceC1642410sjU LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1642380sjR)) {
            return false;
        }
        C1642380sjR c1642380sjR = (C1642380sjR) obj;
        return Intrinsics.areEqual(this.LIZ, c1642380sjR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1642380sjR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1642380sjR.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC1642410sjU interfaceC1642410sjU = this.LIZJ;
        return iHashCode + (interfaceC1642410sjU == null ? 0 : interfaceC1642410sjU.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelTopView(view=");
        sb.append(this.LIZ);
        sb.append(", layoutParams=");
        sb.append(this.LIZIZ);
        sb.append(", callback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1642380sjR(View view, FrameLayout.LayoutParams layoutParams, InterfaceC1642410sjU interfaceC1642410sjU) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.LIZ = view;
        this.LIZIZ = layoutParams;
        this.LIZJ = interfaceC1642410sjU;
    }
}

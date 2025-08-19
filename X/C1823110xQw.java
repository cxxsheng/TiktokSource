package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.xr.business.effect.panel.view.XRStickerFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823110xQw extends C1825310xUU {
    public C1818740xJt LIZ;
    public C1818730xJs LIZIZ;

    static {
        new Object() { // from class: X.0xKH
        };
    }

    @Override // X.C1825310xUU, X.InterfaceC1825340xUX
    public final InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        C1818960xKF c1818960xKF = XRStickerFragment.G;
        C1818730xJs c1818730xJs = this.LIZIZ;
        c1818960xKF.getClass();
        XRStickerFragment xRStickerFragment = new XRStickerFragment();
        xRStickerFragment.setData(i, requiredDependency, optionalDependency, viewPool);
        xRStickerFragment.D = c1818730xJs;
        C1818740xJt c1818740xJt = this.LIZ;
        if (c1818740xJt != null) {
            xRStickerFragment.C = c1818740xJt;
            xRStickerFragment.z = c1818740xJt.LIZIZ;
        }
        return xRStickerFragment;
    }
}

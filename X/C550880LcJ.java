package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0LcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550880LcJ extends AbstractC561820Ltx {
    public boolean LIZLLL;

    @Override // X.InterfaceC2263141DbJ
    public final void init() {
        this.LIZLLL = true;
    }

    @Override // X.InterfaceC2263141DbJ
    public final boolean isInited() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2263141DbJ
    public final DmtStatusView LIZ() {
        InterfaceC561830Lty interfaceC561830Lty;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null) {
            return interfaceC561830Lty.getStatusView();
        }
        return null;
    }

    @Override // X.InterfaceC2263141DbJ
    public final void show() {
        InterfaceC561830Lty interfaceC561830Lty;
        DmtStatusView statusView;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent != null && (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) != null && (statusView = interfaceC561830Lty.getStatusView()) != null) {
            ViewExtensionFunctionsKt.setMargin(statusView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            statusView.reset();
            statusView.showLoading();
        }
    }
}

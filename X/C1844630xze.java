package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844630xze implements InterfaceC2277001Dxf {
    public final /* synthetic */ RipsDynamicChildContainerUI<L, S> LIZ;
    public final /* synthetic */ boolean LIZIZ;

    @Override // X.InterfaceC2277001Dxf
    public final void LIZIZ(RipsUI<?, ?> ripsUI) {
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        if (this.LIZIZ) {
            ripsUI.onViewCreated(ripsUI.getMyView());
        }
    }

    public C1844630xze(RipsDynamicChildContainerUI<L, S> ripsDynamicChildContainerUI, boolean z) {
        this.LIZ = ripsDynamicChildContainerUI;
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC2277001Dxf
    public final void LIZ(View target, RipsUI<?, ?> ripsUI) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(ripsUI, "ripsUI");
        ripsUI.setMyView(target);
        this.LIZ.onChildViewInstalled(target, ripsUI);
    }
}

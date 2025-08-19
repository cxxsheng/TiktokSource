package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848590y62 extends AbstractC1848550y5y {
    public final String LJIIIZ;

    @Override // X.AbstractC1848550y5y, com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        LIZJ("button_position", this.LJIIIZ);
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1848590y62(int i, SharePackage sharePackage, String panelName, String btnPosition) {
        super(i, sharePackage, "im_share_panel_component_scroll", panelName);
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(btnPosition, "btnPosition");
        this.LJIIIZ = btnPosition;
        LJ(new C1848530y5w(sharePackage));
    }
}

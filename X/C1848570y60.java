package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848570y60 extends AbstractC1848550y5y {
    public final String LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final String LJIILJJIL;

    @Override // X.AbstractC1848550y5y, com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        String str;
        LIZJ("click_type", this.LJIILJJIL);
        boolean z = this.LJIILIIL;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZJ("is_exit", str);
        LIZJ("button_name", this.LJIIIZ);
        LIZJ("button_index", String.valueOf(this.LJIIJ));
        LIZJ("button_position", this.LJIIJJI);
        if (!this.LJIIL) {
            str2 = "0";
        }
        LIZJ("is_first_screen", str2);
        super.report();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1848570y60(SharePackage sharePackage, String panelName, String btnName, int i, String btnPosition, boolean z, boolean z2, String clickType, IMContact iMContact, int i2) {
        int i3;
        if ((i2 & 4) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        btnName = (i2 & 8) != 0 ? "" : btnName;
        i = (i2 & 16) != 0 ? -1 : i;
        z = (i2 & 64) != 0 ? false : z;
        iMContact = (i2 & 512) != 0 ? null : iMContact;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(btnPosition, "btnPosition");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        super(i3, sharePackage, "im_share_panel_component_click", panelName);
        this.LJIIIZ = btnName;
        this.LJIIJ = i;
        this.LJIIJJI = btnPosition;
        this.LJIIL = z;
        this.LJIILIIL = z2;
        this.LJIILJJIL = clickType;
        if (iMContact != null) {
            LJ(new C1847650y4W(iMContact));
        }
        LJ(new C1848530y5w(sharePackage));
    }
}

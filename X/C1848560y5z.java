package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848560y5z extends AbstractC1848550y5y {
    @Override // X.AbstractC1848550y5y, com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        String string;
        Bundle extras = this.LJI.getExtras();
        Bundle extras2 = this.LJI.getExtras();
        if (extras2 != null) {
            string = extras2.getString("enter_panel_from");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "hamlet_world")) {
            String string2 = extras.getString("enter_panel_from");
            String string3 = extras.getString("enter_panel_method");
            LIZJ("enter_from", string2);
            LIZJ("enter_method", string3);
            LIZJ("enter_panel_from", string2);
            LIZJ("enter_panel_method", string3);
        }
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1848560y5z(SharePackage sharePackage, String panelName) {
        String string;
        super(1, sharePackage, "im_share_panel_show", panelName);
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle extras = this.LJI.getExtras();
        if (extras != null) {
            string = extras.getString("enter_panel_from");
        } else {
            string = null;
        }
        if (!Intrinsics.areEqual(string, "hamlet_world")) {
            LJ(new C1848510y5u(sharePackage));
        }
    }
}

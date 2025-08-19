package X;

import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;

/* renamed from: X.0bXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981390bXK {
    public final FpsMonitor LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ InterfaceC973680bKt LIZJ;

    public C981390bXK(InterfaceC973680bKt interfaceC973680bKt) {
        String str;
        this.LIZJ = interfaceC973680bKt;
        int i = C0GAC.LIZ[interfaceC973680bKt.getPageType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "homepage_fresh_dual";
            } else {
                str = "homepage_groupon_page";
            }
        } else {
            str = "homepage_groupon_tab";
        }
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(str);
        fpsMonitorCreate.LIZ(0, "tab_id");
        this.LIZ = fpsMonitorCreate;
    }
}

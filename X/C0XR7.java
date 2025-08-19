package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XR7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XR7 {
    public boolean LIZ;

    public final void LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SideBarLoadOptV1AB.LIZ() || this.LIZ) {
            return;
        }
        C1BQX.LIZIZ.LIZLLL("SideBarNitaViewPreloader", "preloadView");
        this.LIZ = true;
        Nita.INSTANCE.preCreateView("SideBarContainerNitaView", 1, context);
    }
}

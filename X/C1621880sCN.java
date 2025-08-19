package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0sCN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621880sCN {
    public static final /* synthetic */ C1621880sCN LIZ = new C1621880sCN();

    @JvmStatic
    public static InterfaceC1621890sCO LIZ() {
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null) {
            return iToolbarService.tbMonitor();
        }
        return null;
    }
}

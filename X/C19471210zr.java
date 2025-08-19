package X;

import android.view.View;
import android.view.Window;
import com.bytedance.ies.ugc.aweme.services.ICaptureService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19471210zr implements ICaptureService {
    public static final C19471210zr LIZIZ = new C19471210zr();
    public final /* synthetic */ ICaptureService LIZ = (ICaptureService) ServiceManager.get().getService(ICaptureService.class);

    @Override // com.bytedance.ies.ugc.aweme.services.ICaptureService
    public final void captureAppView(InterfaceC19472010zz interfaceC19472010zz) {
        Intrinsics.checkNotNullParameter(null, "callback");
        this.LIZ.captureAppView(null);
    }

    @Override // com.bytedance.ies.ugc.aweme.services.ICaptureService
    public final void captureAppViewAndUpload(C19471410zt param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.captureAppViewAndUpload(param);
    }

    @Override // com.bytedance.ies.ugc.aweme.services.ICaptureService
    public final void captureView(Window window, View view, InterfaceC19472010zz interfaceC19472010zz) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(null, "callback");
        this.LIZ.captureView(window, view, null);
    }
}

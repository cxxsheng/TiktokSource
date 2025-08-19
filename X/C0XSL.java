package X;

import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XSL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XSL extends C852090XOa {
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        IOpenPlatformDevelopModeService iOpenPlatformDevelopModeService = (IOpenPlatformDevelopModeService) ServiceManagerExt.getOrDowngrade(IOpenPlatformDevelopModeService.class);
        if (iOpenPlatformDevelopModeService != null) {
            return iOpenPlatformDevelopModeService.shouldDevelopModeEntranceVisible();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XSL(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }
}

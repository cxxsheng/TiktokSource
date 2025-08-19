package X;

import com.byted.mgl.merge.service.api.platform.IGetAbConfigService;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.BdpLaunchLoadingOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966980bA5 implements IGetAbConfigService {
    @Override // com.byted.mgl.merge.service.api.platform.IGetAbConfigService
    public final boolean isOptLaunchLoadingView() {
        BdpLaunchLoadingOptAB.a aVar = BdpLaunchLoadingOptAB.LIZ;
        return ((Boolean) BdpLaunchLoadingOptAB.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.byted.mgl.merge.service.api.platform.IGetAbConfigService
    public final boolean enableWebGLUserTransfer(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        C966960bA3 c966960bA3 = C966970bA4.LIZ;
        C966960bA3 c966960bA32 = C966970bA4.LIZIZ;
        if (c966960bA32 == null) {
            c966960bA32 = C966970bA4.LIZ;
        }
        if (c966960bA32 == null) {
            return false;
        }
        if (!c966960bA32.LIZJ()) {
            return c966960bA32.LIZ().contains(appId);
        }
        if (c966960bA32.LIZIZ().contains(appId)) {
            return false;
        }
        return true;
    }
}

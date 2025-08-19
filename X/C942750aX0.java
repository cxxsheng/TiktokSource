package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942750aX0 extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "emoji_resource_detail";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://im/emoji/store_detail");
        smartRouteBuildRoute.withParam("id", data.LJI);
        smartRouteBuildRoute.open();
        return true;
    }
}

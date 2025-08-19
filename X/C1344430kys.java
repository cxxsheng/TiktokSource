package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344430kys extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return UGCMonitor.EVENT_COMMENT;
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Uri uri = Uri.parse(data.getResult());
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "sslocal://aweme/detail/");
        smartRouteBuildRoute.withParam("id", data.LJI);
        Intrinsics.checkNotNull(uri);
        smartRouteBuildRoute.withParam("aweme_type", RouterServiceKt.getQueryParameterSafely(uri, "aweme_type"));
        smartRouteBuildRoute.withParam("cid", RouterServiceKt.getQueryParameterSafely(uri, "cid"));
        smartRouteBuildRoute.withParam("enter_from", "comment_long_press");
        smartRouteBuildRoute.open();
        return true;
    }
}

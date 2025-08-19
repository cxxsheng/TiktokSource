package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344510kz0 extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "music";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZJ == ScanFrom.SCAN_ALBUM) {
            z = true;
        } else {
            z = false;
        }
        String id = data.LJI;
        Intrinsics.checkNotNullParameter(id, "id");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "scan");
        if (z) {
            str = "scan_album";
        } else {
            str = "scan_cam";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("music_id", id);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.utils.QrCodeScanMobHelper", "com.ss.android.ugc.aweme.qrcode.utils.QrCodeScanMobHelper", "mobEnterDetail", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "aweme://music/detail/");
        smartRouteBuildRoute.withParam("id", data.LJI);
        smartRouteBuildRoute.withParam("extra_music_from", data.LJII);
        smartRouteBuildRoute.open();
        return true;
    }
}

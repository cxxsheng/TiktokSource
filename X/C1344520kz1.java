package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344520kz1 extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "mix";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, "aweme://mix/detail");
            smartRouteBuildRoute.withParam("mix_id", this.LIZ);
            smartRouteBuildRoute.withParam("event_type", data.LJII);
            smartRouteBuildRoute.open();
            return true;
        }
        return true;
    }
}

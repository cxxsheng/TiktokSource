package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.impl.RoutePageReportHelper;
import com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ign, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256340ign implements IRoutePageReportHelper {
    public final String LIZ;
    public final RoutePageReportHelper LIZIZ;

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public final void addContentShowStage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ.addContentShowStage(activity);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public final void addDataArrivedStage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ.addDataArrivedStage(activity);
    }

    public C1256340ign(String scene, RoutePageReportHelper helper) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = scene;
        this.LIZIZ = helper;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper
    public final void addDataFailedStage(Activity activity, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZIZ.addDataFailedStage(activity, i, errorMsg);
    }
}

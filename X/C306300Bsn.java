package X;

import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.base.LiveReportAggregateALogResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306300Bsn extends AbstractC306310Bso<C306320Bsp, LiveReportAggregateALogResultModel> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C306320Bsp params = (C306320Bsp) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        List<C306330Bsq> listLIZ = params.LIZ();
        if (listLIZ != null) {
            for (C306330Bsq c306330Bsq : listLIZ) {
                String strLIZ = c306330Bsq.LIZ();
                String strLIZJ = c306330Bsq.LIZJ();
                String strLIZIZ = c306330Bsq.LIZIZ();
                if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLIZJ) && !TextUtils.isEmpty(strLIZIZ)) {
                    if (strLIZ != null) {
                        switch (strLIZ.hashCode()) {
                            case 3237038:
                                if (strLIZ.equals("info")) {
                                    ALogger.i(strLIZJ, strLIZIZ);
                                    break;
                                } else {
                                    break;
                                }
                            case 3641990:
                                if (strLIZ.equals("warn")) {
                                    ALogger.w(strLIZJ, strLIZIZ);
                                    break;
                                } else {
                                    break;
                                }
                            case 95458899:
                                if (strLIZ.equals("debug")) {
                                    ALogger.d(strLIZJ, strLIZIZ);
                                    break;
                                } else {
                                    break;
                                }
                            case 96784904:
                                if (strLIZ.equals("error")) {
                                    ALogger.e(strLIZJ, strLIZIZ);
                                    break;
                                } else {
                                    break;
                                }
                            case 351107458:
                                if (strLIZ.equals("verbose")) {
                                    ALogger.v(strLIZJ, strLIZIZ);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                } else {
                    finishWithFailure();
                    return;
                }
            }
        }
        LiveReportAggregateALogResultModel liveReportAggregateALogResultModel = new LiveReportAggregateALogResultModel();
        liveReportAggregateALogResultModel.LIZ(LiveReportAggregateALogResultModel.Code.Success);
        finishWithResult(liveReportAggregateALogResultModel);
    }
}

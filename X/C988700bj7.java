package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondLynxCard;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0bj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988700bj7 {
    public static final C988960bjX LIZ(NearbySettingResponse nearbySettingResponse, boolean z) {
        boolean z2;
        String imprId;
        String str;
        NearbyDiamondGlobalReportParams nearbyDiamondGlobalReportParams;
        List<NearbyDiamondLynxCard> list;
        C980850bWS c980850bWS;
        LogPbBean logPbBean;
        AtomicTaskConfig atomicTaskConfigLIZ = null;
        if (nearbySettingResponse != null && nearbySettingResponse.diamondDsl != null) {
            SharkMobHelper.LJ("rcvd_dsl", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sdk_version", "0.0.3")));
        }
        boolean z3 = false;
        if (nearbySettingResponse != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        C988960bjX c988960bjX = new C988960bjX(z2);
        if (nearbySettingResponse != null && (logPbBean = nearbySettingResponse.logPb) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        c988960bjX.b = imprId;
        if (nearbySettingResponse != null) {
            z3 = nearbySettingResponse.isCache;
        }
        c988960bjX.g = z3;
        if (nearbySettingResponse != null) {
            str = nearbySettingResponse.diamondDsl;
        } else {
            str = null;
        }
        c988960bjX.e = str;
        c988960bjX.c = z;
        if (nearbySettingResponse != null) {
            nearbyDiamondGlobalReportParams = nearbySettingResponse.globalReportParams;
        } else {
            nearbyDiamondGlobalReportParams = null;
        }
        c988960bjX.f = nearbyDiamondGlobalReportParams;
        if (nearbySettingResponse != null) {
            list = nearbySettingResponse.mLynxDiamonds;
        } else {
            list = null;
        }
        c988960bjX.d = list;
        if (nearbySettingResponse != null && (c980850bWS = nearbySettingResponse.diamondControlInfo) != null) {
            atomicTaskConfigLIZ = c980850bWS.LIZ();
        }
        c988960bjX.i = atomicTaskConfigLIZ;
        return c988960bjX;
    }
}

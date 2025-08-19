package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timon.network.downgrade.config.DowngradeSensitiveConfig;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* renamed from: X.0iLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243110iLS {
    public static boolean LIZ;
    public static C1243160iLX LIZIZ;
    public static final List<DowngradeSensitiveConfig> LIZJ = new ArrayList();

    public static void LIZ(JsonObject jsonObject) {
        try {
            LIZIZ = (C1243160iLX) TMInjection.LIZ().fromJson((JsonElement) jsonObject, C1243160iLX.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.dow5.con1.DowngradeConfigManager", "assignConfig", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("DowngradeConfigManager_assignConfig", e, String.valueOf(jsonObject), MapsKt__MapsKt.emptyMap(), false);
        }
    }

    public static DowngradeSensitiveConfig LIZIZ(String str, String str2) {
        List<DowngradeSensitiveConfig> listEmptyList;
        NetworkComplianceBusinessService networkComplianceBusinessServiceLIZ = NetworkComplianceBusinessServiceImpl.LIZ();
        if (!LIZ) {
            LIZ = true;
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(308));
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = LIZJ;
        }
        BaseNetworkMatchConfig baseNetworkMatchConfigLJII = networkComplianceBusinessServiceLIZ.LJII(str, str2, listEmptyList);
        if (!(baseNetworkMatchConfigLJII instanceof DowngradeSensitiveConfig)) {
            baseNetworkMatchConfigLJII = null;
        }
        return (DowngradeSensitiveConfig) baseNetworkMatchConfigLJII;
    }
}

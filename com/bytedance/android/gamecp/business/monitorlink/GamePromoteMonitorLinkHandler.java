package com.bytedance.android.gamecp.business.monitorlink;

import X.AbstractC19782212Lh;
import X.C12CK;
import X.C1631580sS1;
import X.C19601811fp;
import X.C19613911hm;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import android.text.TextUtils;
import com.bytedance.android.gamecp.business.monitorlink.api.GamePromoteMonitorLinkApi;
import com.bytedance.android.gamecp.business.monitorlink.api.response.GetPromoteGamesMonitorInfoResponse;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS27S1101000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteMonitorLinkHandler {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IHostLogService logService = HostProxy.getHostService().getLogService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("reserve_id", str);
        linkedHashMap.put("btn_type", "message_reach_download");
        if (!TextUtils.isEmpty(str2)) {
            linkedHashMap.put(Constants.PACKAGE_NAME, str2);
        }
        logService.logV3("dygame_auto_download_start", linkedHashMap);
    }

    public static void LIZ(int i, String eventName, Map params, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!new SettingKey<Boolean>() { // from class: X.0wbk
            {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue() || !HostProxy.getHostService().getUserService().user().isLogin()) {
            return;
        }
        MonitorData monitorData = new MonitorData(new C19601811fp(i, eventName, params, z));
        Observable<AbstractC19782212Lh<GetPromoteGamesMonitorInfoResponse>> gamePromoteMonitorInfo = ((GamePromoteMonitorLinkApi) C12CK.LIZ().LIZIZ(GamePromoteMonitorLinkApi.class)).getGamePromoteMonitorInfo(monitorData.LJFF);
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        gamePromoteMonitorInfo.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(monitorData, eventName, 8), 61), new AConsumerS126S0100000_39((Function1) new ALambdaS27S1101000_39(i, (int) eventName, (String) params, (Map<String, String>) 0), 61));
    }
}

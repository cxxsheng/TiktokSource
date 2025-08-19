package com.bytedance.android.livesdk.init;

import X.C1DG2;
import X.C937950aPG;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.setting.TTLiveSettingUtil;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

@Task(businessInfo = "WTO_PushSettingInitTask", value = 15)
/* loaded from: classes16.dex */
public final class PushSettingInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        C937950aPG c937950aPG = new C1DG2() { // from class: X.0aPG
            @Override // X.C1DG2
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
            }

            @Override // X.C1DG2
            public final void LIZ(LiveWsMessage liveWsMessage) {
                String str;
                if (LivePluginProperties.REALTIME_SETTING_UPDATE_DEBUG_ENABLE.LIZ().booleanValue()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(C442650HHg.LIZ(), "receive setting update notify by frontier", 0));
                }
                C937920aPD.LIZ("receive setting change ws message");
                if (C937900aPB.LIZIZ > 0 && System.currentTimeMillis() - C937900aPB.LIZIZ > 5000) {
                    HashMap map = new HashMap();
                    List<LiveWsMessage.MsgHeader> list = liveWsMessage.e;
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            LiveWsMessage.MsgHeader msgHeader = (LiveWsMessage.MsgHeader) obj;
                            if (!TextUtils.isEmpty(msgHeader.a) && !TextUtils.isEmpty(msgHeader.b) && (str = msgHeader.a) != null && StringsKt__StringsJVMKt.startsWith(str, "x-im", true)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            LiveWsMessage.MsgHeader msgHeader2 = (LiveWsMessage.MsgHeader) it.next();
                            map.put(msgHeader2.a, msgHeader2.b);
                        }
                    }
                    C937920aPD.LIZ("start request setting lite");
                    TTLiveSettingUtil.requestLite(map);
                    return;
                }
                C937920aPD.LIZ("ignore setting change ws message due to current can not request lite");
            }
        };
        if (c937950aPG == null) {
            liveHostWsMessageBridgeLIZ.getClass();
        } else {
            liveHostWsMessageBridgeLIZ.LIZLLL.add(c937950aPG);
        }
        SettingIncStrategy.LIZ.LIZ.LIZ.LJ();
    }
}

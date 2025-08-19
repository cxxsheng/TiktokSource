package com.bytedance.android.live.broadcastgame.opengame.auth;

import X.C1468320oCh;
import X.C1473830oLa;
import X.InterfaceC1466690oA4;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.bdp.live.livecontainer.sonicgame.SettingCallback;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class OpenBaseAuthService implements InterfaceC1466690oA4 {
    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    public OpenBaseAuthService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
    }

    public void LIZ(String appId, C1468320oCh callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public void LIZIZ(String appId, SettingCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFail("feature not support");
    }

    public void LIZJ(String appId, List requestList, JSONObject extra, C1473830oLa callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(requestList, "requestList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFail("feature not support");
    }
}

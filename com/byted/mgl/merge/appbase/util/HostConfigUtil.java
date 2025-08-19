package com.byted.mgl.merge.appbase.util;

import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class HostConfigUtil {
    public static final HostConfigUtil INSTANCE = new HostConfigUtil();

    public final JSONObject getHostConfig() {
        JSONObject specialConfig = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getSpecialConfig();
        if (specialConfig == null) {
            return new JSONObject();
        }
        return specialConfig;
    }

    public final <T> T opt(String key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t3 = (T) getHostConfig().opt(key);
        if (t3 == null) {
            return t2;
        }
        return t3;
    }
}

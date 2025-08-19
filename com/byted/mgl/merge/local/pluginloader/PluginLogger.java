package com.byted.mgl.merge.local.pluginloader;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PluginLogger {
    public static String TAG = "MiniGamePluginLogger";
    public static BdpAppContext appContext;

    public static void setBdpAppContext(BdpAppContext bdpAppContext) {
        appContext = bdpAppContext;
    }

    public static void logException(Throwable th) {
        BdpLogger.e(TAG, th);
    }

    public static void setHostTag(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("PluginLogger");
        TAG = StringBuilderCache.release(sb);
    }

    public static void sendEventV3(String str, String str2) {
        try {
            sendEventV3(str, new JSONObject(str2));
        } catch (Exception e) {
            logException(e);
        }
    }

    public static void sendEventV3(String str, JSONObject jSONObject) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder(str, appContext.getAppInfo());
        builder.addKVJsonObject(jSONObject);
        builder.build().flush();
    }
}

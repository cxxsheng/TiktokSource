package com.byted.cast.common;

import com.byted.cast.common.ContextManager;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class AppLogWrapper {
    public static volatile AppLogWrapper sInstance;

    public static boolean hasAppLog() {
        return false;
    }

    public String getDid() {
        return "";
    }

    public void onEventV3(String str, JSONObject jSONObject) {
    }

    public static AppLogWrapper getInstance() {
        if (sInstance == null) {
            synchronized (AppLogWrapper.class) {
                if (sInstance == null) {
                    sInstance = new AppLogWrapper(null);
                }
            }
        }
        return sInstance;
    }

    public AppLogWrapper(ContextManager.CastContext castContext) {
    }

    public static AppLogWrapper createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new AppLogWrapper(castContext);
    }
}

package com.bytedance.android.ec.sdk.plugin;

import X.C1033470ctK;
import X.InterfaceC618370O7c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.android.ec.base.plugin.IHookResources;
import com.bytedance.android.ec.base.service.ECServiceManager;

/* loaded from: classes7.dex */
public class PluginHelper {
    public static String getPluginPackageName() {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService == null) {
            return null;
        }
        return pluginService.getPluginPackageName();
    }

    public static InterfaceC618370O7c getPluginService() {
        return (InterfaceC618370O7c) ECServiceManager.INSTANCE.getPluginService(InterfaceC618370O7c.class);
    }

    public static boolean isDependPluginLoaded() {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService == null) {
            return false;
        }
        return pluginService.isDependPluginLoaded();
    }

    public static boolean isPluginEnv() {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService == null) {
            return false;
        }
        return pluginService.isPluginEnv();
    }

    public static boolean isPluginInstalled() {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService == null) {
            return false;
        }
        return pluginService.isPluginInstalled();
    }

    public static boolean isPluginLoaded() {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService == null) {
            return false;
        }
        return pluginService.isPluginLoaded();
    }

    public static void onUserTrackStart(C1033470ctK c1033470ctK) {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService != null) {
            pluginService.onUserTrackStart(c1033470ctK);
        }
    }

    public static Activity getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean hasPluginContext(Context context) {
        if (context instanceof PluginContextWrapper) {
            return true;
        }
        if (context instanceof ContextWrapper) {
            return hasPluginContext(((ContextWrapper) context).getBaseContext());
        }
        return false;
    }

    public static boolean hookSuccessfully(Context context) {
        IHookResources iHookResources = (IHookResources) ECServiceManager.INSTANCE.getHookResources(IHookResources.class);
        if (iHookResources == null) {
            return true;
        }
        return iHookResources.hookResources(context);
    }

    public static void reportPluginsEnter(C1033470ctK c1033470ctK, boolean z) {
        InterfaceC618370O7c pluginService = getPluginService();
        if (pluginService != null) {
            pluginService.reportPluginsEnter(c1033470ctK, z);
        }
    }
}

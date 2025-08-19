package android.app;

import android.app.ActivityThread;
import android.content.pm.ProviderInfo;
import java.util.List;

/* loaded from: classes3.dex */
public class ActivityThreadCompat {
    public static ActivityThread currentActivityThread() {
        return ActivityThread.currentActivityThread();
    }

    public static List<ProviderInfo> getProviders() {
        ActivityThread.AppBindData appBindData;
        ActivityThread activityThreadCurrentActivityThread = currentActivityThread();
        if (activityThreadCurrentActivityThread != null && (appBindData = activityThreadCurrentActivityThread.mBoundApplication) != null) {
            return appBindData.providers;
        }
        return null;
    }

    public static boolean setProviders(List<ProviderInfo> list) {
        ActivityThread.AppBindData appBindData;
        ActivityThread activityThreadCurrentActivityThread = currentActivityThread();
        if (activityThreadCurrentActivityThread != null && (appBindData = activityThreadCurrentActivityThread.mBoundApplication) != null) {
            appBindData.providers = list;
            return true;
        }
        return false;
    }

    public static boolean installProviders(List<ProviderInfo> list) {
        ActivityThread activityThreadCurrentActivityThread;
        if (list == null || (activityThreadCurrentActivityThread = currentActivityThread()) == null || list.size() <= 0) {
            return false;
        }
        activityThreadCurrentActivityThread.installSystemProviders(activityThreadCurrentActivityThread.mBoundApplication.providers);
        return true;
    }
}

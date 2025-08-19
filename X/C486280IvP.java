package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: X.0IvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486280IvP {
    public static final LinkedList<WeakReference<Activity>> LIZ = new LinkedList<>();
    public static final HashMap<String, WeakReference<Activity>> LIZIZ = new HashMap<>();
    public static final String[] LIZJ = {"MoveHostFrontActivity", "OpenSchemaHostStackRelayActivity", "OpenSchemaRelayActivity"};

    public static synchronized Activity LIZIZ() {
        int size = LIZ.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHostTopActivity, size: ");
        sb.append(size);
        BdpLogger.i("Init_Animation", StringBuilderCache.release(sb));
        for (int i = size - 1; i >= 0; i--) {
            Activity activityLIZLLL = LIZLLL(i, false, true);
            if (activityLIZLLL != null) {
                return activityLIZLLL;
            }
        }
        AppBrandLogger.e("HostActivityManager", "getNullHostTopActivity");
        return null;
    }

    public static void LIZ(String str) {
        WeakReference<Activity> weakReference = LIZIZ.get(str);
        if (weakReference != null) {
            AppBrandLogger.i("HostActivityManager", "closeOpenSchemaHostStackRelayActivity appId:", str);
            Activity activity = weakReference.get();
            if (activity != null && !activity.isFinishing()) {
                activity.finish();
            }
        }
    }

    public static synchronized Activity LIZJ(boolean z) {
        for (int size = LIZ.size() - 1; size >= 0; size--) {
            Activity activityLIZLLL = LIZLLL(size, false, true);
            if ((!z || (!(activityLIZLLL instanceof ActivityC489520J1n) && !(activityLIZLLL instanceof C0JHA))) && activityLIZLLL != null) {
                return activityLIZLLL;
            }
        }
        AppBrandLogger.e("HostActivityManager", "getNullHostTopActivity");
        return null;
    }

    public static boolean LJ(Activity activity) {
        if (activity == null) {
            return true;
        }
        String name = activity.getClass().getName();
        for (String str : C491450J8y.LIZ) {
            if (name.startsWith(str)) {
                return true;
            }
        }
        if (TextUtils.isEmpty(name)) {
            return true;
        }
        for (String str2 : LIZJ) {
            if (name.endsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void LJFF(String str) {
        AppBrandLogger.i("HostActivityManager", "tryMoveMiniAppActivityTaskToFront:", "targetAppId:", str);
        if (!TextUtils.isEmpty(str)) {
            C491450J8y.LJI(LIZIZ(), str);
        }
    }

    public static Activity LIZLLL(int i, boolean z, boolean z2) {
        WeakReference<Activity> weakReference;
        Activity activity;
        try {
            weakReference = LIZ.get(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.man.hos12", "gtarindac", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.logOrThrow("HostActivityManager", e);
            weakReference = null;
        }
        if (weakReference != null && (activity = weakReference.get()) != null) {
            if (z2 && activity.isFinishing()) {
                return null;
            }
            return activity;
        }
        if (z) {
            try {
                LIZ.remove(i);
                return null;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.man.hos12", "gtarindac", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.logOrThrow("HostActivityManager", e2);
            }
        }
        return null;
    }
}

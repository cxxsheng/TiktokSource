package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.process.bdpipc.mini.MiniAppInnerIpcProvider;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfo;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandSupport;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.0IvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486170IvE {
    public static final LinkedHashMap<String, C486180IvF> LIZ = new LinkedHashMap<>();
    public static volatile String LIZIZ;
    public static volatile String LIZJ;

    public static void LIZJ() {
        LinkedHashMap linkedHashMap;
        C486180IvF c486180IvF;
        LaunchInfo launchInfoLJIIIIZZ;
        SchemaInfo bindSchema;
        AppBrandLogger.i("AppJumpListManager", "clearAppList");
        LinkedHashMap<String, C486180IvF> linkedHashMap2 = LIZ;
        if (linkedHashMap2.size() <= 0) {
            return;
        }
        synchronized (C486170IvE.class) {
            linkedHashMap = new LinkedHashMap(linkedHashMap2);
            linkedHashMap2.clear();
        }
        LIZIZ = "";
        String str = "";
        for (String str2 : linkedHashMap.keySet()) {
            if (!TextUtils.isEmpty(str2) && (c486180IvF = (C486180IvF) linkedHashMap.get(str2)) != null && (launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str2)) != null && (bindSchema = launchInfoLJIIIIZZ.getBindSchema()) != null && bindSchema.getLaunchMode() == SchemaInfo.LaunchMode.HOST_STACK) {
                synchronized (C486170IvE.class) {
                    LIZ(str2, str, c486180IvF.LIZJ, c486180IvF.LIZLLL);
                }
                LJFF(str2);
                str = str2;
            }
        }
        linkedHashMap.clear();
    }

    public static String LIZLLL() {
        int i;
        SparseArray sparseArray = new SparseArray();
        Iterator<String> it = LIZ.keySet().iterator();
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (it.hasNext()) {
                String next = it.next();
                if (i3 < 3) {
                    C486180IvF c486180IvF = LIZ.get(next);
                    if (c486180IvF.LIZLLL) {
                        i4 = 10;
                    }
                    if (c486180IvF.LIZJ) {
                        i = i4 * 5;
                    } else {
                        i = i4 * 10;
                    }
                    int i5 = i + i3;
                    if (i2 == -1 || i2 > i5) {
                        i2 = i5;
                    }
                    sparseArray.put(i5, c486180IvF.LIZ);
                    i3++;
                }
            } else {
                String str = (String) sparseArray.get(i2);
                AppBrandLogger.i("AppJumpListManager", "getNeedKillAppId: ", str);
                return str;
            }
        }
    }

    public static void LJFF(String str) {
        AppBrandLogger.d("AppJumpListManager", "notifyUpdateSnapshot appId:", str);
        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str);
        if (launchInfoLJIIIIZZ != null) {
            String str2 = launchInfoLJIIIIZZ.getProcessMonitor().processIdentity;
            final MiniGameLaunchInfo miniGameLaunchInfoLJIIJ = MiniGameLaunchInfoPool.LJIIJ(str2);
            if (miniGameLaunchInfoLJIIJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processInfo is null! ");
                sb.append(str2);
                DebugUtil.logOrThrow("InnerMiniAppProcessBridge", StringBuilderCache.release(sb));
                return;
            }
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IqQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MiniAppInnerIpcProvider) miniGameLaunchInfoLJIIJ.getProcessMonitor().getBdpIpc().create(MiniAppInnerIpcProvider.class)).notifyUpdateSnapshot();
                }
            });
        }
    }

    public static synchronized C486180IvF LJI(String str) {
        LinkedHashMap<String, C486180IvF> linkedHashMap = LIZ;
        AppBrandLogger.d("AppJumpListManager", "removeApp() called with: appId = [", str, "]", "applist:", linkedHashMap);
        C486180IvF c486180IvFRemove = linkedHashMap.remove(str);
        if (c486180IvFRemove != null) {
            if (TextUtils.equals(LIZIZ, str)) {
                LIZIZ = c486180IvFRemove.LJ;
            } else {
                Iterator<String> it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    C486180IvF c486180IvF = LIZ.get(it.next());
                    if (c486180IvF != null && TextUtils.equals(str, c486180IvF.LJ)) {
                        c486180IvF.LJ = c486180IvFRemove.LJ;
                        LJFF(c486180IvF.LIZ);
                    }
                }
            }
            return c486180IvFRemove;
        }
        return null;
    }

    public static synchronized void LIZIZ(String str, String str2, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("AppJumpListManager", "addToList() called with: appId isEmpty");
            return;
        }
        if (TextUtils.equals(str, str2)) {
            str2 = "";
            z2 = true;
        } else {
            z2 = false;
        }
        LinkedHashMap<String, C486180IvF> linkedHashMap = LIZ;
        AppBrandLogger.d("AppJumpListManager", "addToList() called with: appId = [", str, "], preAppId = [", str2, "] , applist:", linkedHashMap);
        C486180IvF c486180IvFLJI = LJI(str);
        if (c486180IvFLJI != null) {
            if (!z2) {
                c486180IvFLJI.LJ = str2;
            }
            AppBrandLogger.d("AppJumpListManager", "addToList() updateEntity entity:", c486180IvFLJI);
            linkedHashMap.put(str, c486180IvFLJI);
            LIZIZ = str;
            return;
        }
        if (z) {
            final String str3 = null;
            int i = 0;
            for (String str4 : linkedHashMap.keySet()) {
                LinkedHashMap<String, C486180IvF> linkedHashMap2 = LIZ;
                if (linkedHashMap2.get(str4).LIZJ) {
                    i++;
                    if (str3 == null) {
                        str3 = linkedHashMap2.get(str4).LIZ;
                    }
                }
            }
            if (i >= 3) {
                C0J9U.LIZJ(new Runnable() { // from class: X.0IvJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(str3);
                        if (launchInfoLJIIIIZZ != null) {
                            launchInfoLJIIIIZZ.forceRelease();
                        }
                    }
                }, 300L);
            }
        }
        if (LIZ.size() >= 4) {
            final String strLIZLLL = LIZLLL();
            C0J9U.LIZJ(new Runnable() { // from class: X.0IvK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(strLIZLLL);
                    if (launchInfoLJIIIIZZ != null) {
                        launchInfoLJIIIIZZ.forceRelease();
                    }
                }
            }, 300L);
        }
        LIZ(str, str2, z, false);
    }

    public static void LIZ(String str, String str2, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.e("AppJumpListManager", "addAppToList() called with: appId isEmpty");
            return;
        }
        AppBrandLogger.d("AppJumpListManager", "addAppToList() called with: appId = [", str, "], preAppId = [", str2, "]");
        C486180IvF c486180IvF = new C486180IvF();
        c486180IvF.LIZ = str;
        c486180IvF.LJ = str2;
        c486180IvF.LIZJ = z;
        c486180IvF.LIZLLL = z2;
        LIZ.put(str, c486180IvF);
        LIZIZ = str;
    }

    public static void LJ(String str, String str2, boolean z, Bundle bundle) {
        AppBrandLogger.d("AppJumpListManager", "jumpToApp() called with: schema = [", str, "], preAppId = [", str2, "], extraBundle = [", bundle, "]");
        String queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        if (Uri.parse(str).getBooleanQueryParameter("killCurrentProcess", false)) {
            LIZJ = str2;
        }
        LIZIZ(queryParameter, str2, z);
        AppbrandSupport.inst().openAppbrand(str, bundle);
    }
}

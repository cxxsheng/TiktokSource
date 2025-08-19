package X;

import android.os.Environment;
import android.os.StatFs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.Resources;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* renamed from: X.0qbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560380qbB {
    public static int LIZ;
    public static long LIZIZ;

    public static long LIZIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(303749249);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
    }

    public static void LIZJ() {
        long blockSizeLong;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ > 15000) {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory != null) {
                try {
                    StatFs statFs = new StatFs(dataDirectory.getPath());
                    blockSizeLong = statFs.getBlockSizeLong() * LIZIZ(statFs);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.iesgurd.str.StorageManager", "getAvailableSize", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    GeckoLogger.LJFF("getAvailableSize error: " + e);
                }
            } else {
                blockSizeLong = -1;
            }
            LIZ = (int) (blockSizeLong / 1048576);
            LIZIZ = jCurrentTimeMillis;
        }
    }

    public static boolean LIZ(PrepareMeta prepareMeta) {
        Resources resources;
        LIZJ();
        if (LIZ < 30) {
            return false;
        }
        if (prepareMeta.getIgnoreStorage()) {
            return true;
        }
        String accessKey = prepareMeta.getAccessKey();
        String channel = prepareMeta.getChannel();
        List<String> groups = prepareMeta.getGroups();
        boolean zLIZIZ = C1557510qWY.LIZIZ(accessKey, channel);
        if (prepareMeta.getUpdateWithPatch() && zLIZIZ) {
            return true;
        }
        Pair<Integer, Integer> pairLIZLLL = C1560390qbC.LJIIIIZZ.LIZLLL();
        int iIntValue = pairLIZLLL.getFirst().intValue();
        int iIntValue2 = pairLIZLLL.getSecond().intValue();
        if (iIntValue > 0 && LIZ < iIntValue) {
            Resources resources2 = (Resources) ((ConcurrentHashMap) C1560390qbC.LIZIZ).get(accessKey);
            if (resources2 == null || !resources2.isHit$geckox_noasanRelease(groups, channel)) {
                return false;
            }
            return true;
        }
        if (iIntValue2 > 0 && LIZ < iIntValue2 && (resources = (Resources) ((ConcurrentHashMap) C1560390qbC.LIZJ).get(accessKey)) != null && resources.isHit$geckox_noasanRelease(groups, channel)) {
            return false;
        }
        return true;
    }
}

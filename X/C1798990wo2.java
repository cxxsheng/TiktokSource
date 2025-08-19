package X;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;

/* renamed from: X.0wo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798990wo2 {
    public static boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile long LIZJ;

    public static TTVideoEngine LIZ(C484670Iso c484670Iso) {
        TTVideoEngine tTVideoEngine = new TTVideoEngine(HostAppInfoUtil.getHostApplication(), 0);
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setIntOption(509, 1);
        tTVideoEngine.setIntOption(402, 1);
        tTVideoEngine.setTag("miniapp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp_appid:");
        sb.append(c484670Iso.e.getAppId());
        tTVideoEngine.setSubTag(StringBuilderCache.release(sb));
        return tTVideoEngine;
    }

    public static boolean LIZIZ(BdpAppContext bdpAppContext) {
        if (!LIZ) {
            synchronized (C1798990wo2.class) {
                if (!LIZ) {
                    try {
                        File tempDir = PathUtil.getTempDir(bdpAppContext.getApplicationContext());
                        TTVideoEngine.setIntValue(1, 524288000);
                        TTVideoEngine.setStringValue(0, tempDir.getAbsolutePath());
                        TTVideoEngine.startDataLoader(bdpAppContext.getApplicationContext());
                        BdpLogger.i("tmg_TTPlayerInitializer", "startDataLoader by minigame");
                        LIZIZ = true;
                        return true;
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.mi.me.m.vi.pl.ttp2", "enscaenv1", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("tmg_TTPlayerInitializer", th);
                            LIZIZ = false;
                            return false;
                        } finally {
                            LIZ = true;
                            LIZJ = SystemClock.elapsedRealtime();
                        }
                    }
                }
                return LIZIZ;
            }
        }
        return LIZIZ;
    }
}

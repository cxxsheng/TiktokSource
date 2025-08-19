package X;

import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.ss.android.ugc.aweme.deximage.ClassCollector;
import com.ss.android.ugc.aweme.deximage.ClassPreLoader;
import com.ss.android.ugc.aweme.deximage.Logger;
import com.ss.android.ugc.aweme.interfaces.IDexImageManager;
import com.ss.android.ugc.aweme.interfaces.PreloadConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0I7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465560I7j implements IDexImageManager {
    public static volatile C465560I7j LIZJ;
    public final ClassCollector LIZ = new ClassCollector();
    public final ClassPreLoader LIZIZ = new ClassPreLoader();

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void clearDirtyData() {
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void setDexImageEnable(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void onSceneUpdate() {
        ClassPreLoader classPreLoader = this.LIZIZ;
        synchronized (classPreLoader.LIZIZ) {
            classPreLoader.LIZLLL = true;
        }
        Iterator it = ((ArrayList) classPreLoader.LIZIZ).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((ArrayList) classPreLoader.LIZIZ).clear();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void preloadClass(PreloadConfig preloadConfig) {
        this.LIZIZ.LIZLLL(preloadConfig);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void start(String str) {
        this.LIZ.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void stop(String str) {
        this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void writeToDexImage(String str) {
        this.LIZIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void preloadClass(String str) {
        this.LIZIZ.LIZLLL(new PreloadConfig(str));
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void record(String className) {
        ClassCollector classCollector = this.LIZ;
        classCollector.getClass();
        Intrinsics.checkNotNullParameter(className, "className");
        if (classCollector.LJ) {
            ((InterfaceC465580I7l) classCollector.LIZIZ.getValue()).record(className);
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void start(String str, long j) {
        start(str, j, false);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void stop(String str, boolean z) {
        this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final boolean isUpdateDexImagePackage(String str, String str2) {
        String str3;
        if ("class_list_resource_douyin".equals(str)) {
            if (GeckoGlobalConfig.ENVType.PROD.equals(GeckoGlobalManager.inst().getGlobalConfig().getEnv())) {
                str3 = "5fb33cde3ebff01c8433ddc22aac0816";
            } else {
                str3 = "36723dc3e85a23e701d1697d57de07ed";
            }
            if (str3.equals(str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDexImageManager
    public final void start(final String sceneName, long j, boolean z) {
        final ClassCollector classCollector = this.LIZ;
        classCollector.getClass();
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        classCollector.LIZ().onSceneStart(sceneName);
        if (classCollector.LIZ().enable()) {
            if (j < 0 || j > 5000) {
                j = RangesKt___RangesKt.coerceAtLeast(0L, j);
                Logger.LIZ.getClass();
                Logger.LIZJ("DexImageManager", "the duration must be between 0 and 5000");
            }
            classCollector.LIZIZ(sceneName);
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0I7n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    classCollector.LIZJ(sceneName);
                }
            }, j, TimeUnit.MILLISECONDS);
        }
    }
}

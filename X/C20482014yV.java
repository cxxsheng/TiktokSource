package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.AppActivateTimerManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.14yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20482014yV implements InterfaceC20483714ym {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile Set<String> LJ = new CopyOnWriteArraySet();
    public volatile HashMap<String, Integer> LJFF = new HashMap<>();

    public final synchronized void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStarTimerTask() on call; mIsTimerRunning = ");
        sb.append(this.LIZ);
        LuckyDogLogger.d("LuckyDogSceneTimeManager", StringBuilderCache.release(sb));
        if (!this.LIZ) {
            C20483414yj.LIZ.LIZ();
            this.LIZ = true;
        }
    }

    public final synchronized void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStopTimerTask() on call; mIsReadTiming = ");
        sb.append(this.LIZJ);
        sb.append("; mIsUsageTiming = ");
        sb.append(this.LIZLLL);
        LuckyDogLogger.d("LuckyDogSceneTimeManager", StringBuilderCache.release(sb));
        if (!this.LIZJ && !this.LIZLLL) {
            C20483414yj.LIZ.LIZIZ();
            this.LIZ = false;
            AppActivateTimerManager.getInstance().checkUpload(false);
        }
    }

    public C20482014yV() {
        C20482314yY c20482314yY = C20483414yj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init() on call; intervalSec = ");
        sb.append(1);
        LuckyDogLogger.i("TimerTaskManager", StringBuilderCache.release(sb));
        c20482314yY.LIZJ = this;
        c20482314yY.LIZLLL = 1;
        if (LifecycleSDK.isAppForeground()) {
            LuckyDogLogger.d("LuckyDogSceneTimeManager", "isForeground() is true");
            this.LIZIZ = false;
            this.LIZLLL = true;
            LIZ();
        }
    }
}

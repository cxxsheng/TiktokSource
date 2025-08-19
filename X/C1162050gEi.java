package X;

import android.os.Vibrator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;

/* renamed from: X.0gEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1162050gEi {
    public volatile boolean LIZ;
    public Vibrator LIZIZ;

    public final synchronized void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopVibrate() on call; mIsVibrate = ");
        sb.append(this.LIZ);
        LuckyDogLogger.i("VibrateManager", StringBuilderCache.release(sb));
        Vibrator vibrator = this.LIZIZ;
        if (vibrator != null) {
            vibrator.cancel();
        }
        this.LIZ = false;
    }

    public final synchronized boolean LIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startVibrate() on call; durationMs = ");
        sb.append(j);
        sb.append("; mIsVibrate = ");
        sb.append(this.LIZ);
        LuckyDogLogger.i("VibrateManager", StringBuilderCache.release(sb));
        if (this.LIZIZ == null) {
            C1146870fqE.LIZ.getClass();
            this.LIZIZ = (Vibrator) LuckyDogApiConfigManager.INSTANCE.getApplication().getSystemService("vibrator");
        }
        this.LIZIZ.cancel();
        this.LIZIZ.vibrate(j);
        this.LIZ = true;
        return this.LIZ;
    }
}

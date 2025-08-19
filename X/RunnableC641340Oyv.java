package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0Oyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC641340Oyv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ChorusCacheSyncMode a;
    public final /* synthetic */ C641090OyW b;

    @Override // java.lang.Runnable
    public final void run() {
        ChorusCacheSyncConfig chorusCacheSyncConfig = new ChorusCacheSyncConfig();
        C641020OyP c641020OyP = this.b.LJIIJJI;
        int i = c641020OyP.LJIILIIL.LJ;
        if (i < 5 || i > 30) {
            i = 15;
        }
        int i2 = c641020OyP.LJJLJLI;
        if (i2 < 500 || i2 > 2500) {
            i2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        chorusCacheSyncConfig.setMode(this.a);
        chorusCacheSyncConfig.setMaxCacheTimeMs(i2);
        chorusCacheSyncConfig.setVideoFps(i);
        if (this.a == ChorusCacheSyncMode.CHORUS_CACHE_SYNC_MODE_CONSUMER) {
            this.b.LJJLIIJ = true;
        }
        this.b.LIZJ.startChorusCacheSync(chorusCacheSyncConfig, new C640520Oxb(this));
    }

    public RunnableC641340Oyv(C641090OyW c641090OyW, ChorusCacheSyncMode chorusCacheSyncMode) {
        this.b = c641090OyW;
        this.a = chorusCacheSyncMode;
    }
}

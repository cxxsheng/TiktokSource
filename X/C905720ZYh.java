package X;

import com.bytedance.android.livesdk.player.LivePlayerAppLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerSpmLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905720ZYh {
    public final LivePlayerAppLogger LIZ;
    public final LivePlayerVqosLogger LIZIZ;
    public final LivePlayerSpmLogger LIZJ;
    public final LivePlayerExceptionLogger LIZLLL;
    public final C905730ZYi LJ;
    public final C905790ZYo LJFF;

    public C905720ZYh(LivePlayerClient client) {
        LivePlayerAppLogger livePlayerAppLogger;
        LivePlayerVqosLogger livePlayerVqosLogger;
        LivePlayerSpmLogger livePlayerSpmLogger;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        Intrinsics.checkNotNullParameter(client, "client");
        PlayerMonitorConfig playerMonitorConfig = (PlayerMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class);
        if (playerMonitorConfig.getEnableAppLog()) {
            livePlayerAppLogger = new LivePlayerAppLogger(client);
        } else {
            livePlayerAppLogger = null;
        }
        this.LIZ = livePlayerAppLogger;
        if (playerMonitorConfig.getEnableVqosLogger()) {
            livePlayerVqosLogger = new LivePlayerVqosLogger(new WeakReference(client));
        } else {
            livePlayerVqosLogger = null;
        }
        this.LIZIZ = livePlayerVqosLogger;
        if (playerMonitorConfig.getEnableSpmLoggerLogger()) {
            livePlayerSpmLogger = new LivePlayerSpmLogger(client);
        } else {
            livePlayerSpmLogger = null;
        }
        this.LIZJ = livePlayerSpmLogger;
        if (playerMonitorConfig.getEnableExceptionLogger()) {
            livePlayerExceptionLogger = new LivePlayerExceptionLogger(client);
        } else {
            livePlayerExceptionLogger = null;
        }
        this.LIZLLL = livePlayerExceptionLogger;
        this.LJ = playerMonitorConfig.getEnableTraceLogger() ? new C905730ZYi(client) : null;
        this.LJFF = new C905790ZYo(client);
    }
}

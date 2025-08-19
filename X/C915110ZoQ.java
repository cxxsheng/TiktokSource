package X;

import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.ALogConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915110ZoQ implements ILivePlayerALogger {
    public static volatile boolean LIZIZ;
    public static ALog.LogInstance LIZJ;
    public static final C915110ZoQ LIZ = new C915110ZoQ();
    public static final C0ZZM LIZLLL = (C0ZZM) LivePlayerService.INSTANCE.getConfig(C0ZZM.class);

    public static void LIZ() {
        if (LIZLLL.LIZ() && !LIZIZ) {
            LIZIZ = true;
            LIZJ = ALog.createInstance("live_player_log", new ALogConfig.Builder(C1264990iuk.LIZJ()).build());
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public final void d(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ();
        ALog.LogInstance logInstance = LIZJ;
        if (logInstance != null) {
            logInstance.i(tag, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public final void e(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ();
        ALog.LogInstance logInstance = LIZJ;
        if (logInstance != null) {
            logInstance.e(tag, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public final void i(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ();
        ALog.LogInstance logInstance = LIZJ;
        if (logInstance != null) {
            logInstance.i(tag, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.host.ILivePlayerALogger
    public final void w(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ();
        ALog.LogInstance logInstance = LIZJ;
        if (logInstance != null) {
            logInstance.w(tag, str);
        }
    }
}

package X;

import com.bytedance.android.livesdk.performance.LivePerformanceManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallMonitor;

/* renamed from: X.0aKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935100aKf {
    public final LivePlayerStallMonitor LIZ;
    public final LivePerformanceManager LIZIZ;
    public volatile boolean LIZJ;
    public long LIZLLL = -1;
    public final C934960aKR LJ = new C934960aKR();
    public final C935070aKc LJFF = new C935070aKc(this);

    public C935100aKf(LivePerformanceManager livePerformanceManager, LivePlayerStallManager livePlayerStallManager) {
        this.LIZIZ = livePerformanceManager;
        this.LIZ = new LivePlayerStallMonitor(livePlayerStallManager);
    }
}

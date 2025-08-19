package X;

import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287950jVm {
    public static final C1287950jVm LJI = new C1287950jVm();
    public final PthreadHandlerThreadV2 LIZ;
    public TransmitHandler LIZIZ;
    public final Map<Long, StackTraceElement[]> LIZJ;
    public final long LIZLLL;
    public boolean LJ;
    public final C0W7C LJFF;

    public C1287950jVm() {
        boolean z = JankDataManager.LJFF;
        this.LIZ = new PthreadHandlerThreadV2("JankDataManager");
        this.LIZLLL = 80L;
        this.LJ = false;
        this.LJFF = new C0W7C();
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = (long) (JankDataManager.LJI * 0.8d);
    }
}

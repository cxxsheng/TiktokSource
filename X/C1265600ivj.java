package X;

import com.bytedance.crash.monitor.CacheManager;
import com.bytedance.crash.monitor.MonitorManager;
import java.util.Map;

/* renamed from: X.0ivj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265600ivj extends C1265510iva {
    public static final C1264590iu6 LIZLLL = new C1264590iu6();

    @Override // com.bytedance.crash.monitor.EventMonitor
    public Map<String, Object> getCommParams() {
        return null;
    }

    public C1265600ivj() {
        super(LIZLLL);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public final RunnableC1264070itG getEnsureDeliver() {
        RunnableC1264070itG appEnsureManager = MonitorManager.getAppEnsureManager();
        appEnsureManager.d = this;
        return appEnsureManager;
    }

    public final C1266670ixS LIZJ(long j) {
        CacheManager cacheManager = this.LIZ;
        if (cacheManager.LJFF == null) {
            cacheManager.LJFF = CacheManager.CachedVersion.getCurrent(cacheManager.LIZ);
        }
        return cacheManager.LJFF.getAfter(cacheManager.LIZ, j);
    }

    public C1265600ivj(String str, String str2, long j) {
        super(LIZLLL, str, str2, j);
        C1264990iuk.LJI(j, 0L, 0L, str2);
    }
}

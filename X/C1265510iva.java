package X;

import android.text.TextUtils;
import com.bytedance.crash.monitor.CacheManager;
import com.bytedance.crash.monitor.EventMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;

/* renamed from: X.0iva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265510iva extends EventMonitor {
    public static final ArrayList<C1265510iva> LIZJ = new ArrayList<>();
    public final CacheManager LIZ;
    public C1266670ixS LIZIZ;

    @Override // com.bytedance.crash.monitor.EventMonitor
    public long getManifestVersionCode() {
        return getVersion().LIZJ;
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public long getUpdateVersionCode() {
        return getVersion().LIZIZ;
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public long getVersionCode() {
        return getVersion().LIZ;
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public String getVersionName() {
        return getVersion().LIZLLL;
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public String getAppId() {
        if (this.mAppId != null) {
            return this.mAppId;
        }
        return this.LIZ.LIZIZ(0L);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public String getChannel() {
        if (this.mChannel != null) {
            return this.mChannel;
        }
        CacheManager cacheManager = this.LIZ;
        return cacheManager.LIZJ(".chn").getBefore(cacheManager.LIZ, ".chn", 0L);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public long getUserId() {
        if (this.mUserId != 0) {
            return this.mUserId;
        }
        return this.LIZ.LJI(0L);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public C1266670ixS getVersion() {
        C1266670ixS c1266670ixS = this.LIZIZ;
        if (c1266670ixS != null) {
            return c1266670ixS;
        }
        if (this.mVersionName != null && this.mVersionCode != 0) {
            this.LIZIZ = new C1266670ixS(this.mVersionCode, this.mUpdateVersionCode, this.mManifestVersionCode, this.mVersionName);
        } else {
            CacheManager cacheManager = this.LIZ;
            if (cacheManager.LJFF == null) {
                cacheManager.LJFF = CacheManager.CachedVersion.getCurrent(cacheManager.LIZ);
            }
            C1266670ixS before = cacheManager.LJFF.getBefore(cacheManager.LIZ, 0L);
            if (before == null) {
                before = new C1266670ixS(0L, 0L, 0L, "0");
            }
            this.LIZIZ = before;
        }
        return this.LIZIZ;
    }

    public final String LIZ(long j) {
        CacheManager cacheManager = this.LIZ;
        return cacheManager.LIZJ(".chn").getBefore(cacheManager.LIZ, ".chn", j);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public final void setChannel(String str) {
        this.mChannel = str;
        CacheManager cacheManager = this.LIZ;
        cacheManager.LIZJ(".chn").update(cacheManager.LIZ, ".chn", str);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public final void setDeviceId(String str) {
        this.mDeviceId = str;
        CacheManager cacheManager = this.LIZ;
        cacheManager.LIZJ(".did").update(cacheManager.LIZ, ".did", str);
    }

    public C1265510iva(C1264590iu6 c1264590iu6) {
        super(c1264590iu6);
        LIZJ.add(this);
        this.LIZ = new CacheManager(C1264990iuk.LJFF());
    }

    public final C1266670ixS LIZIZ(long j) {
        CacheManager cacheManager = this.LIZ;
        if (cacheManager.LJFF == null) {
            cacheManager.LJFF = CacheManager.CachedVersion.getCurrent(cacheManager.LIZ);
        }
        return cacheManager.LJFF.getBefore(cacheManager.LIZ, j);
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public String getDeviceId(String str) {
        if (!TextUtils.isEmpty(this.mDeviceId)) {
            return this.mDeviceId;
        }
        String strLJ = this.LIZ.LJ(0L);
        if (TextUtils.isEmpty(strLJ)) {
            return str;
        }
        return strLJ;
    }

    @Override // com.bytedance.crash.monitor.EventMonitor
    public final void setUserId(long j) {
        this.mUserId = j;
        CacheManager cacheManager = this.LIZ;
        cacheManager.LIZJ(".uid").update(cacheManager.LIZ, ".uid", String.valueOf(j));
    }

    public C1265510iva(final String str, final String str2, final long j) {
        super(str, str2, j, 0L, 0L);
        LIZJ.add(this);
        CacheManager cacheManager = new CacheManager(C1264990iuk.LJFF(), str);
        this.LIZ = cacheManager;
        HandlerThreadC1252510iac handlerThreadC1252510iac = HandlerThreadC1252510iac.e;
        if (ThreadMethodProxy.currentThread() == HandlerThreadC1252510iac.LJ()) {
            cacheManager.LJII(str);
            cacheManager.LJIIIIZZ(j, 0L, 0L, str2);
        } else {
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iwp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.LIZ.LJII(str);
                    this.d.LIZ.LJIIIIZZ(j, 0L, 0L, str2);
                }
            });
        }
    }

    public C1265510iva(C1264590iu6 c1264590iu6, final String str, final String str2, final long j) {
        super(c1264590iu6, str, str2, j, 0L, 0L);
        LIZJ.add(this);
        CacheManager cacheManager = new CacheManager(C1264990iuk.LJFF(), str);
        this.LIZ = cacheManager;
        HandlerThreadC1252510iac handlerThreadC1252510iac = HandlerThreadC1252510iac.e;
        if (ThreadMethodProxy.currentThread() == HandlerThreadC1252510iac.LJ()) {
            cacheManager.LJII(str);
            cacheManager.LJIIIIZZ(j, 0L, 0L, str2);
        } else {
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iwo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.LIZ.LJII(str);
                    this.d.LIZ.LJIIIIZZ(j, 0L, 0L, str2);
                }
            });
        }
    }
}

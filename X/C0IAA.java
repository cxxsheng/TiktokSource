package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IAA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAA {
    public final C0IAB LIZ;

    public final void LIZIZ(C0IAT c0iat) {
        String string;
        C0IA9 c0ia9 = this.LIZ.LIZJ;
        c0ia9.LJ = c0iat;
        C0IAH c0iah = c0ia9.LIZJ;
        Map<String, String> mapLIZ = c0iat.LIZ();
        c0iah.LIZIZ.writeLock().lock();
        try {
            HashMap map = (HashMap) mapLIZ;
            if (!map.isEmpty()) {
                ((HashMap) c0iah.LIZLLL).putAll(map);
                c0iah.LIZ = true;
                c0iah.LIZJ.signalAll();
            }
            c0iah.LIZIZ.writeLock().unlock();
            C0IAH c0iah2 = c0ia9.LIZJ;
            Map<String, String> mapLIZ2 = c0iat.LIZ();
            c0iah2.getClass();
            try {
                for (Map.Entry entry : ((HashMap) mapLIZ2).entrySet()) {
                    c0iah2.LJFF.putString((String) entry.getKey(), (String) entry.getValue());
                    Logger.debug();
                }
                c0iah2.LJFF.commit();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.dtrait.man.DTraitCacheManager", "udis3ca", "java/lang/Throwable", ProfileManager.VERSION);
                C0IAC.LIZJ(DTraitLogLevel.ERROR, "[device]", "cacheDTraitInfo ", String.format("updateDiskCache# write error: %s", th.getMessage()), th);
            }
            DTraitLogLevel dTraitLogLevel = DTraitLogLevel.DEBUG;
            Object[] objArr = new Object[1];
            if (c0ia9.LJ != null) {
                string = c0ia9.LJ.toString();
            } else {
                string = "";
            }
            objArr[0] = string;
            C0IAC.LIZJ(dTraitLogLevel, "[device]", "cacheDTraitInfo ", String.format("cDt# update dtraitInfo success from server: %s", objArr), null);
        } catch (Throwable th2) {
            c0iah.LIZIZ.writeLock().unlock();
            throw th2;
        }
    }

    public C0IAA(Context context, C0IAE c0iae) {
        this.LIZ = new C0IAB(context, new C0IAH(context), c0iae);
    }

    public final Map<String, String> LIZ(String str, DTraitRiskType dTraitRiskType, int i) {
        C0IAB c0iab = this.LIZ;
        c0iab.getClass();
        if (!C0IBQ.LIZ) {
            return new HashMap();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C466390IAo c466390IAo = (C466390IAo) ((ConcurrentHashMap) c0iab.LIZLLL).get(dTraitRiskType.getValue());
        if (c466390IAo != null && c466390IAo.LIZ()) {
            Logger.debug();
            return c466390IAo.LIZ;
        }
        if (c0iab.LJ.compareAndSet(false, true)) {
            try {
                C466390IAo c466390IAo2 = (C466390IAo) ((ConcurrentHashMap) c0iab.LIZLLL).get(dTraitRiskType.getValue());
                if (c466390IAo2 != null && c466390IAo2.LIZ()) {
                    Map<String, String> map = c466390IAo2.LIZ;
                    c0iab.LJ.set(false);
                    synchronized (c0iab.LJFF) {
                        c0iab.LJFF.notifyAll();
                    }
                    return map;
                }
                Map<String, String> mapLIZ = c0iab.LIZ(str, dTraitRiskType, i);
                if (!((HashMap) mapLIZ).isEmpty()) {
                    ((ConcurrentHashMap) c0iab.LIZLLL).put(dTraitRiskType.getValue(), new C466390IAo(mapLIZ));
                    Logger.debug();
                }
                c0iab.LJ.set(false);
                synchronized (c0iab.LJFF) {
                    c0iab.LJFF.notifyAll();
                }
                return mapLIZ;
            } catch (Throwable th) {
                c0iab.LJ.set(false);
                synchronized (c0iab.LJFF) {
                    c0iab.LJFF.notifyAll();
                    throw th;
                }
            }
        }
        long jCurrentTimeMillis2 = i - (System.currentTimeMillis() - jCurrentTimeMillis);
        Logger.debug();
        if (jCurrentTimeMillis2 > 0) {
            synchronized (c0iab.LJFF) {
                try {
                    c0iab.LJFF.wait(jCurrentTimeMillis2);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.DTraitProcessor", "getDTrait", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
            c466390IAo = (C466390IAo) ((ConcurrentHashMap) c0iab.LIZLLL).get(dTraitRiskType.getValue());
            if (c466390IAo != null && c466390IAo.LIZ()) {
                Logger.debug();
                return c466390IAo.LIZ;
            }
        }
        Logger.debug();
        if (c466390IAo != null) {
            return c466390IAo.LIZ;
        }
        return new HashMap();
    }
}

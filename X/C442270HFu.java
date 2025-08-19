package X;

import Y.ARunnableS36S1200000_10;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mobsec.matrix.a;
import com.bytedance.mobsec.metasec.core.c;
import com.bytedance.mobsec.metasec.core.e;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import ms.bd.c.g1;
import ms.bd.c.q0;

/* renamed from: X.0HFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442270HFu {
    public static volatile long LIZ;
    public static volatile long LIZIZ;
    public static volatile long LIZJ;
    public static volatile boolean LIZLLL;
    public static final ConcurrentHashMap LJ = new ConcurrentHashMap();

    public static synchronized e LIZ(String str) {
        if (str != null) {
            if (!LIZLLL) {
                return null;
            }
            Object objA = a.a(67108866, 0, 0L, str, null);
            if (objA == null) {
                return null;
            }
            c cVar = (c) LJ.get(str);
            if (cVar == null) {
                return null;
            }
            return new e(cVar, q0.a().b(), ((Long) objA).longValue());
        }
        throw new NullPointerException("appID must be set");
    }

    public static synchronized void LIZIZ(Context context, String str) {
        if (!LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Context applicationContext = context.getApplicationContext();
            q0.a().a(applicationContext);
            g1.a(applicationContext, str);
            LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
            a.a(16777219, 0, 0L, null, applicationContext);
            LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
            LIZLLL = true;
        }
    }

    public static synchronized boolean LIZJ(Context context, c cVar) {
        String str;
        if (context != null) {
            if (cVar != null) {
                String str2 = cVar.LIZ;
                if (str2 != null && str2.length() > 0) {
                    str = cVar.LIZ;
                } else {
                    str = cVar.LJI;
                }
                if (str != null && str.length() > 0) {
                    String str3 = (String) ((HashMap) cVar.LJIILJJIL).get("kSt");
                    if (str3 != null) {
                        str3.equals(ProfileManager.VERSION);
                    }
                    LIZIZ(context, "metasec_ml");
                    ConcurrentHashMap concurrentHashMap = LJ;
                    if (concurrentHashMap.containsKey(str)) {
                        return false;
                    }
                    if (!cVar.LJIIIZ.isEmpty()) {
                        a.a(33554449, 0, 0L, cVar.LJIIIZ, null);
                    }
                    String strLIZ = cVar.LIZ();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean zBooleanValue = ((Boolean) a.a(67108865, 0, 0L, strLIZ, null)).booleanValue();
                    LIZIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (!zBooleanValue) {
                        return false;
                    }
                    concurrentHashMap.put(str, cVar);
                    ThreadMethodProxy.start(new TransmitThread(new ARunnableS36S1200000_10(context, cVar, str, 0)));
                    return true;
                }
                throw new NullPointerException("appID must be set");
            }
            throw new NullPointerException("config could not be null");
        }
        throw new NullPointerException("context could not be null");
    }
}

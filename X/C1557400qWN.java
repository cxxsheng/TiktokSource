package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0qWN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557400qWN {
    public static final Map<String, C1557410qWO> LIZ = new LinkedHashMap();

    public static C1557410qWO LIZ(String str) {
        C1557410qWO c1557410qWO;
        Map<String, C1557410qWO> map = LIZ;
        synchronized (map) {
            c1557410qWO = (C1557410qWO) ((LinkedHashMap) map).get(str);
            if (c1557410qWO == null) {
                c1557410qWO = new C1557410qWO();
                map.put(str, c1557410qWO);
            }
        }
        return c1557410qWO;
    }

    public static void LIZLLL(String str) {
        try {
            C1557410qWO c1557410qWOLIZ = LIZ(str);
            try {
                c1557410qWOLIZ.LIZJ.lock();
                if (c1557410qWOLIZ.LIZ != 0) {
                    c1557410qWOLIZ.LIZ--;
                }
                c1557410qWOLIZ.LIZJ.unlock();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                c1557410qWOLIZ.LIZJ.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.gec5.loc20.ResLockManager", "readUnlock", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static void LJFF(String str) {
        try {
            C1557410qWO c1557410qWOLIZ = LIZ(str);
            try {
                c1557410qWOLIZ.LIZJ.lock();
                c1557410qWOLIZ.LIZIZ = false;
                c1557410qWOLIZ.LIZJ.unlock();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                c1557410qWOLIZ.LIZJ.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.gec5.loc20.ResLockManager", "writeUnlock", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static boolean LIZIZ(String str) {
        Object objCreateFailure;
        try {
            C1557410qWO c1557410qWOLIZ = LIZ(str);
            boolean z = false;
            int i = 0;
            while (true) {
                c1557410qWOLIZ.LIZJ.lock();
                if (c1557410qWOLIZ.LIZIZ) {
                    c1557410qWOLIZ.LIZJ.unlock();
                    i += 10;
                    Thread.sleep(10L);
                    if (i >= 50) {
                        break;
                    }
                } else {
                    c1557410qWOLIZ.LIZ++;
                    c1557410qWOLIZ.LIZJ.unlock();
                    z = true;
                    break;
                }
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.loc20.ResLockManager", "readLock", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static boolean LIZJ(String str) {
        Object objCreateFailure;
        boolean z;
        try {
            C1557410qWO c1557410qWOLIZ = LIZ(str);
            try {
                c1557410qWOLIZ.LIZJ.lock();
                if (c1557410qWOLIZ.LIZIZ) {
                    c1557410qWOLIZ.LIZJ.unlock();
                    z = false;
                } else {
                    c1557410qWOLIZ.LIZ++;
                    c1557410qWOLIZ.LIZJ.unlock();
                    z = true;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                c1557410qWOLIZ.LIZJ.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.gec5.loc20.ResLockManager", "readTryLock", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static boolean LJ(String str) {
        Object objCreateFailure;
        boolean z;
        try {
            C1557410qWO c1557410qWOLIZ = LIZ(str);
            try {
                c1557410qWOLIZ.LIZJ.lock();
                if (c1557410qWOLIZ.LIZ <= 0 && !c1557410qWOLIZ.LIZIZ) {
                    z = true;
                    c1557410qWOLIZ.LIZIZ = true;
                } else {
                    c1557410qWOLIZ.LIZJ.unlock();
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } finally {
                c1557410qWOLIZ.LIZJ.unlock();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.loc20.ResLockManager", "writeTryLock", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }
}

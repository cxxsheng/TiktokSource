package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterCheckDbAfterLockEnable;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.UCException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380640EpP {
    public final UCTable LIZ;
    public final String LIZIZ;
    public final ReentrantReadWriteLock LIZJ;
    public final InterfaceC380670EpS LIZLLL;
    public boolean LJ;

    public final boolean LIZ() {
        Lazy lazy = UserCenterCheckDbAfterLockEnable.LIZ;
        if (((Boolean) UserCenterCheckDbAfterLockEnable.LIZ.getValue()).booleanValue()) {
            return this.LIZLLL.LIZ();
        }
        return true;
    }

    public final <V> Object LIZIZ(String action, Function0<? extends V> block) {
        Object objCreateFailure;
        String message;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(block, "block");
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.LIZJ.readLock().lock();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.sto1.db.dba", "safrea12ialu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (LIZ()) {
            objCreateFailure = block.invoke();
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure) && UserCenterConfigDowngradeSettings.LIZ().LIZ()) {
                C381440Eqh.LJI(this.LIZ.getIdlTableName(), jElapsedRealtimeNanos, action, 1, null, null, 96);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("db error, ");
                sb.append(this.LIZIZ);
                sb.append(", ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C379350EnK.LIZLLL(StringBuilderCache.release(sb));
                C381440Eqh.LJI(this.LIZ.getIdlTableName(), jElapsedRealtimeNanos, action, 0, thM1869exceptionOrNullimpl, "db_error", 64);
            }
            this.LIZJ.readLock().unlock();
            if (!Result.m1873isSuccessimpl(objCreateFailure)) {
                C380660EpR c380660EpR = UCException.Companion;
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 == null || (message = thM1869exceptionOrNullimpl2.getMessage()) == null) {
                    message = "";
                }
                c380660EpR.getClass();
                Object objCreateFailure2 = ResultKt.createFailure(new UCException(2, message, null));
                Result.m1866constructorimpl(objCreateFailure2);
                return objCreateFailure2;
            }
            return objCreateFailure;
        }
        throw new IllegalStateException("db condition not ready");
    }

    public final boolean LIZJ(String action, Function0<Unit> block) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(block, "block");
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.LIZJ.writeLock().lock();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.sto1.db.dba", "saftab1ope", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (LIZ()) {
            block.invoke();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                C381440Eqh.LJI(this.LIZ.getIdlTableName(), jElapsedRealtimeNanos, action, 1, null, null, 96);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("db error, operate ");
                sb.append(action);
                sb.append(' ');
                sb.append(this.LIZIZ);
                sb.append(", ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C379350EnK.LIZJ(StringBuilderCache.release(sb));
                C381440Eqh.LJI(this.LIZ.getIdlTableName(), jElapsedRealtimeNanos, action, 0, thM1869exceptionOrNullimpl, "db_error", 64);
            }
            this.LIZJ.writeLock().unlock();
            return Result.m1873isSuccessimpl(objCreateFailure);
        }
        throw new IllegalStateException("db condition not ready");
    }

    public final boolean LIZLLL(String action, Function0<Unit> block) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(block, "block");
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.LIZJ.writeLock().lock();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.sto1.db.dba", "safwr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (LIZ()) {
            block.invoke();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                C381440Eqh.LJI(this.LIZ.getIdlTableName(), jElapsedRealtimeNanos, action, 1, null, null, 96);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                if (this.LJ) {
                    str = "write_local";
                } else {
                    str = "write_sync";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("db error, ");
                sb.append(str);
                sb.append(' ');
                sb.append(this.LIZIZ);
                sb.append(", ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C379350EnK.LJI(StringBuilderCache.release(sb));
                C381440Eqh.LJI(this.LIZ.getIdlTableName(), jElapsedRealtimeNanos, action, 0, thM1869exceptionOrNullimpl, "db_error", 64);
            }
            this.LIZJ.writeLock().unlock();
            return Result.m1873isSuccessimpl(objCreateFailure);
        }
        throw new IllegalStateException("db condition not ready");
    }

    public C380640EpP(UCTable table, String logTag, ReentrantReadWriteLock lock, InterfaceC380670EpS conditionChecker) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(conditionChecker, "conditionChecker");
        this.LIZ = table;
        this.LIZIZ = logTag;
        this.LIZJ = lock;
        this.LIZLLL = conditionChecker;
    }
}

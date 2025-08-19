package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterGlobalLockEnable;
import com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eoi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380210Eoi implements InterfaceC380630EpO {
    public final UserCenterDatabase LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC380630EpO
    public final boolean LIZ() {
        return !this.LIZLLL;
    }

    public final void LIZIZ() {
        Object objCreateFailure;
        Object objCreateFailure2;
        C379350EnK.LIZIZ(O.C("close db ", this.LIZIZ, " start"));
        this.LIZLLL = true;
        if (((Boolean) UserCenterGlobalLockEnable.LIZ.getValue()).booleanValue()) {
            ReentrantReadWriteLock reentrantReadWriteLock = C380650EpQ.LIZIZ;
            reentrantReadWriteLock.writeLock().lock();
            try {
                this.LIZ.close();
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.db.dbc", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl != null) {
                C379350EnK.LIZIZ(O.C("close db ", this.LIZIZ, " error, ", thM1869exceptionOrNullimpl.getMessage()));
            }
            reentrantReadWriteLock.writeLock().unlock();
        } else {
            try {
                this.LIZ.close();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.use.in.db.dbc", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl2 != null) {
                C379350EnK.LIZIZ(O.C("close db ", this.LIZIZ, " error, ", thM1869exceptionOrNullimpl2.getMessage()));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        C379350EnK.LIZIZ(O.C("close db ", this.LIZIZ, " finish"));
    }

    public C380210Eoi(UserCenterDatabase db, String dbName, String dbOwnerId) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(dbOwnerId, "dbOwnerId");
        this.LIZ = db;
        this.LIZIZ = dbName;
        this.LIZJ = dbOwnerId;
    }
}

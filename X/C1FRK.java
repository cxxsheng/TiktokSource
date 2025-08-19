package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.security.database.XBizDBWCDB2OpenHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tencent.wcdb.compat.SQLiteDatabase;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FRK, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FRK<T extends BaseTableEntity> {
    public final Class<T> LIZ;

    public C1FRK(Class<T> mTableEntityClazz) {
        Intrinsics.checkNotNullParameter(mTableEntityClazz, "mTableEntityClazz");
        this.LIZ = mTableEntityClazz;
    }

    public final <R> R LIZ(Function1<? super C1FRJ, ? extends R> action) {
        SQLiteDatabase writableDatabase;
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            ReentrantReadWriteLock.ReadLock lock = new ReentrantReadWriteLock().readLock();
            lock.lock();
            try {
                ThreadMethodProxy.currentThread();
                ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                XBizDBWCDB2OpenHelper value = XBizDBWCDB2OpenHelper.LIZ.getValue();
                if (value != null) {
                    writableDatabase = value.getWritableDatabase();
                } else {
                    writableDatabase = null;
                }
                Intrinsics.checkNotNull(writableDatabase);
                return action.invoke(new C20453314ts(writableDatabase));
            } finally {
                lock.unlock();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.ba.bas42", "readb", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GFS.LIZIZ, th);
            return null;
        }
    }

    public final <R> R LIZIZ(Function1<? super C1FRJ, ? extends R> action) {
        int readHoldCount;
        SQLiteDatabase writableDatabase;
        Intrinsics.checkNotNullParameter(action, "action");
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
        } else {
            readHoldCount = 0;
        }
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ThreadMethodProxy.currentThread();
            ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            XBizDBWCDB2OpenHelper value = XBizDBWCDB2OpenHelper.LIZ.getValue();
            if (value != null) {
                writableDatabase = value.getWritableDatabase();
            } else {
                writableDatabase = null;
            }
            Intrinsics.checkNotNull(writableDatabase);
            return action.invoke(new C20453314ts(writableDatabase));
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}

package X;

import android.os.SystemClock;
import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0wVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787610wVg {
    public SupportSQLiteOpenHelper LIZ;
    public final TransmitHandler LIZIZ;
    public Runnable LIZJ;
    public final Object LIZLLL;
    public final long LJ;
    public final Executor LJFF;
    public int LJI;
    public final long LJII;
    public SupportSQLiteDatabase LJIIIIZZ;
    public boolean LJIIIZ;
    public final RunnableC1787630wVi LJIIJ;
    public final RunnableC1787620wVh LJIIJJI;

    public final SupportSQLiteDatabase LIZJ() {
        SupportSQLiteDatabase supportSQLiteDatabase;
        synchronized (this.LIZLLL) {
            supportSQLiteDatabase = this.LJIIIIZZ;
        }
        return supportSQLiteDatabase;
    }

    public final void LIZ() {
        synchronized (this.LIZLLL) {
            int i = this.LJI;
            if (i > 0) {
                int i2 = i - 1;
                this.LJI = i2;
                if (i2 == 0) {
                    if (this.LJIIIIZZ == null) {
                        return;
                    } else {
                        this.LIZIZ.postDelayed(this.LJIIJ, this.LJ);
                    }
                }
                return;
            }
            throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
        }
    }

    public final SupportSQLiteDatabase LIZLLL() {
        synchronized (this.LIZLLL) {
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LJIIJ);
            this.LJI++;
            if (!this.LJIIIZ) {
                SupportSQLiteDatabase supportSQLiteDatabase = this.LJIIIIZZ;
                if (supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen()) {
                    return this.LJIIIIZZ;
                }
                SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.LIZ;
                if (supportSQLiteOpenHelper != null) {
                    SupportSQLiteDatabase writableDatabase = supportSQLiteOpenHelper.getWritableDatabase();
                    this.LJIIIIZZ = writableDatabase;
                    return writableDatabase;
                }
                throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
            }
            throw new IllegalStateException("Attempting to open already closed database.");
        }
    }

    public final <V> V LIZIZ(Function<SupportSQLiteDatabase, V> function) {
        try {
            return function.apply(LIZLLL());
        } finally {
            LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wVi] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0wVh] */
    public C1787610wVg(long j, TimeUnit timeUnit, Executor executor) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AutoCloser_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = null;
        this.LIZLLL = new Object();
        this.LJI = 0;
        this.LJII = SystemClock.uptimeMillis();
        this.LJIIIZ = false;
        this.LJIIJ = new Runnable() { // from class: X.0wVi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1787610wVg c1787610wVg = this.a;
                c1787610wVg.LJFF.execute(c1787610wVg.LJIIJJI);
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.0wVh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a.LIZLLL) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    C1787610wVg c1787610wVg = this.a;
                    if (jUptimeMillis - c1787610wVg.LJII < c1787610wVg.LJ) {
                        return;
                    }
                    if (c1787610wVg.LJI != 0) {
                        return;
                    }
                    Runnable runnable = c1787610wVg.LIZJ;
                    if (runnable != null) {
                        runnable.run();
                        SupportSQLiteDatabase supportSQLiteDatabase = this.a.LJIIIIZZ;
                        if (supportSQLiteDatabase != null && supportSQLiteDatabase.isOpen()) {
                            try {
                                this.a.LJIIIIZZ.close();
                                this.a.LJIIIIZZ = null;
                            } catch (IOException e) {
                                throw e;
                            }
                        }
                        return;
                    }
                    throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
            }
        };
        this.LJ = timeUnit.toMillis(j);
        this.LJFF = executor;
    }
}

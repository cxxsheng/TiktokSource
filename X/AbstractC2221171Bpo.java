package X;

import android.app.Application;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.librarian.Librarian;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bpo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2221171Bpo implements Closeable, Flushable {
    public static C2221131Bpk h;
    public static final C1561060qcH i;
    public static File j;
    public static final ReentrantReadWriteLock k;
    public static final C2221201Bpr l;

    /* renamed from: m, reason: collision with root package name */
    public static final C2221151Bpm f4613m = new C2221151Bpm();
    public long a;
    public final C2221131Bpk e;
    public final File f;
    public final long g = 8388608;
    public final ReentrantReadWriteLock b = new ReentrantReadWriteLock();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final C1561060qcH d = new C1561060qcH();

    public abstract int LIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL(long j2);

    public abstract void LJ(int i2, long j2, byte[] bArr, int i3);

    public abstract void LJFF(int i2, long j2, byte[] bArr, int i3);

    public final long LIZIZ() {
        ReentrantReadWriteLock.ReadLock lock = this.b.readLock();
        lock.lock();
        try {
            return this.a;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c.compareAndSet(false, true)) {
            C2221151Bpm c2221151Bpm = f4613m;
            C2221131Bpk c2221131Bpk = this.e;
            c2221151Bpm.getClass();
            C2221151Bpm.LJ(c2221131Bpk);
            LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Bpr] */
    static {
        try {
            Application application = GeckoFileSystem.LIZLLL;
            if (application == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            Librarian.LJFF("gkfs", true, application);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.sto1.io.GkFSBlockBuffer", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        i = new C1561060qcH();
        k = new ReentrantReadWriteLock();
        l = new LruCache<C2221131Bpk, C2221161Bpn>() { // from class: X.1Bpr
            @Override // android.util.LruCache
            public final int sizeOf(C2221131Bpk c2221131Bpk, C2221161Bpn c2221161Bpn) {
                C2221161Bpn c2221161Bpn2 = c2221161Bpn;
                if (c2221161Bpn2 != null) {
                    return c2221161Bpn2.LIZ;
                }
                return 1;
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, C2221131Bpk c2221131Bpk, C2221161Bpn c2221161Bpn, C2221161Bpn c2221161Bpn2) {
                Integer numValueOf;
                C2221131Bpk c2221131Bpk2 = c2221131Bpk;
                C2221161Bpn c2221161Bpn3 = c2221161Bpn2;
                super.entryRemoved(z, c2221131Bpk2, c2221161Bpn, c2221161Bpn3);
                C1561060qcH c1561060qcH = AbstractC2221171Bpo.i;
                StringBuilder sb = StringBuilderCache.get();
                AbstractC2221171Bpo abstractC2221171Bpo = null;
                if (c2221131Bpk2 != null) {
                    numValueOf = Integer.valueOf(c2221131Bpk2.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" removed from buffer-cache, evicted:");
                sb.append(z);
                sb.append(", newValue=");
                if (c2221161Bpn3 != null) {
                    abstractC2221171Bpo = c2221161Bpn3.LIZIZ;
                }
                sb.append(abstractC2221171Bpo);
                C1561060qcH.LIZ(c1561060qcH, "GkFSBlockBuffer", StringBuilderCache.release(sb), 0, false, 12);
            }
        };
    }

    public final void LJI(int i2) {
        synchronized (this) {
            ReentrantReadWriteLock.ReadLock lock = this.b.readLock();
            lock.lock();
            try {
                long j2 = this.a + i2;
                lock.unlock();
                LIZLLL(j2);
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
    }

    public AbstractC2221171Bpo(C2221131Bpk c2221131Bpk, File file) {
        this.e = c2221131Bpk;
        this.f = file;
        this.a = file.length();
    }
}

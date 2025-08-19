package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235170i8e {
    public final C1235150i8c LIZ = new C1235150i8c(0);
    public final ConcurrentMap<String, C1235150i8c> LIZIZ = new ConcurrentHashMap();
    public final ReentrantReadWriteLock.ReadLock LIZJ;
    public final ReentrantReadWriteLock.WriteLock LIZLLL;
    public long LJ;
    public final long LJFF;
    public C2015107oA LJI;
    public final List<InterfaceC1235160i8d> LJII;

    public final void LIZJ() {
        this.LIZJ.unlock();
        ThreadUtils.LIZLLL(new RunnableC1235180i8f(this));
    }

    public final C1233670i6E LIZ() {
        this.LIZJ.lock();
        C1233470i5u c1233470i5u = this.LIZ.LIZ;
        C1233470i5u c1233470i5u2 = this.LIZ.LIZIZ;
        if (c1233470i5u != null && c1233470i5u2 != null) {
            return new C1233670i6E(c1233470i5u, c1233470i5u2, System.currentTimeMillis(), null, 48);
        }
        return null;
    }

    public C1235170i8e() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZJ = reentrantReadWriteLock.readLock();
        this.LIZLLL = reentrantReadWriteLock.writeLock();
        this.LJFF = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJII = new ArrayList();
    }

    public final void LIZIZ(C1235150i8c c1235150i8c, int i) {
        C1233470i5u c1233470i5u = c1235150i8c.LIZ;
        if (c1233470i5u != null) {
            int i2 = 0;
            while (i2 < i && c1233470i5u != null) {
                if (Intrinsics.areEqual(c1233470i5u, c1235150i8c.LIZIZ)) {
                    return;
                }
                C1233470i5u c1233470i5u2 = c1233470i5u.LJFF;
                c1235150i8c.LIZJ.decrementAndGet();
                C1233470i5u c1233470i5u3 = c1233470i5u.LIZLLL;
                if (c1233470i5u3 != null) {
                    c1233470i5u3.LJ = c1233470i5u.LJ;
                }
                C1233470i5u c1233470i5u4 = c1233470i5u.LJ;
                if (c1233470i5u4 != null) {
                    c1233470i5u4.LIZLLL = c1233470i5u3;
                }
                if (Intrinsics.areEqual(c1233470i5u, this.LIZ.LIZ)) {
                    this.LIZ.LIZ = c1233470i5u.LJ;
                }
                if (Intrinsics.areEqual(c1233470i5u, this.LIZ.LIZIZ)) {
                    this.LIZ.LIZIZ = c1233470i5u.LIZLLL;
                }
                this.LIZ.LIZJ.decrementAndGet();
                Iterator it = ((ArrayList) this.LJII).iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC1235160i8d) it.next()).LIZIZ();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.lab.LabelCacheAndProvider", "deleteNode", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                c1233470i5u.LJFF = null;
                c1233470i5u.LIZLLL = null;
                c1233470i5u.LJ = null;
                i2++;
                c1233470i5u = c1233470i5u2;
            }
            c1235150i8c.LIZ = c1233470i5u;
        }
    }
}

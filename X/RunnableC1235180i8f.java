package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1235180i8f implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1235170i8e a;

    public RunnableC1235180i8f(C1235170i8e c1235170i8e) {
        this.a = c1235170i8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Unit unit;
        int i;
        C1235150i8c c1235150i8c;
        Map<String, Integer> mapLIZIZ;
        Integer num;
        AtomicInteger atomicInteger;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1235170i8e c1235170i8e = this.a;
        long j = c1235170i8e.LJ;
        if (jCurrentTimeMillis > j && jCurrentTimeMillis - j < c1235170i8e.LJFF) {
            return;
        }
        try {
        } catch (Throwable th) {
        }
        if (!c1235170i8e.LIZLLL.tryLock()) {
            return;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        try {
            try {
                for (Map.Entry entry : ((ConcurrentHashMap) this.a.LIZIZ).entrySet()) {
                    C1235150i8c c1235150i8c2 = (C1235150i8c) entry.getValue();
                    int iIntValue = 0;
                    if (c1235150i8c2 != null && (atomicInteger = c1235150i8c2.LIZJ) != null) {
                        i = atomicInteger.get();
                    } else {
                        i = 0;
                    }
                    C1235170i8e c1235170i8e2 = this.a;
                    Object key = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                    String str = (String) key;
                    C2015107oA c2015107oA = c1235170i8e2.LJI;
                    if (c2015107oA != null && (mapLIZIZ = c2015107oA.LIZIZ()) != null && (num = mapLIZIZ.get(str)) != null) {
                        iIntValue = num.intValue();
                    }
                    int iMax = i - Math.max(iIntValue, 1);
                    if (iMax > 0 && (c1235150i8c = (C1235150i8c) entry.getValue()) != null) {
                        this.a.LIZIZ(c1235150i8c, iMax);
                    }
                }
                this.a.LJ = System.currentTimeMillis();
                this.a.LIZLLL.unlock();
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.sf.lab.LabelCacheAndProvider$clearOverNode$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C1235250i8m.LIZ("SFWProvider", "clearOverNode", th2);
                    this.a.LIZLLL.unlock();
                    unit = Unit.INSTANCE;
                } catch (Throwable th3) {
                    try {
                        this.a.LIZLLL.unlock();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        throw th3;
                    } finally {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.lab.LabelCacheAndProvider$clearOverNode$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th4) {
        }
    }
}

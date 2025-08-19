package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xrsdk.api.host.threadpool.IXQThreadPool;
import com.bytedance.android.xrtc.host.threadpool.XQThreadPoolImp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822620xQ9 {
    public static final void LIZ(Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            f.invoke();
        } else {
            XQContext.INSTANCE.getMainHandler().post(new RunnableC1812480x9n(f));
        }
    }

    public static final void LIZJ(Function0<Unit> f) {
        IXQThreadPool iXQThreadPoolLIZIZ;
        Intrinsics.checkNotNullParameter(f, "f");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQThreadPool.class, false);
        if (serviceFromMap != null) {
            iXQThreadPoolLIZIZ = (IXQThreadPool) serviceFromMap;
        } else {
            iXQThreadPoolLIZIZ = XQThreadPoolImp.LIZIZ();
        }
        if (iXQThreadPoolLIZIZ != null) {
            ExecutorService executorServiceLIZ = iXQThreadPoolLIZIZ.LIZ();
            if (executorServiceLIZ != null) {
                executorServiceLIZ.execute(new RunnableC1812480x9n(f));
                return;
            } else {
                ThreadPoolHelper.getIOExecutor().execute(new RunnableC1812480x9n(f));
                return;
            }
        }
        ThreadPoolHelper.getIOExecutor().execute(new RunnableC1812480x9n(f));
    }

    public static final void LIZLLL(Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            f.invoke();
        } else {
            Intrinsics.checkNotNull(AndroidSchedulers.mainThread().scheduleDirect(new RunnableC1812480x9n(f)));
        }
    }

    public static final void LJ(Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            f.invoke();
        } else {
            XQContext.INSTANCE.getMainHandler().post(new RunnableC1812480x9n(f));
        }
    }

    public static final void LIZIZ(Function0<Unit> f) {
        IXQThreadPool iXQThreadPoolLIZIZ;
        Intrinsics.checkNotNullParameter(f, "f");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQThreadPool.class, false);
        if (serviceFromMap != null) {
            iXQThreadPoolLIZIZ = (IXQThreadPool) serviceFromMap;
        } else {
            iXQThreadPoolLIZIZ = XQThreadPoolImp.LIZIZ();
        }
        if (iXQThreadPoolLIZIZ != null) {
            ExecutorService cPUExecutor = iXQThreadPoolLIZIZ.getCPUExecutor();
            if (cPUExecutor != null) {
                cPUExecutor.execute(new RunnableC1812480x9n(f));
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(new RunnableC1812480x9n(f));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executorService == null, service is ");
            sb.append(iXQThreadPoolLIZIZ);
            sb.append("::class.java.name");
            C1814570xDA.LIZJ("cpuThread", StringBuilderCache.release(sb));
            return;
        }
        ThreadPoolHelper.getIOExecutor().execute(new RunnableC1812480x9n(f));
    }

    public static void LJFF(long j, Function0 f) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(f, "f");
        AndroidSchedulers.mainThread().scheduleDirect(new RunnableC1812480x9n(f), j, unit);
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.PushPreloadOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0igu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256410igu<T> implements IPreloadHelper<T> {
    public final String LIZ;
    public final IPreloadHelper<T> LIZIZ;
    public final AtomicBoolean LIZJ;
    public Future<?> LIZLLL;
    public C1233720i6J LJ;

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final boolean isSameRequest(Object... params) {
        C1233720i6J c1233720i6J;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.LIZJ.get()) {
            return false;
        }
        boolean zIsSameRequest = this.LIZIZ.isSameRequest(Arrays.copyOf(params, params.length));
        if (!zIsSameRequest && (c1233720i6J = this.LJ) != null) {
            c1233720i6J.LIZ(false);
        }
        return zIsSameRequest;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final void preload(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZJ.compareAndSet(false, true)) {
            this.LIZIZ.preload(Arrays.copyOf(params, params.length));
            this.LIZLLL = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable(this) { // from class: X.0igv
                public CallbackRunnable _d_p;
                public final /* synthetic */ C1256410igu<T> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    HashMap<String, IPreloadHelper<?>> map = C1256430igw.LIZ;
                    C1256410igu<T> c1256410igu = this.a;
                    synchronized (map) {
                        map.remove(c1256410igu.LIZ);
                    }
                }
            }, ((C01HU) PushPreloadOptAB.LIZIZ.getValue()).LIZ(), TimeUnit.MILLISECONDS);
            this.LJ = new C1233720i6J(this.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IDataPreloadHelper
    public final T getResult(long j) {
        if (!this.LIZJ.get()) {
            return null;
        }
        Future<?> future = this.LIZLLL;
        boolean z = true;
        try {
            if (future != null) {
                try {
                    future.cancel(true);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.pre112", "cle", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
            synchronized (this.LIZ) {
                C1256430igw.LIZ.remove(this.LIZ);
            }
            T result = this.LIZIZ.getResult(j);
            C1233720i6J c1233720i6J = this.LJ;
            if (c1233720i6J != null) {
                if (result == null) {
                    z = false;
                }
                c1233720i6J.LIZ(z);
            }
            return result;
        } finally {
            this.LIZLLL = null;
        }
    }

    public C1256410igu(String scene, IPreloadHelper<T> preloadHelper) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(preloadHelper, "preloadHelper");
        this.LIZ = scene;
        this.LIZIZ = preloadHelper;
        this.LIZJ = new AtomicBoolean(false);
    }
}

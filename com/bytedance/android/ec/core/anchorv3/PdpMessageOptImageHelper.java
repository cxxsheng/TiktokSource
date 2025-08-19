package com.bytedance.android.ec.core.anchorv3;

import X.C0DY0;
import X.C0DY1;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOptImageHelper;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.executors.HandlerExecutorServiceImpl;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpMessageOptImageHelper {
    public static final Lazy<Field> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(144));
    public static final C0DY1 LJFF;
    public volatile Boolean LIZ;
    public final TransmitHandler LIZIZ;
    public final List<Runnable> LIZJ;
    public final C0DY0 LIZLLL;

    public final boolean LIZ() {
        if (((ArrayList) this.LIZJ).size() > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DY1] */
    static {
        Lazy lazy = UIUtils.LIZ;
        final Handler handlerLIZIZ = UIUtils.LIZIZ();
        LJFF = new HandlerExecutorServiceImpl(handlerLIZIZ) { // from class: X.0DY1
            @Override // com.facebook.common.executors.HandlerExecutorServiceImpl, java.util.concurrent.Executor
            public final void execute(final Runnable runnable) {
                Lazy lazy2 = UIUtils.LIZ;
                AsyncStackHandler.postAtFrontOfQueue(UIUtils.LIZIZ(), new Runnable() { // from class: X.0DY2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                });
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0DY0] */
    public PdpMessageOptImageHelper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PdpMessageOptImageHelper_<init>_uiHandler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new HandlerExecutorServiceImpl(transmitHandler2) { // from class: X.0DY0
            @Override // com.facebook.common.executors.HandlerExecutorServiceImpl, java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                if (runnable != null) {
                    Lazy lazy = UIUtils.LIZ;
                    if (UIUtils.LIZJ()) {
                        runnable.run();
                        return;
                    }
                    PdpMessageOptImageHelper pdpMessageOptImageHelper = this.a;
                    synchronized (pdpMessageOptImageHelper.LIZJ) {
                        if (Intrinsics.areEqual(pdpMessageOptImageHelper.LIZ, Boolean.TRUE)) {
                            ((ArrayList) pdpMessageOptImageHelper.LIZJ).add(runnable);
                        } else {
                            AsyncStackHandler.postAtFrontOfQueue(pdpMessageOptImageHelper.LIZIZ, runnable);
                        }
                    }
                }
            }
        };
    }

    public final void LIZIZ() {
        ArrayList arrayList;
        boolean z = PdpMessageOpt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pending image size=");
        sb.append(((ArrayList) this.LIZJ).size());
        PdpMessageOpt.LIZLLL(StringBuilderCache.release(sb));
        synchronized (this.LIZJ) {
            if (LIZ()) {
                arrayList = new ArrayList(this.LIZJ);
                ((ArrayList) this.LIZJ).clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }
}

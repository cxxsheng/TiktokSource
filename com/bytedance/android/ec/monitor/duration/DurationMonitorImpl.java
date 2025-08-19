package com.bytedance.android.ec.monitor.duration;

import X.C0E5L;
import X.InterfaceC338530D8u;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class DurationMonitorImpl implements InterfaceC338530D8u {
    public final String LIZ;
    public final ConcurrentHashMap<String, Object> LIZIZ;
    public final ConcurrentHashMap<String, Object> LIZJ;
    public final List<C0E5L> LIZLLL;
    public int LJ;
    public final TransmitHandler LJFF;

    @Override // X.InterfaceC338530D8u
    public final void report() {
        ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0E5K
            public CallbackRunnable _d_p;

            @Override // com.bytedance.android.ec.opt.asynctask.Task
            public final IReady policy() {
                return Policy.Companion.get().background();
            }

            /* JADX WARN: Removed duplicated region for block: B:175:0x0443  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0136  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0152  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException, java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 1150
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0E5K.run():void");
            }
        });
    }

    public final class PostThreeFrameTask implements Choreographer.FrameCallback {
        public PostThreeFrameTask() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            DurationMonitorImpl durationMonitorImpl = DurationMonitorImpl.this;
            int i = durationMonitorImpl.LJ + 1;
            durationMonitorImpl.LJ = i;
            if (i == 3) {
                durationMonitorImpl.LIZIZ.put("render_end", Long.valueOf(System.currentTimeMillis()));
                DurationMonitorImpl durationMonitorImpl2 = DurationMonitorImpl.this;
                durationMonitorImpl2.LJ = -1;
                durationMonitorImpl2.getClass();
                try {
                    Iterator it = ((ArrayList) durationMonitorImpl2.LIZLLL).iterator();
                    while (it.hasNext()) {
                        ((C0E5L) it.next()).LIZLLL(durationMonitorImpl2.LIZIZ);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.mon.dur.dur1", "ofrasta5end", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            durationMonitorImpl.LJFF(new ALambdaS838S0100000_7(this, 49));
        }
    }

    @Override // X.InterfaceC338530D8u
    public final void LIZLLL(C0E5L listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LIZLLL).contains(listener)) {
            ((ArrayList) this.LIZLLL).add(listener);
        }
    }

    public final void LJFF(final Function0<Unit> function0) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            function0.invoke();
        } else {
            this.LJFF.post(new Runnable(function0) { // from class: X.0E5O
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }

    public DurationMonitorImpl(String business) {
        Intrinsics.checkNotNullParameter(business, "business");
        this.LIZ = business;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ArrayList();
        this.LJ = -1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DurationMonitorImpl_<init>_mainHandler");
        this.LJFF = transmitHandler;
    }

    @Override // X.InterfaceC338530D8u
    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "render_end")) {
            this.LJ++;
            LJFF(new ALambdaS838S0100000_7(this, 50));
        } else {
            this.LIZIZ.put(key, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // X.InterfaceC338530D8u
    public final void LIZIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ.put(key, value);
    }

    @Override // X.InterfaceC338530D8u
    public final void LIZJ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.put(key, Long.valueOf(j));
    }

    public final void LJ(String str, JSONObject jSONObject) throws JSONException {
        Long l;
        long jLongValue;
        Long l2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_start");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_end");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("_duration");
        String strRelease3 = StringBuilderCache.release(sb3);
        Object obj = this.LIZIZ.get(strRelease);
        if (obj instanceof Long) {
            l = (Long) obj;
        } else {
            l = null;
        }
        long jLongValue2 = -1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Object obj2 = this.LIZIZ.get(strRelease2);
        if ((obj2 instanceof Long) && (l2 = (Long) obj2) != null) {
            jLongValue2 = l2.longValue();
        }
        jSONObject.put(strRelease, jLongValue);
        jSONObject.put(strRelease2, jLongValue2);
        jSONObject.put(strRelease3, jLongValue2 - jLongValue);
    }
}

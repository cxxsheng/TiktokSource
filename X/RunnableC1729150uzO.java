package X;

import Y.ACallableS127S0200000_34;
import android.hardware.display.DisplayManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.MaxSizeConcurrentLinkedQueue;
import com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Setting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1729150uzO implements Runnable, ViewTreeObserver.OnPreDrawListener {
    public CallbackRunnable _d_p;
    public final View a;
    public final Lazy b;
    public long c;
    public final ConcurrentHashMap<String, MaxSizeConcurrentLinkedQueue<Long>> d;
    public int e;
    public final ConcurrentHashMap<String, Long> f;
    public final C1729170uzQ g;
    public long h;
    public final List<InterfaceC1729180uzR> i;

    public final List<InterfaceC1729180uzR> LIZIZ() {
        return (List) this.b.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZ() {
        /*
            r2 = this;
            android.view.View r0 = r2.a
            android.view.Display r0 = r0.getDisplay()
            if (r0 == 0) goto L18
            float r1 = r0.getRefreshRate()
            r0 = 1106247680(0x41f00000, float:30.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L18
        L12:
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r0 = r0 / r1
            long r0 = (long) r0
            return r0
        L18:
            r1 = 1114636288(0x42700000, float:60.0)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1729150uzO.LIZ():long");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Object objCreateFailure;
        try {
            this.e++;
            View view = this.a;
            ImConvPagePerfOpt1Setting.LIZ.getClass();
            TimonTransmit.android_view_View_postDelayed(view, this, ImConvPagePerfOpt1Setting.LIZ().LJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.pre1.gap8", "com_ss_android_ugc_aweme_im_business_chat_root_preload_GapScheduler__onPreDraw$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C559630LqQ.LJFF(String.valueOf(thM1869exceptionOrNullimpl), false, false, false, 14);
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jLongValue;
        this.e--;
        if (LIZIZ().isEmpty()) {
            return;
        }
        Iterator<T> it = LIZIZ().iterator();
        long j = 0;
        while (it.hasNext()) {
            Long l = this.f.get(((InterfaceC1729180uzR) it.next()).name());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            j += jLongValue;
        }
        this.h = Math.min(this.a.getDrawingTime() + this.c, this.h);
        long jUptimeMillis = SystemClock.uptimeMillis() + j;
        long j2 = this.h;
        if (jUptimeMillis < j2) {
            System.currentTimeMillis();
            IMLog.LIZIZ("GapScheduler", "logicCheck gap run ");
            for (InterfaceC1729180uzR interfaceC1729180uzR : LIZIZ()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                interfaceC1729180uzR.call();
                LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, interfaceC1729180uzR.name());
            }
            SystemClock.uptimeMillis();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logicCheck gap not run due to ");
            sb.append(jUptimeMillis - j2);
            sb.append(' ');
            IMLog.LIZ(StringBuilderCache.release(sb));
            List<InterfaceC1729180uzR> listLIZIZ = LIZIZ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator<T> it2 = listLIZIZ.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            LIZLLL(arrayList);
        }
        LIZIZ().clear();
    }

    public final void LIZLLL(List<? extends InterfaceC1729180uzR> list) {
        Task.call(new ACallableS127S0200000_34(list, this, 24), ImThreadManager.LJFF());
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uzQ] */
    public RunnableC1729150uzO(RecyclerView gapView) {
        Intrinsics.checkNotNullParameter(gapView, "gapView");
        this.a = gapView;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(404));
        this.c = -1L;
        this.d = new ConcurrentHashMap<>();
        this.f = new ConcurrentHashMap<>();
        this.g = new DisplayManager.DisplayListener() { // from class: X.0uzQ
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayAdded(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayRemoved(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public final void onDisplayChanged(int i) {
                RunnableC1729150uzO runnableC1729150uzO = this.LIZ;
                runnableC1729150uzO.c = runnableC1729150uzO.LIZ();
            }
        };
        Object systemService = gapView.getContext().getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        final DisplayManager displayManager = (DisplayManager) systemService;
        gapView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0uzP
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                RunnableC1729150uzO runnableC1729150uzO = this.a;
                runnableC1729150uzO.c = runnableC1729150uzO.LIZ();
                displayManager.registerDisplayListener(this.a.g, null);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                RunnableC1729150uzO runnableC1729150uzO = this.a;
                TimonTransmit.android_view_View_removeCallbacks(runnableC1729150uzO.a, runnableC1729150uzO);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.a.getViewTreeObserver(), this.a);
                displayManager.unregisterDisplayListener(this.a.g);
            }
        });
        this.i = new ArrayList();
    }

    public final void LIZJ(long j, String name) {
        long jAverageOfLong = 0;
        if (j == 0) {
            return;
        }
        if (!this.d.containsKey(name)) {
            ConcurrentHashMap<String, MaxSizeConcurrentLinkedQueue<Long>> concurrentHashMap = this.d;
            ImConvPagePerfOpt1Setting.LIZ.getClass();
            concurrentHashMap.put(name, new MaxSizeConcurrentLinkedQueue<>(ImConvPagePerfOpt1Setting.LIZ().LIZIZ()));
        }
        MaxSizeConcurrentLinkedQueue<Long> maxSizeConcurrentLinkedQueue = this.d.get(name);
        if (maxSizeConcurrentLinkedQueue != null) {
            maxSizeConcurrentLinkedQueue.offer(Long.valueOf(j));
        }
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentHashMap<String, Long> concurrentHashMap2 = this.f;
        MaxSizeConcurrentLinkedQueue<Long> maxSizeConcurrentLinkedQueue2 = this.d.get(name);
        if (maxSizeConcurrentLinkedQueue2 != null) {
            jAverageOfLong = (long) CollectionsKt___CollectionsKt.averageOfLong(maxSizeConcurrentLinkedQueue2);
        }
        concurrentHashMap2.put(name, Long.valueOf(jAverageOfLong));
    }
}

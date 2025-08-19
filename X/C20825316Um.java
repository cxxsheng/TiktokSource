package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoader;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20825316Um implements LynxLoadDispatcher, Handler.Callback {
    public final C16V2 a;
    public final int b;
    public final C20825716Uq c;
    public final C20825716Uq d;
    public final Map<String, Pair<Boolean, C20825916Us>> e;
    public final TransmitHandler f;
    public final AtomicInteger g;
    public int h;
    public int i;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZIZ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher
    public final void release() {
        if (this.g.compareAndSet(0, 2)) {
            reset();
        }
    }

    public C20825316Um() {
        C16V0 lynxLoaderFactory = new C16V2() { // from class: X.16V0
            @Override // X.C16V2
            public final C16UQ LIZ(C20826316Uw loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new C16UQ(loaderConfig.LIZ);
            }
        };
        Intrinsics.checkNotNullParameter(lynxLoaderFactory, "lynxLoaderFactory");
        this.a = lynxLoaderFactory;
        this.b = 5;
        this.c = new C20825716Uq();
        this.d = new C20825716Uq();
        this.e = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "DefaultLynxLoadDispatcher_<init>_mHandler");
        this.f = transmitHandler;
        this.g = new AtomicInteger(1);
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher
    public final void reset() {
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.c.LIZ();
            this.d.LIZ();
            ((LinkedHashMap) this.e).clear();
            this.h = 0;
            this.i = 0;
            return;
        }
        this.f.post(new Runnable() { // from class: X.16Uu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20825316Um c20825316Um = this.a;
                c20825316Um.c.LIZ();
                c20825316Um.d.LIZ();
                ((LinkedHashMap) c20825316Um.e).clear();
                c20825316Um.h = 0;
                c20825316Um.i = 0;
            }
        });
    }

    public final void LJ(String str) {
        QmiHandler.removeMessages2(this.f, 123);
        Pair<Boolean, C20825916Us> pairRemove = this.e.remove(str);
        if (pairRemove != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wait the cache task in right state,");
            sb.append(str);
            StringBuilderCache.release(sb);
            LIZLLL(pairRemove.getFirst().booleanValue(), pairRemove.getSecond());
        }
    }

    @Override // com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher
    public final void LIZ(final C20825916Us lynxLoadTask) {
        Intrinsics.checkNotNullParameter(lynxLoadTask, "lynxLoadTask");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch task:");
        sb.append(lynxLoadTask.LIZJ);
        sb.append('(');
        sb.append(lynxLoadTask.LIZIZ);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (this.g.get() == 2) {
            C16UH c16uh = lynxLoadTask.LJ;
            if (c16uh != null) {
                c16uh.LIZIZ(new IllegalStateException("cancelled"));
            }
            ALog.e("DLLD", "try dispatch but in cancel state now");
            return;
        }
        this.g.compareAndSet(1, 0);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZJ(lynxLoadTask);
        } else {
            this.f.post(new Runnable() { // from class: X.16Uy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(lynxLoadTask);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.os.Message r5) {
        /*
            r4 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.atomic.AtomicInteger r0 = r4.g
            int r0 = r0.get()
            if (r0 == 0) goto Le
            return
        Le:
            int r1 = r5.what
            r0 = 123(0x7b, float:1.72E-43)
            if (r1 != r0) goto L7f
            java.lang.Object r2 = r5.obj
            boolean r0 = r2 instanceof kotlin.Pair
            r3 = 0
            if (r0 == 0) goto L62
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L63
            java.lang.Object r1 = r2.getFirst()
        L23:
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 != 0) goto L28
            r1 = r3
        L28:
            if (r2 == 0) goto L60
            java.lang.Object r2 = r2.getSecond()
        L2e:
            boolean r0 = r2 instanceof X.C20825916Us
            if (r0 == 0) goto L5e
            X.16Us r2 = (X.C20825916Us) r2
        L34:
            if (r1 == 0) goto L7f
            if (r2 == 0) goto L7f
            X.16UW r0 = r2.LIZ
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r0.LIZIZ
            if (r0 == 0) goto L48
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r0.getCubeContext()
            if (r0 == 0) goto L48
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r3 = r0.LIZ()
        L48:
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r0 = com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus.SUCCESS
            if (r3 != r0) goto L5c
            r0 = 1
        L4d:
            java.lang.String r1 = "DLLD"
            if (r0 == 0) goto L65
            java.lang.String r0 = "timeout to wait,but now in right state"
            com.ss.android.agilelogger.ALog.e(r1, r0)
            java.lang.String r0 = r2.LIZJ
            r4.LJ(r0)
            return
        L5c:
            r0 = 0
            goto L4d
        L5e:
            r2 = r3
            goto L34
        L60:
            r2 = r3
            goto L2e
        L62:
            r2 = r3
        L63:
            r1 = r3
            goto L23
        L65:
            java.lang.String r0 = "timeout to wait,in error state"
            com.ss.android.agilelogger.ALog.e(r1, r0)
            java.util.Map<java.lang.String, kotlin.Pair<java.lang.Boolean, X.16Us>> r1 = r4.e
            java.lang.String r0 = r2.LIZJ
            r1.remove(r0)
            X.16UH r2 = r2.LJ
            if (r2 == 0) goto L7f
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "timeoutToWaitCubeSwitchToSuccessState"
            r1.<init>(r0)
            r2.LIZIZ(r1)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20825316Um.LIZIZ(android.os.Message):void");
    }

    public final void LIZJ(C20825916Us c20825916Us) {
        int i;
        boolean z;
        C20825716Uq c20825716Uq;
        C20825716Uq c20825716Uq2;
        DelegateStatus delegateStatusLIZ;
        CubeContext cubeContext;
        LynxLoadDispatcher.LoadType loadType = c20825916Us.LIZIZ;
        LynxLoadDispatcher.LoadType loadType2 = LynxLoadDispatcher.LoadType.CACHE;
        if (loadType == loadType2) {
            this.i++;
        } else {
            this.h++;
        }
        if (loadType == loadType2 && (!((ArrayList) this.c.LIZLLL).isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has run normal tasks before,just ignore cache task:");
            sb.append(c20825916Us.LIZJ);
            ALog.e("DLLD", StringBuilderCache.release(sb));
            C16UH c16uh = c20825916Us.LJ;
            if (c16uh != null) {
                c16uh.LIZIZ(new IllegalStateException("has normal tasks before,ignore current"));
                return;
            }
            return;
        }
        if (c20825916Us.LIZIZ == LynxLoadDispatcher.LoadType.NORMAL) {
            Iterator it = ((ArrayList) this.d.LIZJ).iterator();
            while (it.hasNext()) {
                C16UH c16uh2 = ((C20825916Us) it.next()).LJ;
                if (c16uh2 != null) {
                    c16uh2.LIZIZ(new IllegalStateException("cancelledByNormalTask"));
                }
            }
            ((ArrayList) this.d.LIZJ).clear();
        }
        LynxLoadDispatcher.LoadType loadType3 = c20825916Us.LIZIZ;
        if (loadType3 == LynxLoadDispatcher.LoadType.NORMAL) {
            i = this.h;
        } else {
            i = this.i;
        }
        if (i <= this.b) {
            z = true;
        } else {
            z = false;
            LynxLoadDispatcher.LoadType loadType4 = LynxLoadDispatcher.LoadType.CACHE;
            if (loadType3 == loadType4) {
                c20825716Uq = this.d;
            } else {
                c20825716Uq = this.c;
            }
            if (!(!(!((ArrayList) c20825716Uq.LIZ).isEmpty()))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add to waiting list,");
                sb2.append(c20825916Us.LIZJ);
                sb2.append('(');
                sb2.append(c20825916Us.LIZIZ);
                sb2.append(')');
                StringBuilderCache.release(sb2);
                if (c20825916Us.LIZIZ == loadType4) {
                    c20825716Uq2 = this.d;
                } else {
                    c20825716Uq2 = this.c;
                }
                c20825716Uq2.getClass();
                ((ArrayList) c20825716Uq2.LIZJ).add(c20825916Us);
                return;
            }
        }
        if (c20825916Us.LIZIZ != LynxLoadDispatcher.LoadType.CACHE) {
            C20825716Uq c20825716Uq3 = this.d;
            String uniqueTaskTag = c20825916Us.LIZJ;
            c20825716Uq3.getClass();
            Intrinsics.checkNotNullParameter(uniqueTaskTag, "uniqueTaskTag");
            if (((ArrayList) c20825716Uq3.LIZLLL).contains(uniqueTaskTag)) {
                IPoiLynxKitDelegate iPoiLynxKitDelegate = c20825916Us.LIZ.LIZIZ;
                if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
                    delegateStatusLIZ = cubeContext.LIZ();
                } else {
                    delegateStatusLIZ = null;
                }
                if (delegateStatusLIZ != DelegateStatus.SUCCESS) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("no load condition,add to waiting list:");
                    sb3.append(c20825916Us.LIZJ);
                    StringBuilderCache.release(sb3);
                    Pair<Boolean, C20825916Us> pair = new Pair<>(Boolean.valueOf(z), c20825916Us);
                    this.e.put(c20825916Us.LIZJ, pair);
                    TransmitHandler transmitHandler = this.f;
                    transmitHandler.sendMessageDelayed(Message.obtain(transmitHandler, 123, pair), 500L);
                    return;
                }
            }
        }
        LIZLLL(z, c20825916Us);
    }

    public final void LIZLLL(boolean z, C20825916Us c20825916Us) {
        C20825716Uq c20825716Uq;
        List<Pair<C20825916Us, LynxLoader>> list;
        C20824916Ui c20824916Ui;
        if (this.g.get() != 0) {
            C16UH c16uh = c20825916Us.LJ;
            if (c16uh != null) {
                c16uh.LIZIZ(new IllegalStateException("cancelled"));
                return;
            }
            return;
        }
        C16UH c16uh2 = c20825916Us.LJ;
        if (c16uh2 != null) {
            c16uh2.LIZ();
        }
        C16V2 c16v2 = this.a;
        C20826316Uw c20826316Uw = c20825916Us.LIZLLL;
        if (c20826316Uw == null) {
            c20826316Uw = new C20826316Uw(false);
        }
        C16UQ loader = c16v2.LIZ(c20826316Uw);
        Pair pair = new Pair(c20825916Us, loader);
        LynxLoadDispatcher.LoadType loadType = c20825916Us.LIZIZ;
        LynxLoadDispatcher.LoadType loadType2 = LynxLoadDispatcher.LoadType.CACHE;
        if (loadType == loadType2) {
            c20825716Uq = this.d;
        } else {
            c20825716Uq = this.c;
        }
        c20825716Uq.getClass();
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (z) {
            list = c20825716Uq.LIZ;
        } else {
            list = c20825716Uq.LIZIZ;
        }
        list.add(new Pair<>(c20825916Us, loader));
        ((ArrayList) c20825716Uq.LIZLLL).add(c20825916Us.LIZJ);
        C16UW c16uw = c20825916Us.LIZ;
        String str = c16uw.LIZ;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = c16uw.LIZIZ;
        InterfaceC20824116Ua interfaceC20824116Ua = c16uw.LIZJ;
        C16US c16us = new C16US(this, z, pair);
        if (c20825916Us.LIZIZ == loadType2) {
            c20824916Ui = new C20824916Ui(this, c20825916Us.LIZJ, c16uw.LJ);
        } else {
            c20824916Ui = null;
        }
        loader.LIZ(str, iPoiLynxKitDelegate, interfaceC20824116Ua, c16us, c20824916Ui);
    }
}

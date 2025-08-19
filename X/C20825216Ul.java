package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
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

/* renamed from: X.16Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20825216Ul implements LynxLoadDispatcher, Handler.Callback {
    public final C16V1 a;
    public final int b;
    public final C20825616Up c;
    public final C20825616Up d;
    public final Map<String, Pair<Boolean, C20825816Ur>> e;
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

    public static void LJ() {
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    @Override // com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher
    public final void release() {
        if (this.g.compareAndSet(0, 2)) {
            reset();
        }
    }

    public C20825216Ul() {
        C20826616Uz lynxLoaderFactory = new C16V1() { // from class: X.16Uz
            @Override // X.C16V1
            public final C16UP LIZ(C20826216Uv loaderConfig) {
                Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
                return new C16UP(loaderConfig.LIZ);
            }
        };
        Intrinsics.checkNotNullParameter(lynxLoaderFactory, "lynxLoaderFactory");
        this.a = lynxLoaderFactory;
        this.b = 5;
        this.c = new C20825616Up();
        this.d = new C20825616Up();
        this.e = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "DefaultLynxLoadDispatcher_<init>_mHandler");
        this.f = transmitHandler;
        this.g = new AtomicInteger(1);
    }

    @Override // com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher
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
        this.f.post(new Runnable() { // from class: X.16Ut
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20825216Ul c20825216Ul = this.a;
                c20825216Ul.c.LIZ();
                c20825216Ul.d.LIZ();
                ((LinkedHashMap) c20825216Ul.e).clear();
                c20825216Ul.h = 0;
                c20825216Ul.i = 0;
            }
        });
    }

    public final void LJFF(String str) {
        QmiHandler.removeMessages2(this.f, 123);
        Pair<Boolean, C20825816Ur> pairRemove = this.e.remove(str);
        if (pairRemove != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wait the cache task in right state,");
            sb.append(str);
            StringBuilderCache.release(sb);
            LJ();
            LIZLLL(pairRemove.getFirst().booleanValue(), pairRemove.getSecond());
        }
    }

    @Override // com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher
    public final void LIZ(final C20825816Ur lynxLoadTask) {
        Intrinsics.checkNotNullParameter(lynxLoadTask, "lynxLoadTask");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch task:");
        sb.append(lynxLoadTask.LIZJ);
        sb.append('(');
        sb.append(lynxLoadTask.LIZIZ);
        sb.append(')');
        StringBuilderCache.release(sb);
        LJ();
        if (this.g.get() == 2) {
            C16UG c16ug = lynxLoadTask.LJ;
            if (c16ug != null) {
                c16ug.LIZIZ(new IllegalStateException("cancelled"));
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.e("DLLD", "try dispatch but in cancel state now");
                return;
            }
            return;
        }
        this.g.compareAndSet(1, 0);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZJ(lynxLoadTask);
        } else {
            this.f.post(new Runnable() { // from class: X.16Ux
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
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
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
            if (r1 != r0) goto L8b
            java.lang.Object r3 = r5.obj
            boolean r0 = r3 instanceof kotlin.Pair
            r2 = 0
            if (r0 == 0) goto L68
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 == 0) goto L69
            java.lang.Object r1 = r3.getFirst()
        L23:
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 != 0) goto L28
            r1 = r2
        L28:
            if (r3 == 0) goto L66
            java.lang.Object r3 = r3.getSecond()
        L2e:
            boolean r0 = r3 instanceof X.C20825816Ur
            if (r0 == 0) goto L64
            X.16Ur r3 = (X.C20825816Ur) r3
        L34:
            if (r1 == 0) goto L8b
            if (r3 == 0) goto L8b
            X.16UV r0 = r3.LIZ
            com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r0 = r0.LIZIZ
            if (r0 == 0) goto L48
            com.bytedance.locallife.cube.api.config.CubeContext r0 = r0.getCubeContext()
            if (r0 == 0) goto L48
            com.bytedance.locallife.cube.api.model.DelegateStatus r2 = r0.LIZ()
        L48:
            com.bytedance.locallife.cube.api.model.DelegateStatus r0 = com.bytedance.locallife.cube.api.model.DelegateStatus.SUCCESS
            if (r2 != r0) goto L62
            r0 = 1
        L4d:
            java.lang.String r2 = "DLLD"
            if (r0 == 0) goto L6b
            X.0zlJ r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIIIZZ()
            if (r1 == 0) goto L5c
            java.lang.String r0 = "timeout to wait,but now in right state"
            r1.e(r2, r0)
        L5c:
            java.lang.String r0 = r3.LIZJ
            r4.LJFF(r0)
            return
        L62:
            r0 = 0
            goto L4d
        L64:
            r3 = r2
            goto L34
        L66:
            r3 = r2
            goto L2e
        L68:
            r3 = r2
        L69:
            r1 = r2
            goto L23
        L6b:
            X.0zlJ r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIIIZZ()
            if (r1 == 0) goto L76
            java.lang.String r0 = "timeout to wait,in error state"
            r1.e(r2, r0)
        L76:
            java.util.Map<java.lang.String, kotlin.Pair<java.lang.Boolean, X.16Ur>> r1 = r4.e
            java.lang.String r0 = r3.LIZJ
            r1.remove(r0)
            X.16UG r2 = r3.LJ
            if (r2 == 0) goto L8b
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "timeoutToWaitCubeSwitchToSuccessState"
            r1.<init>(r0)
            r2.LIZIZ(r1)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20825216Ul.LIZIZ(android.os.Message):void");
    }

    public final void LIZJ(C20825816Ur c20825816Ur) {
        int i;
        boolean z;
        C20825616Up c20825616Up;
        C20825616Up c20825616Up2;
        DelegateStatus delegateStatusLIZ;
        CubeContext cubeContext;
        LynxLoadDispatcher.LoadType loadType = c20825816Ur.LIZIZ;
        LynxLoadDispatcher.LoadType loadType2 = LynxLoadDispatcher.LoadType.CACHE;
        if (loadType == loadType2) {
            this.i++;
        } else {
            this.h++;
        }
        if (loadType == loadType2 && (!((ArrayList) this.c.LIZLLL).isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has run normal tasks before,just ignore cache task:");
            sb.append(c20825816Ur.LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.e("DLLD", strRelease);
            }
            C16UG c16ug = c20825816Ur.LJ;
            if (c16ug != null) {
                c16ug.LIZIZ(new IllegalStateException("has normal tasks before,ignore current"));
                return;
            }
            return;
        }
        if (c20825816Ur.LIZIZ == LynxLoadDispatcher.LoadType.NORMAL) {
            Iterator it = ((ArrayList) this.d.LIZJ).iterator();
            while (it.hasNext()) {
                C16UG c16ug2 = ((C20825816Ur) it.next()).LJ;
                if (c16ug2 != null) {
                    c16ug2.LIZIZ(new IllegalStateException("cancelledByNormalTask"));
                }
            }
            ((ArrayList) this.d.LIZJ).clear();
        }
        LynxLoadDispatcher.LoadType loadType3 = c20825816Ur.LIZIZ;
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
                c20825616Up = this.d;
            } else {
                c20825616Up = this.c;
            }
            if (!(!(!((ArrayList) c20825616Up.LIZ).isEmpty()))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add to waiting list,");
                sb2.append(c20825816Ur.LIZJ);
                sb2.append('(');
                sb2.append(c20825816Ur.LIZIZ);
                sb2.append(')');
                StringBuilderCache.release(sb2);
                LJ();
                if (c20825816Ur.LIZIZ == loadType4) {
                    c20825616Up2 = this.d;
                } else {
                    c20825616Up2 = this.c;
                }
                c20825616Up2.getClass();
                ((ArrayList) c20825616Up2.LIZJ).add(c20825816Ur);
                return;
            }
        }
        if (c20825816Ur.LIZIZ != LynxLoadDispatcher.LoadType.CACHE) {
            C20825616Up c20825616Up3 = this.d;
            String uniqueTaskTag = c20825816Ur.LIZJ;
            c20825616Up3.getClass();
            Intrinsics.checkNotNullParameter(uniqueTaskTag, "uniqueTaskTag");
            if (((ArrayList) c20825616Up3.LIZLLL).contains(uniqueTaskTag)) {
                IPoiLynxKitDelegate iPoiLynxKitDelegate = c20825816Ur.LIZ.LIZIZ;
                if (iPoiLynxKitDelegate != null && (cubeContext = iPoiLynxKitDelegate.getCubeContext()) != null) {
                    delegateStatusLIZ = cubeContext.LIZ();
                } else {
                    delegateStatusLIZ = null;
                }
                if (delegateStatusLIZ != DelegateStatus.SUCCESS) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("no load condition,add to waiting list:");
                    sb3.append(c20825816Ur.LIZJ);
                    StringBuilderCache.release(sb3);
                    LJ();
                    Pair<Boolean, C20825816Ur> pair = new Pair<>(Boolean.valueOf(z), c20825816Ur);
                    this.e.put(c20825816Ur.LIZJ, pair);
                    TransmitHandler transmitHandler = this.f;
                    transmitHandler.sendMessageDelayed(Message.obtain(transmitHandler, 123, pair), 500L);
                    return;
                }
            }
        }
        LIZLLL(z, c20825816Ur);
    }

    public final void LIZLLL(boolean z, C20825816Ur c20825816Ur) {
        C20825616Up c20825616Up;
        List<Pair<C20825816Ur, LynxLoader>> list;
        C20824816Uh c20824816Uh;
        if (this.g.get() != 0) {
            C16UG c16ug = c20825816Ur.LJ;
            if (c16ug != null) {
                c16ug.LIZIZ(new IllegalStateException("cancelled"));
                return;
            }
            return;
        }
        C16UG c16ug2 = c20825816Ur.LJ;
        if (c16ug2 != null) {
            c16ug2.LIZ();
        }
        C16V1 c16v1 = this.a;
        C20826216Uv c20826216Uv = c20825816Ur.LIZLLL;
        if (c20826216Uv == null) {
            c20826216Uv = new C20826216Uv(false);
        }
        C16UP loader = c16v1.LIZ(c20826216Uv);
        Pair pair = new Pair(c20825816Ur, loader);
        LynxLoadDispatcher.LoadType loadType = c20825816Ur.LIZIZ;
        LynxLoadDispatcher.LoadType loadType2 = LynxLoadDispatcher.LoadType.CACHE;
        if (loadType == loadType2) {
            c20825616Up = this.d;
        } else {
            c20825616Up = this.c;
        }
        c20825616Up.getClass();
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (z) {
            list = c20825616Up.LIZ;
        } else {
            list = c20825616Up.LIZIZ;
        }
        list.add(new Pair<>(c20825816Ur, loader));
        ((ArrayList) c20825616Up.LIZLLL).add(c20825816Ur.LIZJ);
        C16UV c16uv = c20825816Ur.LIZ;
        String str = c16uv.LIZ;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = c16uv.LIZIZ;
        C16UZ c16uz = c16uv.LIZJ;
        C16UR c16ur = new C16UR(this, z, pair);
        if (c20825816Ur.LIZIZ == loadType2) {
            c20824816Uh = new C20824816Uh(this, c20825816Ur.LIZJ, c16uv.LJ);
        } else {
            c20824816Uh = null;
        }
        loader.LIZ(str, iPoiLynxKitDelegate, c16uz, c16ur, c20824816Uh);
    }
}

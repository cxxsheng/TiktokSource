package com.bytedance.android.ec.hybrid.log.mall;

import X.C588560Mvz;
import X.InterfaceC586270MsI;
import X.InterfaceC586290MsK;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class DefaultECMallLogger implements InterfaceC586270MsI {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(91));

    @Override // X.InterfaceC586270MsI
    public final void LJFF(Function0 message) {
        C588560Mvz scene = C588560Mvz.LIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LJFF(3, scene, (String) message.invoke(), null, 24);
    }

    @Override // X.InterfaceC586270MsI
    public final void LIZIZ(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        ECMallLogUtil.LJFF(3, scene, message, null, 24);
    }

    @Override // X.InterfaceC586270MsI
    public final void LIZJ(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        ECMallLogUtil.LJFF(6, scene, message, null, 24);
    }

    @Override // X.InterfaceC586270MsI
    public final void LJ(InterfaceC586290MsK scene, String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        ECMallLogUtil.LJFF(5, scene, message, null, 24);
    }

    @Override // X.InterfaceC586270MsI
    public final void LIZ(final InterfaceC586290MsK scene, final Function0<String> message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            final Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            Runnable runnable = new Runnable() { // from class: X.0MsH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LJFF(4, scene, message.invoke(), threadCurrentThread, 16);
                }
            };
            eCHybrid.getClass();
            ECHybrid.LJFF(runnable);
            return;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LJFF(4, scene, message.invoke(), null, 24);
    }

    @Override // X.InterfaceC586270MsI
    public final void LIZLLL(final InterfaceC586290MsK scene, final String message) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(message, "message");
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            final Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            ECHybrid eCHybrid = ECHybrid.INSTANCE;
            Runnable runnable = new Runnable() { // from class: X.0MsG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    ECMallLogUtil.LJFF(4, scene, message, threadCurrentThread, 16);
                }
            };
            eCHybrid.getClass();
            ECHybrid.LJFF(runnable);
            return;
        }
        ECMallLogUtil.LJFF(4, scene, message, null, 24);
    }
}

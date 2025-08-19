package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820500xMj {
    public static volatile C1820500xMj LJFF;
    public static volatile XrCallingCoreImpl LJI;
    public boolean LIZ;
    public PthreadHandlerThreadV2 LIZIZ;
    public TransmitHandler LIZJ;
    public final RunnableC1820510xMk LIZLLL = new Runnable() { // from class: X.0xMk
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1820500xMj c1820500xMj = this.a;
            synchronized (c1820500xMj) {
                if (c1820500xMj.LIZ) {
                    return;
                }
                c1820500xMj.LIZ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XrLiveCoreManager # releaseLiveCore, thread_id=");
                sb.append(ThreadMethodProxy.currentThread());
                C1814570xDA.LIZJ("XRtcLiveCore", StringBuilderCache.release(sb));
                XrCallingCoreImpl xrCallingCoreImpl = C1820500xMj.LJI;
                if (xrCallingCoreImpl != null) {
                    xrCallingCoreImpl.release();
                }
                C1820500xMj.LJI = null;
                TransmitHandler transmitHandler = c1820500xMj.LIZJ;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacks2(transmitHandler, c1820500xMj.LIZLLL);
                }
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c1820500xMj.LIZIZ;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quitSafely();
                }
                c1820500xMj.LIZIZ = null;
                c1820500xMj.LIZJ = null;
            }
        }
    };
    public static final C1818550xJa LJ = new C1818550xJa();
    public static final AtomicInteger LJII = new AtomicInteger(0);

    public final synchronized void LJ() {
        C1814570xDA.LIZJ("XrLiveCoreManager", "stopInteract");
        XrCallingCoreImpl xrCallingCoreImpl = LJI;
        if (xrCallingCoreImpl != null) {
            xrCallingCoreImpl.stopInteract();
        }
    }

    public final synchronized void LIZ() {
        TransmitHandler transmitHandler;
        if (LJI == null) {
            return;
        }
        int i = LJII.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkReleaseLiveCore refCount=");
        sb.append(i);
        C1814570xDA.LIZJ("XrLiveCoreManager", StringBuilderCache.release(sb));
        if (i <= 0 && (transmitHandler = this.LIZJ) != null) {
            transmitHandler.postDelayed(this.LIZLLL, 0L);
        }
    }

    public static void LJFF(C1820500xMj c1820500xMj, XRLiveCoreController listener) {
        synchronized (c1820500xMj) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            XrCallingCoreImpl xrCallingCoreImpl = LJI;
            if (xrCallingCoreImpl != null && xrCallingCoreImpl.unregisterLiveCoreListener(listener)) {
                LJII.decrementAndGet();
            }
        }
    }

    public final synchronized void LIZLLL(InterfaceC1823600xRj listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        XrCallingCoreImpl xrCallingCoreImpl = LJI;
        if (xrCallingCoreImpl != null && xrCallingCoreImpl.registerLiveCoreListener(listener) && z) {
            LJII.incrementAndGet();
        }
    }

    public final synchronized IXRLiveCore LIZJ(String rtcExtInfoAppId, C1818070xIo xrInteractConfig, boolean z) {
        XrCallingCoreImpl xrCallingCoreImplLIZIZ;
        Intrinsics.checkNotNullParameter(rtcExtInfoAppId, "rtcExtInfoAppId");
        Intrinsics.checkNotNullParameter(xrInteractConfig, "xrInteractConfig");
        xrCallingCoreImplLIZIZ = LJI;
        TransmitHandler transmitHandler = this.LIZJ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LIZLLL);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrLiveCoreManager # getLiveCore_start, liveCoreInstance=");
        sb.append(LJI);
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", this=");
        sb.append(this);
        sb.append(", rtcExtInfoAppId = ");
        sb.append(rtcExtInfoAppId);
        sb.append(", isLiveInteract = ");
        sb.append(z);
        C1814570xDA.LIZJ("XRtcLiveCore", StringBuilderCache.release(sb));
        if (xrCallingCoreImplLIZIZ == null) {
            xrCallingCoreImplLIZIZ = LIZIZ(rtcExtInfoAppId, xrInteractConfig, z);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("XrLiveCoreManager # getLiveCore, createLiveCore, res=");
            sb2.append(xrCallingCoreImplLIZIZ);
            C1814570xDA.LIZJ("XRtcLiveCore", StringBuilderCache.release(sb2));
            LJI = xrCallingCoreImplLIZIZ;
            this.LIZ = false;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getLiveCore, already exist, res=");
            sb3.append(xrCallingCoreImplLIZIZ);
            C1814570xDA.LIZJ("XRtcLiveCore", StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("XrLiveCoreManager # getLiveCore_end, liveCoreInstance=");
        sb4.append(xrCallingCoreImplLIZIZ);
        sb4.append(", thread=");
        sb4.append(ThreadMethodProxy.currentThread());
        C1814570xDA.LIZJ("XRtcLiveCore", StringBuilderCache.release(sb4));
        return xrCallingCoreImplLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl LIZIZ(java.lang.String r10, X.C1818070xIo r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1820500xMj.LIZIZ(java.lang.String, X.0xIo, boolean):com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl");
    }
}

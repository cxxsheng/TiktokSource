package X;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.ITransfer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1DmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270061DmT extends C0WOH {
    public AsyncContext _async_context;
    public final /* synthetic */ C2270041DmR b;

    @Override // X.C0WOH, android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.C0WOH, android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }

    public C2270061DmT(C2270041DmR c2270041DmR) {
        this.b = c2270041DmR;
    }

    public final void LIZ(final IBinder iBinder) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onServiceConnected (1. start) traceId=");
        sb.append(jElapsedRealtime);
        sb.append(" target=");
        sb.append(this.b.LJIL);
        BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
        this.b.LJI.enqueue(new Runnable() { // from class: X.1DmS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                boolean z3 = false;
                if (!atomicBoolean.compareAndSet(false, true)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#onServiceConnected (3. return: hasExecute) traceId=");
                    sb2.append(jElapsedRealtime);
                    sb2.append(" target=");
                    sb2.append(this.d.b.LJIL);
                    BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb2));
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2270041DmR c2270041DmR = this.d.b;
                long j = c2270041DmR.LJIIJ;
                long j2 = jCurrentTimeMillis - j;
                if (j != -1) {
                    String str = "over_time_success";
                    if (j2 < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        str = "success";
                    }
                    String str2 = c2270041DmR.LJIL;
                    if (c2270041DmR.LJIIL.get() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C2270161Dmd.LJIILIIL(j2, this.d.b.LJIIJJI, str2, str, "on_service_connected", true, z2, iBinder.isBinderAlive());
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("#onServiceConnected (3. async: register start) traceId=");
                sb3.append(jElapsedRealtime);
                sb3.append(" bindDur=");
                sb3.append(j2);
                BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb3));
                QmiHandler.removeCallbacksAndMessages2(this.d.b.LJIJJLI, null);
                ITransfer iTransferAsInterface = ITransfer.Stub.asInterface(iBinder);
                if (DebugUtil.DEBUGLOG) {
                    Object[] objArr = new Object[1];
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("#onServiceConnected (4.1 get mTransferService) transferNotNull=");
                    if (iTransferAsInterface != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb4.append(z);
                    objArr[0] = StringBuilderCache.release(sb4);
                    BdpLogger.i("IPC_BdpIPC", objArr);
                }
                synchronized (this.d.b.LJIIIIZZ) {
                    try {
                        if (iTransferAsInterface != null) {
                            try {
                                BdpLogger.i("IPC_BdpIPC", "#onServiceConnected (4.2 register callback)");
                                iTransferAsInterface.register(this.d.b.LJII);
                            } catch (RemoteException e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.BdpIPCImpl$4$1", "ru", "android/os/RemoteException", ProfileManager.VERSION);
                                BdpLogger.e("IPC_BdpIPC", "#onServiceConnected (4.2 register callback catch error)", e);
                            }
                            BdpLogger.i("IPC_BdpIPC", "#onServiceConnected (4.3 linkToDeathMonitor)");
                            this.d.b.LJFF(iTransferAsInterface);
                            C2270041DmR c2270041DmR2 = this.d.b;
                            boolean z4 = c2270041DmR2.LJIILLIIL;
                            BdpIPC.BindCallback bindCallback = c2270041DmR2.LJIILIIL;
                            if (bindCallback != null) {
                                bindCallback.onBind(z4);
                            }
                            if (!this.d.b.LJIILLIIL) {
                                this.d.b.LJIILLIIL = true;
                            }
                        } else {
                            BdpLogger.e("IPC_BdpIPC", "#onServiceConnected (4.3 linkToDeathMonitor fail: transfer==null)");
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bd.bdp.ip.BdpIPCImpl$4$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("IPC_BdpIPC", "#onServiceConnected (4.3 linkToDeathMonitor catch error)", e2);
                    }
                    this.d.b.LJIIZILJ = false;
                    this.d.b.LJIIIZ = iTransferAsInterface;
                    this.d.b.LJIIIIZZ.notifyAll();
                    if (this.d.b.LJIIIZ != null) {
                        BdpLogger.i("IPC_BdpIPC", "#onServiceConnected (4.4 get transfer success)");
                        z3 = true;
                    } else {
                        BdpLogger.e("IPC_BdpIPC", "#onServiceConnected (4.4 get transfer failed)");
                    }
                }
                if (!z3) {
                    C2270161Dmd.LJIILJJIL("null_binder_in_service_connected", this.d.b.LJIL, "BdpIPC.onServiceConnected", null);
                }
                this.d.b.LIZIZ(z3);
            }
        });
        BdpLogger.i("IPC_BdpIPC", "#onServiceConnected (2. finish)");
    }
}

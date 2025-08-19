package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.ITransfer;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.1DmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2270001DmN implements InterfaceC2270121DmZ {
    public final /* synthetic */ C2270041DmR LIZ;

    public C2270001DmN(C2270041DmR c2270041DmR) {
        this.LIZ = c2270041DmR;
    }

    public final void LIZ(final C2269981DmL c2269981DmL) throws JSONException, SecurityException {
        ITransfer iTransfer = this.LIZ.LJIIIZ;
        if (iTransfer != null && iTransfer.asBinder().isBinderAlive()) {
            c2269981DmL.LIZIZ(iTransfer);
            return;
        }
        final C2270041DmR c2270041DmR = this.LIZ;
        ITransfer iTransfer2 = c2270041DmR.LJIIIZ;
        boolean z = true;
        if (iTransfer2 != null && iTransfer2.asBinder().isBinderAlive()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#asyncGetITransfer (return: by cache) target=");
            sb.append(c2270041DmR.LJIL);
            BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
            c2269981DmL.LIZIZ(c2270041DmR.LJIIIZ);
            return;
        }
        BdpIPC.BindCallback bindCallback = c2270041DmR.LJIILIIL;
        if (bindCallback != null && !bindCallback.isBindEnable() && !c2270041DmR.LJIIZILJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unable to bind, process of ");
            sb2.append(c2270041DmR.LJIL);
            sb2.append(" maybe died");
            c2269981DmL.LIZJ("unable_to_bind", StringBuilderCache.release(sb2), c2270041DmR.LJIL);
            return;
        }
        c2270041DmR.bind();
        boolean z2 = C2270161Dmd.LIZ;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("#asyncGetITransfer (warn: in main thread) target=");
            sb3.append(c2270041DmR.LJIL);
            BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb3));
            c2269981DmL.LIZJ("get_binder_in_main_thread", "Please do not use IPC in the main thread, it is dangerous and may lead to ANR", c2270041DmR.LJIL);
            return;
        }
        synchronized (c2270041DmR.LJJI) {
            ITransfer iTransfer3 = c2270041DmR.LJIIIZ;
            if (iTransfer3 == null || !iTransfer3.asBinder().isBinderAlive()) {
                c2270041DmR.LJJ.add(c2269981DmL);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("#taskEnqueue (mWaitingList add) target=");
                sb4.append(c2270041DmR.LJIL);
                sb4.append(" remoteCall=");
                sb4.append(c2269981DmL.LJI());
                BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb4));
                BdpPool.postLogic(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.1DmO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        boolean z3;
                        if (!c2269981DmL.LJFF.get()) {
                            ITransfer iTransfer4 = c2270041DmR.LJIIIZ;
                            C2269981DmL c2269981DmL2 = c2269981DmL;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("connected=");
                            if (iTransfer4 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            sb5.append(z3);
                            sb5.append("-bindCount=");
                            sb5.append(c2270041DmR.LJIIL);
                            sb5.append("-alive=");
                            sb5.append(c2270041DmR.LIZ());
                            String strRelease = StringBuilderCache.release(sb5);
                            c2269981DmL2.getClass();
                            c2269981DmL2.LJIJJ = System.nanoTime() - c2269981DmL2.LJIJ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("execute request ");
                            sb6.append(c2269981DmL2.LJIIJ.simpleInfo());
                            sb6.append(" fail, wait Binder overtime");
                            String strRelease2 = StringBuilderCache.release(sb6);
                            BdpLogger.e("IPC_RemoteCall", strRelease2);
                            c2269981DmL2.LIZJ("remote_call_wait_overtime", strRelease2, strRelease);
                        }
                        synchronized (c2270041DmR.LJJI) {
                            c2270041DmR.LJJ.remove(c2269981DmL);
                        }
                    }
                });
                z = false;
            }
        }
        if (!z) {
            return;
        }
        c2269981DmL.LIZIZ(c2270041DmR.LJIIIZ);
    }
}

package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282611EGa implements InterfaceC1899460zQ5 {
    public final WeakReference<C1EGP> LIZ;
    public final ILiveVideoFloatWindowService LIZIZ;

    @Override // X.InterfaceC1899450zQ4
    public final void LIZ() {
    }

    @Override // X.InterfaceC1899470zQ6
    public final void LIZIZ(BlenderResponse prefetchResponse) {
        Intrinsics.checkNotNullParameter(prefetchResponse, "prefetchResponse");
    }

    @Override // X.InterfaceC1899450zQ4
    public final void LLJ() {
    }

    @Override // X.InterfaceC1899450zQ4
    public final void LLJI() {
    }

    @Override // X.InterfaceC1899450zQ4
    public final void onPageCreate() {
    }

    @Override // X.InterfaceC1899450zQ4
    public final void onPageDestroy() {
    }

    @Override // X.InterfaceC1899450zQ4
    public final void onPageResume() {
        String strLJJIIJZLJL;
        AnonymousClass0293 anonymousClass0293;
        C1EGP c1egp = this.LIZ.get();
        if (c1egp != null && (anonymousClass0293 = (AnonymousClass0293) c1egp.getService(AnonymousClass0293.class)) != null) {
            strLJJIIJZLJL = anonymousClass0293.LJJIIJZLJL();
        } else {
            strLJJIIJZLJL = null;
        }
        if (ECMegaUrlDataUtils.INSTANCE.isNotNullOrEmpty(strLJJIIJZLJL)) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService = this.LIZIZ;
            if (iLiveVideoFloatWindowService != null && iLiveVideoFloatWindowService.isFloatWindowShowing()) {
                this.LIZIZ.stopShowFloat();
                return;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler, "StoreBlenderProcessCallback_tryHideLiveFloatWindow_handle");
            transmitHandler.postDelayed(new Runnable() { // from class: X.1EGb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = this.a.LIZIZ;
                    if (iLiveVideoFloatWindowService2 != null) {
                        iLiveVideoFloatWindowService2.stopShowFloat();
                    }
                }
            }, 2000L);
        }
    }

    public C2282611EGa(WeakReference<C1EGP> blenderContext) {
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZ = blenderContext;
        this.LIZIZ = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
    }
}

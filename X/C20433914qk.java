package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20433914qk extends C20436214r7 {
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final void LJ() {
        if (LIZJ().getIIMSdkEnvService().isLogin() && !this.LIZLLL) {
            LIZ().alogi("", "onWsConnFailed", new Exception());
            LIZJ().getIIMManagerService().getRepairManager().startPollingMsg();
            this.LIZJ = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20433914qk(C20435414qz pigeonExtendContext) {
        super(pigeonExtendContext);
        Intrinsics.checkNotNullParameter(pigeonExtendContext, "pigeonExtendContext");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WSFailManager_<init>_handler");
        this.LIZIZ = transmitHandler;
    }
}

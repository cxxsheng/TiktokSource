package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0CoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329020CoL {
    public static final C329020CoL LIZ = new C329020CoL();
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShoppingJitBlock_<clinit>_mHandler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(boolean z) {
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService != null) {
            iShoppingPerfOptService.requestBlockJitCompile(z);
        }
    }
}

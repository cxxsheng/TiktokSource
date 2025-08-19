package X;

import android.content.Context;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.tnc.TNCManager;

/* renamed from: X.1A4M, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A4M {
    public InterfaceC1292740jdV LIZ() {
        Context context = TTNetInit.getTTNetDepend().getContext();
        SsOkHttp3Client ssOkHttp3ClientInst = SsOkHttp3Client.inst(context);
        if (ProcessUtils.LIZJ(context)) {
            ssOkHttp3ClientInst.setOk3TncBridge(TNCManager.getInstance());
        }
        return ssOkHttp3ClientInst;
    }
}

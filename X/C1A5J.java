package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;
import java.util.ArrayList;

/* renamed from: X.1A5J, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A5J {
    public final InterfaceC2377921Hw3 LIZ;
    public final ArrayList<TTNetThreadConfig> LIZIZ;

    public static void LIZ(TTNetThreadConfig.ThreadType threadType) {
        try {
            if (HttpClient.isCronetClientEnable()) {
                if (C1A5E.LIZIZ(TTNetInit.getTTNetDepend().getContext()) != null) {
                    C1A5E.LIZ();
                    C1A5E.LIZJ.bindLittleCore(threadType);
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Cronet is not enabled");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.TTNetThreadConfigInfoManager", "bindLittleCore", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C1A5J(ArrayList<TTNetThreadConfig> arrayList, InterfaceC2377921Hw3 interfaceC2377921Hw3) {
        this.LIZIZ = arrayList;
        this.LIZ = interfaceC2377921Hw3;
    }
}

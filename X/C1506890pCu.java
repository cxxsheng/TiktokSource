package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0pCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506890pCu {
    public final IWsClient LIZ;

    public C1506890pCu(IWsClient iWsClient) {
        this.LIZ = iWsClient;
    }

    public final boolean LIZ(byte[] bArr, int i) {
        try {
            IWsClient iWsClient = this.LIZ;
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 0;
                }
            }
            return iWsClient.sendMessage(bArr, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.web3.ut.bdp99", "senme", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("WsClientImpl", e);
            return false;
        }
    }
}

package X;

import com.bytedance.bdinstall.RangersHttpException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.0HN7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HN7 implements InterfaceC444260HNl {
    @Override // X.InterfaceC444260HNl
    public final String get(String str, Map<String, String> map) throws RangersHttpException {
        try {
            return NetworkClient.getDefault().get(str, map, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.BDTrackerNetworkClientWrapper", "g", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof CommonHttpException) {
                CommonHttpException commonHttpException = (CommonHttpException) e;
                throw new RangersHttpException(commonHttpException.getResponseCode(), commonHttpException.getCause());
            }
            throw new RangersHttpException(400, e.getCause());
        }
    }

    @Override // X.InterfaceC444260HNl
    public final byte[] LIZ(String str, Map map, byte[] bArr) throws RangersHttpException {
        try {
            return NetworkClient.getDefault().postDataStream(str, bArr, map, null);
        } catch (CommonHttpException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.BDTrackerNetworkClientWrapper", "postr1", "com/bytedance/common/utility/CommonHttpException", ProfileManager.VERSION);
            throw new RangersHttpException(e.getResponseCode(), e.getCause());
        }
    }

    @Override // X.InterfaceC444260HNl
    public final String post(String str, Map map, byte[] bArr) throws RangersHttpException {
        try {
            return NetworkClient.getDefault().post(str, bArr, (Map<String, String>) map, (NetworkClient.ReqContext) null);
        } catch (CommonHttpException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.BDTrackerNetworkClientWrapper", "po", "com/bytedance/common/utility/CommonHttpException", ProfileManager.VERSION);
            throw new RangersHttpException(e.getResponseCode(), e.getCause());
        }
    }
}

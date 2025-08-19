package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoService;
import com.bytedance.bdp.appbase.base.info.ICallHostInfo;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Iw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486710Iw6 implements BdpAppInfoService {
    public static String a = "";
    public static String b;
    public static ICallHostInfo c;

    @Override // com.bytedance.bdp.appbase.base.info.BdpAppInfoService
    public final String getInstallId() {
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String installId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getInstallId();
        if (LIZ(installId)) {
            String strTrim = installId.trim();
            b = strTrim;
            return strTrim;
        }
        if (c == null) {
            c = (ICallHostInfo) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostInfo.class);
        }
        try {
            installId = c.getInstallId();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.inf7.bdp54", "gins2id", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("BdpAppInfoServiceImpl", "get installId ipc fail", e);
        }
        BdpLogger.d("BdpAppInfoServiceImpl", O.C("get installId by ipc finish, iid=", installId));
        if (LIZ(installId)) {
            String strTrim2 = installId.trim();
            b = strTrim2;
            return strTrim2;
        }
        BdpLogger.e("BdpAppInfoServiceImpl", "No legal installId is found.");
        return b;
    }

    public static boolean LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isDigitsOnly(str.trim()) && !"0".equals(str)) {
                return true;
            }
            BdpLogger.e("BdpAppInfoServiceImpl", "Illegal format DID: ", str);
            return false;
        }
        BdpLogger.e("BdpAppInfoServiceImpl", "DID is empty.");
        return false;
    }

    @Override // com.bytedance.bdp.appbase.base.info.BdpAppInfoService
    public final String getDeviceId(String str) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId(str);
        if (LIZ(deviceId)) {
            String strTrim = deviceId.trim();
            a = strTrim;
            return strTrim;
        }
        if (c == null) {
            c = (ICallHostInfo) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(ICallHostInfo.class);
        }
        try {
            deviceId = c.getDeviceId(str);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.ba.inf7.bdp54", "gdevid", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("BdpAppInfoServiceImpl", "getDeviceId ipc fail", e);
        }
        if (LIZ(deviceId)) {
            String strTrim2 = deviceId.trim();
            a = strTrim2;
            return strTrim2;
        }
        BdpLogger.e("BdpAppInfoServiceImpl", "No legal deviceId is found.");
        return a;
    }
}

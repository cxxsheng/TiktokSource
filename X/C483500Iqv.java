package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.process.InteractHostProcessProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483500Iqv {
    public static final /* synthetic */ int LIZ = 0;

    public static InteractHostProcessProvider LIZ() {
        IpcInterface provider = HostProcessHelper.getProvider(InteractHostProcessProvider.class);
        Intrinsics.checkNotNullExpressionValue(provider, "getProvider(InteractHost…cessProvider::class.java)");
        return (InteractHostProcessProvider) provider;
    }

    public static String LIZIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String platformSession = null;
        if (TextUtils.isEmpty(appId)) {
            return null;
        }
        try {
            platformSession = LIZ().getPlatformSession(appId);
            return platformSession;
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.int30", "gpla1ses", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("InteractHostProcessBridge", "getPlatformSession ipc fail", e);
            return platformSession;
        }
    }
}

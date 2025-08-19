package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529490pnM {
    public static Forest LIZ;

    public static void LIZ(Application application, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(application, "application");
        if (LIZ != null) {
            return;
        }
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "luckycat_gecko_root_dir").getAbsolutePath();
        if (z) {
            str = "790726a9aad935da182d7f2de6d4140e";
        } else {
            str = "5732db7721bbec6f51a3dde6714837a2";
        }
        String str2 = "";
        if (absolutePath == null) {
            absolutePath = "";
        }
        long appId = AppLog.getAppId();
        String appVersionMinor = TeaAgent.getAppVersionMinor();
        if (appVersionMinor == null) {
            appVersionMinor = "";
        }
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId != null) {
            str2 = serverDeviceId;
        }
        LIZ = new Forest(application, new ForestConfig("gecko.zijieapi.com", new GeckoConfig(appId, str, absolutePath, appVersionMinor, str2, "CN", false), null, 4, null));
    }
}

package X;

import android.app.Application;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpHttpDnsScene;
import com.bytedance.bdp.appbase.network.wrapper.BdpHostCallWrapper;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C4A, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C4A {
    @JvmStatic
    public static void LIZ(BdpNetHeaders.Builder headerBuilder, String str, BdpFromSource from) {
        BdpHttpDnsScene bdpHttpDnsSceneFromSourceToHttpDnsScene;
        Intrinsics.checkNotNullParameter(headerBuilder, "headerBuilder");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!BdpHostCallWrapper.LJIIIIZZ.getValue().booleanValue() || (bdpHttpDnsSceneFromSourceToHttpDnsScene = BdpHttpDnsScene.Companion.fromSourceToHttpDnsScene(from)) == BdpHttpDnsScene.SDK) {
            return;
        }
        headerBuilder.addHeader("x-ttnet-httpdns-enable", ProfileManager.VERSION);
        if (str != null) {
            headerBuilder.addHeader("x-ttnet-httpdns-micro-app-id", str);
        }
        Application value = BdpHostCallWrapper.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-baseContext>(...)");
        if (ProcessUtil.isMiniGameProcess(value)) {
            headerBuilder.addHeader("x-ttnet-httpdns-auth-id", "36");
            headerBuilder.addHeader("x-ttnet-httpdns-auth-key", "MmRMRWNRNGVWdEpVd2l6Mg==");
        } else {
            headerBuilder.addHeader("x-ttnet-httpdns-auth-id", "35");
            headerBuilder.addHeader("x-ttnet-httpdns-auth-key", "Z3hKODliMENvOVdMNVZDWA==");
        }
        headerBuilder.addHeader("x-ttnet-httpdns-micro-scene", bdpHttpDnsSceneFromSourceToHttpDnsScene.getScene());
    }
}

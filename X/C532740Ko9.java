package X;

import android.app.Application;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ko9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532740Ko9 {
    public static final int LIZIZ(String scene) {
        int i;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (applicationLIZIZ != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) applicationLIZIZ.getSystemService("connectivity"))) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
            i = 1;
        } else {
            i = 0;
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDUploader ");
        sb.append(scene);
        sb.append(" checkNetState: ");
        sb.append(i);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return i;
    }

    public static final int LIZ(UploadVideoConfig uploadVideoConfig, String scene) {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = 1;
        if (uploadVideoConfig != null && uploadVideoConfig.x) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            if (applicationLIZIZ == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) applicationLIZIZ.getSystemService("connectivity"))) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                i = 0;
            }
        } else {
            i = -1;
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDUploader ");
        sb.append(scene);
        sb.append(" checkNetState: ");
        sb.append(i);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        return i;
    }
}

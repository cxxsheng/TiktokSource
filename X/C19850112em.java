package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.downloader.pojo.Task;
import java.io.File;

/* renamed from: X.12em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19850112em {
    public static boolean LIZ(Task task) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Context context = C19849712ei.LIZLLL().LIZ;
        int type = -1;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null) {
            type = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
        }
        if (task == null) {
            return false;
        }
        if (type != 1 && ((type != 0 && type != 2 && type != 3 && type != 4 && type != 5) || task.isOnlyWifi)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(Task task) {
        if (task == null) {
            return;
        }
        File file = new File(task.getMetaPath());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(task.path);
        sb.append(".temp");
        File file2 = new File(StringBuilderCache.release(sb));
        File file3 = new File(task.path);
        C445650HSu.LIZIZ(file);
        C445650HSu.LIZIZ(file2);
        C445650HSu.LIZIZ(file3);
        if (!file.exists() && !file2.exists()) {
            file3.exists();
        }
    }
}

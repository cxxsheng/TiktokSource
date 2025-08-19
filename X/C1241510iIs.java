package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.File;
import java.util.List;

/* renamed from: X.0iIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241510iIs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context) {
        String absolutePath;
        String strC = "";
        if (context == null) {
            return "";
        }
        try {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            if (TextUtils.isEmpty(absolutePath)) {
                return "";
            }
            new StringBuilder();
            strC = O.C(absolutePath, "/adSearch3dAlphaCache/");
            return strC;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.alp.ada4", "gdefcadir", "java/lang/Exception", ProfileManager.VERSION);
            return strC;
        }
    }

    public static String LIZIZ(List list) {
        if (list == null) {
            return "";
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!TextUtils.isEmpty((CharSequence) list.get(i))) {
                String strMd5Hex = DownloadUtils.md5Hex((String) list.get(i));
                if (strMd5Hex == null) {
                    return "";
                }
                return strMd5Hex;
            }
        }
        return "";
    }
}

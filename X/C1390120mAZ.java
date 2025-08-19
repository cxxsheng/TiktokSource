package X;

import android.content.res.AssetManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0mAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390120mAZ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()), "filter").getAbsolutePath();
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath2 = new File(absolutePath, "contour").getAbsolutePath();
        File file2 = new File(absolutePath2);
        if (file2.exists()) {
            file2.mkdirs();
        }
        if (C2268221DjV.LIZ().LJIJJLI().getEffectResourceVersion(0) != 3 || !C2268221DjV.LIZ().LJIJJLI().getContourModelCopied(false)) {
            AssetManager assets = C2268221DjV.LIZIZ().getAssets();
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath2);
                sb.append("/");
                LIZ(assets, "Contour_2D", StringBuilderCache.release(sb));
                C2268221DjV.LIZ().LJIJJLI().setContourModelCopied(true);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.ser.im.FilterConfig", "tryCopyContourResource", "java/io/IOException", ProfileManager.VERSION);
                StorageManagerService.LIZ().showStorageFullDialog();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C2268221DjV.LIZ().LJIJJLI().setEffectResourceVersion(3);
    }

    public static void LIZ(AssetManager assetManager, String str, String str2) throws IOException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = File.separator;
            String[] list = assetManager.list(str);
            if (list != null && list.length > 0) {
                File file = new File(str2);
                if (!file.exists() && !file.mkdirs()) {
                    return;
                }
                for (String str4 : list) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str3);
                    sb.append(str4);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append(str3);
                    sb2.append(str4);
                    LIZ(assetManager, strRelease, StringBuilderCache.release(sb2));
                }
                return;
            }
            FileUtils.LJI(assetManager.open(str), new FileOutputStream(str2));
        }
    }
}

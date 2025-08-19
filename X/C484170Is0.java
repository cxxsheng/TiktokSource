package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Is0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484170Is0 {
    public static C484180Is1 LIZ;
    public static String LIZIZ = "";
    public static boolean LIZJ = true;

    public static boolean LIZJ() {
        C484180Is1 c484180Is1 = LIZ;
        if (c484180Is1 != null) {
            Intrinsics.checkNotNull(c484180Is1);
            if (c484180Is1.LJ()) {
                C484180Is1 c484180Is12 = LIZ;
                Intrinsics.checkNotNull(c484180Is12);
                if (!TextUtils.isEmpty(c484180Is12.LIZ())) {
                    C484180Is1 c484180Is13 = LIZ;
                    Intrinsics.checkNotNull(c484180Is13);
                    if (Intrinsics.areEqual(c484180Is13.LIZ(), LIZIZ)) {
                        C484180Is1 c484180Is14 = LIZ;
                        Intrinsics.checkNotNull(c484180Is14);
                        if (!TextUtils.isEmpty(c484180Is14.LIZIZ())) {
                            C484180Is1 c484180Is15 = LIZ;
                            Intrinsics.checkNotNull(c484180Is15);
                            if (c484180Is15.LIZJ() > 1024) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        LIZIZ(fileDao);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIsMock: mockCloudConfig = ");
        sb.append(LIZ);
        BdpLogger.d("CloudMockHelper", StringBuilderCache.release(sb));
        return LIZJ();
    }

    public static C484180Is1 LIZIZ(MiniAppFileDao fileDao) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Context context = fileDao.LIZ;
        LIZIZ = fileDao.metaInfo.appId;
        C484180Is1 c484180Is1 = LIZ;
        if (c484180Is1 != null) {
            Intrinsics.checkNotNull(c484180Is1);
            return c484180Is1;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
            sb.append("/open_cloud.flag");
            if (!new File(StringBuilderCache.release(sb)).exists()) {
                C484180Is1 c484180Is12 = new C484180Is1(false, 0, "", "", 0);
                LIZ = c484180Is12;
                return c484180Is12;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
            Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2);
            sb2.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir2.getAbsolutePath());
            sb2.append("/open_cloud.flag");
            C484180Is1 c484180Is13 = (C484180Is1) new Gson().fromJson(C491680J9v.LJIIIIZZ(StringBuilderCache.release(sb2)), C484180Is1.class);
            LIZ = c484180Is13;
            Intrinsics.checkNotNull(c484180Is13);
            return c484180Is13;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.clo1.moc.clo50", "gclo2moccon", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.d("CloudMockHelper", "getCloudMockConfig ", e);
            return null;
        }
    }
}

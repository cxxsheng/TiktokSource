package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.core.CreateSCEngineData;
import com.bytedance.scx.core.NotificationData;
import com.bytedance.scx.core.ServiceInfo;
import com.bytedance.scx.recorder.RecorderType;
import com.ss.android.ugc.aweme.hamlet.impl.cache.SCApkInfo;
import com.ss.android.ugc.aweme.hamlet.impl.model.NotificationInfo;
import com.ss.android.ugc.aweme.hamlet.impl.service.HamletSCXService;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.12QZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QZ {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return new File(C19794712Qc.LIZ(), str);
        }
        return null;
    }

    public static void LJ(String str) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeApkVersion:");
        sb.append(str);
        LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb));
        File fileLIZIZ = LIZIZ(str);
        if (fileLIZIZ != null) {
            C0HPZ.LIZIZ(fileLIZIZ);
        }
    }

    public static void LJFF(String str) {
        File fileLIZIZ = LIZIZ(str);
        if (fileLIZIZ != null && fileLIZIZ.exists()) {
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeApkVersionIfExist:");
            sb.append(str);
            LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb));
            C0HPZ.LIZIZ(fileLIZIZ);
        }
    }

    public static void LJI(String str, String str2) {
        if (str != null && str.length() != 0) {
            if (str2 == null) {
                str2 = "";
            }
            C12QW.LJ().storeString("sc_apk_info", C19800512Si.LIZLLL(new SCApkInfo(str, str2)));
            return;
        }
        LogUtil.LIZIZ("SCEngineLoader", "saveApkInfo, apkVersion empty");
    }

    public static File LIZ(String str, String str2) {
        boolean z;
        String strRelease;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LogUtil.LIZIZ("SCEngineLoader", "getApkFile, version empty");
            return null;
        }
        File fileLIZIZ = LIZIZ(str);
        if (fileLIZIZ == null) {
            LogUtil.LIZIZ("SCEngineLoader", "getApkFile, installDir null");
            return null;
        }
        if (str2 != null && str2.length() != 0 && !Intrinsics.areEqual(str2, "null")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(".apk");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "hamlet_sc.apk";
        }
        return new File(fileLIZIZ, strRelease);
    }

    public static CreateSCEngineData LIZJ(String gameUrl, String str, NotificationInfo notificationInfo) {
        String value = RecorderType.V1.getValue();
        Intrinsics.checkNotNullParameter(gameUrl, "gameUrl");
        NotificationData notificationData = new NotificationData("抖音精灵世界", "抖音", "抖音精灵世界：精灵海岛运行中", C1223300hpV.LIZ().getApplicationInfo().icon);
        if (notificationInfo != null) {
            notificationData.setChannelName(notificationInfo.getChannelName());
            notificationData.setContentTitle(notificationInfo.getContentTitle());
            notificationData.setContentText(notificationInfo.getContentText());
        }
        boolean zLJ = C12QM.LIZ().LJ();
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1223300hpV.LIZ()), "hamlet/sc_data").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String qualifiedName = Reflection.getOrCreateKotlinClass(HamletSCXService.class).getQualifiedName();
        if (qualifiedName == null) {
            qualifiedName = "";
        }
        return new CreateSCEngineData(true, gameUrl, null, null, absolutePath, null, notificationData, new ServiceInfo(qualifiedName, ":hamlet_scx0"), value, str, Boolean.valueOf(zLJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.InterfaceC19793612Pr r16, X.C12Q4 r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12QZ.LIZLLL(X.12Pr, X.12Q4, java.lang.String, java.lang.String, java.lang.String):void");
    }
}

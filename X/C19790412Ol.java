package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKInstallError$AppBackground;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKInstallError$LunaInstalled;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.aweme.utils.StartInstallStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19790412Ol {
    public static final C19790412Ol LIZ;

    static {
        C19790412Ol c19790412Ol = new C19790412Ol();
        LIZ = c19790412Ol;
        EventBusWrapper.register(c19790412Ol);
    }

    public final C1516010pRc LIZ(LunaAPKInstallScene scene, boolean z, boolean z2, boolean z3, String monitorScene) {
        DownloadInfo downloadInfoLIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate != null) {
            downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ();
        } else {
            downloadInfoLIZIZ = null;
        }
        if (GuideUseLunaUtils.LJIL(false)) {
            C12PN c12pn = C12PN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("install fail by ");
            sb.append(StartInstallStatus.LUNA_INSTALLED);
            c12pn.LIZJ(StringBuilderCache.release(sb), null);
            LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.InstallError;
            C12OH c12ohLIZ = C12P9.LIZ(scene);
            LunaApkInfo lunaApkInfo = LunaDownloadUtils.LJIIIZ;
            LunaAPKInstallError$LunaInstalled lunaAPKInstallError$LunaInstalled = new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKInstallError$LunaInstalled
                {
                    StartInstallStatus.LUNA_INSTALLED.getValue();
                }
            };
            C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, c12ohLIZ, lunaApkInfo, lunaAPKInstallError$LunaInstalled, null);
            return new C1516010pRc(lunaAPKInstallError$LunaInstalled, false);
        }
        if (ActivityStack.isAppBackGround() && (scene != LunaAPKInstallScene.USER_NOTIFICATION_CLICK || !C19790512Om.LIZ().LIZ())) {
            C12PN c12pn2 = C12PN.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("install fail by ");
            sb2.append(StartInstallStatus.APP_BACKGROUND);
            c12pn2.LIZJ(StringBuilderCache.release(sb2), null);
            LunaAPKDownloadStatus lunaAPKDownloadStatus2 = LunaAPKDownloadStatus.InstallError;
            C12OH c12ohLIZ2 = C12P9.LIZ(scene);
            LunaApkInfo lunaApkInfo2 = LunaDownloadUtils.LJIIIZ;
            LunaAPKInstallError$AppBackground lunaAPKInstallError$AppBackground = new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKInstallError$AppBackground
                {
                    StartInstallStatus.APP_BACKGROUND.getValue();
                }
            };
            C12OC.LJIIJ(lunaAPKDownloadStatus2, downloadInfoLIZIZ, c12ohLIZ2, lunaApkInfo2, lunaAPKInstallError$AppBackground, null);
            return new C1516010pRc(lunaAPKInstallError$AppBackground, false);
        }
        if (!LunaDownloadUtils.LJIIJJI()) {
            C12PN c12pn3 = C12PN.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("install fail by ");
            sb3.append(StartInstallStatus.APK_IS_NOT_EXIST);
            c12pn3.LIZJ(StringBuilderCache.release(sb3), null);
            return new C1516010pRc(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKInstallError$ApkIsNotExist
                {
                    StartInstallStatus.APK_IS_NOT_EXIST.getValue();
                }
            }, false);
        }
        return LunaDownloadUtils.LJIIIIZZ(monitorScene, z3).LIZLLL(scene, z, z2);
    }
}

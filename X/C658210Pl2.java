package X;

import O.O;
import android.media.MediaMetadataRetriever;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Pl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658210Pl2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ() {
        String absolutePath;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) == null) {
            absolutePath = "";
        }
        String str = File.separator;
        String strC = O.C(absolutePath, str, "soloktv", str, "template", str, "font");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static boolean LIZ() {
        String idString;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        String idString2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
            idString = currentUser.getIdString();
        } else {
            idString = null;
        }
        boolean z = false;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                if (idString != null) {
                    IBaseUser user = iLinkPlayerInfoBridge.getUser();
                    if (user != null) {
                        idString2 = user.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, idString)) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static long LIZJ(String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        long j = 0;
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                try {
                    j = Long.parseLong(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                    return j;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.sol.uti.dat21", "gmedfidu", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return j;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.sol.uti.dat21", "gmedfidu", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }

    public static String LIZLLL(String str) {
        if (str == null) {
            return null;
        }
        C653560PdX.LIZ.getClass();
        String strLIZLLL = C653560PdX.LIZLLL(str);
        if (strLIZLLL == null || strLIZLLL.length() == 0) {
            return null;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strLIZLLL, ".zip", false, 2, null)) {
            strLIZLLL = StringsKt__StringsKt.substringBeforeLast$default(strLIZLLL, ".", (String) null, 2, (Object) null);
        }
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append('/');
        sb.append(strLIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(long j) {
        String strValueOf;
        String strValueOf2;
        long minutes = TimeUnit.MILLISECONDS.toMinutes(j);
        long j2 = (j / 1000) % 60;
        if (minutes < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(minutes);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(minutes);
        }
        if (j2 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(j2);
            strValueOf2 = StringBuilderCache.release(sb2);
        } else {
            strValueOf2 = String.valueOf(j2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strValueOf);
        sb3.append(':');
        sb3.append(strValueOf2);
        return StringBuilderCache.release(sb3);
    }
}

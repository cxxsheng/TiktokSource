package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.business.micro.MicroGameManager;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.11TD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TD {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZIZ() {
        Float fLJIIL = C1921370zzQ.LIZ.getValue().LJIIL();
        if (fLJIIL != null) {
            return fLJIIL.floatValue();
        }
        return 0.9f;
    }

    public static boolean LJ(JSONObject jSONObject) {
        GameCPLogger.LIZ("PatchABTestUtils", "isPatchDownloadTask downloadExtra = " + jSONObject);
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optBoolean("is_patch_update", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.patch.ex.PatchUpdateABUtils", "isPatchDownloadTask", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("DownloadInfo", String.valueOf(e.getMessage()));
            return false;
        }
    }

    public static boolean LIZ(String str, String str2, String str3) {
        boolean z;
        String str4;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && str3 != null && str3.length() != 0) {
            boolean zIsInstalledApp = ToolUtils.isInstalledApp(C11NB.LIZ(), str2);
            Pair pairLJ = GameApkMd5Manager.LJ(str, str2, "PatchUpdateABUtils.checkPatchBaseApkIsValid");
            if (pairLJ != null) {
                str4 = (String) pairLJ.getFirst();
            } else {
                str4 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPatchDownload isInstalled = ");
            sb.append(zIsInstalledApp);
            sb.append(", apkMd5 = ");
            sb.append(str4);
            sb.append(", installedApkMd5 Md5 : ");
            sb.append(str3);
            GameCPLogger.LIZ("PatchABTestUtils", StringBuilderCache.release(sb));
            if (zIsInstalledApp && UtilsKt.LIZIZ(str4) && Intrinsics.areEqual(str4, str3)) {
                return true;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPatchBaseApkIsValid return false, pkgName:");
        sb2.append(str2);
        sb2.append(", installedApkMd5");
        sb2.append(str3);
        GameCPLogger.LIZ("PatchABTestUtils", StringBuilderCache.release(sb2));
        return false;
    }

    public static boolean LIZJ(Double d, String str, String str2, String str3) {
        if (!Intrinsics.areEqual(C1921370zzQ.LIZ.getValue().LJIILJJIL(), Boolean.TRUE)) {
            return false;
        }
        if (!((Boolean) LJFF(str, str2, str3, d, "from_no_check_ab", new Pair("", 0)).getFirst()).booleanValue()) {
            GameCPLogger.LIZ("PatchABTestUtils", "不满足增量更新条件");
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str, String str2, String str3, Double d, String from, Pair pair) {
        boolean z;
        String str4;
        Intrinsics.checkNotNullParameter(from, "from");
        boolean z2 = false;
        if (!Intrinsics.areEqual(C1921370zzQ.LIZ.getValue().LJIILJJIL(), Boolean.TRUE) || !((Boolean) LJFF(str, str2, str3, d, from, pair).getFirst()).booleanValue()) {
            return false;
        }
        if (ABManager.getInstance().getIntValue(true, "gamecp_patch_update_abtest", 31744, -1) == 1) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("增量更新实验 是否实验组 = ");
        sb.append(z);
        GameCPLogger.LIZ("PatchABTestUtils", StringBuilderCache.release(sb));
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("增量更新实验对照组=");
        if (ABManager.getInstance().getIntValue(true, "gamecp_patch_update_abtest", 31744, -1) == 0) {
            z2 = true;
        }
        sb2.append(z2);
        sb2.append(",实验组=");
        sb2.append(z);
        AirCompressManager.LJJJ(StringBuilderCache.release(sb2));
        if (z) {
            AirCompressReport airCompressReport = AirCompressReport.LIZ;
            Integer num = null;
            if (pair != null) {
                str4 = (String) pair.getFirst();
                num = (Integer) pair.getSecond();
            } else {
                str4 = null;
            }
            AirCompressReport.LJIILL(-1, num, "ac_is_support_finish", str2, "patch precise enter matched group v1", str4, str3, from);
        }
        return z;
    }

    public static Pair LJFF(String str, String str2, String str3, Double d, String str4, Pair pair) {
        String str5;
        Integer num;
        boolean z;
        if (pair != null) {
            str5 = (String) pair.getFirst();
            num = (Integer) pair.getSecond();
        } else {
            str5 = null;
            num = null;
        }
        AirCompressReport.LJIILL(2, num, "ac_is_support_start", str2, "", str5, str3, str4);
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            List<String> listLJIIJ = C1921370zzQ.LIZ.getValue().LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPatchBlackList patchBlackList = ");
            sb.append(listLJIIJ);
            GameCPLogger.LIZ("PatchABTestUtils", StringBuilderCache.release(sb));
            if (listLJIIJ != null && CollectionsKt___CollectionsKt.contains(listLJIIJ, str3)) {
                GameCPLogger.LIZ("PatchABTestUtils", "命中黑名单 不支持增量更新");
                AirCompressManager airCompressManager = AirCompressManager.LIZ;
                AirCompressManager.LJJJ("命中黑名单 不支持增量更新");
                AirCompressReport.LJIILL(11, num, "ac_is_support_failed", str2, "", str5, str3, str4);
                return new Pair(Boolean.FALSE, 11);
            }
            if (!ToolUtils.isInstalledApp(C11NB.LIZ(), str3)) {
                GameCPLogger.LIZ("PatchABTestUtils", "本地没有安装该游戏 不支持增量更新");
                AirCompressManager airCompressManager2 = AirCompressManager.LIZ;
                AirCompressManager.LJJJ("本地没有安装该游戏 不支持增量更新");
                AirCompressReport.LJIILL(12, num, "ac_is_support_failed", str2, "", str5, str3, str4);
                return new Pair(Boolean.FALSE, 12);
            }
            if (MicroGameManager.LIZIZ(str3)) {
                GameCPLogger.LIZ("PatchABTestUtils", "本地安装的是微端包 不支持增量更新");
                AirCompressManager airCompressManager3 = AirCompressManager.LIZ;
                AirCompressManager.LJJJ("本地安装的是微端包 不支持增量更新");
                AirCompressReport.LJIILL(13, num, "ac_is_support_failed", str2, "", str5, str3, str4);
                return new Pair(Boolean.FALSE, 13);
            }
            AirCompressManager airCompressManager4 = AirCompressManager.LIZ;
            if (!AirCompressManager.LJJIJIIJI(d)) {
                GameCPLogger.LIZ("PatchABTestUtils", "空间不足 不支持增量更新");
                AirCompressManager.LJJJ("空间不足 不支持增量更新");
                AirCompressReport.LJIILL(14, num, "ac_is_support_failed", str2, "", str5, str3, str4);
                return new Pair(Boolean.FALSE, 14);
            }
            if (!AirCompressManager.LJJII(null, 12)) {
                GameCPLogger.LIZ("PatchABTestUtils", "插件没有就绪 不支持增量更新");
                AirCompressManager.LJJJ("插件没有就绪 不支持增量更新");
                AirCompressReport.LJIILL(15, num, "ac_is_support_failed", str2, "", str5, str3, str4);
                return new Pair(Boolean.FALSE, 15);
            }
            return new Pair(Boolean.TRUE, 0);
        }
        GameCPLogger.LIZ("PatchABTestUtils", "增量更新链接为空 不支持增量更新");
        AirCompressManager airCompressManager5 = AirCompressManager.LIZ;
        AirCompressManager.LJJJ("增量更新链接为空 不支持增量更新");
        AirCompressReport.LJIILL(10, num, "ac_is_support_failed", str2, "", str5, str3, str4);
        return new Pair(Boolean.FALSE, 10);
    }
}

package com.bytedance.android.gamecp.business.micro;

import X.C11NB;
import X.C1921220zzB;
import X.C19545211Sd;
import android.content.pm.PackageManager;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class MicroGameManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS337S0000000_39.get$arr$(132));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(8));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(9));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(7));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInstalledMicroGame gamePackage = ");
        sb.append(str);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            PackageManager packageManager = C11NB.LIZ().getPackageManager();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(".PTHotFixProvider");
            if (packageManager.resolveContentProvider(StringBuilderCache.release(sb2), 0) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isInstalledMicroGame micro game exist, gamePackage = ");
                sb3.append(str);
                GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb3));
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("isInstalledMicroGame micro game not exist, gamePackage = ");
            sb4.append(str);
            GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb4));
            return false;
        }
        GameCPLogger.LIZ("MicroGameManager", "isInstalledMicroGame gamePackage 为空, 无法判断是否已安装微端包, 返回 false");
        return false;
    }

    public static boolean LJ(C19545211Sd c19545211Sd, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportDownOrUpg start microDownloadUrl = ");
        sb.append(str);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb));
        if (c19545211Sd == null) {
            GameCPLogger.LIZ("MicroGameManager", "isSupportDownOrUpg isNotSupportMicroGame downloadInfo == null");
            return false;
        }
        boolean zLJI = LJI(c19545211Sd, str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isSupportDownOrUpg isMicroGame = ");
        sb2.append(zLJI);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb2));
        if (!zLJI) {
            GameCPLogger.LIZ("MicroGameManager", "isSupportDownOrUpg 没有下发微端链接, 不支持微端");
            return false;
        }
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(C11NB.LIZ(), c19545211Sd.LJJLIIIJJIZ);
        boolean zLIZIZ = LIZIZ(c19545211Sd.LJJLIIIJJIZ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isSupportDownOrUpg 本地是否有安装 = ");
        sb3.append(zIsInstalledApp);
        sb3.append(", 本地是否有安装微端包 = ");
        sb3.append(zLIZIZ);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb3));
        if (zIsInstalledApp && !zLIZIZ) {
            return false;
        }
        GameCPLogger.LIZ("MicroGameManager", "isSupportDownOrUpg 本地没有安装 或者本地有安装微端包, 支持微端");
        return true;
    }

    public static boolean LJI(C19545211Sd c19545211Sd, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportMicroNew start microDownloadUrl = ");
        sb.append(str);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb));
        if (c19545211Sd != null) {
            str2 = c19545211Sd.LJJIIZI;
        } else {
            str2 = null;
        }
        boolean z = false;
        if (Intrinsics.areEqual(str2, "game_center")) {
            GameCPLogger.LIZ("MicroGameManager", "isSupportMicroNew isNotSupportMicroGame from game_center");
            return false;
        }
        if (UtilsKt.LIZIZ(str) && str != null && StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isSupportMicroNew isMicroGame = ");
        sb2.append(z);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb2));
        return z;
    }

    public static boolean LIZLLL(C19545211Sd c19545211Sd, String str) {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupport start microDownloadUrl = ");
        sb.append(str);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb));
        boolean z3 = false;
        if (c19545211Sd == null) {
            GameCPLogger.LIZ("MicroGameManager", "isNotSupportMicroGame downloadInfo == null");
            return false;
        }
        if (Intrinsics.areEqual(c19545211Sd.LJJIIZI, "game_center")) {
            GameCPLogger.LIZ("MicroGameManager", "isNotSupportMicroGame from game_center");
            return false;
        }
        if (UtilsKt.LIZIZ(str) && str != null && StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            z = true;
        } else {
            z = false;
        }
        long reportableSpaceMB = ToolUtils.getReportableSpaceMB(ToolUtils.getExternalAvailableSpaceBytes(0L));
        if (reportableSpaceMB > c19545211Sd.LJJLIIIJ * 2.5d) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zIsInstalledApp = ToolUtils.isInstalledApp(GlobalInfo.getContext(), c19545211Sd.LJJLIIIJJIZ);
        if (z2 && !zIsInstalledApp && z) {
            z3 = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isSupportMicroGame = ");
        sb2.append(z3);
        sb2.append(", availableSpace = ");
        sb2.append(reportableSpaceMB);
        sb2.append(", isSpaceEnough = ");
        sb2.append(z2);
        sb2.append(", isInstalled = ");
        sb2.append(zIsInstalledApp);
        sb2.append(", isMicroGame = ");
        sb2.append(z);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb2));
        return z3;
    }

    public static boolean LJFF(C19545211Sd c19545211Sd, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportMicroGame start isMicroGameUpgradeAbTest = ");
        Lazy lazy = LIZJ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        sb.append(", isMicroGameAbTest = ");
        sb.append(LIZJ());
        sb.append(", isMicroGameNewAbTest = ");
        sb.append(((Boolean) LIZIZ.getValue()).booleanValue());
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            return LJ(c19545211Sd, str);
        }
        if (c19545211Sd != null) {
            str2 = c19545211Sd.LJIIJ;
        } else {
            str2 = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isMicroGame: gameId = ");
        sb2.append(str2);
        GameCPLogger.LIZ("MicroGameManager", StringBuilderCache.release(sb2));
        if (str2 != null && str2.length() != 0) {
            List<String> listLIZ = C1921220zzB.LIZ.getValue().LIZ();
            if (listLIZ != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), str2)) {
                        if (!LIZLLL(c19545211Sd, str) || !LIZJ()) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        } else {
            GameCPLogger.LIZ("MicroGameManager", "isMicroGame: gameId 为空 不是微端游戏");
        }
        if (!((Boolean) LIZIZ.getValue()).booleanValue() || !LIZLLL(c19545211Sd, str)) {
            return false;
        }
        return true;
    }
}

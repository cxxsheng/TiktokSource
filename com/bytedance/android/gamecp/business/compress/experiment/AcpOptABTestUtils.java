package com.bytedance.android.gamecp.business.compress.experiment;

import X.C11VE;
import X.C11VF;
import X.C19548011Tf;
import X.C19548111Tg;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class AcpOptABTestUtils {
    public static final AcpOptABTestUtils LIZ = new AcpOptABTestUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(33));

    public final boolean LIZIZ(String str, String str2, Double d) {
        boolean z = false;
        if (Intrinsics.areEqual(C11VE.LIZ.getValue().LIZ(), Boolean.TRUE)) {
            if (!((Boolean) LIZLLL(d, str, str2, "").getFirst()).booleanValue()) {
                return false;
            }
            if (ABManager.getInstance().getIntValue(true, "gamecp_ac_opt_abtest", 31744, -1) == 1) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("精准实验 是否实验组1 = ");
            sb.append(z);
            GameCPLogger.LIZ("AcpOptABTestUtils", StringBuilderCache.release(sb));
            if (z) {
                AirCompressReport.LJIILL(-1, 0, "ac_is_support_finish", str2, "precise enter matched group v1", "", "", "");
            }
        }
        return z;
    }

    public final boolean LIZJ(String str, String str2, Double d) {
        if (!Intrinsics.areEqual(C11VE.LIZ.getValue().LIZ(), Boolean.TRUE) || !((Boolean) LIZLLL(d, str, str2, "").getFirst()).booleanValue()) {
            return false;
        }
        boolean zLIZ = C11VF.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("精准实验 是否实验组2 = ");
        sb.append(zLIZ);
        GameCPLogger.LIZ("AcpOptABTestUtils", StringBuilderCache.release(sb));
        if (zLIZ) {
            AirCompressReport.LJIILL(-1, 0, "ac_is_support_finish", str2, "precise enter matched group v2", "", "", "");
        }
        return zLIZ;
    }

    public final boolean LIZ(String str, String str2, Double d) {
        boolean z;
        boolean z2 = false;
        if (!Intrinsics.areEqual(C11VE.LIZ.getValue().LIZ(), Boolean.TRUE) || !((Boolean) LIZLLL(d, str, str2, "").getFirst()).booleanValue()) {
            return false;
        }
        if (ABManager.getInstance().getIntValue(true, "gamecp_ac_opt_abtest", 31744, -1) == 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("精准实验 是否对照组 = ");
        sb.append(z);
        GameCPLogger.LIZ("AcpOptABTestUtils", StringBuilderCache.release(sb));
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("空压二期实验对照组=");
        sb2.append(z);
        sb2.append(",实验组1=");
        if (ABManager.getInstance().getIntValue(true, "gamecp_ac_opt_abtest", 31744, -1) == 1) {
            z2 = true;
        }
        sb2.append(z2);
        sb2.append(",实验组2=");
        sb2.append(C11VF.LIZ());
        AirCompressManager.LJJJ(StringBuilderCache.release(sb2));
        if (z) {
            AirCompressReport.LJIILL(-1, 0, "ac_is_support_finish", str2, "precise enter control group", "", "", "");
        }
        return z;
    }

    public static Pair LIZLLL(Double d, String str, String str2, String str3) {
        boolean z;
        AirCompressReport.LJIILL(1, 0, "ac_is_support_start", str2, "", "", "", str3);
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            Lazy lazy = LIZIZ;
            if (!((Boolean) lazy.getValue()).booleanValue()) {
                GameCPLogger.LIZ("AcpOptABTestUtils", "isACBlackList 黑白名单游戏列表开关为 false, 无需判断黑名单");
            } else {
                List<C19548011Tf> listLIZIZ = C11VE.LIZ.getValue().LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isACBlackList acBlackList = ");
                sb.append(listLIZIZ);
                GameCPLogger.LIZ("AcpOptABTestUtils", StringBuilderCache.release(sb));
                if (C19548111Tg.LIZ(listLIZIZ)) {
                    GameCPLogger.LIZ("AcpOptABTestUtils", "命中黑名单 不支持空压");
                    AirCompressManager airCompressManager = AirCompressManager.LIZ;
                    AirCompressManager.LJJJ("命中黑名单 不支持空压");
                    AirCompressReport.LJIILL(8, 0, "ac_is_support_failed", str2, "", "", "", str3);
                    return new Pair(Boolean.FALSE, 8);
                }
            }
            if (!((Boolean) lazy.getValue()).booleanValue()) {
                GameCPLogger.LIZ("AcpOptABTestUtils", "isACWhiteList 黑白名单游戏列表开关为 false, 无需判断白名单");
            } else {
                List<C19548011Tf> listLJIILIIL = C11VE.LIZ.getValue().LJIILIIL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isACWhiteList acWhiteList = ");
                sb2.append(listLJIILIIL);
                GameCPLogger.LIZ("AcpOptABTestUtils", StringBuilderCache.release(sb2));
                if (listLJIILIIL != null && !listLJIILIIL.isEmpty() && !C19548111Tg.LIZ(listLJIILIIL)) {
                    GameCPLogger.LIZ("AcpOptABTestUtils", "没有命中白名单 不支持空压");
                    AirCompressManager airCompressManager2 = AirCompressManager.LIZ;
                    AirCompressManager.LJJJ("没有命中白名单 不支持空压");
                    AirCompressReport.LJIILL(9, 0, "ac_is_support_failed", str2, "", "", "", str3);
                    return new Pair(Boolean.FALSE, 9);
                }
            }
            AirCompressManager airCompressManager3 = AirCompressManager.LIZ;
            if (!AirCompressManager.LJJIII(str2, null)) {
                GameCPLogger.LIZ("AcpOptABTestUtils", "不是空压游戏不支持空压");
                AirCompressManager.LJJJ("不是空压游戏 不支持空压");
                AirCompressReport.LJIILL(3, 0, "ac_is_support_failed", str2, "", "", "", str3);
                return new Pair(Boolean.FALSE, 3);
            }
            if (!AirCompressManager.LJJIJIIJI(d)) {
                GameCPLogger.LIZ("AcpOptABTestUtils", "空间不足不支持空压");
                AirCompressManager.LJJJ("空间不足 不支持空压");
                AirCompressReport.LJIILL(4, 0, "ac_is_support_failed", str2, "", "", "", str3);
                return new Pair(Boolean.FALSE, 4);
            }
            if (!AirCompressManager.LJJII(null, 5)) {
                GameCPLogger.LIZ("AcpOptABTestUtils", "插件没有就绪不支持空压");
                AirCompressManager.LJJJ("插件没有就绪 不支持空压");
                AirCompressReport.LJIILL(5, 0, "ac_is_support_failed", str2, "", "", "", str3);
                return new Pair(Boolean.FALSE, 5);
            }
            return new Pair(Boolean.TRUE, 0);
        }
        GameCPLogger.LIZ("AcpOptABTestUtils", "空压链接为空不支持空压");
        AirCompressManager airCompressManager4 = AirCompressManager.LIZ;
        AirCompressManager.LJJJ("空压链接为空 不支持空压");
        AirCompressReport.LJIILL(1, 0, "ac_is_support_failed", str2, "", "", "", str3);
        return new Pair(Boolean.FALSE, 1);
    }
}

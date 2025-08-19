package com.bytedance.android.gamecp.business.compress.experiment;

import X.C11VE;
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
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class AcpABTestUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(32));

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.compress.experiment.AcpABTestUtils.LIZ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static boolean LIZIZ(String str, String str2, Double d) {
        boolean z;
        float fFloatValue;
        C11VE c11ve = C11VE.LIZ;
        boolean z2 = false;
        if (Intrinsics.areEqual(c11ve.getValue().LIZ(), Boolean.TRUE)) {
            AirCompressReport.LJIILL(-1, 0, "ac_is_support_start", str2, "", "", "", "");
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
                Lazy lazy = LIZ;
                if (!((Boolean) lazy.getValue()).booleanValue()) {
                    GameCPLogger.LIZ("AcpABTestUtils", "isACBlackList 黑白名单游戏列表开关为 false, 无需判断黑名单");
                } else {
                    List<C19548011Tf> listLIZIZ = c11ve.getValue().LIZIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isACBlackList acBlackList = ");
                    sb.append(listLIZIZ);
                    GameCPLogger.LIZ("AcpABTestUtils", StringBuilderCache.release(sb));
                    if (C19548111Tg.LIZ(listLIZIZ)) {
                        GameCPLogger.LIZ("AcpABTestUtils", "命中黑名单 不支持空压");
                        AirCompressManager airCompressManager = AirCompressManager.LIZ;
                        AirCompressManager.LJJJ("命中黑名单 不支持空压");
                        AirCompressReport.LJIILL(8, 0, "ac_is_support_failed", str2, "", "", "", "");
                        return false;
                    }
                }
                if (!((Boolean) lazy.getValue()).booleanValue()) {
                    GameCPLogger.LIZ("AcpABTestUtils", "isACWhiteList 黑白名单游戏列表开关为 false, 无需判断白名单");
                } else {
                    List<C19548011Tf> listLJIILIIL = c11ve.getValue().LJIILIIL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isACWhiteList acWhiteList = ");
                    sb2.append(listLJIILIIL);
                    GameCPLogger.LIZ("AcpABTestUtils", StringBuilderCache.release(sb2));
                    if (listLJIILIIL != null && !listLJIILIIL.isEmpty() && !C19548111Tg.LIZ(listLJIILIIL)) {
                        GameCPLogger.LIZ("AcpABTestUtils", "没有命中白名单 不支持空压");
                        AirCompressManager airCompressManager2 = AirCompressManager.LIZ;
                        AirCompressManager.LJJJ("没有命中白名单 不支持空压");
                        AirCompressReport.LJIILL(9, 0, "ac_is_support_failed", str2, "", "", "", "");
                        return false;
                    }
                }
                if (str2 != null && str2.length() != 0) {
                    AirCompressManager airCompressManager3 = AirCompressManager.LIZ;
                    if (!AirCompressManager.LJJIII(str2, null)) {
                        GameCPLogger.LIZ("AcpABTestUtils", "不是空压游戏不支持空压");
                        AirCompressManager.LJJJ("不是空压游戏 不支持空压");
                        AirCompressReport.LJIILL(3, 0, "ac_is_support_failed", str2, "", "", "", "");
                        return false;
                    }
                    if (!AirCompressManager.LJJIJIIJI(d)) {
                        GameCPLogger.LIZ("AcpABTestUtils", "空间不足不支持空压");
                        AirCompressManager.LJJJ("空间不足 不支持空压");
                        AirCompressReport.LJIILL(4, 0, "ac_is_support_failed", str2, "", "", "", "");
                        return false;
                    }
                    if (!AirCompressManager.LJJII(null, 5)) {
                        GameCPLogger.LIZ("AcpABTestUtils", "插件没有就绪不支持空压");
                        AirCompressManager.LJJJ("插件没有就绪 不支持空压");
                        AirCompressReport.LJIILL(5, 0, "ac_is_support_failed", str2, "", "", "", "");
                        return false;
                    }
                    float fFloatValue2 = ((Number) AirCompressManager.LJIJ.getValue()).floatValue();
                    Float fLJFF = c11ve.getValue().LJFF();
                    if (fLJFF != null) {
                        fFloatValue = fLJFF.floatValue();
                    } else {
                        fFloatValue = 8.0f;
                    }
                    if (fFloatValue2 < fFloatValue) {
                        GameCPLogger.LIZ("AcpABTestUtils", "低端机不支持空压");
                        AirCompressManager.LJJJ("低端机 不支持空压");
                        AirCompressReport.LJIILL(6, 0, "ac_is_support_failed", str2, "", "", "", "");
                        return false;
                    }
                    if (ABManager.getInstance().getIntValue(true, "gamecp_ac_abtest", 31744, -1) == 1) {
                        z2 = true;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("精准实验 是否实验组 = ");
                    sb3.append(z2);
                    GameCPLogger.LIZ("AcpABTestUtils", StringBuilderCache.release(sb3));
                    if (z2) {
                        AirCompressManager airCompressManager4 = AirCompressManager.LIZ;
                        AirCompressManager.LJJJ("空压一期 实验组");
                        AirCompressReport.LJIILL(-1, 0, "ac_is_support_finish", str2, "precise enter matched group", "", "", "");
                    }
                } else {
                    GameCPLogger.LIZ("AcpABTestUtils", "game id 为空不支持空压");
                    AirCompressManager airCompressManager5 = AirCompressManager.LIZ;
                    AirCompressManager.LJJJ("game id 为空 不支持空压");
                    AirCompressReport.LJIILL(2, 0, "ac_is_support_failed", str2, "", "", "", "");
                    return false;
                }
            } else {
                GameCPLogger.LIZ("AcpABTestUtils", "空压链接为空不支持空压");
                AirCompressManager airCompressManager6 = AirCompressManager.LIZ;
                AirCompressManager.LJJJ("空压链接为空 不支持空压");
                AirCompressReport.LJIILL(1, 0, "ac_is_support_failed", str2, "", "", "", "");
                return false;
            }
        }
        return z2;
    }
}

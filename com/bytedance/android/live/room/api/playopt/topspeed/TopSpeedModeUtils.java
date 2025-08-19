package com.bytedance.android.live.room.api.playopt.topspeed;

import X.C1621250sBM;
import X.C1621310sBS;
import com.bytedance.android.live.room.api.playopt.topspeed.base.LivePrefStatus;
import com.bytedance.android.live.room.api.playopt.topspeed.base.LiveRiskStatus;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerfBalanceService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopSpeedModeUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(32));

    public static boolean LIZ() {
        return LIZLLL().LIZ();
    }

    public static C1621310sBS LIZLLL() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1621310sBS) value;
    }

    public static boolean LIZIZ() {
        if (LIZLLL().LIZ() && LIZLLL().LIZIZ()) {
            return true;
        }
        return false;
    }

    public static String LIZJ() {
        TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
        int iIntValue = topSpeedModeManager.LIZLLL.c.intValue();
        int iIntValue2 = topSpeedModeManager.LJ.c.intValue();
        if (iIntValue == LivePrefStatus.PREF_NORMAL.getCode()) {
            if (iIntValue2 == LiveRiskStatus.HIGH_RISK.getCode()) {
                return "risk";
            }
            return "good";
        }
        if (iIntValue == LivePrefStatus.PREF_MEDIUM.getCode()) {
            return "not_good";
        }
        if (iIntValue == LivePrefStatus.PREF_SERIOUS.getCode()) {
            return "poor";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(int i) {
        float timeEffect;
        StringBuilder sb = new StringBuilder();
        if (((Boolean) C1621250sBM.LIZJ.c).booleanValue() && LIZLLL().LJI() && i != 0) {
            if (i != 1) {
                if (i == 2) {
                    IPerfBalanceService iPerfBalanceService = (IPerfBalanceService) ServiceManager.getService(IPerfBalanceService.class);
                    if (iPerfBalanceService != null) {
                        iPerfBalanceService.getHeartEffect();
                    }
                    float speedEffect = -1.0f;
                    if (iPerfBalanceService != null) {
                        timeEffect = iPerfBalanceService.getTimeEffect();
                        speedEffect = iPerfBalanceService.getSpeedEffect();
                    } else {
                        timeEffect = -1.0f;
                    }
                    if (timeEffect > 0.0f) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("手机续航增加 ");
                        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(timeEffect * 100.0f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb2.append(str);
                        sb2.append("%，");
                        sb.append(StringBuilderCache.release(sb2));
                    } else {
                        sb.append("手机续航增加，");
                    }
                    if (speedEffect > 0.0f) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("速度提升");
                        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(speedEffect * 100.0f)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        sb3.append(str2);
                        sb3.append("%，");
                        sb.append(StringBuilderCache.release(sb3));
                    } else {
                        sb.append("速度提升，");
                    }
                    sb.append("温度恢复正常中");
                }
            } else {
                sb.append("生效中，正在为你优化性能...");
            }
        } else {
            sb.append("开启后，关闭部分直播间功能和后台任务，改善设备卡顿、发热、耗电问题");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

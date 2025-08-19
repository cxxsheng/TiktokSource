package X;

import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20892616iX {
    public static final String LIZ(IBattleDataSetting iBattleDataSetting) {
        Intrinsics.checkNotNullParameter(iBattleDataSetting, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleSettings{battleId=");
        sb.append(iBattleDataSetting.getBattleId());
        sb.append(", battleType=");
        sb.append(iBattleDataSetting.getBattleType());
        sb.append(", mode=");
        sb.append(iBattleDataSetting.getMode());
        sb.append(", finished=");
        sb.append(iBattleDataSetting.getFinished());
        sb.append(", duration=");
        sb.append(iBattleDataSetting.getDuration());
        sb.append(", startTimeMs=");
        sb.append(iBattleDataSetting.getStartTimeMs());
        sb.append(", punishDuration=");
        sb.append(iBattleDataSetting.getPunishDuration());
        sb.append(", punishStartTimeMs=");
        sb.append(iBattleDataSetting.getPunishStartTimeMs());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

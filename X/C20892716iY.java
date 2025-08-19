package X;

import com.bytedance.android.livesdk.link.model.IBattleDataSetting;

/* renamed from: X.16iY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20892716iY {
    public static boolean LIZ(IBattleDataSetting iBattleDataSetting) {
        if (iBattleDataSetting.getPunishStartTimeMs() != 0 || C946800adX.LIZIZ() - iBattleDataSetting.getStartTimeMs() > iBattleDataSetting.getDuration() * 1000) {
            return true;
        }
        return false;
    }
}

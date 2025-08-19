package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;

/* renamed from: X.16mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20915616mF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IBattleConfigSetting iBattleConfigSetting, PlayMode playMode) {
        IBattleShellConfig shellConfig;
        if (iBattleConfigSetting != null) {
            if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.BreakThrough.getType()) {
                return "cooperation";
            }
            if (iBattleConfigSetting != null && (shellConfig = iBattleConfigSetting.getShellConfig()) != null && shellConfig.getType() > 0) {
                return "compete";
            }
        }
        if (playMode == PlayMode.TEAM_PK) {
            return "team_pk";
        }
        if (iBattleConfigSetting != null) {
            IBattleSelfSettingRate selfSettingRate = iBattleConfigSetting.getSelfSettingRate();
            if (selfSettingRate != null) {
                long pkValueType = selfSettingRate.getPkValueType();
                if (1 <= pkValueType && pkValueType < 100) {
                    return "customize_pk";
                }
            }
            if (iBattleConfigSetting != null) {
                if (iBattleConfigSetting.getCustomConfig() != null) {
                    return "customize_pk";
                }
                if (iBattleConfigSetting != null) {
                    if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.Vote.getType()) {
                        return "vote";
                    }
                    if (iBattleConfigSetting.getActivityId() != null) {
                        String activityId = iBattleConfigSetting.getActivityId();
                        if (activityId != null && activityId.length() > 0) {
                            return "activity_pk";
                        }
                    } else if (iBattleConfigSetting == null) {
                        return "routine_pk";
                    }
                    if (iBattleConfigSetting.getSpecifyGiftConfig() != null) {
                        return "focus_gift";
                    }
                    if (iBattleConfigSetting != null) {
                        if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.Survival.getType()) {
                            return "still_standing";
                        }
                        if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.RobC.getType()) {
                            return "c_position";
                        }
                        return "routine_pk";
                    }
                    return "routine_pk";
                }
                return "routine_pk";
            }
            return "routine_pk";
        }
        return "routine_pk";
    }
}

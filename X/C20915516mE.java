package X;

import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.revlink.impl.mergepk.params.BattleInviteType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAudienceDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.ISurvivalConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20915516mE {
    public final InterfaceC20901816k1 LIZ;

    public C20915516mE(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public static AbstractC20930616of LJFF(AbstractC20930516oe value) {
        Intrinsics.checkNotNullParameter(value, "value");
        value.getClass();
        if (value instanceof C20958016t5) {
            return C20930816oh.LIZIZ;
        }
        if (value instanceof C20959516tK) {
            return C20931116ok.LIZIZ;
        }
        if (value instanceof C20959416tJ) {
            return C20931016oj.LIZIZ;
        }
        return C20930916oi.LIZIZ;
    }

    public static String LIZJ(int i) {
        if (i == PkDoubleAudienceDataContext.BattleStatsFromType.PKingInRoom.ordinal()) {
            return "enter_room_in_pk";
        }
        if (i == PkDoubleAudienceDataContext.BattleStatsFromType.SEI.ordinal()) {
            return "receive_pk_sei_backup";
        }
        if (i == PkDoubleAudienceDataContext.BattleStatsFromType.NoFinishIM.ordinal()) {
            return "audience_no_finish_im";
        }
        if (i == PkDoubleAudienceDataContext.BattleStatsFromType.Feed.ordinal()) {
            return "pk_feed";
        }
        return "";
    }

    public static BattleInviteType LIZLLL(int i) {
        if (i == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Again.ordinal()) {
            return BattleInviteType.AGAIN;
        }
        if (i == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Multiple_Again.ordinal()) {
            return BattleInviteType.MULTIPLE_AGAIN;
        }
        if (i == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Normal_Activity.ordinal()) {
            return BattleInviteType.NORMAL_ACTIVITY;
        }
        if (i == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_Multiple_Activity.ordinal()) {
            return BattleInviteType.MULTIPLE_ACTIVITY;
        }
        if (i == ILinkMicBattleInviteMessage.BattleInviteType.BattleInviteType_ChangeMultiPkMode.ordinal()) {
            return BattleInviteType.CHANGE_MULTI_PK_MODE;
        }
        return BattleInviteType.UNKNOWN;
    }

    public final RevPkResult LJ(Map<String, ? extends PkBaseResult> value) {
        String strLIZJ;
        C20880916ge c20880916geLLLLZLL;
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) == null || (strLIZJ = c20880916geLLLLZLL.LIZJ()) == null) {
            strLIZJ = "";
        }
        PkBaseResult pkBaseResult = value.get(strLIZJ);
        if (pkBaseResult != null) {
            int i = C20916216mL.LIZ[pkBaseResult.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return RevPkResult.EVEN;
                    }
                } else {
                    return RevPkResult.RIGHT_WON;
                }
            } else {
                return RevPkResult.LEFT_WON;
            }
        }
        return RevPkResult.UNFINISHED;
    }

    public static PkBaseStateMachine.Source LIZIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 4) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 8) {
                                switch (i) {
                                    case 11:
                                        return PkBaseStateMachine.Source.RoomClose;
                                    case 12:
                                        return PkBaseStateMachine.Source.NormalToMultiple;
                                    case 13:
                                        return PkBaseStateMachine.Source.MultipleInvite;
                                    case 14:
                                        return PkBaseStateMachine.Source.ChangeMode;
                                    case 15:
                                        return PkBaseStateMachine.Source.PunishTimeUp;
                                    case 16:
                                        return PkBaseStateMachine.Source.StartOpenGame;
                                    default:
                                        return null;
                                }
                            }
                            return PkBaseStateMachine.Source.RtcLinkerLeave;
                        }
                        return PkBaseStateMachine.Source.ScoreControl;
                    }
                    return PkBaseStateMachine.Source.BattleFinishInstantKill;
                }
                return PkBaseStateMachine.Source.ChangeMode;
            }
            return PkBaseStateMachine.Source.CutShort;
        }
        return PkBaseStateMachine.Source.BattleFinishTimeUp;
    }

    public static AbstractC20915216mB LIZ(C20915516mE c20915516mE, IBattleConfigSetting iBattleConfigSetting, int i, int i2) {
        String activityId;
        PlayMode playModeLIZ = C20918716mk.LIZ(Integer.valueOf(i));
        if (iBattleConfigSetting != null) {
            if (iBattleConfigSetting.getVoteData() != null) {
                return new C20918416mh(i2, iBattleConfigSetting.getVoteData());
            }
            IBattleSelfSettingRate selfSettingRate = iBattleConfigSetting.getSelfSettingRate();
            if (selfSettingRate != null) {
                long pkValueType = selfSettingRate.getPkValueType();
                if (1 <= pkValueType && pkValueType < 100) {
                    return new C20917516mY(i2, playModeLIZ, iBattleConfigSetting.getSelfData(), iBattleConfigSetting.getSelfSettingRate());
                }
            }
            if (iBattleConfigSetting.getActivityId() != null && (activityId = iBattleConfigSetting.getActivityId()) != null && activityId.length() > 0) {
                String activityId2 = iBattleConfigSetting.getActivityId();
                if (activityId2 == null) {
                    activityId2 = "";
                }
                return new C20915416mD(activityId2);
            }
            IBattleShellConfig shellConfig = iBattleConfigSetting.getShellConfig();
            if (shellConfig != null && shellConfig.getType() > 0) {
                return new C20918116me(i2, playModeLIZ, iBattleConfigSetting.getShellConfig());
            }
            if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.BreakThrough.getType()) {
                return new C20915316mC(i2, iBattleConfigSetting.getBreakthroughConfig());
            }
            ISpecifyGiftConfig specifyGiftConfig = iBattleConfigSetting.getSpecifyGiftConfig();
            if (specifyGiftConfig != null) {
                List<Long> giftIds = specifyGiftConfig.getGiftIds();
                if ((!giftIds.isEmpty()) && giftIds.get(0).longValue() > 0) {
                    return new C20918316mg(i2, playModeLIZ, iBattleConfigSetting.getSpecifyGiftConfig());
                }
            }
            if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.Survival.getType()) {
                return new AbstractC20915216mB(iBattleConfigSetting.getSurvivalConfig()) { // from class: X.16mj
                    public final ISurvivalConfig LIZIZ;

                    {
                        super(PlayMode.PERSONAL_PK);
                        this.LIZIZ = iSurvivalConfig;
                    }
                };
            }
            if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.Custom.getType()) {
                return new C20918016md(i2, playModeLIZ, iBattleConfigSetting.getCustomConfig());
            }
            if (iBattleConfigSetting.getModType() == PkBaseDataContext.PKModType.RobC.getType()) {
                return new AbstractC20915216mB(playModeLIZ) { // from class: X.16mi
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(PlayMode.PERSONAL_PK);
                        Intrinsics.checkNotNullParameter(playModeLIZ, "playMode");
                    }
                };
            }
            return new C20918816ml(i2, playModeLIZ);
        }
        return new C20918816ml(i2, playModeLIZ);
    }
}

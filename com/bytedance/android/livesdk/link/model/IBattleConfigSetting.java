package com.bytedance.android.livesdk.link.model;

import X.C0AW1;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IBattleConfigSetting extends InterfaceC21248217yn<IBattleConfigSettingBridge>, IBattleConfigSettingBridge {
    public static final C0AW1 Companion = C0AW1.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityId();

    int getActivityMode();

    IBreakthroughConfig getBreakthroughConfig();

    ICustomConfig getCustomConfig();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getFromAnchorID();

    int getModType();

    int getPlayMode();

    ISeasonConfig getSeasonConfig();

    IBattleSelfData getSelfData();

    IBattleSelfSettingRate getSelfSettingRate();

    IBattleShellConfig getShellConfig();

    ISpecifyGiftConfig getSpecifyGiftConfig();

    ISurvivalConfig getSurvivalConfig();

    int getTeamMode();

    IVoteSetting getVoteData();

    void setActivityId(String str);

    void setActivityMode(int i);

    void setCustomConfig(ICustomConfig iCustomConfig);

    void setModType(int i);

    void setPlayMode(int i);

    void setSelfData(IBattleSelfData iBattleSelfData);

    void setShellConfig(IBattleShellConfig iBattleShellConfig);

    void setSpecifyGiftConfig(ISpecifyGiftConfig iSpecifyGiftConfig);

    void setTeamMode(int i);

    void setVoteData(IVoteSetting iVoteSetting);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class BattleActivityMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleActivityMode[] $VALUES;
        public static final BattleActivityMode ActivityMode_Empty;
        public static final BattleActivityMode ActivityMode_Flex;
        public static final BattleActivityMode ActivityMode_Season;

        public static EnumEntries<BattleActivityMode> getEntries() {
            return $ENTRIES;
        }

        public static BattleActivityMode[] values() {
            return (BattleActivityMode[]) $VALUES.clone();
        }

        static {
            BattleActivityMode battleActivityMode = new BattleActivityMode("ActivityMode_Empty", 0);
            ActivityMode_Empty = battleActivityMode;
            BattleActivityMode battleActivityMode2 = new BattleActivityMode("ActivityMode_Flex", 1);
            ActivityMode_Flex = battleActivityMode2;
            BattleActivityMode battleActivityMode3 = new BattleActivityMode("ActivityMode_Season", 2);
            ActivityMode_Season = battleActivityMode3;
            BattleActivityMode[] battleActivityModeArr = {battleActivityMode, battleActivityMode2, battleActivityMode3};
            $VALUES = battleActivityModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleActivityModeArr);
        }

        public static BattleActivityMode valueOf(String str) {
            return (BattleActivityMode) Enum.valueOf(BattleActivityMode.class, str);
        }

        public BattleActivityMode(String str, int i) {
        }
    }
}

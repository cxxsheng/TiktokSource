package com.bytedance.android.livesdk.link.model;

import X.C0AWL;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicBattleSetting extends InterfaceC21248217yn<com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting>, com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting {
    public static final C0AWL Companion = C0AWL.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILinkMicBattleSetting, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getActivityMode();

    long getBattleId();

    long getChannelId();

    long getDuration();

    long getFinished();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getMatchType();

    long getPlayMode();

    long getStartTimeMs();

    long getTeamMode();

    String getTheme();

    void setActivityMode(long j);

    void setPlayMode(long j);

    void setTeamMode(long j);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BasePlayMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BasePlayMode[] $VALUES;
        public static final BasePlayMode BattlePlayMode_Breakthrough;
        public static final BasePlayMode BattlePlayMode_Compete;
        public static final BasePlayMode BattlePlayMode_CustomPK;
        public static final BasePlayMode BattlePlayMode_PK;
        public static final BasePlayMode BattlePlayMode_Season;
        public static final BasePlayMode BattlePlayMode_SelfPK;
        public static final BasePlayMode BattlePlayMode_SpecifyGift;
        public static final BasePlayMode BattlePlayMode_Vote;
        public final int type;

        public static EnumEntries<BasePlayMode> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static BasePlayMode[] values() {
            return (BasePlayMode[]) $VALUES.clone();
        }

        static {
            BasePlayMode basePlayMode = new BasePlayMode("BattlePlayMode_PK", 0, 0);
            BattlePlayMode_PK = basePlayMode;
            BasePlayMode basePlayMode2 = new BasePlayMode("BattlePlayMode_SelfPK", 1, 10);
            BattlePlayMode_SelfPK = basePlayMode2;
            BasePlayMode basePlayMode3 = new BasePlayMode("BattlePlayMode_CustomPK", 2, 11);
            BattlePlayMode_CustomPK = basePlayMode3;
            BasePlayMode basePlayMode4 = new BasePlayMode("BattlePlayMode_Vote", 3, 101);
            BattlePlayMode_Vote = basePlayMode4;
            BasePlayMode basePlayMode5 = new BasePlayMode("BattlePlayMode_Breakthrough", 4, 102);
            BattlePlayMode_Breakthrough = basePlayMode5;
            BasePlayMode basePlayMode6 = new BasePlayMode("BattlePlayMode_Compete", 5, 201);
            BattlePlayMode_Compete = basePlayMode6;
            BasePlayMode basePlayMode7 = new BasePlayMode("BattlePlayMode_SpecifyGift", 6, 300);
            BattlePlayMode_SpecifyGift = basePlayMode7;
            BasePlayMode basePlayMode8 = new BasePlayMode("BattlePlayMode_Season", 7, 501);
            BattlePlayMode_Season = basePlayMode8;
            BasePlayMode[] basePlayModeArr = {basePlayMode, basePlayMode2, basePlayMode3, basePlayMode4, basePlayMode5, basePlayMode6, basePlayMode7, basePlayMode8};
            $VALUES = basePlayModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(basePlayModeArr);
        }

        public static BasePlayMode valueOf(String str) {
            return (BasePlayMode) Enum.valueOf(BasePlayMode.class, str);
        }

        public BasePlayMode(String str, int i, int i2) {
            this.type = i2;
        }
    }
}

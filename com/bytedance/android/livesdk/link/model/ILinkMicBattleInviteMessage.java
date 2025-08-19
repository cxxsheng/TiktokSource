package com.bytedance.android.livesdk.link.model;

import X.C0AWS;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkMicBattleInviteMessage extends InterfaceC21248217yn<ILinkMicBattleInviteMessageBridge>, ILinkMicBattleInviteMessageBridge {
    public static final C0AWS Companion = C0AWS.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBattleConfigSetting getBattleConfigSetting();

    long getBattleId();

    long getChannelId();

    String getClientAttachedInfoStr();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    long getDurationTime();

    String getEventTrackingInfo();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getInviteTitle();

    int getInviteType();

    int getMultiPkMode();

    String getPrompts();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BattleInviteType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleInviteType[] $VALUES;
        public static final BattleInviteType BattleInviteType_Again;
        public static final BattleInviteType BattleInviteType_ChangeMultiPkMode;
        public static final BattleInviteType BattleInviteType_MultipleMatches3;

        @Deprecated(message = "")
        public static final BattleInviteType BattleInviteType_Multiple_Activity;
        public static final BattleInviteType BattleInviteType_Multiple_Again;

        @Deprecated(message = "")
        public static final BattleInviteType BattleInviteType_Normal_Activity;
        public static final BattleInviteType BattleInviteType_OPENGAME;
        public static final BattleInviteType BattleInviteType_Unknown;

        public static EnumEntries<BattleInviteType> getEntries() {
            return $ENTRIES;
        }

        public static BattleInviteType[] values() {
            return (BattleInviteType[]) $VALUES.clone();
        }

        static {
            BattleInviteType battleInviteType = new BattleInviteType("BattleInviteType_Unknown", 0);
            BattleInviteType_Unknown = battleInviteType;
            BattleInviteType battleInviteType2 = new BattleInviteType("BattleInviteType_Again", 1);
            BattleInviteType_Again = battleInviteType2;
            BattleInviteType battleInviteType3 = new BattleInviteType("BattleInviteType_MultipleMatches3", 2);
            BattleInviteType_MultipleMatches3 = battleInviteType3;
            BattleInviteType battleInviteType4 = new BattleInviteType("BattleInviteType_Multiple_Again", 3);
            BattleInviteType_Multiple_Again = battleInviteType4;
            BattleInviteType battleInviteType5 = new BattleInviteType("BattleInviteType_Normal_Activity", 4);
            BattleInviteType_Normal_Activity = battleInviteType5;
            BattleInviteType battleInviteType6 = new BattleInviteType("BattleInviteType_Multiple_Activity", 5);
            BattleInviteType_Multiple_Activity = battleInviteType6;
            BattleInviteType battleInviteType7 = new BattleInviteType("BattleInviteType_ChangeMultiPkMode", 6);
            BattleInviteType_ChangeMultiPkMode = battleInviteType7;
            BattleInviteType battleInviteType8 = new BattleInviteType("BattleInviteType_OPENGAME", 7);
            BattleInviteType_OPENGAME = battleInviteType8;
            BattleInviteType[] battleInviteTypeArr = {battleInviteType, battleInviteType2, battleInviteType3, battleInviteType4, battleInviteType5, battleInviteType6, battleInviteType7, battleInviteType8};
            $VALUES = battleInviteTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleInviteTypeArr);
        }

        public static BattleInviteType valueOf(String str) {
            return (BattleInviteType) Enum.valueOf(BattleInviteType.class, str);
        }

        public BattleInviteType(String str, int i) {
        }
    }
}

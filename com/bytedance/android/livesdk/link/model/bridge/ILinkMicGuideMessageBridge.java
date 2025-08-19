package com.bytedance.android.livesdk.link.model.bridge;

import X.C0AZU;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.message.model.IAnchorGuideInfo;
import com.bytedance.android.livesdk.message.model.ICreateGroupChatGuideContent;
import com.bytedance.android.livesdk.message.model.IGuestBattleBubbleGuideContent;
import com.bytedance.android.livesdk.message.model.IJoinGroupChatGuideContent;
import com.bytedance.android.livesdk.message.model.INormalPaidLinkmicExplainCardContent;
import com.bytedance.android.livesdk.message.model.INormalPaidLinkmicMigrateToPlayContent;
import com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent;
import com.bytedance.android.livesdk.message.model.ITeamFightBubbleGuideContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicGuideMessageBridge extends FlexModel<ILinkMicGuideMessageBridge> {
    public static final C0AZU Companion = new Object() { // from class: X.0AZU
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorGuideInfo getAnchorGuideInfo();

    int getAudienceLimit();

    ICreateGroupChatGuideContent getCreateGroupChatGuideContent();

    IGuestBattleBubbleGuideContent getGuestBattleBubbleGuideContent();

    long getGuidelineType();

    IJoinGroupChatGuideContent getJoinGroupChatGuideContent();

    INormalPaidLinkmicExplainCardContent getNormalPaidLinkmicExplainCardContent();

    INormalPaidLinkmicMigrateToPlayContent getNormalPaidLinkmicMigrateToPlayContent();

    IPlayModeGuideBubbleContent getPlayModeGuideBubbleContent();

    ITeamFightBubbleGuideContent getTeamFightBubbleGuideContent();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BubbleEnhanceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BubbleEnhanceType[] $VALUES;
        public static final BubbleEnhanceType TEXT_AND_SCHEMA;
        public static final BubbleEnhanceType UNKNOWN;
        public final int value;

        public static EnumEntries<BubbleEnhanceType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static BubbleEnhanceType[] values() {
            return (BubbleEnhanceType[]) $VALUES.clone();
        }

        static {
            BubbleEnhanceType bubbleEnhanceType = new BubbleEnhanceType("UNKNOWN", 0, 0);
            UNKNOWN = bubbleEnhanceType;
            BubbleEnhanceType bubbleEnhanceType2 = new BubbleEnhanceType("TEXT_AND_SCHEMA", 1, 1);
            TEXT_AND_SCHEMA = bubbleEnhanceType2;
            BubbleEnhanceType[] bubbleEnhanceTypeArr = {bubbleEnhanceType, bubbleEnhanceType2};
            $VALUES = bubbleEnhanceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bubbleEnhanceTypeArr);
        }

        public static BubbleEnhanceType valueOf(String str) {
            return (BubbleEnhanceType) Enum.valueOf(BubbleEnhanceType.class, str);
        }

        public BubbleEnhanceType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GroupType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GroupType[] $VALUES;
        public static final GroupType DefaultGroupType;
        public static final GroupType KtvGroup;
        public static final GroupType LinkmicGroup;
        public final int value;

        public static EnumEntries<GroupType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static GroupType[] values() {
            return (GroupType[]) $VALUES.clone();
        }

        static {
            GroupType groupType = new GroupType("DefaultGroupType", 0, 0);
            DefaultGroupType = groupType;
            GroupType groupType2 = new GroupType("LinkmicGroup", 1, 1);
            LinkmicGroup = groupType2;
            GroupType groupType3 = new GroupType("KtvGroup", 2, 2);
            KtvGroup = groupType3;
            GroupType[] groupTypeArr = {groupType, groupType2, groupType3};
            $VALUES = groupTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(groupTypeArr);
        }

        public static GroupType valueOf(String str) {
            return (GroupType) Enum.valueOf(GroupType.class, str);
        }

        public GroupType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}

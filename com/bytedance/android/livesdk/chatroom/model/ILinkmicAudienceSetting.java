package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkmicAudienceSetting extends FlexModel<ILinkmicAudienceSetting> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Integer getKey();

    ILinkmicAudienceSettingValue getValue();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkmicAudienceSettingKey {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicAudienceSettingKey[] $VALUES;
        public static final LinkmicAudienceSettingKey ENABLE_DELEGATED_TO_FRIENDS;
        public static final LinkmicAudienceSettingKey ENABLE_DELEGATED_TO_FRIENDS_ACQUAINTANCE;
        public static final LinkmicAudienceSettingKey ENABLE_FASTMATCH_SHAKE;
        public static final LinkmicAudienceSettingKey ENABLE_MIC_DRESS_BUTTON;
        public static final LinkmicAudienceSettingKey LIVE_ROOM_FORBIDDEN_SHAKE;
        public static final LinkmicAudienceSettingKey UNKOWN;
        public int value;

        public static EnumEntries<LinkmicAudienceSettingKey> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LinkmicAudienceSettingKey[] values() {
            return (LinkmicAudienceSettingKey[]) $VALUES.clone();
        }

        static {
            LinkmicAudienceSettingKey linkmicAudienceSettingKey = new LinkmicAudienceSettingKey("UNKOWN", 0, 0);
            UNKOWN = linkmicAudienceSettingKey;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey2 = new LinkmicAudienceSettingKey("ENABLE_DELEGATED_TO_FRIENDS", 1, 1);
            ENABLE_DELEGATED_TO_FRIENDS = linkmicAudienceSettingKey2;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey3 = new LinkmicAudienceSettingKey("ENABLE_DELEGATED_TO_FRIENDS_ACQUAINTANCE", 2, 2);
            ENABLE_DELEGATED_TO_FRIENDS_ACQUAINTANCE = linkmicAudienceSettingKey3;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey4 = new LinkmicAudienceSettingKey("ENABLE_FASTMATCH_SHAKE", 3, 3);
            ENABLE_FASTMATCH_SHAKE = linkmicAudienceSettingKey4;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey5 = new LinkmicAudienceSettingKey("LIVE_ROOM_FORBIDDEN_SHAKE", 4, 4);
            LIVE_ROOM_FORBIDDEN_SHAKE = linkmicAudienceSettingKey5;
            LinkmicAudienceSettingKey linkmicAudienceSettingKey6 = new LinkmicAudienceSettingKey("ENABLE_MIC_DRESS_BUTTON", 5, 7);
            ENABLE_MIC_DRESS_BUTTON = linkmicAudienceSettingKey6;
            LinkmicAudienceSettingKey[] linkmicAudienceSettingKeyArr = {linkmicAudienceSettingKey, linkmicAudienceSettingKey2, linkmicAudienceSettingKey3, linkmicAudienceSettingKey4, linkmicAudienceSettingKey5, linkmicAudienceSettingKey6};
            $VALUES = linkmicAudienceSettingKeyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicAudienceSettingKeyArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static LinkmicAudienceSettingKey valueOf(String str) {
            return (LinkmicAudienceSettingKey) Enum.valueOf(LinkmicAudienceSettingKey.class, str);
        }

        public LinkmicAudienceSettingKey(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkmicSettingStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicSettingStatus[] $VALUES;
        public static final LinkmicSettingStatus SETTING_DELEGATED_TO_EVERYONE;
        public static final LinkmicSettingStatus SETTING_OFF;
        public static final LinkmicSettingStatus SETTING_OPEN;
        public static final LinkmicSettingStatus SETTING_UNSET;
        public int value;

        public static EnumEntries<LinkmicSettingStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LinkmicSettingStatus[] values() {
            return (LinkmicSettingStatus[]) $VALUES.clone();
        }

        static {
            LinkmicSettingStatus linkmicSettingStatus = new LinkmicSettingStatus("SETTING_UNSET", 0, 0);
            SETTING_UNSET = linkmicSettingStatus;
            LinkmicSettingStatus linkmicSettingStatus2 = new LinkmicSettingStatus("SETTING_OPEN", 1, 1);
            SETTING_OPEN = linkmicSettingStatus2;
            LinkmicSettingStatus linkmicSettingStatus3 = new LinkmicSettingStatus("SETTING_OFF", 2, 2);
            SETTING_OFF = linkmicSettingStatus3;
            LinkmicSettingStatus linkmicSettingStatus4 = new LinkmicSettingStatus("SETTING_DELEGATED_TO_EVERYONE", 3, 50);
            SETTING_DELEGATED_TO_EVERYONE = linkmicSettingStatus4;
            LinkmicSettingStatus[] linkmicSettingStatusArr = {linkmicSettingStatus, linkmicSettingStatus2, linkmicSettingStatus3, linkmicSettingStatus4};
            $VALUES = linkmicSettingStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicSettingStatusArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static LinkmicSettingStatus valueOf(String str) {
            return (LinkmicSettingStatus) Enum.valueOf(LinkmicSettingStatus.class, str);
        }

        public LinkmicSettingStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }
}

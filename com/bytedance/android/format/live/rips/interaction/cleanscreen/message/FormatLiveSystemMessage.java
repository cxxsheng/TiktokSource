package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class FormatLiveSystemMessage extends FormatLiveBaseMessage {
    public final int LIZ = FormatLiveBaseMessage.MessageType.SYSTEM.getType();
    public final String LIZIZ = "";
    public final int LIZJ = SubType.DEFAULT.getType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SubType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SubType[] $VALUES;
        public static final SubType DEFAULT;
        public static final SubType ENTER_TIP;
        public final int type;

        public static EnumEntries<SubType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static SubType[] values() {
            return (SubType[]) $VALUES.clone();
        }

        static {
            SubType subType = new SubType("DEFAULT", 0, -1);
            DEFAULT = subType;
            SubType subType2 = new SubType("ENTER_TIP", 1, 0);
            ENTER_TIP = subType2;
            SubType[] subTypeArr = {subType, subType2};
            $VALUES = subTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(subTypeArr);
        }

        public static SubType valueOf(String str) {
            return (SubType) Enum.valueOf(SubType.class, str);
        }

        public SubType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage
    public final int LIZ() {
        return this.LIZ;
    }
}

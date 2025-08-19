package com.bytedance.android.format.live.message;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class LiveMsgCustomConfigChangeReq {

    @SerializedName("custom_config_type")
    public int LIZ = CustomConfigType.CustomConfigType_Unknown.getType();

    @SerializedName("enable")
    public boolean LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CustomConfigType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CustomConfigType[] $VALUES;
        public static final CustomConfigType CustomConfigType_BGM;
        public static final CustomConfigType CustomConfigType_Unknown;
        public final int type;

        public static EnumEntries<CustomConfigType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static CustomConfigType[] values() {
            return (CustomConfigType[]) $VALUES.clone();
        }

        static {
            CustomConfigType customConfigType = new CustomConfigType("CustomConfigType_Unknown", 0, 0);
            CustomConfigType_Unknown = customConfigType;
            CustomConfigType customConfigType2 = new CustomConfigType("CustomConfigType_BGM", 1, 1);
            CustomConfigType_BGM = customConfigType2;
            CustomConfigType[] customConfigTypeArr = {customConfigType, customConfigType2};
            $VALUES = customConfigTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(customConfigTypeArr);
        }

        public static CustomConfigType valueOf(String str) {
            return (CustomConfigType) Enum.valueOf(CustomConfigType.class, str);
        }

        public CustomConfigType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final void LIZ(int i) {
        this.LIZ = i;
    }

    public final void LIZIZ(boolean z) {
        this.LIZIZ = z;
    }
}

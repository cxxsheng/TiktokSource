package com.bytedance.android.livesdk.gift.configmodel;

import X.C1648900stx;
import X.C1648990su6;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public final class GiftAfterSendConfig {

    @SerializedName("gift_dialog_config")
    public final C1648900stx LIZ = new C1648900stx();

    @SerializedName("fe_page_config")
    public final C1648990su6 LIZIZ = new C1648990su6();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FePageConfigType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FePageConfigType[] $VALUES;
        public static final FePageConfigType COMBO_TYPE;
        public static final FePageConfigType DURATION_TYPE;
        public static final FePageConfigType UNSUPPORTED;
        public final int type;

        public static EnumEntries<FePageConfigType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static FePageConfigType[] values() {
            return (FePageConfigType[]) $VALUES.clone();
        }

        static {
            FePageConfigType fePageConfigType = new FePageConfigType("UNSUPPORTED", 0, 0);
            UNSUPPORTED = fePageConfigType;
            FePageConfigType fePageConfigType2 = new FePageConfigType("DURATION_TYPE", 1, 1);
            DURATION_TYPE = fePageConfigType2;
            FePageConfigType fePageConfigType3 = new FePageConfigType("COMBO_TYPE", 2, 2);
            COMBO_TYPE = fePageConfigType3;
            FePageConfigType[] fePageConfigTypeArr = {fePageConfigType, fePageConfigType2, fePageConfigType3};
            $VALUES = fePageConfigTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fePageConfigTypeArr);
        }

        public static FePageConfigType valueOf(String str) {
            return (FePageConfigType) Enum.valueOf(FePageConfigType.class, str);
        }

        public FePageConfigType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final C1648990su6 LIZ() {
        return this.LIZIZ;
    }

    public final C1648900stx LIZIZ() {
        return this.LIZ;
    }
}

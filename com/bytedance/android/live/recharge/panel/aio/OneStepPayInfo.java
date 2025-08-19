package com.bytedance.android.live.recharge.panel.aio;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class OneStepPayInfo {

    @SerializedName("is_support_one_step_pay")
    public boolean LIZ;

    @SerializedName("one_step_pay_type")
    public int LIZIZ = OneStepPayType.UNKNOWN.getType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OneStepPayType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OneStepPayType[] $VALUES;
        public static final OneStepPayType NEW_STYLE;
        public static final OneStepPayType ONE_STEP;
        public static final OneStepPayType UNKNOWN;
        public final int type;

        public static EnumEntries<OneStepPayType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static OneStepPayType[] values() {
            return (OneStepPayType[]) $VALUES.clone();
        }

        static {
            OneStepPayType oneStepPayType = new OneStepPayType("UNKNOWN", 0, 0);
            UNKNOWN = oneStepPayType;
            OneStepPayType oneStepPayType2 = new OneStepPayType("NEW_STYLE", 1, 1);
            NEW_STYLE = oneStepPayType2;
            OneStepPayType oneStepPayType3 = new OneStepPayType("ONE_STEP", 2, 2);
            ONE_STEP = oneStepPayType3;
            OneStepPayType[] oneStepPayTypeArr = {oneStepPayType, oneStepPayType2, oneStepPayType3};
            $VALUES = oneStepPayTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(oneStepPayTypeArr);
        }

        public static OneStepPayType valueOf(String str) {
            return (OneStepPayType) Enum.valueOf(OneStepPayType.class, str);
        }

        public OneStepPayType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final void LIZ(int i) {
        this.LIZIZ = i;
    }

    public final void LIZIZ(boolean z) {
        this.LIZ = z;
    }
}

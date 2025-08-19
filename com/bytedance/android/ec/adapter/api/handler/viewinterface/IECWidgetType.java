package com.bytedance.android.ec.adapter.api.handler.viewinterface;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes7.dex */
public interface IECWidgetType {
    ECExternalWidgetType LIZJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ECExternalWidgetType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ECExternalWidgetType[] $VALUES;
        public static final ECExternalWidgetType ECOMMERCE_POP_CARD;
        public static final ECExternalWidgetType ECOMMERCE_PROPERTY_COMPONENTS;
        public static final ECExternalWidgetType ECOMMERCE_SIZE_COMPONENTS;
        public static final ECExternalWidgetType UNKNOWN;
        public final int value;

        public static EnumEntries<ECExternalWidgetType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ECExternalWidgetType[] values() {
            return (ECExternalWidgetType[]) $VALUES.clone();
        }

        static {
            ECExternalWidgetType eCExternalWidgetType = new ECExternalWidgetType("UNKNOWN", 0, 0);
            UNKNOWN = eCExternalWidgetType;
            ECExternalWidgetType eCExternalWidgetType2 = new ECExternalWidgetType("ECOMMERCE_SIZE_COMPONENTS", 1, 1);
            ECOMMERCE_SIZE_COMPONENTS = eCExternalWidgetType2;
            ECExternalWidgetType eCExternalWidgetType3 = new ECExternalWidgetType("ECOMMERCE_PROPERTY_COMPONENTS", 2, 2);
            ECOMMERCE_PROPERTY_COMPONENTS = eCExternalWidgetType3;
            ECExternalWidgetType eCExternalWidgetType4 = new ECExternalWidgetType("ECOMMERCE_POP_CARD", 3, 101);
            ECOMMERCE_POP_CARD = eCExternalWidgetType4;
            ECExternalWidgetType[] eCExternalWidgetTypeArr = {eCExternalWidgetType, eCExternalWidgetType2, eCExternalWidgetType3, eCExternalWidgetType4};
            $VALUES = eCExternalWidgetTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eCExternalWidgetTypeArr);
        }

        public static ECExternalWidgetType valueOf(String str) {
            return (ECExternalWidgetType) Enum.valueOf(ECExternalWidgetType.class, str);
        }

        public ECExternalWidgetType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}

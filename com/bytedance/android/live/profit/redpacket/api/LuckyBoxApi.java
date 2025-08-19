package com.bytedance.android.live.profit.redpacket.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class LuckyBoxApi {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ReceiveReqType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReceiveReqType[] $VALUES;
        public static final ReceiveReqType REQ_TYPE_BACKUP;
        public static final ReceiveReqType REQ_TYPE_EXPAND_AWARD;
        public static final ReceiveReqType REQ_TYPE_NORMAL;
        public static final ReceiveReqType REQ_TYPE_RECEIVE_UNKNOWN;
        public final int value;

        public static EnumEntries<ReceiveReqType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static ReceiveReqType[] values() {
            return (ReceiveReqType[]) $VALUES.clone();
        }

        static {
            ReceiveReqType receiveReqType = new ReceiveReqType("REQ_TYPE_RECEIVE_UNKNOWN", 0, 0);
            REQ_TYPE_RECEIVE_UNKNOWN = receiveReqType;
            ReceiveReqType receiveReqType2 = new ReceiveReqType("REQ_TYPE_NORMAL", 1, 1);
            REQ_TYPE_NORMAL = receiveReqType2;
            ReceiveReqType receiveReqType3 = new ReceiveReqType("REQ_TYPE_EXPAND_AWARD", 2, 2);
            REQ_TYPE_EXPAND_AWARD = receiveReqType3;
            ReceiveReqType receiveReqType4 = new ReceiveReqType("REQ_TYPE_BACKUP", 3, 3);
            REQ_TYPE_BACKUP = receiveReqType4;
            ReceiveReqType[] receiveReqTypeArr = {receiveReqType, receiveReqType2, receiveReqType3, receiveReqType4};
            $VALUES = receiveReqTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(receiveReqTypeArr);
        }

        public static ReceiveReqType valueOf(String str) {
            return (ReceiveReqType) Enum.valueOf(ReceiveReqType.class, str);
        }

        public ReceiveReqType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}

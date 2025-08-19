package com.bytedance.android.live.ktv.common.music.control;

import X.InterfaceC652430Pbi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes8.dex */
public interface IMusicControlNode {
    void LIZ();

    void LIZIZ(InterfaceC652430Pbi interfaceC652430Pbi);

    OperationType getType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OperationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OperationType[] $VALUES;
        public static final OperationType ADD_MUSIC;
        public static final OperationType CUT_MUSIC;
        public static final OperationType PAUSE_MUSIC;

        public static EnumEntries<OperationType> getEntries() {
            return $ENTRIES;
        }

        public static OperationType[] values() {
            return (OperationType[]) $VALUES.clone();
        }

        static {
            OperationType operationType = new OperationType("ADD_MUSIC", 0);
            ADD_MUSIC = operationType;
            OperationType operationType2 = new OperationType("CUT_MUSIC", 1);
            CUT_MUSIC = operationType2;
            OperationType operationType3 = new OperationType("PAUSE_MUSIC", 2);
            PAUSE_MUSIC = operationType3;
            OperationType[] operationTypeArr = {operationType, operationType2, operationType3};
            $VALUES = operationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(operationTypeArr);
        }

        public static OperationType valueOf(String str) {
            return (OperationType) Enum.valueOf(OperationType.class, str);
        }

        public OperationType(String str, int i) {
        }
    }
}

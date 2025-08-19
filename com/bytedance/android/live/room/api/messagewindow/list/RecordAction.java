package com.bytedance.android.live.room.api.messagewindow.list;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class RecordAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordAction[] $VALUES;
    public static final RecordAction ClearAllRecords;
    public static final RecordAction LogRecords;
    public static final RecordAction OfferPendingRecord;
    public static final RecordAction OfferShowingRecord;
    public static final RecordAction OfferTemporaryRecord;
    public static final RecordAction OfferWaitingRecords;
    public static final RecordAction PeekPendingRecord;
    public static final RecordAction PollWaitingRecord;
    public static final RecordAction RemoveFromRecords;
    public static final RecordAction RemovePendingRecord;
    public static final RecordAction RemoveShowingRecord;
    public static final RecordAction RemoveTemporaryRecord;
    public static final RecordAction RemoveWaitingRecord;

    public static EnumEntries<RecordAction> getEntries() {
        return $ENTRIES;
    }

    public static RecordAction[] values() {
        return (RecordAction[]) $VALUES.clone();
    }

    static {
        RecordAction recordAction = new RecordAction("OfferShowingRecord", 0);
        OfferShowingRecord = recordAction;
        RecordAction recordAction2 = new RecordAction("RemoveShowingRecord", 1);
        RemoveShowingRecord = recordAction2;
        RecordAction recordAction3 = new RecordAction("OfferPendingRecord", 2);
        OfferPendingRecord = recordAction3;
        RecordAction recordAction4 = new RecordAction("PeekPendingRecord", 3);
        PeekPendingRecord = recordAction4;
        RecordAction recordAction5 = new RecordAction("RemovePendingRecord", 4);
        RemovePendingRecord = recordAction5;
        RecordAction recordAction6 = new RecordAction("RemoveFromRecords", 5);
        RemoveFromRecords = recordAction6;
        RecordAction recordAction7 = new RecordAction("PollWaitingRecord", 6);
        PollWaitingRecord = recordAction7;
        RecordAction recordAction8 = new RecordAction("OfferWaitingRecords", 7);
        OfferWaitingRecords = recordAction8;
        RecordAction recordAction9 = new RecordAction("RemoveWaitingRecord", 8);
        RemoveWaitingRecord = recordAction9;
        RecordAction recordAction10 = new RecordAction("OfferTemporaryRecord", 9);
        OfferTemporaryRecord = recordAction10;
        RecordAction recordAction11 = new RecordAction("RemoveTemporaryRecord", 10);
        RemoveTemporaryRecord = recordAction11;
        RecordAction recordAction12 = new RecordAction("ClearAllRecords", 11);
        ClearAllRecords = recordAction12;
        RecordAction recordAction13 = new RecordAction("LogRecords", 12);
        LogRecords = recordAction13;
        RecordAction[] recordActionArr = {recordAction, recordAction2, recordAction3, recordAction4, recordAction5, recordAction6, recordAction7, recordAction8, recordAction9, recordAction10, recordAction11, recordAction12, recordAction13};
        $VALUES = recordActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordActionArr);
    }

    public static RecordAction valueOf(String str) {
        return (RecordAction) Enum.valueOf(RecordAction.class, str);
    }

    public RecordAction(String str, int i) {
    }
}

package com.bytedance.android.livesdk.arch.state.source;

import X.AbstractC1622330sD6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public final class TbRecordState {
    public static final /* synthetic */ int LIZJ = 0;
    public final AbstractC1622330sD6 LIZ;
    public final Action LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Action {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Action[] $VALUES;
        public static final Action OfferPendingRecord;
        public static final Action OfferShowingRecord;
        public static final Action OfferWaitingRecord;
        public static final Action RemovePendingRecord;
        public static final Action RemoveShowingRecord;
        public static final Action RemoveWaitingRecord;

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }

        public static Action[] values() {
            return (Action[]) $VALUES.clone();
        }

        static {
            Action action = new Action("OfferShowingRecord", 0);
            OfferShowingRecord = action;
            Action action2 = new Action("OfferPendingRecord", 1);
            OfferPendingRecord = action2;
            Action action3 = new Action("OfferWaitingRecord", 2);
            OfferWaitingRecord = action3;
            Action action4 = new Action("RemovePendingRecord", 3);
            RemovePendingRecord = action4;
            Action action5 = new Action("RemoveShowingRecord", 4);
            RemoveShowingRecord = action5;
            Action action6 = new Action("RemoveWaitingRecord", 5);
            RemoveWaitingRecord = action6;
            Action[] actionArr = {action, action2, action3, action4, action5, action6};
            $VALUES = actionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionArr);
        }

        public static Action valueOf(String str) {
            return (Action) Enum.valueOf(Action.class, str);
        }

        public Action(String str, int i) {
        }
    }

    public TbRecordState(AbstractC1622330sD6 abstractC1622330sD6, Action action) {
        this.LIZ = abstractC1622330sD6;
        this.LIZIZ = action;
    }
}

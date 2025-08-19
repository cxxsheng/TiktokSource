package com.bytedance.android.live.profit.lottery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes33.dex */
public final class LotteryApi {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class QueryFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ QueryFrom[] $VALUES;
        public static final QueryFrom ClientEnterRoom;
        public static final QueryFrom ClientPoll;
        public static final QueryFrom Undefined;
        public static final QueryFrom WebResultPage;
        public final long value;

        public static EnumEntries<QueryFrom> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static QueryFrom[] values() {
            return (QueryFrom[]) $VALUES.clone();
        }

        static {
            QueryFrom queryFrom = new QueryFrom("Undefined", 0, 0L);
            Undefined = queryFrom;
            QueryFrom queryFrom2 = new QueryFrom("ClientEnterRoom", 1, 1L);
            ClientEnterRoom = queryFrom2;
            QueryFrom queryFrom3 = new QueryFrom("WebResultPage", 2, 2L);
            WebResultPage = queryFrom3;
            QueryFrom queryFrom4 = new QueryFrom("ClientPoll", 3, 3L);
            ClientPoll = queryFrom4;
            QueryFrom[] queryFromArr = {queryFrom, queryFrom2, queryFrom3, queryFrom4};
            $VALUES = queryFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(queryFromArr);
        }

        public static QueryFrom valueOf(String str) {
            return (QueryFrom) Enum.valueOf(QueryFrom.class, str);
        }

        public QueryFrom(String str, int i, long j) {
            this.value = j;
        }
    }
}

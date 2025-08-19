package com.bytedance.android.gamecp.business.monitorlink;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class Attribution {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EVENT {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EVENT[] $VALUES;
        public static final EVENT CLICK;
        public static final EVENT SHOW;
        public static final EVENT UNKNOW;
        public final int type;

        public static EnumEntries<EVENT> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static EVENT[] values() {
            return (EVENT[]) $VALUES.clone();
        }

        static {
            EVENT event = new EVENT("UNKNOW", 0, 0);
            UNKNOW = event;
            EVENT event2 = new EVENT("SHOW", 1, 1);
            SHOW = event2;
            EVENT event3 = new EVENT("CLICK", 2, 2);
            CLICK = event3;
            EVENT[] eventArr = {event, event2, event3};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static EVENT valueOf(String str) {
            return (EVENT) Enum.valueOf(EVENT.class, str);
        }

        public EVENT(String str, int i, int i2) {
            this.type = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FROM {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FROM[] $VALUES;
        public static final FROM BOOK;
        public static final FROM CANCEL_BOOK;
        public static final FROM CARD_GAME_ICON;
        public static final FROM DOWNLOAD;
        public static final FROM LIVE_CELL_CARD;
        public static final FROM MESSAGE_REACH_DOWNLOAD;
        public static final FROM PLAY_VALID;
        public static final FROM PROMOTE_ICON;
        public static final FROM UNKNOW;
        public static final FROM UPDATE;
        public static final FROM WIFI_AUTO_DOWNLOAD;
        public final int type;

        public static EnumEntries<FROM> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static FROM[] values() {
            return (FROM[]) $VALUES.clone();
        }

        static {
            FROM from = new FROM("UNKNOW", 0, 0);
            UNKNOW = from;
            FROM from2 = new FROM("PROMOTE_ICON", 1, 1);
            PROMOTE_ICON = from2;
            FROM from3 = new FROM("DOWNLOAD", 2, 2);
            DOWNLOAD = from3;
            FROM from4 = new FROM("BOOK", 3, 3);
            BOOK = from4;
            FROM from5 = new FROM("CARD_GAME_ICON", 4, 4);
            CARD_GAME_ICON = from5;
            FROM from6 = new FROM("LIVE_CELL_CARD", 5, 5);
            LIVE_CELL_CARD = from6;
            FROM from7 = new FROM("CANCEL_BOOK", 6, 6);
            CANCEL_BOOK = from7;
            FROM from8 = new FROM("PLAY_VALID", 7, 7);
            PLAY_VALID = from8;
            FROM from9 = new FROM("UPDATE", 8, 8);
            UPDATE = from9;
            FROM from10 = new FROM("WIFI_AUTO_DOWNLOAD", 9, 9);
            WIFI_AUTO_DOWNLOAD = from10;
            FROM from11 = new FROM("MESSAGE_REACH_DOWNLOAD", 10, 10);
            MESSAGE_REACH_DOWNLOAD = from11;
            FROM[] fromArr = {from, from2, from3, from4, from5, from6, from7, from8, from9, from10, from11};
            $VALUES = fromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fromArr);
        }

        public static FROM valueOf(String str) {
            return (FROM) Enum.valueOf(FROM.class, str);
        }

        public FROM(String str, int i, int i2) {
            this.type = i2;
        }
    }
}

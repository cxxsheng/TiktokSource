package com.bytedance.android.format.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveEvent$FormatCommonEvent {
    public final CODE LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CODE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CODE[] $VALUES;
        public static final CODE EXIT_BY_CALL;
        public static final CODE EXIT_BY_CLOSE;
        public static final CODE EXIT_BY_DELETE_PLAY_SUCCESS;
        public static final CODE EXIT_BY_PUBLISH_SUCCESS;
        public static final CODE EXIT_BY_SWIPE;
        public static final CODE EXIT_BY_TIME_OUT;
        public static final CODE JOIN_RTC_FAIL;
        public static final CODE RESUME_ERROR;
        public static final CODE RTC_DISCONNECT;
        public static final CODE RTC_ERROR;
        public static final CODE RTC_ERROR_RETRY;
        public static final CODE RTC_SERVERJOIN;
        public static final CODE SWITCH_STREAM;

        public static EnumEntries<CODE> getEntries() {
            return $ENTRIES;
        }

        public static CODE[] values() {
            return (CODE[]) $VALUES.clone();
        }

        static {
            CODE code = new CODE("EXIT_BY_SWIPE", 0);
            EXIT_BY_SWIPE = code;
            CODE code2 = new CODE("EXIT_BY_CLOSE", 1);
            EXIT_BY_CLOSE = code2;
            CODE code3 = new CODE("EXIT_BY_CALL", 2);
            EXIT_BY_CALL = code3;
            CODE code4 = new CODE("EXIT_BY_PUBLISH_SUCCESS", 3);
            EXIT_BY_PUBLISH_SUCCESS = code4;
            CODE code5 = new CODE("EXIT_BY_DELETE_PLAY_SUCCESS", 4);
            EXIT_BY_DELETE_PLAY_SUCCESS = code5;
            CODE code6 = new CODE("EXIT_BY_TIME_OUT", 5);
            EXIT_BY_TIME_OUT = code6;
            CODE code7 = new CODE("JOIN_RTC_FAIL", 6);
            JOIN_RTC_FAIL = code7;
            CODE code8 = new CODE("RTC_ERROR", 7);
            RTC_ERROR = code8;
            CODE code9 = new CODE("RTC_DISCONNECT", 8);
            RTC_DISCONNECT = code9;
            CODE code10 = new CODE("RTC_SERVERJOIN", 9);
            RTC_SERVERJOIN = code10;
            CODE code11 = new CODE("RTC_ERROR_RETRY", 10);
            RTC_ERROR_RETRY = code11;
            CODE code12 = new CODE("RESUME_ERROR", 11);
            RESUME_ERROR = code12;
            CODE code13 = new CODE("SWITCH_STREAM", 12);
            SWITCH_STREAM = code13;
            CODE[] codeArr = {code, code2, code3, code4, code5, code6, code7, code8, code9, code10, code11, code12, code13};
            $VALUES = codeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(codeArr);
        }

        public static CODE valueOf(String str) {
            return (CODE) Enum.valueOf(CODE.class, str);
        }

        public CODE(String str, int i) {
        }
    }

    public FormatLiveEvent$FormatCommonEvent(CODE code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZ = code;
    }
}

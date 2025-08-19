package com.bytedance.android.live.profit.lottery;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class LotteryTraceMonitor {
    public static final LinkedHashMap<String, String> LIZ = new LinkedHashMap<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class EventName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventName[] $VALUES;
        public static final EventName lottery_action_change;
        public static final EventName lottery_anchor_draw_refresh;
        public static final EventName lottery_candidate_success_msg;
        public static final EventName lottery_countdown_time;
        public static final EventName lottery_draw_compensate_message;
        public static final EventName lottery_draw_compensate_request;
        public static final EventName lottery_draw_compensate_request_fail;
        public static final EventName lottery_draw_compensate_request_success;
        public static final EventName lottery_draw_compensate_start;
        public static final EventName lottery_draw_compensate_timeend;
        public static final EventName lottery_draw_finish;
        public static final EventName lottery_draw_finish_1;
        public static final EventName lottery_draw_finish_2;
        public static final EventName lottery_draw_finish_open_scheme;
        public static final EventName lottery_draw_open_cancel_last;
        public static final EventName lottery_draw_open_error_1;
        public static final EventName lottery_draw_open_error_2;
        public static final EventName lottery_draw_open_error_3;
        public static final EventName lottery_draw_open_schema;
        public static final EventName lottery_draw_open_schema_final;
        public static final EventName lottery_draw_result_msg;
        public static final EventName lottery_init_api;
        public static final EventName lottery_init_api_backend;
        public static final EventName lottery_init_api_fail;
        public static final EventName lottery_init_api_success;
        public static final EventName lottery_init_im;
        public static final EventName lottery_is_terminalState;
        public static final EventName lottery_local_participated;
        public static final EventName lottery_lottery_state_null;
        public static final EventName lottery_old_draw_interaction;
        public static final EventName lottery_old_draw_interaction_error;
        public static final EventName lottery_old_draw_interaction_success;
        public static final EventName lottery_start_draw;
        public static final EventName lottery_state_change;
        public static final EventName lottery_update_curcandidatestate;

        public static EnumEntries<EventName> getEntries() {
            return $ENTRIES;
        }

        public static EventName[] values() {
            return (EventName[]) $VALUES.clone();
        }

        static {
            EventName eventName = new EventName("lottery_init_im", 0);
            lottery_init_im = eventName;
            EventName eventName2 = new EventName("lottery_init_api", 1);
            lottery_init_api = eventName2;
            EventName eventName3 = new EventName("lottery_init_api_success", 2);
            lottery_init_api_success = eventName3;
            EventName eventName4 = new EventName("lottery_init_api_fail", 3);
            lottery_init_api_fail = eventName4;
            EventName eventName5 = new EventName("lottery_init_api_backend", 4);
            lottery_init_api_backend = eventName5;
            EventName eventName6 = new EventName("lottery_action_change", 5);
            lottery_action_change = eventName6;
            EventName eventName7 = new EventName("lottery_state_change", 6);
            lottery_state_change = eventName7;
            EventName eventName8 = new EventName("lottery_countdown_time", 7);
            lottery_countdown_time = eventName8;
            EventName eventName9 = new EventName("lottery_start_draw", 8);
            lottery_start_draw = eventName9;
            EventName eventName10 = new EventName("lottery_old_draw_interaction", 9);
            lottery_old_draw_interaction = eventName10;
            EventName eventName11 = new EventName("lottery_old_draw_interaction_success", 10);
            lottery_old_draw_interaction_success = eventName11;
            EventName eventName12 = new EventName("lottery_draw_compensate_start", 11);
            lottery_draw_compensate_start = eventName12;
            EventName eventName13 = new EventName("lottery_draw_compensate_timeend", 12);
            lottery_draw_compensate_timeend = eventName13;
            EventName eventName14 = new EventName("lottery_draw_compensate_request", 13);
            lottery_draw_compensate_request = eventName14;
            EventName eventName15 = new EventName("lottery_draw_compensate_message", 14);
            lottery_draw_compensate_message = eventName15;
            EventName eventName16 = new EventName("lottery_update_curcandidatestate", 15);
            lottery_update_curcandidatestate = eventName16;
            EventName eventName17 = new EventName("lottery_draw_compensate_request_success", 16);
            lottery_draw_compensate_request_success = eventName17;
            EventName eventName18 = new EventName("lottery_draw_compensate_request_fail", 17);
            lottery_draw_compensate_request_fail = eventName18;
            EventName eventName19 = new EventName("lottery_anchor_draw_refresh", 18);
            lottery_anchor_draw_refresh = eventName19;
            EventName eventName20 = new EventName("lottery_draw_finish", 19);
            lottery_draw_finish = eventName20;
            EventName eventName21 = new EventName("lottery_local_participated", 20);
            lottery_local_participated = eventName21;
            EventName eventName22 = new EventName("lottery_draw_finish_open_scheme", 21);
            lottery_draw_finish_open_scheme = eventName22;
            EventName eventName23 = new EventName("lottery_draw_finish_1", 22);
            lottery_draw_finish_1 = eventName23;
            EventName eventName24 = new EventName("lottery_draw_finish_2", 23);
            lottery_draw_finish_2 = eventName24;
            EventName eventName25 = new EventName("lottery_is_terminalState", 24);
            lottery_is_terminalState = eventName25;
            EventName eventName26 = new EventName("lottery_lottery_state_null", 25);
            lottery_lottery_state_null = eventName26;
            EventName eventName27 = new EventName("lottery_draw_open_schema", 26);
            lottery_draw_open_schema = eventName27;
            EventName eventName28 = new EventName("lottery_draw_open_cancel_last", 27);
            lottery_draw_open_cancel_last = eventName28;
            EventName eventName29 = new EventName("lottery_old_draw_interaction_error", 28);
            lottery_old_draw_interaction_error = eventName29;
            EventName eventName30 = new EventName("lottery_draw_open_error_1", 29);
            lottery_draw_open_error_1 = eventName30;
            EventName eventName31 = new EventName("lottery_draw_open_error_2", 30);
            lottery_draw_open_error_2 = eventName31;
            EventName eventName32 = new EventName("lottery_draw_open_error_3", 31);
            lottery_draw_open_error_3 = eventName32;
            EventName eventName33 = new EventName("lottery_draw_open_schema_final", 32);
            lottery_draw_open_schema_final = eventName33;
            EventName eventName34 = new EventName("lottery_candidate_success_msg", 33);
            lottery_candidate_success_msg = eventName34;
            EventName eventName35 = new EventName("lottery_draw_result_msg", 34);
            lottery_draw_result_msg = eventName35;
            EventName[] eventNameArr = {eventName, eventName2, eventName3, eventName4, eventName5, eventName6, eventName7, eventName8, eventName9, eventName10, eventName11, eventName12, eventName13, eventName14, eventName15, eventName16, eventName17, eventName18, eventName19, eventName20, eventName21, eventName22, eventName23, eventName24, eventName25, eventName26, eventName27, eventName28, eventName29, eventName30, eventName31, eventName32, eventName33, eventName34, eventName35};
            $VALUES = eventNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
        }

        public static EventName valueOf(String str) {
            return (EventName) Enum.valueOf(EventName.class, str);
        }

        public EventName(String str, int i) {
        }
    }

    public static void LIZ(EventName eventName, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap<String, String> linkedHashMap = LIZ;
        if (linkedHashMap != null) {
            String strName = eventName.name();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            linkedHashMap.put(strName, str2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key = ");
        sb.append(eventName.name());
        sb.append(" ___ value = ");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String eventName, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap<String, String> linkedHashMap = LIZ;
        if (linkedHashMap != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(eventName);
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            linkedHashMap.put(strRelease, str2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key = ");
        sb2.append(eventName);
        sb2.append(System.currentTimeMillis());
        sb2.append(" ___ value = ");
        if (str == null) {
            str = "";
        }
        sb2.append(str);
        StringBuilderCache.release(sb2);
    }

    public static void LIZJ(JSONObject jSONObject, String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!jSONObject.has(key)) {
                jSONObject.put(key, value);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.lot1.lot7", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LotteryTraceMonitor", e);
        }
    }
}

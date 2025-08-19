package com.bytedance.android.livesdk.dynamicstrategy.api.utils;

import X.C944720aaB;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class DynamicStrategyMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event CloudFactorFetchAll;
        public static final Event CloudFactorFetchError;
        public static final Event StrategyCheckError;
        public static final Event StrategyContextInitContext;
        public static final Event StrategyExecuteCost;
        public static final Event StrategyExecuteError;
        public static final Event StrategyFetchAll;
        public static final Event StrategyFetchError;
        public final LiveTracingMonitor.EventModule eventModule;
        public final String eventName;
        public final boolean extraALog;
        public final boolean reportInLocalTest;

        public Event() {
            throw null;
        }

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final LiveTracingMonitor.EventModule getEventModule() {
            return this.eventModule;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final boolean getExtraALog() {
            return this.extraALog;
        }

        public final boolean getReportInLocalTest() {
            return this.reportInLocalTest;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.DYNAMIC_STRATEGY;
            Event event = new Event("StrategyFetchAll", 0, "ttlive_dynamic_strategy_fetch_all", eventModule, false, false, 8, null);
            StrategyFetchAll = event;
            Event event2 = new Event("StrategyFetchError", 1, "ttlive_dynamic_strategy_fetch_error", eventModule, true, false, 8, null);
            StrategyFetchError = event2;
            Event event3 = new Event("StrategyCheckError", 2, "ttlive_dynamic_strategy_check_error", eventModule, true, false, 8, null);
            StrategyCheckError = event3;
            Event event4 = new Event("StrategyExecuteError", 3, "ttlive_dynamic_strategy_execute_error", eventModule, true, false, 8, null);
            StrategyExecuteError = event4;
            Event event5 = new Event("StrategyContextInitContext", 4, "ttlive_dynamic_strategy_context_init_cost", eventModule, true, false, 8, null);
            StrategyContextInitContext = event5;
            Event event6 = new Event("StrategyExecuteCost", 5, "ttlive_dynamic_strategy_execute_cost", eventModule, true, false, 8, null);
            StrategyExecuteCost = event6;
            Event event7 = new Event("CloudFactorFetchAll", 6, "ttlive_dynamic_strategy_cloud_factor_fetch_all", eventModule, false, false, 8, null);
            CloudFactorFetchAll = event7;
            Event event8 = new Event("CloudFactorFetchError", 7, "ttlive_dynamic_strategy_cloud_factor_fetch_error", eventModule, true, false, 8, null);
            CloudFactorFetchError = event8;
            Event[] eventArr = {event, event2, event3, event4, event5, event6, event7, event8};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, LiveTracingMonitor.EventModule eventModule, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            z = (i2 & 4) != 0 ? true : z;
            z2 = (i2 & 8) != 0 ? true : z2;
            this.eventName = str2;
            this.eventModule = eventModule;
            this.extraALog = z;
            this.reportInLocalTest = z2;
        }
    }

    public static C944720aaB LIZ(Event event) {
        C944720aaB c944720aaB = new C944720aaB(event.getEventName(), event.getEventModule());
        c944720aaB.LJFF = event.getExtraALog();
        c944720aaB.LJI = event.getReportInLocalTest();
        return c944720aaB;
    }

    public static void LIZJ(int i, String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestScene", i);
        jSONObject.put("is_success", true);
        C944720aaB c944720aaBLIZ = LIZ(Event.CloudFactorFetchAll);
        c944720aaBLIZ.LIZIZ(jSONObject);
        c944720aaBLIZ.LJIIIIZZ(Integer.valueOf(i), "requestScene");
        c944720aaBLIZ.LJIIIIZZ(version, "version");
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static void LIZLLL(String strategyName, String strategyType, String executeInfo, String errorInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        Intrinsics.checkNotNullParameter(executeInfo, "executeInfo");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", strategyName);
        jSONObject.put("type", strategyType);
        C944720aaB c944720aaBLIZ = LIZ(Event.StrategyExecuteError);
        c944720aaBLIZ.LIZIZ(jSONObject);
        c944720aaBLIZ.LJIIIIZZ(strategyName, "name");
        c944720aaBLIZ.LJIIIIZZ(strategyType, "type");
        c944720aaBLIZ.LJIIIIZZ(errorInfo, "error_info");
        c944720aaBLIZ.LIZ().LIZ();
    }

    public static void LIZIZ(int i, int i2, String version, String errorInfo) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        C944720aaB c944720aaBLIZ = LIZ(Event.CloudFactorFetchError);
        c944720aaBLIZ.LJIIIIZZ(Integer.valueOf(i), "requestScene");
        c944720aaBLIZ.LJIIIIZZ(version, "version");
        c944720aaBLIZ.LJIIIIZZ(Integer.valueOf(i2), "errorCode");
        c944720aaBLIZ.LJIIIIZZ(errorInfo, "errorInfo");
        c944720aaBLIZ.LIZ().LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestScene", i);
        jSONObject.put("is_success", false);
        jSONObject.put("errorCode", i2);
        C944720aaB c944720aaBLIZ2 = LIZ(Event.CloudFactorFetchAll);
        c944720aaBLIZ2.LIZIZ(jSONObject);
        c944720aaBLIZ2.LJIIIIZZ(Integer.valueOf(i), "requestScene");
        c944720aaBLIZ2.LJIIIIZZ(version, "version");
        c944720aaBLIZ2.LIZ().LIZ();
    }

    public static void LJ(int i, int i2, String version, String errorInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        C944720aaB c944720aaBLIZ = LIZ(Event.StrategyFetchError);
        c944720aaBLIZ.LJIIIIZZ(Integer.valueOf(i), "requestScene");
        c944720aaBLIZ.LJIIIIZZ(version, "version");
        c944720aaBLIZ.LJIIIIZZ(Integer.valueOf(i2), "errorCode");
        c944720aaBLIZ.LJIIIIZZ(errorInfo, "errorInfo");
        c944720aaBLIZ.LIZ().LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestScene", i);
        jSONObject.put("is_success", false);
        jSONObject.put("errorCode", i2);
        C944720aaB c944720aaBLIZ2 = LIZ(Event.StrategyFetchAll);
        c944720aaBLIZ2.LIZIZ(jSONObject);
        c944720aaBLIZ2.LJIIIIZZ(Integer.valueOf(i), "requestScene");
        c944720aaBLIZ2.LJIIIIZZ(version, "version");
        c944720aaBLIZ2.LJIIIIZZ(Integer.valueOf(i2), "errorCode");
        c944720aaBLIZ2.LJIIIIZZ(errorInfo, "errorInfo");
        c944720aaBLIZ2.LIZ().LIZ();
    }
}

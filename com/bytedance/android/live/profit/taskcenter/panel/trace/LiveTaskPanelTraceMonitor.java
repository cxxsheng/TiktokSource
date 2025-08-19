package com.bytedance.android.live.profit.taskcenter.panel.trace;

import X.C1486800ogV;
import X.C1642840skB;
import X.C1642880skF;
import X.C1642890skG;
import X.C1642910skI;
import X.C17O1;
import X.C658270Pl8;
import X.C946760adT;
import X.C946800adX;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642850skC;
import com.bytedance.android.live.revenue.platform.trace.api.ProductId;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class LiveTaskPanelTraceMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class EventName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventName[] $VALUES;
        public static final EventName TTLIVE_TASK_PANEL_MANAGE;
        public final String eventName = "ttlive_task_panel_manage";

        public static EnumEntries<EventName> getEntries() {
            return $ENTRIES;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public static EventName[] values() {
            return (EventName[]) $VALUES.clone();
        }

        static {
            EventName eventName = new EventName();
            TTLIVE_TASK_PANEL_MANAGE = eventName;
            EventName[] eventNameArr = {eventName};
            $VALUES = eventNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
        }

        public static EventName valueOf(String str) {
            return (EventName) Enum.valueOf(EventName.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class Step {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Step[] $VALUES;
        public static final Step CHECK_FREQUENCY_DAILY;
        public static final Step CHECK_FREQUENCY_LIFETIME;
        public static final Step CREATE_PANEL_INFO;
        public static final Step HANDLE_POPUP_SCHEMA;
        public static final Step HYBRID_DISMISS;
        public static final Step OBSERVE_PANEL_STATE;
        public static final Step PANEL_SHOW_HYBRID_FAIL;
        public static final Step PANEL_SHOW_HYBRID_SUCCESS;
        public static final Step TASK_PANEL_MANAGER_RESET;
        public final String step;

        public static EnumEntries<Step> getEntries() {
            return $ENTRIES;
        }

        public final String getStep() {
            return this.step;
        }

        public static Step[] values() {
            return (Step[]) $VALUES.clone();
        }

        static {
            Step step = new Step("HANDLE_POPUP_SCHEMA", 0, "handle_popup_schema");
            HANDLE_POPUP_SCHEMA = step;
            Step step2 = new Step("CHECK_FREQUENCY_DAILY", 1, "check_frequency_daily");
            CHECK_FREQUENCY_DAILY = step2;
            Step step3 = new Step("CHECK_FREQUENCY_LIFETIME", 2, "check_frequency_lifetime");
            CHECK_FREQUENCY_LIFETIME = step3;
            Step step4 = new Step("CREATE_PANEL_INFO", 3, "create_panel_info");
            CREATE_PANEL_INFO = step4;
            Step step5 = new Step("OBSERVE_PANEL_STATE", 4, "observe_panel_state");
            OBSERVE_PANEL_STATE = step5;
            Step step6 = new Step("PANEL_SHOW_HYBRID_SUCCESS", 5, "panel_show_hybrid_success");
            PANEL_SHOW_HYBRID_SUCCESS = step6;
            Step step7 = new Step("PANEL_SHOW_HYBRID_FAIL", 6, "panel_show_hybrid_fail");
            PANEL_SHOW_HYBRID_FAIL = step7;
            Step step8 = new Step("TASK_PANEL_MANAGER_RESET", 7, "task_panel_manager_reset");
            TASK_PANEL_MANAGER_RESET = step8;
            Step step9 = new Step("HYBRID_DISMISS", 8, "hybrid_dismiss");
            HYBRID_DISMISS = step9;
            Step[] stepArr = {step, step2, step3, step4, step5, step6, step7, step8, step9};
            $VALUES = stepArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stepArr);
        }

        public static Step valueOf(String str) {
            return (Step) Enum.valueOf(Step.class, str);
        }

        public Step(String str, int i, String str2) {
            this.step = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.json.JSONObject] */
    public static void LIZ(String eventName, String step, Map extra) throws JSONException {
        String ownerUserIdString;
        Map map;
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
        InterfaceC1486810ogW interfaceC1486810ogW = (InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        IRoom room = c17o1.getRoom();
        String str = "0";
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        linkedHashMap2.put("anchor_id", ownerUserIdString);
        linkedHashMap2.put("user_id", interfaceC1486810ogW.getCurrentUserId());
        IRoom room2 = c17o1.getRoom();
        if (room2 != null && (string = Long.valueOf(room2.getId()).toString()) != null) {
            str = string;
        }
        linkedHashMap2.put("room_id", str);
        linkedHashMap2.putAll(linkedHashMap);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("consume_time", Long.valueOf(C946800adX.LIZIZ()));
        Object obj = linkedHashMap3.get("to_user_id");
        if (obj != null) {
            linkedHashMap4.put("to_user_id", obj);
        }
        C1642890skG c1642890skG = new C1642890skG(eventName, step, linkedHashMap2, linkedHashMap4);
        C1642910skI c1642910skI = new C1642910skI(c1642890skG.LIZ, "task_center");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject2, jSONObject3, jSONObject);
        C1642910skI c1642910skI2 = c1642840skB.LIZ;
        String str2 = c1642890skG.LIZJ.get("anchor_id");
        if (str2 != null) {
            c1642910skI2.LIZ(str2);
        }
        String str3 = c1642890skG.LIZJ.get("user_id");
        if (str3 != null) {
            c1642910skI2.LJI(str3);
        }
        String str4 = c1642890skG.LIZJ.get("room_id");
        if (str4 != null) {
            c1642910skI2.LIZLLL(str4);
        }
        String str5 = c1642890skG.LIZJ.get("trace_id");
        if (str5 != null) {
            c1642910skI2.LJFF(str5);
        }
        String str6 = c1642890skG.LIZJ.get("log_id");
        if (str6 != null) {
            c1642910skI2.LIZIZ(str6);
        }
        Map<String, Object> index = c1642890skG.LIZLLL;
        c1642910skI2.getClass();
        Intrinsics.checkNotNullParameter(index, "index");
        c1642910skI2.LIZ.LJIIJJI = index;
        c1642910skI2.LIZJ(ProductId.TASK_CENTER);
        c1642910skI2.LJ(c1642890skG.LIZIZ);
        C1642880skF c1642880skF = new C1642880skF(c1642840skB.LIZLLL);
        for (Map.Entry entry : extra.entrySet()) {
            String str7 = (String) entry.getKey();
            Object value = entry.getValue();
            if ((value instanceof Map) && (map = (Map) value) != null) {
                value = new JSONObject();
                for (Map.Entry entry2 : map.entrySet()) {
                    C946760adT.LIZIZ(value, String.valueOf(entry2.getKey()), entry2.getValue());
                }
            }
            c1642880skF.LIZ(str7, value);
        }
        ((InterfaceC1642850skC) C1486800ogV.LIZ(InterfaceC1642850skC.class)).T0(c1642910skI.LIZ, jSONObject2, jSONObject3, jSONObject);
    }
}

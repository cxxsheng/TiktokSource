package com.bytedance.android.live.profit.redpacket.trace;

import X.C1486800ogV;
import X.C1642840skB;
import X.C1642880skF;
import X.C1642900skH;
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
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class RedPacketTraceMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class EventName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventName[] $VALUES;
        public static final EventName TTLIVE_LYNX_CARD_LOAD_ERROR;
        public static final EventName TTLIVE_PUBLISH_RED_PACKET;
        public static final EventName TTLIVE_RED_PACKET_CLICK;
        public final String eventName;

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
            EventName eventName = new EventName("TTLIVE_PUBLISH_RED_PACKET", 0, "ttlive_publish_red_packet");
            TTLIVE_PUBLISH_RED_PACKET = eventName;
            EventName eventName2 = new EventName("TTLIVE_LYNX_CARD_LOAD_ERROR", 1, "ttlive_lynx_card_load_error");
            TTLIVE_LYNX_CARD_LOAD_ERROR = eventName2;
            EventName eventName3 = new EventName("TTLIVE_RED_PACKET_CLICK", 2, "ttlive_red_packet_click");
            TTLIVE_RED_PACKET_CLICK = eventName3;
            EventName[] eventNameArr = {eventName, eventName2, eventName3};
            $VALUES = eventNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
        }

        public static EventName valueOf(String str) {
            return (EventName) Enum.valueOf(EventName.class, str);
        }

        public EventName(String str, int i, String str2) {
            this.eventName = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class Step {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Step[] $VALUES;
        public static final Step BOX_LIST_UPDATE;
        public static final Step IM_INSERT;
        public static final Step ON_FALL_BACK;
        public static final Step ON_INNER_FALLBACK;
        public static final Step ON_LOAD_FAIL;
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
            Step step = new Step("IM_INSERT", 0, "im_insert");
            IM_INSERT = step;
            Step step2 = new Step("BOX_LIST_UPDATE", 1, "box_list_update");
            BOX_LIST_UPDATE = step2;
            Step step3 = new Step("ON_INNER_FALLBACK", 2, "on_inner_fallback");
            ON_INNER_FALLBACK = step3;
            Step step4 = new Step("ON_LOAD_FAIL", 3, "on_load_fail");
            ON_LOAD_FAIL = step4;
            Step step5 = new Step("ON_FALL_BACK", 4, "on_fall_back");
            ON_FALL_BACK = step5;
            Step[] stepArr = {step, step2, step3, step4, step5};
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
    public static void LIZ(String eventName, String step, Map extra) {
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
        C1642900skH c1642900skH = new C1642900skH(eventName, step, linkedHashMap2, linkedHashMap4);
        C1642910skI c1642910skI = new C1642910skI(c1642900skH.LIZ, "red_packet");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject2, jSONObject3, jSONObject);
        C1642910skI c1642910skI2 = c1642840skB.LIZ;
        String str2 = c1642900skH.LIZJ.get("anchor_id");
        if (str2 != null) {
            c1642910skI2.LIZ(str2);
        }
        String str3 = c1642900skH.LIZJ.get("user_id");
        if (str3 != null) {
            c1642910skI2.LJI(str3);
        }
        String str4 = c1642900skH.LIZJ.get("room_id");
        if (str4 != null) {
            c1642910skI2.LIZLLL(str4);
        }
        String str5 = c1642900skH.LIZJ.get("trace_id");
        if (str5 != null) {
            c1642910skI2.LJFF(str5);
        }
        String str6 = c1642900skH.LIZJ.get("log_id");
        if (str6 != null) {
            c1642910skI2.LIZIZ(str6);
        }
        Map<String, Object> index = c1642900skH.LIZLLL;
        c1642910skI2.getClass();
        Intrinsics.checkNotNullParameter(index, "index");
        c1642910skI2.LIZ.LJIIJJI = index;
        c1642910skI2.LIZJ(ProductId.RED_PACKET);
        c1642910skI2.LJ(c1642900skH.LIZIZ);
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

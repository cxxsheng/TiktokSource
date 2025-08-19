package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.platform.trace.api.IDynamicHostTraceService_TraceMetaSerialImpl;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0skX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643060skX implements InterfaceC21095917aE<InterfaceC1643050skW> {
    public static final /* synthetic */ C1643060skX LIZ = new C1643060skX();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247917yk LJIIJJI;
    public static final C21247917yk LJIIL;
    public static final C21247817yj LJIILIIL;
    public static final boolean LJIILJJIL;

    @Override // X.InterfaceC21095917aE
    public final boolean LIZ() {
        return LJIILJJIL;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("event_name", 0, c260390A2g, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("business_type", 1, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("trace_id", 2, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("log_id", 3, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("product_id", 4, c260390A2g, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("step", 5, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("room_id", 6, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("anchor_id", 7, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("user_id", 8, c260390A2g, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("status_code", 9, C260330A2a.LIZJ, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("status_message", 10, c260390A2g, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("index", 11, new C1607300ror(c260390A2g, c260390A2g), null);
        LJIIL = c21247917yk12;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk4, c21247917yk3, c21247917yk10, c21247917yk8, c21247917yk9, c21247917yk2, c21247917yk5, c21247917yk, c21247917yk12, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IDynamicHostTraceService_TraceMetaSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.live.revenue.platform.trace.api.IDynamicHostTraceService.TraceMeta");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(IDynamicHostTraceService_TraceMetaSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        LJIILJJIL = true;
    }

    @Override // X.InterfaceC21095917aE
    public final boolean LIZIZ(KClass<?> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(InterfaceC1643050skW.class), type);
    }

    @Override // X.InterfaceC21095917aE
    public final JsonObject LIZJ(Object obj, C21095717aC context) {
        InterfaceC1643050skW obj2 = (InterfaceC1643050skW) obj;
        Intrinsics.checkNotNullParameter(obj2, "obj");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObject = new JsonObject();
        String eventName = obj2.getEventName();
        if (eventName != null) {
            jsonObject.addProperty("event_name", eventName);
        }
        String businessType = obj2.getBusinessType();
        if (businessType != null) {
            jsonObject.addProperty("business_type", businessType);
        }
        String traceId = obj2.getTraceId();
        if (traceId != null) {
            jsonObject.addProperty("trace_id", traceId);
        }
        String logId = obj2.getLogId();
        if (logId != null) {
            jsonObject.addProperty("log_id", logId);
        }
        String productId = obj2.getProductId();
        if (productId != null) {
            jsonObject.addProperty("product_id", productId);
        }
        String step = obj2.getStep();
        if (step != null) {
            jsonObject.addProperty("step", step);
        }
        String roomId = obj2.getRoomId();
        if (roomId != null) {
            jsonObject.addProperty("room_id", roomId);
        }
        String anchorId = obj2.getAnchorId();
        if (anchorId != null) {
            jsonObject.addProperty("anchor_id", anchorId);
        }
        String userId = obj2.getUserId();
        if (userId != null) {
            jsonObject.addProperty("user_id", userId);
        }
        jsonObject.addProperty("status_code", Integer.valueOf(obj2.getStatusCode()));
        String statusMessage = obj2.getStatusMessage();
        if (statusMessage != null) {
            jsonObject.addProperty("status_message", statusMessage);
        }
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, String> entry : obj2.getIndex().entrySet()) {
            jsonObject2.addProperty(entry.getKey(), entry.getValue());
        }
        jsonObject.add("index", jsonObject2);
        return jsonObject;
    }

    @Override // X.InterfaceC21095917aE
    public final void LJ(C1643250skq receiver, Object obj, C21095717aC context) {
        String str;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIILJJIL) {
            str = "handler declares protobuf encoding support but not implemented";
        } else {
            str = "handler does not support protobuf encoding";
        }
        throw new UnsupportedOperationException(str);
    }

    @Override // X.InterfaceC21095917aE
    public final Object LIZLLL(KClass type, JsonObject jsonObject, C21095717aC context) {
        JsonObject asJsonObject;
        String asString;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        String asString6;
        String asString7;
        String asString8;
        String asString9;
        String asString10;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1643050skW interfaceC1643050skW = (InterfaceC1643050skW) C21248617yr.LIZLLL(InterfaceC1643050skW.class);
        JsonElement jsonElement = jsonObject.get("event_name");
        if (jsonElement != null && (asString10 = jsonElement.getAsString()) != null) {
            interfaceC1643050skW.setEventName(asString10);
        }
        JsonElement jsonElement2 = jsonObject.get("business_type");
        if (jsonElement2 != null && (asString9 = jsonElement2.getAsString()) != null) {
            interfaceC1643050skW.setBusinessType(asString9);
        }
        JsonElement jsonElement3 = jsonObject.get("trace_id");
        if (jsonElement3 != null && (asString8 = jsonElement3.getAsString()) != null) {
            interfaceC1643050skW.setTraceId(asString8);
        }
        JsonElement jsonElement4 = jsonObject.get("log_id");
        if (jsonElement4 != null && (asString7 = jsonElement4.getAsString()) != null) {
            interfaceC1643050skW.setLogId(asString7);
        }
        JsonElement jsonElement5 = jsonObject.get("product_id");
        if (jsonElement5 != null && (asString6 = jsonElement5.getAsString()) != null) {
            interfaceC1643050skW.setProductId(asString6);
        }
        JsonElement jsonElement6 = jsonObject.get("step");
        if (jsonElement6 != null && (asString5 = jsonElement6.getAsString()) != null) {
            interfaceC1643050skW.setStep(asString5);
        }
        JsonElement jsonElement7 = jsonObject.get("room_id");
        if (jsonElement7 != null && (asString4 = jsonElement7.getAsString()) != null) {
            interfaceC1643050skW.setRoomId(asString4);
        }
        JsonElement jsonElement8 = jsonObject.get("anchor_id");
        if (jsonElement8 != null && (asString3 = jsonElement8.getAsString()) != null) {
            interfaceC1643050skW.setAnchorId(asString3);
        }
        JsonElement jsonElement9 = jsonObject.get("user_id");
        if (jsonElement9 != null && (asString2 = jsonElement9.getAsString()) != null) {
            interfaceC1643050skW.setUserId(asString2);
        }
        JsonElement jsonElement10 = jsonObject.get("status_code");
        if (jsonElement10 != null) {
            interfaceC1643050skW.setStatusCode(jsonElement10.getAsInt());
        }
        JsonElement jsonElement11 = jsonObject.get("status_message");
        if (jsonElement11 != null && (asString = jsonElement11.getAsString()) != null) {
            interfaceC1643050skW.setStatusMessage(asString);
        }
        JsonElement jsonElement12 = jsonObject.get("index");
        if (jsonElement12 != null && (asJsonObject = jsonElement12.getAsJsonObject()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> setKeySet = asJsonObject.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                JsonElement jsonElement13 = asJsonObject.get(str);
                Intrinsics.checkNotNull(jsonElement13);
                linkedHashMap.put(str, jsonElement13.getAsString());
            }
            interfaceC1643050skW.setIndex(linkedHashMap);
        }
        return interfaceC1643050skW;
    }
}

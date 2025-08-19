package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.portrait.api.config.EventWithPortraitsConfig;
import com.ss.android.portrait.api.config.EventWithPortraitsOneItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19929712rc {
    public static C19929712rc LJ;
    public static final C19929812rd LJFF = new C19929812rd();
    public boolean LIZ;
    public HashMap<String, List<String>> LIZIZ;
    public final HashSet<String> LIZJ = new HashSet<>();
    public HashMap<String, List<String>> LIZLLL;

    public final void LIZIZ() {
        EventWithPortraitsConfig eventWithPortraitsConfigLIZIZ;
        String asString;
        try {
            InterfaceC19929512ra interfaceC19929512raLIZ = C19932912s8.LIZ();
            if (interfaceC19929512raLIZ != null) {
                eventWithPortraitsConfigLIZIZ = interfaceC19929512raLIZ.LIZIZ();
            } else {
                eventWithPortraitsConfigLIZIZ = null;
            }
            if (eventWithPortraitsConfigLIZIZ != null && eventWithPortraitsConfigLIZIZ.getEnable()) {
                HashMap<String, List<String>> map = new HashMap<>();
                HashMap<String, List<String>> map2 = new HashMap<>();
                HashSet hashSet = new HashSet();
                JsonObject config = eventWithPortraitsConfigLIZIZ.getConfig();
                if (config != null) {
                    Iterator<Map.Entry<String, JsonElement>> it = config.entrySet().iterator();
                    while (it.hasNext()) {
                        JsonElement value = it.next().getValue();
                        if (!(value instanceof JsonArray)) {
                            value = null;
                        }
                        JsonArray jsonArray = (JsonArray) value;
                        if (jsonArray != null) {
                            Iterator<JsonElement> it2 = jsonArray.iterator();
                            while (it2.hasNext()) {
                                JsonElement next = it2.next();
                                if (!(next instanceof JsonObject)) {
                                    next = null;
                                }
                                JsonObject jsonObject = (JsonObject) next;
                                if (jsonObject != null) {
                                    JsonElement jsonElement = jsonObject.get("name");
                                    if (!(jsonElement instanceof JsonPrimitive)) {
                                        jsonElement = null;
                                    }
                                    JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
                                    if (jsonPrimitive != null) {
                                        asString = jsonPrimitive.getAsString();
                                    } else {
                                        asString = null;
                                    }
                                    JsonElement jsonElement2 = jsonObject.get("names");
                                    if (!(jsonElement2 instanceof JsonArray)) {
                                        jsonElement2 = null;
                                    }
                                    JsonArray jsonArray2 = (JsonArray) jsonElement2;
                                    JsonElement jsonElement3 = jsonObject.get("ad_names");
                                    if (!(jsonElement3 instanceof JsonArray)) {
                                        jsonElement3 = null;
                                    }
                                    JsonArray jsonArray3 = (JsonArray) jsonElement3;
                                    ArrayList arrayList = new ArrayList();
                                    JsonElement jsonElement4 = jsonObject.get("portraits");
                                    if (!(jsonElement4 instanceof JsonArray)) {
                                        jsonElement4 = null;
                                    }
                                    JsonArray jsonArray4 = (JsonArray) jsonElement4;
                                    if (jsonArray4 != null) {
                                        Iterator<JsonElement> it3 = jsonArray4.iterator();
                                        while (it3.hasNext()) {
                                            JsonElement next2 = it3.next();
                                            if (!(next2 instanceof JsonPrimitive)) {
                                                next2 = null;
                                            }
                                            JsonPrimitive jsonPrimitive2 = (JsonPrimitive) next2;
                                            if (jsonPrimitive2 != null) {
                                                arrayList.add(jsonPrimitive2.getAsString());
                                            }
                                        }
                                    }
                                    JsonElement jsonElement5 = jsonObject.get("video_portraits");
                                    if (!(jsonElement5 instanceof JsonArray)) {
                                        jsonElement5 = null;
                                    }
                                    JsonArray jsonArray5 = (JsonArray) jsonElement5;
                                    if (jsonArray5 != null) {
                                        Iterator<JsonElement> it4 = jsonArray5.iterator();
                                        while (it4.hasNext()) {
                                            JsonElement next3 = it4.next();
                                            if (!(next3 instanceof JsonPrimitive)) {
                                                next3 = null;
                                            }
                                            JsonPrimitive jsonPrimitive3 = (JsonPrimitive) next3;
                                            if (jsonPrimitive3 != null) {
                                                arrayList.add(jsonPrimitive3.getAsString());
                                                hashSet.add(jsonPrimitive3.getAsString());
                                            }
                                        }
                                    }
                                    LIZ(asString, arrayList, map);
                                    if (jsonArray2 != null) {
                                        Iterator<JsonElement> it5 = jsonArray2.iterator();
                                        while (it5.hasNext()) {
                                            JsonElement next4 = it5.next();
                                            if (!(next4 instanceof JsonPrimitive)) {
                                                next4 = null;
                                            }
                                            JsonPrimitive jsonPrimitive4 = (JsonPrimitive) next4;
                                            if (jsonPrimitive4 != null) {
                                                LIZ(jsonPrimitive4.getAsString(), arrayList, map);
                                            }
                                        }
                                    }
                                    if (jsonArray3 != null) {
                                        Iterator<JsonElement> it6 = jsonArray3.iterator();
                                        while (it6.hasNext()) {
                                            JsonElement next5 = it6.next();
                                            if (!(next5 instanceof JsonPrimitive)) {
                                                next5 = null;
                                            }
                                            JsonPrimitive jsonPrimitive5 = (JsonPrimitive) next5;
                                            if (jsonPrimitive5 != null) {
                                                LIZ(jsonPrimitive5.getAsString(), arrayList, map2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                List<EventWithPortraitsOneItem> events = eventWithPortraitsConfigLIZIZ.getEvents();
                if (events != null && !events.isEmpty()) {
                    for (EventWithPortraitsOneItem eventWithPortraitsOneItem : events) {
                        ArrayList arrayList2 = new ArrayList();
                        List<String> portraits = eventWithPortraitsOneItem.getPortraits();
                        if (portraits != null) {
                            Iterator<T> it7 = portraits.iterator();
                            while (it7.hasNext()) {
                                arrayList2.add((String) it7.next());
                            }
                        }
                        List<String> videoPortraits = eventWithPortraitsOneItem.getVideoPortraits();
                        if (videoPortraits != null) {
                            for (String str : videoPortraits) {
                                arrayList2.add(str);
                                hashSet.add(str);
                            }
                        }
                        LIZ(eventWithPortraitsOneItem.getName(), arrayList2, map);
                        List<String> names = eventWithPortraitsOneItem.getNames();
                        if (names != null) {
                            Iterator<String> it8 = names.iterator();
                            while (it8.hasNext()) {
                                LIZ(it8.next(), arrayList2, map);
                            }
                        }
                    }
                }
                if (!map.isEmpty()) {
                    this.LIZIZ = map;
                    this.LIZ = true;
                }
                if (!map2.isEmpty()) {
                    this.LIZLLL = map2;
                }
                if (!hashSet.isEmpty()) {
                    this.LIZJ.addAll(hashSet);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.por.api.ana1.EventWithPortraitsHelper", "checkAndInit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ(String str, List list, HashMap map) {
        if (str != null && !list.isEmpty()) {
            List list2 = (List) map.get(str);
            if (list2 != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!list2.contains(next)) {
                        list2.add(next);
                    }
                }
                return;
            }
            map.put(str, CollectionsKt___CollectionsKt.toMutableList((Collection) list));
        }
    }

    public String LIZJ(String event, String str, JSONObject jSONObject, HashMap map) throws JSONException {
        List<String> list;
        JSONObject jSONObjectPutOpt;
        Object objLIZIZ;
        Object objLIZIZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (map != null && (list = (List) map.get(event)) != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (String str2 : list) {
                if (this.LIZJ.contains(str2)) {
                    if (jSONObject != null) {
                        jSONObjectPutOpt = jSONObject;
                    } else {
                        jSONObjectPutOpt = new JSONObject().putOpt("item_id", str);
                    }
                    PortraitCenterService.LJIIJ.getClass();
                    C1760580vo5 c1760580vo5LJFF = C19929112rW.LIZ().LJFF(PortraitType.VIDEO, "default", str2, jSONObjectPutOpt);
                    if (c1760580vo5LJFF != null) {
                        if (c1760580vo5LJFF.LIZJ()) {
                            objLIZIZ = c1760580vo5LJFF.LIZ;
                        } else {
                            objLIZIZ = c1760580vo5LJFF.LIZIZ();
                        }
                        jSONObject2.putOpt(str2, objLIZIZ);
                    }
                } else {
                    PortraitCenterService.LJIIJ.getClass();
                    C1760580vo5 c1760580vo5LJFF2 = C19929112rW.LIZ().LJFF(PortraitType.USER, "default", str2, jSONObject);
                    if (c1760580vo5LJFF2 != null) {
                        if (c1760580vo5LJFF2.LIZJ()) {
                            objLIZIZ2 = c1760580vo5LJFF2.LIZ;
                        } else {
                            objLIZIZ2 = c1760580vo5LJFF2.LIZIZ();
                        }
                        jSONObject2.putOpt(str2, objLIZIZ2);
                    }
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        return null;
    }
}

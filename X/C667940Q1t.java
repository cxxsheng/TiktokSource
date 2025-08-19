package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.LayerIndex;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.PlayType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SeatUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.StageUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.TrackerUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.UpdateLayoutType;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667940Q1t {
    public static final Map<String, LayoutConfigModel> LJI(JsonObject jsonObject) {
        new LinkedHashMap();
        return ((C667950Q1u) GsonProtectorUtils.fromJson(C0E5W.LIZJ, (JsonElement) jsonObject, C667950Q1u.class)).LIZ();
    }

    public static final Map<Integer, List<Integer>> LJIIIIZZ(JsonObject jsonObject) {
        new LinkedHashMap();
        return ((C014O) GsonProtectorUtils.fromJson(C0E5W.LIZJ, (JsonElement) jsonObject, C014O.class)).LIZ();
    }

    public static final boolean LIZ(JsonObject jsonObject) {
        boolean asBoolean = false;
        if (jsonObject != null) {
            try {
                JsonObject asJsonObject = jsonObject.get(MiPushMessage.KEY_EXTRA).getAsJsonObject();
                if (asJsonObject.has("isOrderSingSetEnlarge")) {
                    asBoolean = asJsonObject.get("isOrderSingSetEnlarge").getAsBoolean();
                    return asBoolean;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "paisordsin4seenl", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return asBoolean;
    }

    public static final C409870FvS LJII(JsonObject jsonObject) {
        try {
            return new C409870FvS(jsonObject.get("x").getAsFloat(), jsonObject.get("y").getAsFloat());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patusea2off1exob", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("MultiLinkDynamicWidget", "parseToUpdateSeatOffsetExtraObject: " + jsonObject, e);
            return null;
        }
    }

    public static final C667070PzK LJFF(JsonObject jsonObject) {
        try {
            String asString = jsonObject.get("type").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = asString.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            UpdateLayoutType updateLayoutTypeValueOf = UpdateLayoutType.valueOf(upperCase);
            JsonElement jsonElement = jsonObject.get(MiPushMessage.KEY_EXTRA);
            if (jsonElement != null) {
                if (updateLayoutTypeValueOf == UpdateLayoutType.UPDATE) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    return new C667070PzK(updateLayoutTypeValueOf, asJsonObject.get("ui_layout").getAsInt(), asJsonObject.get("play_mode").getAsInt());
                }
                if (updateLayoutTypeValueOf == UpdateLayoutType.RESET) {
                    return new C667070PzK(updateLayoutTypeValueOf, 0, 0);
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patuconexob", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseToTrackerExtraObject: ");
            sb.append(jsonObject);
            ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb), e);
            return null;
        }
    }

    public static final List<C0Q36> LIZJ(JsonObject jsonObject) {
        Boolean boolValueOf;
        JsonArray asJsonArray;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extraInfo=");
        sb.append(jsonObject);
        sb.append(", hasSeatLocations=");
        JsonArray asJsonArray2 = null;
        if (jsonObject != null) {
            boolValueOf = Boolean.valueOf(jsonObject.has("seat_locations"));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", itemJsonArray=");
        if (jsonObject != null) {
            asJsonArray = jsonObject.getAsJsonArray("seat_locations");
        } else {
            asJsonArray = null;
        }
        sb.append(asJsonArray);
        C0Q35.LJI("parseToSeatLocationObject", StringBuilderCache.release(sb));
        if (jsonObject != null) {
            try {
                if (jsonObject.has("seat_locations")) {
                    asJsonArray2 = jsonObject.getAsJsonArray("seat_locations");
                }
                if (asJsonArray2 != null) {
                    Iterator<JsonElement> it = asJsonArray2.iterator();
                    while (it.hasNext()) {
                        C0Q36 c0q36 = (C0Q36) C0E5W.LIZJ.fromJson((JsonElement) it.next().getAsJsonObject(), C0Q36.class);
                        Intrinsics.checkNotNull(c0q36);
                        arrayList.add(c0q36);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patsea2loc1ob", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parseToSeatLocationObject: ");
                sb2.append(jsonObject);
                ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb2), e);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return arrayList;
    }

    public static final C319810CYu LJ(JsonObject jsonObject) {
        JsonArray asJsonArray;
        try {
            String asString = jsonObject.get("type").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = asString.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TrackerUpdateType trackerUpdateTypeValueOf = TrackerUpdateType.valueOf(upperCase);
            JsonElement jsonElement = jsonObject.get(MiPushMessage.KEY_EXTRA);
            if (jsonElement != null) {
                if (trackerUpdateTypeValueOf == TrackerUpdateType.ADD) {
                    Object objFromJson = new Gson().fromJson(jsonElement, new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.01jl
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    Map map = (Map) objFromJson;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseToTrackerExtraObject add: ");
                    sb.append(map);
                    ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
                    return new C319810CYu(trackerUpdateTypeValueOf, map, null);
                }
                if (trackerUpdateTypeValueOf == TrackerUpdateType.REMOVE) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    ArrayList arrayList = new ArrayList();
                    JsonElement jsonElement2 = asJsonObject.get("events");
                    if (jsonElement2 != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            String string = it.next().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            arrayList.add(string);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parseToTrackerExtraObject remove: ");
                    sb2.append(arrayList);
                    ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
                    return new C319810CYu(trackerUpdateTypeValueOf, null, arrayList);
                }
            }
            return new C319810CYu(trackerUpdateTypeValueOf, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "pattra7exob", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("parseToTrackerExtraObject: ");
            sb3.append(jsonObject);
            ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb3), e);
            return null;
        }
    }

    public static final C0Q22 LIZLLL(JsonObject jsonObject) {
        long asLong;
        boolean asBoolean;
        boolean asBoolean2;
        if (jsonObject != null) {
            try {
                String asString = jsonObject.get("type").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String upperCase = asString.toUpperCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                StageUpdateType stageUpdateTypeValueOf = StageUpdateType.valueOf(upperCase);
                String asString2 = jsonObject.get("item_id").getAsString();
                JsonElement jsonElement = jsonObject.get(MiPushMessage.KEY_EXTRA);
                if (jsonElement != null) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    String asString3 = asJsonObject.get("schema").getAsString();
                    String asString4 = asJsonObject.get("url").getAsString();
                    LayerIndex layerIndex = LayerIndex.values()[asJsonObject.get("layer").getAsInt()];
                    JsonObject asJsonObject2 = asJsonObject.get("frame").getAsJsonObject();
                    C0Q2T c0q2t = new C0Q2T(asJsonObject2.get("x").getAsInt(), asJsonObject2.get("y").getAsInt(), asJsonObject2.get("w").getAsInt(), asJsonObject2.get("h").getAsInt());
                    JsonElement jsonElement2 = asJsonObject.get("time");
                    if (jsonElement2 != null) {
                        asLong = jsonElement2.getAsLong();
                    } else {
                        asLong = 0;
                    }
                    JsonElement jsonElement3 = asJsonObject.get("use_schema");
                    if (jsonElement3 != null) {
                        asBoolean = jsonElement3.getAsBoolean();
                    } else {
                        asBoolean = false;
                    }
                    JsonElement jsonElement4 = asJsonObject.get("need_send_event");
                    if (jsonElement4 != null) {
                        asBoolean2 = jsonElement4.getAsBoolean();
                    } else {
                        asBoolean2 = false;
                    }
                    Intrinsics.checkNotNull(asString2);
                    Intrinsics.checkNotNull(asString3);
                    Intrinsics.checkNotNull(asString4);
                    return new C0Q22(stageUpdateTypeValueOf, asString2, asString3, asString4, layerIndex, c0q2t, asLong, asBoolean, asBoolean2);
                }
                Intrinsics.checkNotNull(asString2);
                return new C0Q22(stageUpdateTypeValueOf, asString2, "", "", LayerIndex.Biz, null, 0L, false, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patsta6exob", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseToStageExtraObject: ");
                sb.append(jsonObject);
                ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb), e);
            }
        }
        return null;
    }

    public static final C666850Pyy LIZIZ(JsonObject jsonObject, String bizId) {
        SeatUpdateType seatUpdateTypeValueOf;
        JsonArray asJsonArray;
        SeatItemId seatItemIdValueOf;
        String upperCase;
        PlayType playTypeValueOf;
        String asString;
        C665270PwQ c665270PwQ;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        if (jsonObject != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (!jsonObject.has("type")) {
                    seatUpdateTypeValueOf = SeatUpdateType.UNKNOWN;
                } else {
                    String asString2 = jsonObject.get("type").getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String upperCase2 = asString2.toUpperCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    seatUpdateTypeValueOf = SeatUpdateType.valueOf(upperCase2);
                }
                if (jsonObject.has("items")) {
                    asJsonArray = jsonObject.getAsJsonArray("items");
                } else {
                    asJsonArray = null;
                }
                if (seatUpdateTypeValueOf == SeatUpdateType.RESET) {
                    if (asJsonArray != null) {
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            String asString3 = it.next().getAsString();
                            C665270PwQ c665270PwQ2 = new C665270PwQ(SeatItemId.UNKNOWN, 0, "", -1);
                            Intrinsics.checkNotNull(asString3);
                            Locale ROOT2 = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                            String upperCase3 = asString3.toUpperCase(ROOT2);
                            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                            c665270PwQ2.LJFF(SeatItemId.valueOf(upperCase3));
                            arrayList.add(c665270PwQ2);
                        }
                    }
                } else if (asJsonArray != null) {
                    Iterator<JsonElement> it2 = asJsonArray.iterator();
                    while (it2.hasNext()) {
                        JsonObject asJsonObject = it2.next().getAsJsonObject();
                        if (asJsonObject.has("item_id")) {
                            String asString4 = asJsonObject.get("item_id").getAsString();
                            Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
                            Locale ROOT3 = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT3, "ROOT");
                            String upperCase4 = asString4.toUpperCase(ROOT3);
                            Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                            seatItemIdValueOf = SeatItemId.valueOf(upperCase4);
                        } else {
                            seatItemIdValueOf = SeatItemId.UNKNOWN;
                        }
                        switch (C664840Pvj.LIZ[seatItemIdValueOf.ordinal()]) {
                            case 1:
                                c665270PwQ = (C665270PwQ) C0E5W.LIZJ.fromJson((JsonElement) asJsonObject, C665350PwY.class);
                                break;
                            case 2:
                                c665270PwQ = (C665270PwQ) C0E5W.LIZJ.fromJson((JsonElement) asJsonObject, GiftIconElementInfo.class);
                                break;
                            case 3:
                                c665270PwQ = (C665270PwQ) C0E5W.LIZJ.fromJson((JsonElement) asJsonObject, C664890Pvo.class);
                                break;
                            case 4:
                                c665270PwQ = (C665270PwQ) C0E5W.LIZJ.fromJson((JsonElement) asJsonObject, C665360PwZ.class);
                                break;
                            case 5:
                                C665260PwP c665260PwP = (C665260PwP) C0E5W.LIZJ.fromJson((JsonElement) asJsonObject, C665260PwP.class);
                                JsonElement jsonElement = asJsonObject.get("play_type");
                                if (jsonElement != null && (asString = jsonElement.getAsString()) != null) {
                                    Locale ROOT4 = Locale.ROOT;
                                    Intrinsics.checkNotNullExpressionValue(ROOT4, "ROOT");
                                    upperCase = asString.toUpperCase(ROOT4);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                } else {
                                    upperCase = "";
                                }
                                if (upperCase.length() > 0) {
                                    playTypeValueOf = PlayType.valueOf(upperCase);
                                } else {
                                    playTypeValueOf = PlayType.UNKNOWN;
                                }
                                if (c665260PwP != null) {
                                    c665260PwP.LJIILJJIL(playTypeValueOf);
                                    c665270PwQ = c665260PwP;
                                    break;
                                }
                                break;
                            case 6:
                                ALogger.i("wentipaicha", String.valueOf(asJsonObject));
                                c665270PwQ = (C665270PwQ) C0E5W.LIZJ.fromJson((JsonElement) asJsonObject, C664810Pvg.class);
                                break;
                            default:
                                continue;
                        }
                        if (c665270PwQ != null) {
                            c665270PwQ.LJFF(seatItemIdValueOf);
                            arrayList.add(c665270PwQ);
                        }
                    }
                }
                return new C666850Pyy(bizId, seatUpdateTypeValueOf, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ut.dyn4", "patsea2exob", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseToSeatExtraObject: ");
                sb.append(jsonObject);
                ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb), e);
            }
        }
        return null;
    }
}

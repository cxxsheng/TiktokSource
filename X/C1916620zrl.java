package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.data.DitoConstantType;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.utils.DiffResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1916620zrl {
    public static final AbstractC1913480zmh LIZ;
    public static boolean LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    static {
        /*
            com.bytedance.ies.ugc.aweme.dito.Dito r0 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ
            X.0zl1 r1 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ()
            java.lang.Class<X.0zmh> r0 = X.AbstractC1913480zmh.class
            java.lang.Object r0 = r1.LIZ(r0)
            X.0zmh r0 = (X.AbstractC1913480zmh) r0
            X.C1916620zrl.LIZ = r0
            X.0zl1 r1 = com.bytedance.ies.ugc.aweme.dito.Dito.LIZ()
            java.lang.Class<X.0zi8> r0 = X.InterfaceC1910650zi8.class
            java.lang.Object r1 = r1.LIZ(r0)
            X.0zi8 r1 = (X.InterfaceC1910650zi8) r1
            if (r1 == 0) goto L30
            java.lang.String r0 = "DitoDecode"
            X.0zn9 r0 = r1.LIZ(r0)
            if (r0 == 0) goto L30
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L30
        L2d:
            X.C1916620zrl.LIZIZ = r0
            return
        L30:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1916620zrl.<clinit>():void");
    }

    public static final void LIZJ(DitoPage ditoPage, List<DiffResult> diffResult) throws JSONException {
        String pageId;
        String id;
        C1916630zrm compressInfo;
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        Intrinsics.checkNotNullParameter(diffResult, "diffResult");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("diff: ");
        Dito dito = Dito.LIZ;
        sb.append(GsonProtectorUtils.toJson(Dito.LIZIZ(), diffResult));
        c1916670zrq.d("DitoDecode", StringBuilderCache.release(sb));
        AbstractC1913480zmh abstractC1913480zmh = LIZ;
        if (abstractC1913480zmh != null) {
            JSONObject jSONObject = new JSONObject();
            DitoPageInfo pageInfo = ditoPage.getPageInfo();
            List<C087Z> listLIZ = null;
            if (pageInfo != null) {
                pageId = pageInfo.getPageId();
            } else {
                pageId = null;
            }
            jSONObject.put("pageId", pageId);
            DitoPageInfo pageInfo2 = ditoPage.getPageInfo();
            if (pageInfo2 != null) {
                id = pageInfo2.getId();
            } else {
                id = null;
            }
            jSONObject.put("instanceId", id);
            jSONObject.put("diff", GsonProtectorUtils.toJson(Dito.LIZIZ(), diffResult));
            if (!diffResult.isEmpty()) {
                Gson gsonLIZIZ = Dito.LIZIZ();
                DitoPageInfo pageInfo3 = ditoPage.getPageInfo();
                if (pageInfo3 != null && (compressInfo = pageInfo3.getCompressInfo()) != null) {
                    listLIZ = compressInfo.LIZ();
                }
                jSONObject.put("constantPool", GsonProtectorUtils.toJson(gsonLIZIZ, listLIZ));
            }
            abstractC1913480zmh.LJFF(jSONObject);
        }
    }

    public static final void LIZLLL(boolean z, long j, long j2, DitoPage ditoPage, Throwable th) {
        String pageId;
        Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
        AbstractC1913480zmh abstractC1913480zmh = LIZ;
        if (abstractC1913480zmh != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("succeed", z);
            jSONObject.put("cost", j + j2);
            jSONObject.put("decodeCost", j);
            jSONObject.put("diffCost", j2);
            DitoPageInfo pageInfo = ditoPage.getPageInfo();
            String id = null;
            if (pageInfo != null) {
                pageId = pageInfo.getPageId();
            } else {
                pageId = null;
            }
            jSONObject.put("pageId", pageId);
            DitoPageInfo pageInfo2 = ditoPage.getPageInfo();
            if (pageInfo2 != null) {
                id = pageInfo2.getId();
            }
            jSONObject.put("instanceId", id);
            jSONObject.put("error", String.valueOf(th));
            abstractC1913480zmh.LJI(jSONObject);
        }
    }

    public static final Object LIZ(Gson gson, JsonElement refOrValue, List<C087Z> pool, boolean z, String keyPath, C087Z c087z) {
        Integer numValueOf;
        DitoConstantType ditoConstantType;
        int i;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        boolean z2;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(refOrValue, "refOrValue");
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        if ((refOrValue instanceof JsonPrimitive) && ((JsonPrimitive) refOrValue).isNumber()) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(((JsonPrimitive) refOrValue).getAsNumber().toString()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit8", "deccon52", "java/lang/Throwable", ProfileManager.VERSION);
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() >= 65536 && numValueOf.intValue() <= 720886) {
            try {
                C087Z c087z2 = pool.get(numValueOf.intValue() - LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                DitoConstantType[] ditoConstantTypeArrValues = DitoConstantType.values();
                int length = ditoConstantTypeArrValues.length;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        ditoConstantType = ditoConstantTypeArrValues[i3];
                        if (ditoConstantType.getValue() == c087z2.LIZIZ()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            break;
                        }
                        i3++;
                    } else {
                        ditoConstantType = null;
                        break;
                    }
                }
                if (ditoConstantType == null) {
                    i = -1;
                } else {
                    i = C1916650zro.LIZ[ditoConstantType.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    if (z) {
                                        JsonObject jsonObject = new JsonObject();
                                        JsonObject asJsonObject = c087z2.LIZJ().getAsJsonObject();
                                        if (asJsonObject != null && (setEntrySet2 = asJsonObject.entrySet()) != null) {
                                            Iterator<T> it = setEntrySet2.iterator();
                                            while (it.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it.next();
                                                Intrinsics.checkNotNull(entry);
                                                String str = (String) entry.getKey();
                                                JsonElement jsonElement = (JsonElement) entry.getValue();
                                                Intrinsics.checkNotNull(jsonElement);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(keyPath);
                                                sb.append('.');
                                                sb.append(str);
                                                Object objLIZ = LIZ(gson, jsonElement, pool, true, StringBuilderCache.release(sb), c087z2);
                                                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.google.gson.JsonElement");
                                                jsonObject.add(str, (JsonElement) objLIZ);
                                            }
                                            return jsonObject;
                                        }
                                        return jsonObject;
                                    }
                                    JsonObject asJsonObject2 = c087z2.LIZJ().getAsJsonObject();
                                    if (asJsonObject2 == null || (setEntrySet = asJsonObject2.entrySet()) == null) {
                                        return null;
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
                                    Iterator<T> it2 = setEntrySet.iterator();
                                    while (it2.hasNext()) {
                                        Map.Entry entry2 = (Map.Entry) it2.next();
                                        Intrinsics.checkNotNull(entry2);
                                        String str2 = (String) entry2.getKey();
                                        JsonElement jsonElement2 = (JsonElement) entry2.getValue();
                                        Intrinsics.checkNotNull(jsonElement2);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(keyPath);
                                        sb2.append('.');
                                        sb2.append(str2);
                                        Pair pair = TuplesKt.to(str2, LIZ(gson, jsonElement2, pool, false, StringBuilderCache.release(sb2), c087z2));
                                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                                    }
                                    return linkedHashMap;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("unexpected constant type: ");
                                sb3.append(c087z2.LIZIZ());
                                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                            }
                            if (z) {
                                JsonArray jsonArray = new JsonArray();
                                JsonArray asJsonArray = c087z2.LIZJ().getAsJsonArray();
                                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                                Iterator<JsonElement> it3 = asJsonArray.iterator();
                                while (it3.hasNext()) {
                                    JsonElement next = it3.next();
                                    int i4 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    JsonElement jsonElement3 = next;
                                    Intrinsics.checkNotNull(jsonElement3);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(keyPath);
                                    sb4.append('.');
                                    sb4.append(i2);
                                    Object objLIZ2 = LIZ(gson, jsonElement3, pool, true, StringBuilderCache.release(sb4), c087z2);
                                    Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type com.google.gson.JsonElement");
                                    jsonArray.add((JsonElement) objLIZ2);
                                    i2 = i4;
                                }
                                return jsonArray;
                            }
                            JsonArray asJsonArray2 = c087z2.LIZJ().getAsJsonArray();
                            if (asJsonArray2 == null) {
                                return null;
                            }
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                            Iterator<JsonElement> it4 = asJsonArray2.iterator();
                            while (it4.hasNext()) {
                                JsonElement next2 = it4.next();
                                int i5 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                JsonElement jsonElement4 = next2;
                                Intrinsics.checkNotNull(jsonElement4);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(keyPath);
                                sb5.append('.');
                                sb5.append(i2);
                                arrayList.add(LIZ(gson, jsonElement4, pool, false, StringBuilderCache.release(sb5), c087z2));
                                i2 = i5;
                            }
                            return arrayList;
                        }
                        if (z) {
                            return c087z2.LIZJ();
                        }
                        return c087z2.LIZJ().getAsString();
                    }
                    if (z) {
                        return c087z2.LIZJ();
                    }
                    return c087z2.LIZJ().getAsNumber();
                }
                if (!z) {
                    return null;
                }
                return JsonNull.INSTANCE;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.dit.ut.dit8", "deccon52", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(th2.getMessage());
                sb6.append(", keyPath: ");
                sb6.append(keyPath);
                sb6.append(", maybeRefInt: ");
                sb6.append(numValueOf);
                sb6.append(", fromConstant: ");
                sb6.append(GsonProtectorUtils.toJson(gson, c087z));
                throw new RuntimeException(StringBuilderCache.release(sb6));
            }
        }
        if (z) {
            return refOrValue;
        }
        return GsonProtectorUtils.fromJson(gson, refOrValue, Object.class);
    }
}

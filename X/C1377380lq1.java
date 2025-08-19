package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.bytebench.manager.DefaultBTCInfoPersistenceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377380lq1 {
    public final DefaultBTCInfoPersistenceManager LIZ;
    public final C1377390lq2 LIZIZ;

    public final String LIZ() {
        String str;
        synchronized (this.LIZIZ) {
            str = C1377390lq2.LIZIZ;
        }
        return str;
    }

    public final List<String> LIZJ() {
        this.LIZIZ.getClass();
        return new ArrayList(C1377390lq2.LIZJ);
    }

    public final boolean LJFF() {
        if (LIZ().length() > 0) {
            return true;
        }
        return false;
    }

    public C1377380lq1() {
        DefaultBTCInfoPersistenceManager defaultBTCInfoPersistenceManager = new DefaultBTCInfoPersistenceManager();
        this.LIZ = defaultBTCInfoPersistenceManager;
        C1377390lq2 c1377390lq2 = C1377390lq2.LIZ;
        this.LIZIZ = c1377390lq2;
        CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  init task start");
        C1377330lpw.LIZ = System.currentTimeMillis();
        C1377110lpa c1377110lpaLIZ = defaultBTCInfoPersistenceManager.LIZ();
        if (c1377110lpaLIZ != null) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  init task processing, btc info is: ");
            sb.append(c1377110lpaLIZ);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            c1377390lq2.LIZIZ(c1377110lpaLIZ);
        }
        C1377330lpw.LIZ(true);
        CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  init task completed");
    }

    public static void LJI(JsonObject jsonObject, JsonObject jsonObject2) {
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jsonObject2.add((String) entry.getKey(), (JsonElement) entry.getValue());
        }
    }

    public final JsonObject LIZLLL(String str, Map<String, ? extends List<String>> map) {
        List<String> listEmptyList;
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceStaticStructBasically, start, spaceId is ");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        C1377330lpw.LJFF = System.currentTimeMillis();
        JsonObject jsonObject = new JsonObject();
        if (map.containsKey(str)) {
            List<String> list = map.get(str);
            Intrinsics.checkNotNull(list);
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                LJI(LJ((String) it.next(), str, null, true), jsonObject);
            }
        }
        if (C1377330lpw.LJFF > 0) {
            CukaieManifest.LJI().onEvent("camera_kit_get_specific_space_static_struct", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - C1377330lpw.LJFF))));
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceStaticStructBasically, finish, spaceId is ");
        sb2.append(str);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        return jsonObject;
    }

    public final JsonObject LIZIZ(String spaceId, List<? extends InterfaceC1377400lq3> list, boolean z) {
        JsonObject jsonObjectLIZLLL;
        JsonObject jsonObject;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(spaceId, "spaceId");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getOneSpaceCompletedStruct, prefix check-1, isInitialized: ");
        sb.append(LJFF());
        sb.append(", mainSpaceId: ");
        sb.append(LIZ());
        sb.append(", targetSpaceId: ");
        sb.append(spaceId);
        sb.append(", spaceList: ");
        String strJoinToString$default = null;
        String strJoinToString$default2 = null;
        int i = 0;
        int i2 = 63;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(LIZJ(), null, null, null, 0, null, null, 63, null));
        sb.append(",  spaceList containsTargetId: ");
        sb.append(((ArrayList) LIZJ()).contains(spaceId));
        sb.append(", dynamic factor: ");
        List<? extends InterfaceC1377400lq3> list2 = list;
        if (list2 != null) {
            i = 0;
            i2 = 63;
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, null, 63, null);
        }
        sb.append(strJoinToString$default);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (LJFF() && spaceId.length() != 0 && ((ArrayList) LIZJ()).contains(spaceId)) {
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getOneSpaceCompletedStruct, start, targetSpaceId: ");
            sb2.append(spaceId);
            sb2.append(", dynamic factor: ");
            if (list2 != null) {
                list2 = list2;
                i = i;
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, i, null, null, i2, null);
            }
            sb2.append(strJoinToString$default2);
            interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
            C1377330lpw.LJII = System.currentTimeMillis();
            if (!LJFF()) {
                InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificSpaceStaticStruct, isInitialized, mainSpaceId is empty: [");
                sb3.append(LJFF());
                sb3.append(", ");
                if (LIZ().length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb3.append(z3);
                sb3.append(']');
                interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
                jsonObjectLIZLLL = new JsonObject();
            } else if (spaceId.length() > 0) {
                this.LIZIZ.getClass();
                ConcurrentHashMap<String, JsonObject> concurrentHashMap = C1377390lq2.LJFF;
                if (concurrentHashMap.containsKey(spaceId)) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceStaticStructActually, get from space content map cache, spaceId is ");
                    sb4.append(spaceId);
                    interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
                    this.LIZIZ.getClass();
                    JsonObject jsonObject2 = concurrentHashMap.get(spaceId);
                    Intrinsics.checkNotNull(jsonObject2);
                    jsonObjectLIZLLL = jsonObject2.deepCopy();
                    Intrinsics.checkNotNull(jsonObjectLIZLLL);
                } else {
                    this.LIZIZ.getClass();
                    jsonObjectLIZLLL = LIZLLL(spaceId, C1377390lq2.LIZLLL);
                }
            } else {
                CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificSpaceStaticStruct, target space id can not be null or empty");
                "CameraKit space id can not be null or empty".toString();
                throw new IllegalArgumentException("CameraKit space id can not be null or empty");
            }
            if (!LJFF()) {
                InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificSpaceDynamicStruct, isInitialized, mainSpaceId is empty: [");
                sb5.append(LJFF());
                sb5.append(", ");
                if (LIZ().length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb5.append(z2);
                sb5.append(']');
                interfaceC699930RQuLJFF5.e(StringBuilderCache.release(sb5));
                jsonObject = new JsonObject();
            } else {
                if (spaceId.length() == 0) {
                    CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificSpaceDynamicStruct, targetSpaceId is null or empty!");
                    "CameraKit space id can not be null or empty".toString();
                    throw new IllegalArgumentException("CameraKit space id can not be null or empty");
                }
                if (spaceId.length() > 0) {
                    if (!((ArrayList) LIZJ()).contains(spaceId)) {
                        jsonObject = new JsonObject();
                    } else {
                        InterfaceC699930RQu interfaceC699930RQuLJFF6 = CukaieManifest.LJFF();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceDynamicStructBasically, start, targetSpaceId: ");
                        sb6.append(spaceId);
                        interfaceC699930RQuLJFF6.i(StringBuilderCache.release(sb6));
                        C1377330lpw.LJFF = System.currentTimeMillis();
                        jsonObject = new JsonObject();
                        this.LIZIZ.getClass();
                        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap2 = C1377390lq2.LJ;
                        if (!concurrentHashMap2.containsKey(spaceId)) {
                            InterfaceC699930RQu interfaceC699930RQuLJFF7 = CukaieManifest.LJFF();
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceDynamicStructBasically, finish, no dynamic strategy, targetSpaceId: ");
                            sb7.append(spaceId);
                            interfaceC699930RQuLJFF7.i(StringBuilderCache.release(sb7));
                        } else {
                            this.LIZIZ.getClass();
                            CopyOnWriteArrayList<String> copyOnWriteArrayList = concurrentHashMap2.get(spaceId);
                            Intrinsics.checkNotNull(copyOnWriteArrayList);
                            Iterator<T> it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                LJI(LJ((String) it.next(), spaceId, list2, z), jsonObject);
                            }
                            InterfaceC699930RQu interfaceC699930RQuLJFF8 = CukaieManifest.LJFF();
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceDynamicStructBasically, finish, targetSpaceId: ");
                            sb8.append(spaceId);
                            sb8.append("，object is ");
                            sb8.append(jsonObject);
                            interfaceC699930RQuLJFF8.i(StringBuilderCache.release(sb8));
                        }
                    }
                } else {
                    CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceDynamicStructBasically, targetSpaceId can not be empty");
                    "Camera Kit space id can not be empty".toString();
                    throw new IllegalArgumentException("Camera Kit space id can not be empty");
                }
            }
            LJI(jsonObject, jsonObjectLIZLLL);
            if (C1377330lpw.LJII > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC1377350lpy interfaceC1377350lpyLJI = CukaieManifest.LJI();
                Pair[] pairArr = new Pair[2];
                pairArr[i] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - C1377330lpw.LJII));
                pairArr[1] = TuplesKt.to("space_id", spaceId);
                interfaceC1377350lpyLJI.onEvent("camera_kit_specific_space_completed_struct", MapsKt__MapsKt.mutableMapOf(pairArr));
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF9 = CukaieManifest.LJFF();
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getOneSpaceCompletedStruct, finish, targetSpaceId: ");
            sb9.append(spaceId);
            sb9.append(", res is ");
            sb9.append(jsonObjectLIZLLL);
            interfaceC699930RQuLJFF9.i(StringBuilderCache.release(sb9));
            return jsonObjectLIZLLL;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF10 = CukaieManifest.LJFF();
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getOneSpaceCompletedStruct, prefix check-2, isInitialized: ");
        sb10.append(LJFF());
        sb10.append(", mainSpaceId: ");
        sb10.append(LIZ());
        sb10.append(", targetSpaceId: ");
        sb10.append(spaceId);
        sb10.append(", spaceList: ");
        sb10.append(CollectionsKt___CollectionsKt.joinToString$default(LIZJ(), null, null, null, i, null, null, i2, null));
        sb10.append(",  spaceList containsTargetId: ");
        sb10.append(((ArrayList) LIZJ()).contains(spaceId));
        sb10.append(", dynamic factor: ");
        if (list2 != null) {
            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, i, null, null, i2, null);
        }
        sb10.append(strJoinToString$default2);
        interfaceC699930RQuLJFF10.i(StringBuilderCache.release(sb10));
        return new JsonObject();
    }

    public final JsonObject LJII(String spaceId, List<? extends InterfaceC1377400lq3> list, JsonObject jsonObject, boolean z) {
        String str;
        JsonObject jsonObjectLIZIZ;
        boolean z2 = true;
        if (!LJFF()) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #mergeSpecificSpaceCompletedStruct, isInitialized, mainSpaceId is empty: [");
            sb.append(LJFF());
            sb.append(", ");
            if (LIZ().length() != 0) {
                z2 = false;
            }
            sb.append(z2);
            sb.append(']');
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
            return new JsonObject();
        }
        if (spaceId == null || !((ArrayList) LIZJ()).contains(spaceId)) {
            spaceId = LIZ();
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #mergeSpecificSpaceCompletedStruct, start, targetSpaceId: ");
        sb2.append(spaceId);
        sb2.append(", srcStruct is null: ");
        if (jsonObject == null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sb2.append(str);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        C1377330lpw.LJI = System.currentTimeMillis();
        InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. , isDynamic match: ");
        sb3.append(z);
        interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
        InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. , space list is :");
        sb4.append(CollectionsKt___CollectionsKt.joinToString$default(LIZJ(), null, null, null, 0, null, null, 63, null));
        interfaceC699930RQuLJFF4.e(StringBuilderCache.release(sb4));
        if (jsonObject != null && jsonObject.size() != 0) {
            jsonObjectLIZIZ = jsonObject.deepCopy();
            Intrinsics.checkNotNull(jsonObjectLIZIZ);
        } else {
            CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #mergeSpecificSpaceCompletedStruct, get main space struct");
            jsonObjectLIZIZ = LIZIZ(LIZ(), list, z);
        }
        if (!Intrinsics.areEqual(spaceId, LIZ())) {
            LJI(LIZIZ(spaceId, list, z), jsonObjectLIZIZ);
        }
        Intrinsics.checkNotNullParameter(spaceId, "spaceId");
        if (C1377330lpw.LJI > 0) {
            CukaieManifest.LJI().onEvent("camera_kit_merge_specific_space_completed_struct", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - C1377330lpw.LJI)), TuplesKt.to("space_id", spaceId)));
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #mergeSpecificSpaceCompletedStruct, finish, targetSpaceId: ");
        sb5.append(spaceId);
        sb5.append(", res is ");
        sb5.append(jsonObjectLIZIZ);
        interfaceC699930RQuLJFF5.i(StringBuilderCache.release(sb5));
        return jsonObjectLIZIZ;
    }

    public final JsonObject LJ(String strategyKey, String str, List list, boolean z) {
        boolean z2;
        String strJoinToString$default;
        String str2;
        String str3;
        Object obj;
        C1293030jdy[] c1293030jdyArr;
        boolean z3;
        boolean z4;
        String strLIZ = str;
        Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
        if (!LJFF()) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyStruct, isInitialized, mainSpaceId is empty: [");
            sb.append(LJFF());
            sb.append(", ");
            if (LIZ().length() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            sb.append(z4);
            sb.append(']');
            interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
            return new JsonObject();
        }
        if (strategyKey.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (strLIZ == null) {
                strLIZ = LIZ();
            }
            if (!((ArrayList) LIZJ()).contains(strLIZ)) {
                return new JsonObject();
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. , current spaceId is: ");
            sb2.append(strLIZ);
            sb2.append(", strategy key is ");
            sb2.append(strategyKey);
            sb2.append(", isDynamic: ");
            sb2.append(z);
            sb2.append(", dynamicFactors: ");
            String strLJIIJJI = null;
            if (list != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
            } else {
                strJoinToString$default = null;
            }
            sb2.append(strJoinToString$default);
            interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
            if (!LJFF()) {
                InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyFromBTC, isInitialized, mainSpaceId is empty: [");
                sb3.append(LJFF());
                sb3.append(", ");
                if (LIZ().length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb3.append(z3);
                sb3.append(']');
                interfaceC699930RQuLJFF3.e(StringBuilderCache.release(sb3));
                strLJIIJJI = new JsonObject().toString();
                Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "toString(...)");
            } else if (strategyKey.length() > 0) {
                if (strLIZ == null) {
                    strLIZ = LIZ();
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyFromBTC, start, strategyKey: ");
                sb4.append(strategyKey);
                sb4.append(", isDynamic: ");
                String str4 = "0";
                if (!z) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                sb4.append(str2);
                sb4.append(", spaceId: ");
                sb4.append(strLIZ);
                interfaceC699930RQuLJFF4.i(StringBuilderCache.release(sb4));
                C1377330lpw.LJ = System.currentTimeMillis();
                String string = new JsonObject().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (z) {
                    InterfaceC1778310wGg interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ();
                    if (interfaceC1778310wGgLIZ != null) {
                        if (list != null && !list.isEmpty()) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                InterfaceC1377400lq3 interfaceC1377400lq3 = (InterfaceC1377400lq3) it.next();
                                arrayList.add(new C1293030jdy(interfaceC1377400lq3.getBtcUniqueId(), interfaceC1377400lq3.getType().getBtcFeatureKind(), interfaceC1377400lq3.getBtcValue()));
                            }
                            c1293030jdyArr = (C1293030jdy[]) arrayList.toArray(new C1293030jdy[0]);
                        } else {
                            c1293030jdyArr = new C1293030jdy[0];
                        }
                        str3 = string;
                        strLJIIJJI = interfaceC1778310wGgLIZ.LJIILIIL(strategyKey, string, c1293030jdyArr, false, strLIZ);
                    } else {
                        str3 = string;
                    }
                } else {
                    str3 = string;
                    InterfaceC1778310wGg interfaceC1778310wGgLIZ2 = C1787420wVN.LIZJ().LIZ();
                    if (interfaceC1778310wGgLIZ2 != null) {
                        strLJIIJJI = interfaceC1778310wGgLIZ2.LJIIJJI(strategyKey, string);
                    }
                }
                if (C1377330lpw.LJ > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InterfaceC1377350lpy interfaceC1377350lpyLJI = CukaieManifest.LJI();
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - C1377330lpw.LJ));
                    if (!z) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    pairArr[1] = TuplesKt.to("is_dynamic", obj);
                    interfaceC1377350lpyLJI.onEvent("camera_kit_get_space_specific_strategy", MapsKt__MapsKt.mutableMapOf(pairArr));
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyFromBTC, finish, strategyKey: ");
                sb5.append(strategyKey);
                sb5.append(", isDynamic: ");
                if (z) {
                    str4 = ProfileManager.VERSION;
                }
                sb5.append(str4);
                sb5.append(", spaceId: ");
                sb5.append(strLIZ);
                interfaceC699930RQuLJFF5.i(StringBuilderCache.release(sb5));
                if (strLJIIJJI == null) {
                    strLJIIJJI = str3;
                }
            } else {
                CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyFromBTC, strategy key can not be empty");
                "Camera Kit strategy key can not be empty".toString();
                throw new IllegalArgumentException("Camera Kit strategy key can not be empty");
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF6 = CukaieManifest.LJFF();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. , resJson is ");
            sb6.append(strLJIIJJI);
            interfaceC699930RQuLJFF6.e(StringBuilderCache.release(sb6));
            JsonObject jsonObject = new JsonObject();
            try {
                JsonObject asJsonObject = GsonProtectorUtils.parse(C1377410lq4.LIZ, strLJIIJJI).getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                return asJsonObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.by.im.def47", "gspe3str3str5", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC699930RQu interfaceC699930RQuLJFF7 = CukaieManifest.LJFF();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyStruct, strategyJsonStr is ");
                sb7.append(strLJIIJJI);
                sb7.append(", parse jsonString to object error: ");
                sb7.append(e.getMessage());
                interfaceC699930RQuLJFF7.e(StringBuilderCache.release(sb7));
                return jsonObject;
            }
        }
        CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpecificStrategyStruct, strategy key can not be empty");
        "Camera Kit strategy key can not be empty".toString();
        throw new IllegalArgumentException("Camera Kit strategy key can not be empty");
    }
}

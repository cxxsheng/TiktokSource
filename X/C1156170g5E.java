package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.settings.DogSettingsManager;
import com.bytedance.ug.sdk.luckycat.offline.LuckyCatGeckoClient;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.luckydog.service.SettingsListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156170g5E implements SettingsListener<C1156160g5D> {
    public final Map<String, Set<Long>> LIZ = new HashMap();
    public final String LIZIZ;
    public final InterfaceC1156200g5H LIZJ;

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final /* synthetic */ void fail() {
        SettingsListener.CC.$default$fail(this);
    }

    public final void LIZIZ() {
        C1156240g5L.LIZ("start listen settings update");
        DogSettingsManager.LJFF.getClass();
        List<SettingsListener<C1156160g5D>> list = DogSettingsManager.LIZLLL;
        synchronized (list) {
            ((ArrayList) list).add(this);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final void update() {
        try {
            ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
            if (iLuckyDogService != null) {
                Object staticSettingsByKey = iLuckyDogService.getStaticSettingsByKey("data.common_info.gecko.res_version");
                if (staticSettingsByKey instanceof JSONArray) {
                    LIZJ((List) new Gson().fromJson(staticSettingsByKey.toString(), new TypeToken<List<? extends C1156220g5J>>() { // from class: X.0g5G
                    }.getType()));
                    return;
                }
                return;
            }
            C1160410gC4.LIZJ("ResUpdateDetector", "ILuckyDogService is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.off.res24", "u", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("ResUpdateDetector", e.getMessage());
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.SettingsListener
    public final void update(C1156160g5D c1156160g5D) {
        List<C1156220g5J> listLIZ;
        C1156230g5K c1156230g5KLIZ;
        C1156230g5K c1156230g5KLIZ2;
        C1156160g5D c1156160g5D2 = c1156160g5D;
        if (c1156160g5D2 != null) {
            try {
                StringBuilder sb = new StringBuilder("setting update : ");
                C1156250g5M c1156250g5MLIZ = c1156160g5D2.LIZ();
                List<C1156220g5J> listLIZ2 = null;
                if (c1156250g5MLIZ != null && (c1156230g5KLIZ2 = c1156250g5MLIZ.LIZ()) != null) {
                    listLIZ = c1156230g5KLIZ2.LIZ();
                } else {
                    listLIZ = null;
                }
                sb.append(listLIZ);
                C1156240g5L.LIZ(sb.toString());
                C1156250g5M c1156250g5MLIZ2 = c1156160g5D2.LIZ();
                if (c1156250g5MLIZ2 != null && (c1156230g5KLIZ = c1156250g5MLIZ2.LIZ()) != null) {
                    listLIZ2 = c1156230g5KLIZ.LIZ();
                }
                LIZJ(listLIZ2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.off.res24", "u", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0g5F] */
    public final void LIZJ(List<C1156220g5J> list) throws JSONException, NumberFormatException {
        long j;
        String strLIZIZ;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C1156220g5J c1156220g5J = (C1156220g5J) obj;
                if (Intrinsics.areEqual(c1156220g5J.LIZ(), this.LIZIZ) && (strLIZIZ = c1156220g5J.LIZIZ()) != null && strLIZIZ.length() != 0 && c1156220g5J.LIZJ() != null) {
                    Long lLIZJ = c1156220g5J.LIZJ();
                    if (lLIZJ == null) {
                        Intrinsics.throwNpe();
                    }
                    if (lLIZJ.longValue() > 0) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1156220g5J c1156220g5J2 = (C1156220g5J) it.next();
                InterfaceC1156200g5H interfaceC1156200g5H = this.LIZJ;
                String strLIZIZ2 = c1156220g5J2.LIZIZ();
                if (strLIZIZ2 == null) {
                    Intrinsics.throwNpe();
                }
                try {
                    j = Long.parseLong(interfaceC1156200g5H.LIZIZ(strLIZIZ2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.off.res24", "trugec", "java/lang/Exception", ProfileManager.VERSION);
                    j = 0;
                }
                Long lLIZJ2 = c1156220g5J2.LIZJ();
                if (lLIZJ2 == null) {
                    Intrinsics.throwNpe();
                }
                if (lLIZJ2.longValue() > j) {
                    String strLIZIZ3 = c1156220g5J2.LIZIZ();
                    if (strLIZIZ3 == null) {
                        Intrinsics.throwNpe();
                    }
                    Long lLIZJ3 = c1156220g5J2.LIZJ();
                    if (lLIZJ3 == null) {
                        Intrinsics.throwNpe();
                    }
                    linkedHashMap.put(strLIZIZ3, new C958960ax9(j, lLIZJ3.longValue()));
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            C1156240g5L.LIZ("need update collection is empty");
            return;
        }
        synchronized (this.LIZ) {
            if (LIZ(linkedHashMap, this.LIZ)) {
                C1156240g5L.LIZ("all in block list, ignore update");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do update : ");
            sb.append(linkedHashMap);
            C1156240g5L.LIZ(StringBuilderCache.release(sb));
            if (!this.LIZJ.isUpdating()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = linkedHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    jSONArray.put(it2.next());
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("channel", jSONArray);
                C1158560g95.onMonitorEvent("ug_sdk_luckycat_gecko_sync_resource", 0, null, jSONObject, null, null);
                this.LIZJ.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashMap.keySet()), new InterfaceC1157320g75() { // from class: X.0g5F
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
                    @Override // X.InterfaceC1157320g75
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJJL() throws org.json.JSONException {
                        /*
                            r14 = this;
                            X.0g5E r0 = r14.LIZ
                            X.0g5H r0 = r0.LIZJ
                            java.util.List r1 = r0.LIZLLL()
                            if (r1 == 0) goto L31
                            java.util.ArrayList r3 = new java.util.ArrayList
                            r0 = 10
                            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                            r3.<init>(r0)
                            java.util.Iterator r2 = r1.iterator()
                        L19:
                            boolean r0 = r2.hasNext()
                            if (r0 == 0) goto L36
                            java.lang.Object r0 = r2.next()
                            android.util.Pair r0 = (android.util.Pair) r0
                            java.lang.Object r1 = r0.first
                            java.lang.Object r0 = r0.second
                            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                            r3.add(r0)
                            goto L19
                        L31:
                            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
                            goto L3c
                        L36:
                            java.util.Map r2 = kotlin.collections.MapsKt.toMap(r3)
                            if (r2 == 0) goto L31
                        L3c:
                            org.json.JSONObject r11 = new org.json.JSONObject
                            r11.<init>()
                            java.util.Map r0 = r2
                            java.util.Set r0 = r0.entrySet()
                            java.util.Iterator r8 = r0.iterator()
                            r9 = 1
                        L4c:
                            boolean r0 = r8.hasNext()
                            if (r0 == 0) goto L87
                            java.lang.Object r7 = r8.next()
                            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
                            java.lang.Object r0 = r7.getKey()
                            java.lang.Object r0 = r2.get(r0)
                            java.lang.Long r0 = (java.lang.Long) r0
                            if (r0 == 0) goto L84
                            long r5 = r0.longValue()
                        L68:
                            java.lang.Object r0 = r7.getValue()
                            X.0ax9 r0 = (X.C958960ax9) r0
                            long r3 = r0.LIZIZ
                            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                            if (r0 < 0) goto L82
                            r1 = 1
                        L75:
                            java.lang.Object r0 = r7.getKey()
                            java.lang.String r0 = (java.lang.String) r0
                            r11.put(r0, r1)
                            if (r1 != 0) goto L4c
                            r9 = 0
                            goto L4c
                        L82:
                            r1 = 0
                            goto L75
                        L84:
                            r5 = 0
                            goto L68
                        L87:
                            java.lang.String r8 = "ug_sdk_luckycat_gecko_sync_resource_result"
                            r10 = 0
                            r4 = 0
                            r12 = r10
                            r13 = r10
                            X.C1158560g95.onMonitorEvent(r8, r9, r10, r11, r12, r13)
                            org.json.JSONObject r5 = new org.json.JSONObject
                            r5.<init>()
                            X.0g5E r0 = r14.LIZ
                            java.lang.String r1 = r0.LIZIZ
                            java.lang.String r0 = "access_key"
                            r5.put(r0, r1)
                            org.json.JSONObject r6 = new org.json.JSONObject
                            r6.<init>()
                            java.util.Set r0 = r2.entrySet()
                            java.util.Iterator r3 = r0.iterator()
                        Lab:
                            boolean r0 = r3.hasNext()
                            if (r0 == 0) goto Ld0
                            java.lang.Object r0 = r3.next()
                            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                            java.lang.Object r2 = r0.getKey()
                            java.lang.String r2 = (java.lang.String) r2
                            java.lang.Object r1 = r0.getValue()
                            java.lang.String r0 = "it.value"
                            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                            java.lang.Number r1 = (java.lang.Number) r1
                            long r0 = r1.longValue()
                            r6.put(r2, r0)
                            goto Lab
                        Ld0:
                            java.lang.String r2 = "ug_sdk_luckycat_gecko_version"
                            r3 = 0
                            r7 = r4
                            X.C1158560g95.onMonitorEvent(r2, r3, r4, r5, r6, r7)
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "ug_sdk_luckycat_gecko_version "
                            r1.append(r0)
                            r1.append(r5)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "ResUpdateDetector"
                            X.C1160410gC4.LIZJ(r0, r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1156180g5F.LJJL():void");
                    }

                    @Override // X.InterfaceC1157320g75
                    public final void LIZ(long j2, String str) {
                        C958960ax9 c958960ax9;
                        if (str != null && (c958960ax9 = (C958960ax9) linkedHashMap.get(str)) != null && c958960ax9.LIZIZ > j2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("the server version(");
                            sb2.append(c958960ax9.LIZIZ);
                            sb2.append(") of ");
                            sb2.append(str);
                            sb2.append(" if bigger than local(");
                            sb2.append(c958960ax9.LIZ);
                            sb2.append("),");
                            sb2.append("but after checkout, the local version(");
                            sb2.append(j2);
                            sb2.append(") is latest. ");
                            sb2.append("so add it to block list");
                            C1156240g5L.LIZ(StringBuilderCache.release(sb2));
                            synchronized (this.LIZ.LIZ) {
                                Set linkedHashSet = (Set) ((HashMap) this.LIZ.LIZ).get(str);
                                if (linkedHashSet == null) {
                                    linkedHashSet = new LinkedHashSet();
                                }
                                linkedHashSet.add(Long.valueOf(c958960ax9.LIZIZ));
                                ((HashMap) this.LIZ.LIZ).put(str, linkedHashSet);
                            }
                        }
                    }
                });
                return;
            }
            C1156240g5L.LIZ("now is updating, so ignore current request");
        }
    }

    public C1156170g5E(String str, LuckyCatGeckoClient luckyCatGeckoClient) {
        this.LIZIZ = str;
        this.LIZJ = luckyCatGeckoClient;
    }

    public static boolean LIZ(Map map, Map map2) {
        Set<Map.Entry> setEntrySet = ((LinkedHashMap) map).entrySet();
        if (!(setEntrySet instanceof Collection) || !setEntrySet.isEmpty()) {
            for (Map.Entry entry : setEntrySet) {
                Set set = (Set) ((HashMap) map2).get(entry.getKey());
                if (set == null || !set.contains(Long.valueOf(((C958960ax9) entry.getValue()).LIZIZ))) {
                    return false;
                }
            }
        }
        return true;
    }
}

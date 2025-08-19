package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.ICloudFeature;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IFeatureSchema;
import com.bytedance.pitaya.api.feature.store.PTYFeatureGroupQuery;
import com.bytedance.pitaya.api.feature.store.PTYFeatureQuery;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import com.bytedance.pitaya.api.feature.store.PTYModelInstance;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.infra.FeaturePitayaTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19960512wa extends C19948612uf {
    public static final C19960512wa b = new C19960512wa();
    public static final ConcurrentHashMap<String, Object> c = new ConcurrentHashMap<>();

    public static JSONObject LJIIJ(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject features = null;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("groups")) != null) {
            try {
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("group");
                        if (!TextUtils.isEmpty(strOptString) && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("features")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int length2 = jSONArrayOptJSONArray2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    String strOptString3 = jSONObjectOptJSONObject2.optString("return_name", strOptString2);
                                    int iOptInt = jSONObjectOptJSONObject2.optInt("query_type", CameraPositionSearchWaitTime.DEFAULT);
                                    int iOptInt2 = jSONObjectOptJSONObject2.optInt("return_type", 201);
                                    int iOptInt3 = jSONObjectOptJSONObject2.optInt("n", 1);
                                    Intrinsics.checkNotNull(strOptString2);
                                    Intrinsics.checkNotNull(strOptString3);
                                    arrayList2.add(new PTYFeatureQuery(strOptString3, strOptString2, null, iOptInt3, iOptInt, iOptInt2, null));
                                }
                            }
                            Intrinsics.checkNotNull(strOptString);
                            arrayList.add(new PTYFeatureGroupQuery(strOptString, arrayList2));
                        }
                    }
                }
                PTYModelInstance groupFeature = PTYFeatureStoreInstance.INSTANCE.getFeatureStore().getGroupFeature(arrayList, false);
                if (groupFeature == null) {
                    return null;
                }
                features = groupFeature.getFeatures();
                return features;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pit.sma9", "gbatfea", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return features;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c A[Catch: all -> 0x00be, LOOP:2: B:32:0x0086->B:34:0x008c, LOOP_END, TryCatch #0 {all -> 0x00be, blocks: (B:6:0x000b, B:8:0x001a, B:10:0x0020, B:12:0x0034, B:14:0x003c, B:16:0x0048, B:18:0x0052, B:19:0x0055, B:22:0x005b, B:24:0x0067, B:30:0x0080, B:32:0x0086, B:34:0x008c, B:35:0x009a, B:25:0x006c, B:27:0x0078, B:36:0x00b9), top: B:41:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJIILIIL(org.json.JSONObject r14) {
        /*
            r13 = 0
            if (r14 == 0) goto Lca
            java.lang.String r0 = "businesses"
            org.json.JSONArray r7 = r14.optJSONArray(r0)
            if (r7 == 0) goto Lca
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lbe
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbe
            r6.<init>()     // Catch: java.lang.Throwable -> Lbe
            int r5 = r7.length()     // Catch: java.lang.Throwable -> Lbe
            r4 = 0
        L18:
            if (r4 >= r5) goto Lbd
            org.json.JSONObject r8 = r7.optJSONObject(r4)     // Catch: java.lang.Throwable -> Lbe
            if (r8 == 0) goto Lb9
            java.lang.String r0 = "name"
            java.lang.String r9 = r8.optString(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = "type"
            java.lang.String r0 = "disk"
            java.lang.String r12 = r8.optString(r1, r0)     // Catch: java.lang.Throwable -> Lbe
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> Lbe
            if (r0 != 0) goto Lb9
            java.lang.String r0 = "features"
            org.json.JSONArray r11 = r8.optJSONArray(r0)     // Catch: java.lang.Throwable -> Lbe
            if (r11 == 0) goto L58
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lbe
            r10.<init>()     // Catch: java.lang.Throwable -> Lbe
            int r3 = r11.length()     // Catch: java.lang.Throwable -> Lbe
            r2 = 0
        L46:
            if (r2 >= r3) goto L59
            java.lang.String r1 = r11.optString(r2)     // Catch: java.lang.Throwable -> Lbe
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lbe
            if (r0 != 0) goto L55
            r10.add(r1)     // Catch: java.lang.Throwable -> Lbe
        L55:
            int r2 = r2 + 1
            goto L46
        L58:
            r10 = r13
        L59:
            if (r10 == 0) goto L6c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Throwable -> Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.pitaya.api.feature.IKVStore r0 = LJIIL(r9, r12)     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L7d
            org.json.JSONObject r3 = r0.getValueForKeys(r10)     // Catch: java.lang.Throwable -> Lbe
            goto L7e
        L6c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Throwable -> Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.pitaya.api.feature.IKVStore r0 = LJIIL(r9, r12)     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L7d
            org.json.JSONObject r3 = r0.getKVData()     // Catch: java.lang.Throwable -> Lbe
            goto L7e
        L7d:
            r3 = r13
        L7e:
            if (r3 == 0) goto L9a
            java.util.Iterator r2 = r3.keys()     // Catch: java.lang.Throwable -> Lbe
            if (r2 == 0) goto L9a
        L86:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lbe
            if (r0 == 0) goto L9a
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r0 = r3.opt(r1)     // Catch: java.lang.Throwable -> Lbe
            r6.putOpt(r1, r0)     // Catch: java.lang.Throwable -> Lbe
            goto L86
        L9a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = "getKVStoreFeature businessName:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbe
            r1.append(r9)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = " business:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbe
            r1.append(r8)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = " featureValues:"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbe
            r1.append(r3)     // Catch: java.lang.Throwable -> Lbe
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbe
        Lb9:
            int r4 = r4 + 1
            goto L18
        Lbd:
            return r6
        Lbe:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ml.fea.pit.sma9"
            java.lang.String r2 = "gkvsto1fea"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lca:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19960512wa.LJIILIIL(org.json.JSONObject):org.json.JSONObject");
    }

    public static JSONObject LJIILJJIL(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList;
        JSONObject jSONObjectCollectFeatures;
        Iterator<String> itKeys;
        IFeatureSchema iFeatureSchemaSharedFeatureSchema;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("businesses")) != null) {
            try {
                System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        if (!TextUtils.isEmpty(strOptString)) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("features");
                            if (jSONArrayOptJSONArray2 != null) {
                                arrayList = new ArrayList();
                                int length2 = jSONArrayOptJSONArray2.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        arrayList.add(strOptString2);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                            if (featureCore != null && (iFeatureSchemaSharedFeatureSchema = featureCore.sharedFeatureSchema()) != null) {
                                Intrinsics.checkNotNull(strOptString);
                                jSONObjectCollectFeatures = iFeatureSchemaSharedFeatureSchema.collectFeatures(strOptString, arrayList, null);
                            } else {
                                jSONObjectCollectFeatures = null;
                            }
                            if (jSONObjectCollectFeatures != null && (itKeys = jSONObjectCollectFeatures.keys()) != null) {
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    jSONObject2.putOpt(next, jSONObjectCollectFeatures.opt(next));
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getSchemaFeature businessName:");
                            sb.append(strOptString);
                            sb.append(" business:");
                            sb.append(jSONObjectOptJSONObject);
                            sb.append(" featureValues:");
                            sb.append(jSONObjectCollectFeatures);
                            StringBuilderCache.release(sb);
                        }
                    }
                }
                return jSONObject2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pit.sma9", "gscfea", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static JSONObject LJIIJJI(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ICloudFeature iCloudFeatureCreateCloudFeature;
        JSONArray jSONArrayOptJSONArray2;
        Object uEFetaure;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("businesses")) != null) {
            try {
                System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        String strOptString2 = jSONObjectOptJSONObject.optString("type", "user");
                        if (!TextUtils.isEmpty(strOptString)) {
                            Intrinsics.checkNotNull(strOptString);
                            ConcurrentHashMap<String, Object> concurrentHashMap = c;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cloud");
                            sb.append(':');
                            sb.append(strOptString);
                            Object obj = concurrentHashMap.get(StringBuilderCache.release(sb));
                            if (obj instanceof ICloudFeature) {
                                iCloudFeatureCreateCloudFeature = (ICloudFeature) obj;
                            } else {
                                iCloudFeatureCreateCloudFeature = null;
                            }
                            if (iCloudFeatureCreateCloudFeature == null) {
                                IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                                if (featureCore != null) {
                                    iCloudFeatureCreateCloudFeature = featureCore.createCloudFeature(strOptString);
                                } else {
                                    iCloudFeatureCreateCloudFeature = null;
                                }
                                if (iCloudFeatureCreateCloudFeature != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("cloud");
                                    sb2.append(':');
                                    sb2.append(strOptString);
                                    concurrentHashMap.put(StringBuilderCache.release(sb2), iCloudFeatureCreateCloudFeature);
                                }
                            }
                            if (iCloudFeatureCreateCloudFeature != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("features")) != null) {
                                int length2 = jSONArrayOptJSONArray2.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    String strOptString3 = jSONArrayOptJSONArray2.optString(i2);
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        if (Intrinsics.areEqual(strOptString2, "user")) {
                                            Intrinsics.checkNotNull(strOptString3);
                                            uEFetaure = iCloudFeatureCreateCloudFeature.getCloudUserFeature(strOptString3);
                                        } else if (Intrinsics.areEqual(strOptString2, "ue")) {
                                            Intrinsics.checkNotNull(strOptString3);
                                            uEFetaure = iCloudFeatureCreateCloudFeature.getUEFetaure(strOptString3);
                                        } else {
                                            uEFetaure = null;
                                        }
                                        jSONObject2.putOpt(strOptString3, uEFetaure);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("getCloudFeature businessName:");
                                        sb3.append(strOptString);
                                        sb3.append(" business:");
                                        sb3.append(jSONObjectOptJSONObject);
                                        sb3.append(" featureName:");
                                        sb3.append(strOptString3);
                                        sb3.append(" value:");
                                        sb3.append(uEFetaure);
                                        StringBuilderCache.release(sb3);
                                    }
                                }
                            }
                        }
                    }
                }
                return jSONObject2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pit.sma9", "gclo2fea", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.pitaya.api.feature.IKVStore LJIIL(java.lang.String r5, java.lang.String r6) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r3 = X.C19960512wa.c
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r4 = 58
            r0.append(r4)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r1 = r3.get(r0)
            boolean r0 = r1 instanceof com.bytedance.pitaya.api.feature.IKVStore
            r2 = 0
            if (r0 == 0) goto L23
            com.bytedance.pitaya.api.feature.IKVStore r1 = (com.bytedance.pitaya.api.feature.IKVStore) r1
            if (r1 == 0) goto L23
            return r1
        L23:
            java.lang.String r0 = "memory"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L58
            com.bytedance.pitaya.api.feature.FeatureCoreFactory r1 = com.bytedance.pitaya.api.feature.FeatureCoreFactory.INSTANCE
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.pitaya.api.feature.IFeatureCore r0 = r1.getFeatureCore(r0)
            if (r0 == 0) goto L57
            com.bytedance.pitaya.api.feature.IKVStore r2 = r0.createInMemoryKVStore(r5)
        L41:
            if (r2 == 0) goto L57
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r4)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r3.put(r0, r2)
        L57:
            return r2
        L58:
            com.bytedance.pitaya.api.feature.FeatureCoreFactory r1 = com.bytedance.pitaya.api.feature.FeatureCoreFactory.INSTANCE
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.bytedance.pitaya.api.feature.IFeatureCore r0 = r1.getFeatureCore(r0)
            if (r0 == 0) goto L57
            com.bytedance.pitaya.api.feature.IKVStore r2 = r0.createKVStore(r5)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19960512wa.LJIIL(java.lang.String, java.lang.String):com.bytedance.pitaya.api.feature.IKVStore");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        String strOptString;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        switch (featureName.hashCode()) {
            case -1233182991:
                if (featureName.equals("batch_feature")) {
                    return LJIIJ(jSONObject);
                }
                break;
            case -314246420:
                if (featureName.equals("cloud_feature")) {
                    return LJIIJJI(jSONObject);
                }
                break;
            case 353904216:
                if (featureName.equals("schema_feature")) {
                    return LJIILJJIL(jSONObject);
                }
                break;
            case 1322463684:
                if (featureName.equals("kv_store_feature")) {
                    return LJIILIIL(jSONObject);
                }
                break;
        }
        Object feature = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("group");
        } else {
            strOptString = null;
        }
        if (strOptString != null && !Intrinsics.areEqual(strOptString, "")) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new PTYFeatureQuery(featureName, featureName, null, 1, CameraPositionSearchWaitTime.DEFAULT, CameraPositionSearchWaitTime.DEFAULT, null));
                PTYModelInstance groupFeature = PTYFeatureStoreInstance.INSTANCE.getFeatureStore().getGroupFeature(CollectionsKt__CollectionsJVMKt.listOf(new PTYFeatureGroupQuery(strOptString, arrayList)), false);
                if (groupFeature == null) {
                    return null;
                }
                feature = groupFeature.getFeature(featureName);
                return feature;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pit.sma9", "gfea", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return feature;
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) throws JSONException {
        InputFeaturesConfig features;
        FeaturePitayaTypeConfig fTypePitaya;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypePitaya = features.getFTypePitaya()) != null) {
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            System.currentTimeMillis();
            List<String> subTypeList = fTypePitaya.getSubTypeList();
            if (subTypeList != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("group", "device");
                for (String str : subTypeList) {
                    if (!Intrinsics.areEqual(str, "all")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pty_");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        Object objLJFF = b.LJFF(str, jSONObject);
                        if (objLJFF == null) {
                            objLJFF = "";
                        }
                        mapLIZLLL.put(strRelease, objLJFF);
                    }
                }
            }
            JSONObject jSONObjectOtherConfig = fTypePitaya.otherConfig();
            if (jSONObjectOtherConfig != null) {
                b.getClass();
                JSONObject jSONObjectLJIIJ = LJIIJ(jSONObjectOtherConfig);
                if (jSONObjectLJIIJ != null) {
                    Iterator<String> itKeys = jSONObjectLJIIJ.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pty_");
                        sb2.append(next);
                        mapLIZLLL.put(StringBuilderCache.release(sb2), jSONObjectLJIIJ.opt(next));
                    }
                }
            }
            JSONObject jSONObjectSchemaConfig = fTypePitaya.schemaConfig();
            if (jSONObjectSchemaConfig != null) {
                b.getClass();
                JSONObject jSONObjectLJIILJJIL = LJIILJJIL(jSONObjectSchemaConfig);
                if (jSONObjectLJIILJJIL != null) {
                    Iterator<String> itKeys2 = jSONObjectLJIILJJIL.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("pty_sc_");
                        sb3.append(next2);
                        mapLIZLLL.put(StringBuilderCache.release(sb3), jSONObjectLJIILJJIL.opt(next2));
                    }
                }
            }
            JSONObject jSONObjectKvStoreConfig = fTypePitaya.kvStoreConfig();
            if (jSONObjectKvStoreConfig != null) {
                b.getClass();
                JSONObject jSONObjectLJIILIIL = LJIILIIL(jSONObjectKvStoreConfig);
                if (jSONObjectLJIILIIL != null) {
                    Iterator<String> itKeys3 = jSONObjectLJIILIIL.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("pty_kv_");
                        sb4.append(next3);
                        mapLIZLLL.put(StringBuilderCache.release(sb4), jSONObjectLJIILIIL.opt(next3));
                    }
                }
            }
            JSONObject jSONObjectCloudConfig = fTypePitaya.cloudConfig();
            if (jSONObjectCloudConfig != null) {
                b.getClass();
                JSONObject jSONObjectLJIIJJI = LJIIJJI(jSONObjectCloudConfig);
                if (jSONObjectLJIIJJI != null) {
                    Iterator<String> itKeys4 = jSONObjectLJIIJJI.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys4, "keys(...)");
                    while (itKeys4.hasNext()) {
                        String next4 = itKeys4.next();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("pty_cloud_");
                        sb5.append(next4);
                        mapLIZLLL.put(StringBuilderCache.release(sb5), jSONObjectLJIIJJI.opt(next4));
                    }
                }
            }
        }
    }
}

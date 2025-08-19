package com.bytedance.android.ec.core.clientai.feature;

import X.AbstractC20015013Cv;
import X.AbstractC20015113Cw;
import X.AbstractC20015213Cx;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IFeatureSchema;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction;
import com.bytedance.pitaya.api.feature.store.PTYFeatureGroupQuery;
import com.bytedance.pitaya.api.feature.store.PTYFeatureQuery;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import com.bytedance.pitaya.api.feature.store.PTYModelInstance;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeatureCollectFunctions {
    public static final FeatureCollectFunctions LIZ = new FeatureCollectFunctions();
    public static IFeatureSchema LIZIZ;
    public static final List<Pair<String, PTYCustomSchemaFunction>> LIZJ;
    public static final Set<String> LIZLLL;

    static {
        List<AbstractC20015013Cv> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC20015013Cv[]{new AbstractC20015013Cv() { // from class: X.133T
            public final String LIZIZ = "pty.solaria_feature_fn";

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
            @Override // X.AbstractC20015013Cv, com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(org.json.JSONObject r13, org.json.JSONArray r14, org.json.JSONObject r15) {
                /*
                    r12 = this;
                    super.invoke(r13, r14, r15)
                    r7 = 0
                    if (r15 == 0) goto L8b
                    java.lang.String r0 = "feature_name"
                    java.lang.String r5 = r15.optString(r0)
                    java.lang.String r0 = "value_type"
                    java.lang.String r1 = r15.optString(r0)
                    if (r1 == 0) goto L1b
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -1034364087: goto L64;
                        case -891985903: goto L6f;
                        case 3083190: goto L75;
                        case 3322014: goto L80;
                        default: goto L1b;
                    }
                L1b:
                    r10 = 201(0xc9, float:2.82E-43)
                L1d:
                    if (r5 == 0) goto L8b
                    java.lang.String r0 = "extra_params"
                    java.lang.Object r0 = r15.opt(r0)
                    if (r0 == 0) goto L62
                    java.lang.String r11 = r0.toString()
                L2b:
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.ArrayList r2 = new java.util.ArrayList
                    r2.<init>()
                    com.bytedance.pitaya.api.feature.store.PTYFeatureQuery r4 = new com.bytedance.pitaya.api.feature.store.PTYFeatureQuery
                    r8 = 0
                    r9 = 200(0xc8, float:2.8E-43)
                    r6 = r5
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                    r2.add(r4)
                    com.bytedance.pitaya.api.feature.store.PTYFeatureGroupQuery r1 = new com.bytedance.pitaya.api.feature.store.PTYFeatureGroupQuery
                    java.lang.String r0 = "portrait"
                    r1.<init>(r0, r2)
                    r3.add(r1)
                    com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance r0 = com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance.INSTANCE
                    com.bytedance.pitaya.api.feature.store.IFeatureStore r0 = r0.getFeatureStore()
                    com.bytedance.pitaya.api.feature.store.PTYModelInstance r0 = r0.getGroupFeature(r3, r8)
                    if (r0 == 0) goto L61
                    org.json.JSONObject r0 = r0.getFeatures()
                    if (r0 == 0) goto L61
                    java.lang.Object r7 = r0.opt(r5)
                L61:
                    return r7
                L62:
                    r11 = r7
                    goto L2b
                L64:
                    java.lang.String r0 = "number"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1b
                    r10 = 200(0xc8, float:2.8E-43)
                    goto L1d
                L6f:
                    java.lang.String r0 = "string"
                    r1.equals(r0)
                    goto L1b
                L75:
                    java.lang.String r0 = "dict"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1b
                    r10 = 202(0xca, float:2.83E-43)
                    goto L1d
                L80:
                    java.lang.String r0 = "list"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L1b
                    r10 = 203(0xcb, float:2.84E-43)
                    goto L1d
                L8b:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C133T.invoke(org.json.JSONObject, org.json.JSONArray, org.json.JSONObject):java.lang.Object");
            }
        }, new AbstractC20015013Cv() { // from class: X.133S
            public final String LIZIZ = "collect_from_feature_store";

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015013Cv, com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
            public final Object invoke(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
                int iOptInt;
                int iOptInt2;
                String string;
                JSONObject features;
                super.invoke(jSONObject, jSONArray, jSONObject2);
                if (jSONObject2 == null) {
                    return null;
                }
                String strOptString = jSONObject2.optString("feature_name");
                String strOptString2 = jSONObject2.optString("group_name");
                String strOptString3 = jSONObject2.optString("sub_feature_name");
                int iOptInt3 = -1;
                if (jSONObject2 != null) {
                    iOptInt = jSONObject2.optInt("query_type", -1);
                    iOptInt3 = jSONObject2.optInt("return_type", -1);
                } else {
                    iOptInt = -1;
                }
                if (jSONObject2 != null) {
                    iOptInt2 = jSONObject2.optInt("sample_range", 0);
                    Object objOpt = jSONObject2.opt("extra_params");
                    if (objOpt != null) {
                        string = objOpt.toString();
                    }
                    if (strOptString != null || strOptString2 == null || iOptInt < 0 || iOptInt3 < 0) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new PTYFeatureQuery(strOptString, strOptString, strOptString3, iOptInt2, iOptInt, iOptInt3, string));
                    arrayList.add(new PTYFeatureGroupQuery(strOptString2, arrayList2));
                    PTYModelInstance groupFeature = PTYFeatureStoreInstance.INSTANCE.getFeatureStore().getGroupFeature(arrayList, false);
                    if (groupFeature == null || (features = groupFeature.getFeatures()) == null) {
                        return null;
                    }
                    return features.opt(strOptString);
                }
                iOptInt2 = 0;
                string = null;
                return strOptString != null ? null : null;
            }
        }, new AbstractC20015013Cv() { // from class: X.13Cr
            public final String LIZIZ = "collect_from_kv_store";

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015013Cv, com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
            public final Object invoke(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
                IFeatureCore featureCore;
                IKVStore iKVStoreCreateKVStore;
                super.invoke(jSONObject, jSONArray, jSONObject2);
                String appId = ECAppInfoService.INSTANCE.getAppId();
                if (appId == null || jSONObject2 == null) {
                    return null;
                }
                String strOptString = jSONObject2.optString("key");
                String strOptString2 = jSONObject2.optString("business_name");
                if (strOptString == null || strOptString2 == null || (featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(appId)) == null || (iKVStoreCreateKVStore = featureCore.createKVStore(strOptString2)) == null) {
                    return null;
                }
                return iKVStoreCreateKVStore.getValueForKey(strOptString);
            }
        }, new AbstractC20015013Cv() { // from class: X.13Cs
            public final String LIZIZ = "collect_from_memory_cache";

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015013Cv, com.bytedance.pitaya.api.feature.PTYCustomSchemaFunction
            public final Object invoke(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
                IFeatureCore featureCore;
                IKVStore iKVStoreCreateInMemoryKVStore;
                super.invoke(jSONObject, jSONArray, jSONObject2);
                String appId = ECAppInfoService.INSTANCE.getAppId();
                if (appId == null || jSONObject2 == null) {
                    return null;
                }
                String strOptString = jSONObject2.optString("key");
                String strOptString2 = jSONObject2.optString("business_name");
                if (strOptString == null || strOptString2 == null || (featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(appId)) == null || (iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore(strOptString2)) == null) {
                    return null;
                }
                return iKVStoreCreateInMemoryKVStore.getValueForKey(strOptString);
            }
        }, new AbstractC20015213Cx<JSONObject>() { // from class: X.13Cy
            public final String LIZIZ = "pty.count";
            public final C1796740wkP LIZJ = new C1796740wkP();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<JSONObject> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<Float>() { // from class: X.13DE
            public final String LIZIZ = "pty.sum";
            public final C13DD LIZJ = new C13DD();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<Float>() { // from class: X.13D4
            public final String LIZIZ = "pty.max";
            public final C13DB LIZJ = new C13DB();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<Float>() { // from class: X.13D6
            public final String LIZIZ = "pty.min";
            public final C13DC LIZJ = new C13DC();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<Float>() { // from class: X.13D0
            public final String LIZIZ = "pty.avg";
            public final C13DA LIZJ = new C13DA();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<JSONObject>() { // from class: X.13D2
            public final String LIZIZ = "pty.get_raw_streams";
            public final C1796750wkQ LIZJ = new C1796750wkQ();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<JSONObject> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<Object>() { // from class: X.13D8
            public final String LIZIZ = "pty.seq";
            public final C13D9 LIZJ = new C13D9();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<Object> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<JSONArray>() { // from class: X.13DL
            public final String LIZIZ = "pty.seq_pair";
            public final C1796730wkO LIZJ = new C1796730wkO();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<JSONArray> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015213Cx<JSONArray>() { // from class: X.13DI
            public final String LIZIZ = "pty.seq_time";
            public final C13DG LIZJ = new C13DG();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015213Cx
            public final InterfaceC1796760wkR<JSONArray> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<JSONObject>() { // from class: X.13Cz
            public final String LIZIZ = "count_by_group";
            public final C1796740wkP LIZJ = new C1796740wkP();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<JSONObject> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<Float>() { // from class: X.13DK
            public final String LIZIZ = "sum_by_group";
            public final C13DD LIZJ = new C13DD();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<Float>() { // from class: X.13D5
            public final String LIZIZ = "max_by_group";
            public final C13DB LIZJ = new C13DB();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<Float>() { // from class: X.13D7
            public final String LIZIZ = "min_by_group";
            public final C13DC LIZJ = new C13DC();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<Float>() { // from class: X.13D1
            public final String LIZIZ = "avg_by_group";
            public final C13DA LIZJ = new C13DA();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<Float> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<JSONObject>() { // from class: X.13D3
            public final String LIZIZ = "raw_streams_by_group";
            public final C1796750wkQ LIZJ = new C1796750wkQ();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<JSONObject> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<Object>() { // from class: X.13DF
            public final String LIZIZ = "seq_by_group";
            public final C13D9 LIZJ = new C13D9();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<Object> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<JSONArray>() { // from class: X.13DM
            public final String LIZIZ = "seq_pair_by_group";
            public final C1796730wkO LIZJ = new C1796730wkO();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<JSONArray> LIZIZ() {
                return this.LIZJ;
            }
        }, new AbstractC20015113Cw<JSONArray>() { // from class: X.13DJ
            public final String LIZIZ = "seq_time_by_group";
            public final C13DG LIZJ = new C13DG();

            @Override // X.AbstractC20015013Cv
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20015113Cw
            public final InterfaceC1796760wkR<JSONArray> LIZIZ() {
                return this.LIZJ;
            }
        }});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (AbstractC20015013Cv abstractC20015013Cv : listListOf) {
            arrayList.add(TuplesKt.to(abstractC20015013Cv.LIZ(), abstractC20015013Cv));
        }
        LIZJ = arrayList;
        LIZLLL = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x010f A[Catch: JSONException -> 0x02c2, TryCatch #0 {JSONException -> 0x02c2, blocks: (B:41:0x0105, B:52:0x012d, B:54:0x013a, B:55:0x0141, B:56:0x0173, B:58:0x0180, B:59:0x0187, B:44:0x010f, B:46:0x011a, B:61:0x01bd, B:63:0x01c8, B:65:0x01d2, B:66:0x01d5, B:70:0x01fc, B:71:0x022b, B:73:0x0233, B:83:0x025f, B:84:0x0264, B:85:0x0284, B:87:0x028a), top: B:96:0x0105 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(java.util.List r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.clientai.feature.FeatureCollectFunctions.LIZ(java.util.List):org.json.JSONObject");
    }
}

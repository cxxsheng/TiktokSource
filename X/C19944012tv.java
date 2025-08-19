package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19944012tv extends C594802Dn {
    public static final C19944012tv g = new C19944012tv();
    public static final ConcurrentHashMap<String, SmartServiceConfig> h = new ConcurrentHashMap<>();

    @Override // X.C594802Dn
    public final void LJIILIIL() {
        super.LJIILIIL();
        C19946512uK.a.LIZ();
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C19943912tu.b.LIZJ(config);
        Iterator<Map.Entry<String, C19948612uf>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZJ(config);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r2.equals("phone") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r2.equals("static") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006e, code lost:
    
        if (r2.equals("common") == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        return X.C134Q.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r2.equals("ies_basic") == false) goto L4;
     */
    @Override // X.C594802Dn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19948612uf LJIIL(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "groupName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "feature_manager"
            com.ss.android.ugc.aweme.ml.infra.init.LaunchInitTaskImpl.LIZIZ(r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1969347631: goto L71;
                case -1354814997: goto L68;
                case -987979858: goto L5d;
                case -892481938: goto L54;
                case -794946676: goto L49;
                case 97198272: goto L3e;
                case 106642798: goto L35;
                case 565420774: goto L2a;
                case 729267099: goto L1f;
                case 923013318: goto L16;
                default: goto L11;
            }
        L11:
            X.12uf r0 = super.LJIIL(r2)
            return r0
        L16:
            java.lang.String r0 = "ies_basic"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7f
            goto L11
        L1f:
            java.lang.String r0 = "portrait"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            X.12tB r0 = X.C19939412tB.b
            return r0
        L2a:
            java.lang.String r0 = "feed_aweme"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            X.12tH r0 = X.C19940012tH.b
            return r0
        L35:
            java.lang.String r0 = "phone"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7c
            goto L11
        L3e:
            java.lang.String r0 = "fanta"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            X.12uG r0 = X.C19946112uG.b
            return r0
        L49:
            java.lang.String r0 = "crowd_type"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            X.12vG r0 = X.C19952312vG.b
            return r0
        L54:
            java.lang.String r0 = "static"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7c
            goto L11
        L5d:
            java.lang.String r0 = "pitaya"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            X.12wa r0 = X.C19960512wa.b
            return r0
        L68:
            java.lang.String r0 = "common"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7f
            goto L11
        L71:
            java.lang.String r0 = "manufacturer"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L11
            X.12tt r0 = X.C19943812tt.b
            return r0
        L7c:
            X.134Q r0 = X.C134Q.b
            return r0
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19944012tv.LJIIL(java.lang.String):X.12uf");
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        C19943912tu.b.LIZLLL(config, inputData);
        Iterator<Map.Entry<String, C19948612uf>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZLLL(config, inputData);
        }
        C199875132g.LJII(config.a, inputData);
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (Intrinsics.areEqual(featureName, "batch_feature")) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Runnable runnable = new Runnable() { // from class: X.12tp
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v6, types: [T, org.json.JSONObject] */
                @Override // java.lang.Runnable
                public final void run() {
                    String strOptString;
                    SmartSceneConfig smartSceneConfigLJIIJJI;
                    InputFeaturesConfig features;
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null && (strOptString = jSONObject2.optString("serviceName")) != null) {
                        InputFeaturesConfig features2 = null;
                        if (TextUtils.isEmpty(strOptString)) {
                            objectRef.element = null;
                            return;
                        }
                        C19944012tv c19944012tv = C19944012tv.g;
                        c19944012tv.getClass();
                        ConcurrentHashMap<String, SmartServiceConfig> concurrentHashMap = C19944012tv.h;
                        SmartServiceConfig smartServiceConfigLJ = concurrentHashMap.get(strOptString);
                        if (smartServiceConfigLJ == null) {
                            smartServiceConfigLJ = C19950212uv.LJ(strOptString, jSONObject);
                            if (smartServiceConfigLJ == null) {
                                return;
                            }
                            concurrentHashMap.put(strOptString, smartServiceConfigLJ);
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feature_filter_keys");
                            if (jSONArrayOptJSONArray != null && (smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(smartServiceConfigLJ)) != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && TextUtils.isEmpty(features.getFeatureFilterKeys())) {
                                features.setFeatureFilterKeyArray(jSONArrayOptJSONArray);
                            }
                            c19944012tv.LIZJ(smartServiceConfigLJ);
                        }
                        SmartServiceConfig smartServiceConfig = smartServiceConfigLJ;
                        SmartSceneConfig smartSceneConfigLJIIJJI2 = C199875132g.LJIIJJI(smartServiceConfig);
                        if (smartSceneConfigLJIIJJI2 != null) {
                            features2 = smartSceneConfigLJIIJJI2.getFeatures();
                        }
                        SmartInputData smartInputDataLIZLLL = C19950212uv.LIZLLL(jSONObject);
                        c19944012tv.LIZLLL(smartServiceConfig, smartInputDataLIZLLL);
                        Ref.ObjectRef<JSONObject> objectRef2 = objectRef;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ml#");
                        sb.append(strOptString);
                        objectRef2.element = C199875132g.LIZLLL(smartInputDataLIZLLL, StringBuilderCache.release(sb), features2);
                    }
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBatchFeature params: ");
            sb.append(jSONObject);
            C20012013Br.LIZ(runnable, StringBuilderCache.release(sb));
            return objectRef.element;
        }
        Object objLJFF = C19943912tu.b.LJFF(featureName, jSONObject);
        if (objLJFF != null) {
            return objLJFF;
        }
        Iterator<Map.Entry<String, C19948612uf>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            Object objLJFF2 = it.next().getValue().LJFF(featureName, jSONObject);
            if (objLJFF2 != null) {
                return objLJFF2;
            }
        }
        return null;
    }
}

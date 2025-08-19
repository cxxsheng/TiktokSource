package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.smart.api.IFeaturePool;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01sV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC513201sV implements IFeaturePool {
    public final HashMap<String, Object> LIZ = new HashMap<>();
    public final HashMap<String, Function0<Object>> LIZIZ = new HashMap<>();
    public final HashMap<String, WeakReference<Function0<Object>>> LIZJ = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeAllFeature() {
        this.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeAllFeatureAndProvider() {
        removeAllFeature();
        removeAllProvider();
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeAllProvider() {
        this.LIZIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public JSONObject getAllFeature() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.LIZ.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sma.fea4.poo.bas55", "galfea", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void addFeature(Map<String, ? extends Object> newFeaturesMap) {
        Intrinsics.checkNotNullParameter(newFeaturesMap, "newFeaturesMap");
        this.LIZ.putAll(newFeaturesMap);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final JSONObject getFeature(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        return getFeature(CollectionsKt__CollectionsJVMKt.listOf(featureKey));
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final List<?> getFeatureAsList(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        return (List) getFeatureAsClass(featureKey);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeFeature(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        this.LIZ.remove(featureKey);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeFeatureProvider(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        this.LIZIZ.remove(featureKey);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeWeakFeatureProvider(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        this.LIZJ.remove(featureKey);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeFeature(List<String> featureKeys) {
        Intrinsics.checkNotNullParameter(featureKeys, "featureKeys");
        Iterator<T> it = featureKeys.iterator();
        while (it.hasNext()) {
            this.LIZ.remove(it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeFeatureProvider(List<String> featureKeys) {
        Intrinsics.checkNotNullParameter(featureKeys, "featureKeys");
        Iterator<T> it = featureKeys.iterator();
        while (it.hasNext()) {
            this.LIZIZ.remove(it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void removeWeakFeatureProvider(List<String> featureKeys) {
        Intrinsics.checkNotNullParameter(featureKeys, "featureKeys");
        Iterator<T> it = featureKeys.iterator();
        while (it.hasNext()) {
            this.LIZJ.remove(it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void addFeatureProvider(Map<String, ? extends Function0<? extends Object>> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        for (Map.Entry<String, ? extends Function0<? extends Object>> entry : providers.entrySet()) {
            addFeatureProvider(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void addWeakFeatureProvider(Map<String, ? extends Function0<? extends Object>> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        for (Map.Entry<String, ? extends Function0<? extends Object>> entry : providers.entrySet()) {
            addWeakFeatureProvider(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final <T> T getFeatureAsClass(String featureKey) {
        T t2;
        Function0<Object> function0;
        T t3;
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        try {
            if (this.LIZ.containsKey(featureKey)) {
                T t4 = (T) this.LIZ.get(featureKey);
                if (t4 != null) {
                    return t4;
                }
            } else {
                if (this.LIZIZ.containsKey(featureKey)) {
                    Function0<Object> function02 = this.LIZIZ.get(featureKey);
                    if (function02 != null) {
                        t3 = (T) function02.invoke();
                    } else {
                        t3 = null;
                    }
                    if (t3 != null) {
                        return t3;
                    }
                    return null;
                }
                if (this.LIZJ.containsKey(featureKey)) {
                    WeakReference<Function0<Object>> weakReference = this.LIZJ.get(featureKey);
                    if (weakReference != null && (function0 = weakReference.get()) != null) {
                        t2 = (T) function0.invoke();
                    } else {
                        t2 = null;
                    }
                    if (t2 != null) {
                        return t2;
                    }
                    return null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sma.fea4.poo.bas55", "gfeaascla", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public JSONObject getFeature(List<String> featureKeys) {
        Object jSONString;
        Function0<Object> function0;
        Intrinsics.checkNotNullParameter(featureKeys, "featureKeys");
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : featureKeys) {
                if (this.LIZ.containsKey(str)) {
                    if (this.LIZ.get(str) instanceof String) {
                        jSONString = this.LIZ.get(str);
                    } else {
                        jSONString = FormatExtensionKtKt.toJSONString(this.LIZ.get(str));
                    }
                    jSONObject.putOpt(str, jSONString);
                } else {
                    Object jSONString2 = null;
                    if (this.LIZIZ.containsKey(str)) {
                        Function0<Object> function02 = this.LIZIZ.get(str);
                        if (function02 != null) {
                            jSONString2 = function02.invoke();
                        }
                        if (!(jSONString2 instanceof String)) {
                            jSONString2 = FormatExtensionKtKt.toJSONString(jSONString2);
                        }
                        jSONObject.putOpt(str, jSONString2);
                    } else if (this.LIZJ.containsKey(str)) {
                        WeakReference<Function0<Object>> weakReference = this.LIZJ.get(str);
                        if (weakReference != null) {
                            function0 = weakReference.get();
                        } else {
                            function0 = null;
                        }
                        if (function0 == null) {
                            removeWeakFeatureProvider(str);
                        }
                        if (function0 != null) {
                            jSONString2 = function0.invoke();
                        }
                        if (!(jSONString2 instanceof String)) {
                            jSONString2 = FormatExtensionKtKt.toJSONString(jSONString2);
                        }
                        jSONObject.putOpt(str, jSONString2);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sma.fea4.poo.bas55", "gfea", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void addFeature(String newFeatureKey, Object obj) {
        Intrinsics.checkNotNullParameter(newFeatureKey, "newFeatureKey");
        this.LIZ.put(newFeatureKey, obj);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void addFeatureProvider(String newFeatureKey, Function0<? extends Object> provider) {
        Intrinsics.checkNotNullParameter(newFeatureKey, "newFeatureKey");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZIZ.put(newFeatureKey, provider);
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.IFeaturePool
    public final void addWeakFeatureProvider(String newFeatureKey, Function0<? extends Object> provider) {
        Intrinsics.checkNotNullParameter(newFeatureKey, "newFeatureKey");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZJ.put(newFeatureKey, new WeakReference<>(provider));
    }
}

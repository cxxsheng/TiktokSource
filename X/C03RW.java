package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory.KeyValueSequenceFactory;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.factory.NoKeySequenceFactory;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03RW, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03RW {
    public static final Map<String, InterfaceC8321036u> LIZ = new LinkedHashMap();
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();

    static {
        Iterator it = ((ArrayList) C796002x1.LIZIZ).iterator();
        while (it.hasNext()) {
            SequenceConfig sequenceConfig = (SequenceConfig) it.next();
            LIZ.put(sequenceConfig.getKey(), LIZIZ(sequenceConfig));
        }
    }

    public static void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC8321036u interfaceC8321036u = (InterfaceC8321036u) ((LinkedHashMap) LIZ).get(key);
        if (interfaceC8321036u != null) {
            interfaceC8321036u.LIZJ();
        }
    }

    public static Object LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC8321036u interfaceC8321036u = (InterfaceC8321036u) ((LinkedHashMap) LIZ).get(key);
        if (interfaceC8321036u != null) {
            Object objLIZIZ = interfaceC8321036u.LIZIZ();
            if (objLIZIZ != null) {
                LIZIZ.put(key, objLIZIZ);
            }
            return objLIZIZ;
        }
        return null;
    }

    public static AbstractC884703Ra LIZIZ(final SequenceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        switch (config.getItemConfig().getStructType()) {
            case 1:
                return new KeyValueSequenceFactory(config);
            case 2:
                return new NoKeySequenceFactory(config);
            case 3:
                return new AbstractC884703Ra(config) { // from class: X.03RY
                    public final SequenceConfig LIZLLL;
                    public volatile JSONObject LJ;

                    @Override // X.InterfaceC8321036u
                    public final Object LIZIZ() {
                        return this.LJ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZLLL = config;
                    }

                    @Override // X.AbstractC884703Ra
                    public final void LJI(InterfaceC886103Ro scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        this.LJ = AbstractC884703Ra.LJFF(scene, this.LJ, this.LIZLLL);
                    }
                };
            case 4:
                return new AbstractC884703Ra(config) { // from class: X.03RU
                    public final ThreadSafeLinkedHashMap<String, Object> LIZLLL;

                    @Override // X.InterfaceC8321036u
                    public final Object LIZIZ() {
                        if (this.LIZLLL.isEmpty()) {
                            return null;
                        }
                        JSONArray jSONArray = new JSONArray();
                        Iterator<Map.Entry<String, Object>> it = this.LIZLLL.entrySet().iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next().getKey());
                        }
                        return jSONArray;
                    }

                    @Override // X.AbstractC884703Ra
                    public final void LJI(InterfaceC886103Ro scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        this.LIZLLL.put(scene.LIZ(), null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZLLL = new ThreadSafeLinkedHashMap<>(config.getItemSize());
                    }
                };
            case 5:
                return new AbstractC884703Ra(config) { // from class: X.03RV
                    public final SequenceConfig LIZLLL;
                    public final ThreadSafeLinkedHashMap<String, JSONArray> LJ;

                    @Override // X.InterfaceC8321036u
                    public final Object LIZIZ() throws JSONException {
                        if (this.LJ.isEmpty()) {
                            return null;
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (Map.Entry<String, JSONArray> entry : this.LJ.entrySet()) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(entry.getKey(), entry.getValue());
                            jSONArray.put(jSONObject);
                        }
                        return jSONArray;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZLLL = config;
                        this.LJ = new ThreadSafeLinkedHashMap<>(config.getItemSize());
                    }

                    @Override // X.AbstractC884703Ra
                    public final void LJI(InterfaceC886103Ro scene) {
                        JSONArray jSONArray;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        List<SequenceConfig> dynamicSubStruct = this.LIZLLL.getItemConfig().getDynamicSubStruct();
                        if (dynamicSubStruct != null) {
                            Iterator<T> it = dynamicSubStruct.iterator();
                            while (it.hasNext()) {
                                Object objLIZLLL = AbstractC884703Ra.LIZLLL(scene, (SequenceConfig) it.next());
                                if (!(objLIZLLL instanceof JSONArray) || (jSONArray = (JSONArray) objLIZLLL) == null || jSONArray.length() <= 0) {
                                    return;
                                } else {
                                    this.LJ.put(scene.LIZ(), jSONArray);
                                }
                            }
                        }
                    }
                };
            case 6:
                return new AbstractC884703Ra(config) { // from class: X.03RX
                    public final SequenceConfig LIZLLL;
                    public Object LJ;

                    @Override // X.InterfaceC8321036u
                    public final Object LIZIZ() {
                        return this.LJ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZLLL = config;
                    }

                    @Override // X.AbstractC884703Ra
                    public final void LJI(InterfaceC886103Ro scene) {
                        Object objFirstOrNull;
                        C885903Rm<?> c885903Rm;
                        Value value;
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        List<String> featureList = this.LIZLLL.getItemConfig().getFeatureList();
                        if (featureList != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) featureList)) != null && (c885903Rm = scene.getFeatures().get(objFirstOrNull)) != null && (value = c885903Rm.LIZIZ) != 0) {
                            this.LJ = value;
                        }
                    }
                };
            default:
                return new AbstractC884703Ra(config) { // from class: X.03RZ
                    @Override // X.InterfaceC8321036u
                    public final Object LIZIZ() {
                        return null;
                    }

                    @Override // X.AbstractC884703Ra, X.InterfaceC8321036u
                    public final void LIZJ() {
                    }

                    @Override // X.AbstractC884703Ra
                    public final void LJI(InterfaceC886103Ro scene) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config);
                        Intrinsics.checkNotNullParameter(config, "config");
                    }
                };
        }
    }
}

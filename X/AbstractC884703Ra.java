package X;

import Y.AComparatorS55S0000000_1;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC884703Ra implements InterfaceC8321036u {
    public final SequenceConfig LIZ;
    public final List<InterfaceC885603Rj> LIZIZ;
    public long LIZJ;

    public abstract void LJI(InterfaceC886103Ro interfaceC886103Ro);

    @Override // X.InterfaceC8321036u
    public Object LIZ() {
        return LIZIZ();
    }

    @Override // X.InterfaceC8321036u
    public void LIZJ() {
        List<? extends InterfaceC886103Ro> listSortedWith;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC885603Rj sceneSelector = (InterfaceC885603Rj) it.next();
            C886203Rp c886203Rp = C886203Rp.LIZ;
            Intrinsics.checkNotNullParameter(sceneSelector, "sceneSelector");
            List listLIZJ = C886203Rp.LIZJ(sceneSelector, false, c886203Rp);
            if (listLIZJ != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZJ, new AComparatorS55S0000000_1(45))) != null) {
                LJ(listSortedWith);
            }
        }
    }

    public AbstractC884703Ra(SequenceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = config.getItemConfig().getScenes().iterator();
        while (it.hasNext()) {
            final List list = (List) it.next();
            arrayList.add(new InterfaceC885603Rj() { // from class: X.03Rh
                @Override // X.InterfaceC885603Rj
                public final List<String> getScenes() {
                    return list;
                }
            });
        }
        List<String> extendSingleFeedScenes = this.LIZ.getItemConfig().getExtendSingleFeedScenes();
        if (extendSingleFeedScenes != null) {
            for (final String str : extendSingleFeedScenes) {
                arrayList.add(new InterfaceC885603Rj() { // from class: X.036c
                    @Override // X.InterfaceC885603Rj
                    public final List<String> getScenes() {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", str, "."});
                    }
                });
            }
        }
        this.LIZIZ = arrayList;
    }

    public final void LJ(List<? extends InterfaceC886103Ro> list) {
        Value value;
        String string;
        ArrayList<InterfaceC886103Ro> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC886103Ro) obj).getModifyTime() > this.LIZJ) {
                arrayList.add(obj);
            }
        }
        SequenceFilter filter = this.LIZ.getItemConfig().getFilter();
        if (filter != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                InterfaceC886103Ro interfaceC886103Ro = (InterfaceC886103Ro) next;
                Set<String> containFilter = filter.getContainFilter();
                if (containFilter != null) {
                    Iterator<T> it2 = containFilter.iterator();
                    while (it2.hasNext()) {
                        if (!interfaceC886103Ro.getFeatures().containsKey(it2.next())) {
                            break;
                        }
                    }
                }
                Map<String, Set<String>> valueFilter = filter.getValueFilter();
                if (valueFilter != null) {
                    for (Map.Entry<String, Set<String>> entry : valueFilter.entrySet()) {
                        C885903Rm<?> c885903Rm = interfaceC886103Ro.getFeatures().get(entry.getKey());
                        if (c885903Rm == null || (value = c885903Rm.LIZIZ) == 0 || (string = value.toString()) == null || !entry.getValue().contains(string)) {
                            break;
                        }
                    }
                }
                if (filter.getContainAnyFilter() != null) {
                    Iterator<T> it3 = filter.getContainAnyFilter().iterator();
                    while (it3.hasNext()) {
                        if (interfaceC886103Ro.getFeatures().containsKey(it3.next())) {
                        }
                    }
                }
                arrayList2.add(next);
            }
            arrayList = arrayList2;
        }
        for (InterfaceC886103Ro interfaceC886103Ro2 : arrayList) {
            LJI(interfaceC886103Ro2);
            this.LIZJ = Math.max(interfaceC886103Ro2.getModifyTime(), this.LIZJ);
        }
    }

    public static Object LIZLLL(InterfaceC886103Ro scene, SequenceConfig config) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(config, "config");
        AbstractC884703Ra abstractC884703RaLIZIZ = C03RW.LIZIZ(config);
        Iterator it = ((ArrayList) abstractC884703RaLIZIZ.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC885603Rj interfaceC885603Rj = (InterfaceC885603Rj) it.next();
            List<String> scenes = interfaceC885603Rj.getScenes();
            if (scenes != null && !scenes.isEmpty()) {
                C886203Rp c886203Rp = C886203Rp.LIZ;
                List listLIZJ = C886203Rp.LIZJ(interfaceC885603Rj, false, scene);
                if (listLIZJ != null && (listListOf = CollectionsKt___CollectionsKt.sortedWith(listLIZJ, new AComparatorS55S0000000_1(46))) != null) {
                    abstractC884703RaLIZIZ.LJ(listListOf);
                }
            } else {
                List<? extends InterfaceC886103Ro> listListOf = CollectionsKt__CollectionsJVMKt.listOf(scene);
                abstractC884703RaLIZIZ.LJ(listListOf);
            }
        }
        return abstractC884703RaLIZIZ.LIZIZ();
    }

    public static JSONObject LJFF(InterfaceC886103Ro scene, JSONObject jSONObject, SequenceConfig config) throws JSONException {
        Object objLIZ;
        List<OperatorConfig> list;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(config, "config");
        JSONObject jSONObject2 = new JSONObject();
        List<String> featureList = config.getItemConfig().getFeatureList();
        if (featureList != null) {
            for (String str : featureList) {
                Object obj = null;
                if (jSONObject != null) {
                    objLIZ = jSONObject.opt(str);
                } else {
                    objLIZ = null;
                }
                C885903Rm<?> c885903Rm = scene.getFeatures().get(str);
                if (c885903Rm != null) {
                    obj = c885903Rm.LIZIZ;
                }
                if (objLIZ != null) {
                    if (obj != null) {
                        Map<String, List<OperatorConfig>> mergeFeature = config.getItemConfig().getMergeFeature();
                        if (mergeFeature != null && (list = mergeFeature.get(str)) != null && !list.isEmpty()) {
                            objLIZ = C03SC.LIZ(objLIZ, obj, list);
                        }
                    }
                    if ((objLIZ instanceof String) || !StringsKt__StringsKt.isBlank((CharSequence) objLIZ)) {
                        jSONObject2.put(str, objLIZ);
                    }
                } else if (obj == null) {
                }
                objLIZ = obj;
                if (objLIZ instanceof String) {
                }
                jSONObject2.put(str, objLIZ);
            }
        }
        List<String> subStruct = config.getItemConfig().getSubStruct();
        if (subStruct != null) {
            for (String str2 : subStruct) {
                Object objLIZJ = C03RW.LIZJ(str2);
                if (objLIZJ != null) {
                    jSONObject2.put(str2, objLIZJ);
                }
            }
        }
        List<SequenceConfig> dynamicSubStruct = config.getItemConfig().getDynamicSubStruct();
        if (dynamicSubStruct != null) {
            for (SequenceConfig sequenceConfig : dynamicSubStruct) {
                Object objLIZLLL = LIZLLL(scene, sequenceConfig);
                if (objLIZLLL != null) {
                    jSONObject2.put(sequenceConfig.getKey(), objLIZLLL);
                }
            }
        }
        return jSONObject2;
    }
}

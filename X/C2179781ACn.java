package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.hunter.model.HunterConfigCollection;
import com.bytedance.ies.hunter.model.TargetPage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;

@ABKey("hunter_config_collection")
/* renamed from: X.1ACn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179781ACn {
    public static final HunterConfigCollection[] LIZ;
    public static final List<HunterConfigCollection> LIZIZ;
    public static final Map<String, Set<HunterConfigCollection>> LIZJ;

    static {
        HunterConfigCollection[] hunterConfigCollectionArr = new HunterConfigCollection[0];
        HunterConfigCollection[] hunterConfigCollectionArr2 = (HunterConfigCollection[]) ABManager.getInstance().getValueSafely(true, "hunter_config_collection", 31744, HunterConfigCollection[].class, hunterConfigCollectionArr);
        if (hunterConfigCollectionArr2 != null) {
            hunterConfigCollectionArr = hunterConfigCollectionArr2;
        }
        LIZ = hunterConfigCollectionArr;
        LIZIZ = new ArrayList();
        LIZJ = new LinkedHashMap();
    }

    @JvmStatic
    public static final synchronized List<HunterConfigCollection> LIZ() {
        List<HunterConfigCollection> list = LIZIZ;
        if (!list.isEmpty()) {
            return list;
        }
        CollectionsKt__MutableCollectionsKt.addAll(list, LIZ);
        HunterConfigCollection[] hunterConfigCollectionArr = C2179731ACi.LIZ;
        CollectionsKt__MutableCollectionsKt.addAll(list, C2179731ACi.LIZ);
        HunterConfigCollection[] hunterConfigCollectionArr2 = C2179741ACj.LIZ;
        CollectionsKt__MutableCollectionsKt.addAll(list, C2179741ACj.LIZ);
        HunterConfigCollection[] hunterConfigCollectionArr3 = C2179751ACk.LIZ;
        CollectionsKt__MutableCollectionsKt.addAll(list, C2179751ACk.LIZ);
        HunterConfigCollection[] hunterConfigCollectionArr4 = C2179761ACl.LIZ;
        CollectionsKt__MutableCollectionsKt.addAll(list, C2179761ACl.LIZ);
        HunterConfigCollection[] hunterConfigCollectionArr5 = C2179771ACm.LIZ;
        CollectionsKt__MutableCollectionsKt.addAll(list, C2179771ACm.LIZ);
        for (HunterConfigCollection hunterConfigCollection : list) {
            TargetPage[] targetPageCollection = hunterConfigCollection.getTargetPageCollection();
            if (targetPageCollection != null) {
                for (TargetPage targetPage : targetPageCollection) {
                    String channel = targetPage.getChannel();
                    if (channel != null) {
                        List<String> bundles = targetPage.getBundles();
                        if (bundles == null) {
                            bundles = CollectionsKt__CollectionsJVMKt.listOf(targetPage.getBundle());
                        }
                        for (String str : bundles) {
                            if (str != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(channel);
                                sb.append('/');
                                sb.append(str);
                                String strRelease = StringBuilderCache.release(sb);
                                Map<String, Set<HunterConfigCollection>> map = LIZJ;
                                if (((LinkedHashMap) map).get(strRelease) == null) {
                                    map.put(strRelease, new LinkedHashSet());
                                }
                                Set set = (Set) ((LinkedHashMap) map).get(strRelease);
                                if (set != null) {
                                    set.add(hunterConfigCollection);
                                }
                            }
                        }
                    }
                }
            }
        }
        return LIZIZ;
    }
}

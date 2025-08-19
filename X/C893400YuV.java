package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893400YuV {
    public static final Map<String, ISearchDynamicAbility.IFactory> LIZ = new LinkedHashMap();
    public static final Map<String, ISearchDynamicAbility.IFactory> LIZIZ = new LinkedHashMap();

    static {
        ServiceManager.get();
        Set<ISearchDynamicAbility.IFactory> setCom_ss_android_ugc_aweme_search_dynamic_core_ability_ISearchDynamicAbility$IFactory = MonsterSingleTon.com_ss_android_ugc_aweme_search_dynamic_core_ability_ISearchDynamicAbility$IFactory(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_search_dynamic_core_ability_ISearchDynamicAbility$IFactory, "getServices(...)");
        for (ISearchDynamicAbility.IFactory iFactory : setCom_ss_android_ugc_aweme_search_dynamic_core_ability_ISearchDynamicAbility$IFactory) {
            String name = iFactory.getName();
            Map<String, ISearchDynamicAbility.IFactory> map = LIZ;
            if (!map.containsKey(name)) {
                if (iFactory.getScope() == 0) {
                    LIZIZ.put(name, iFactory);
                }
                map.put(name, iFactory);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("multi ability name!: ");
                sb.append(name);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZ(Set optionalAbilityList, Set basicAbilityBlackList, SearchAbilityDispatcher owner) {
        ISearchDynamicAbility iSearchDynamicAbilityCreate;
        Intrinsics.checkNotNullParameter(optionalAbilityList, "optionalAbilityList");
        Intrinsics.checkNotNullParameter(basicAbilityBlackList, "basicAbilityBlackList");
        Intrinsics.checkNotNullParameter(owner, "owner");
        for (Map.Entry entry : ((LinkedHashMap) LIZIZ).entrySet()) {
            if (!basicAbilityBlackList.contains(entry.getKey())) {
                owner.LJIIJJI(((ISearchDynamicAbility.IFactory) entry.getValue()).create());
            }
        }
        Iterator it = optionalAbilityList.iterator();
        while (it.hasNext()) {
            ISearchDynamicAbility.IFactory iFactory = (ISearchDynamicAbility.IFactory) ((LinkedHashMap) LIZ).get(it.next());
            if (iFactory != null) {
                if (iFactory.getScope() != 0) {
                    iSearchDynamicAbilityCreate = iFactory.create();
                }
            } else {
                iSearchDynamicAbilityCreate = null;
            }
            owner.LJIIJJI(iSearchDynamicAbilityCreate);
        }
    }
}

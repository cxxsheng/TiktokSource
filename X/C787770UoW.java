package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.plato.ab.AbilityCacheFixAB;
import com.ss.android.ugc.aweme.feed.plato.common.AbilityCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787770UoW {
    public static final Map<Class<?>, AbilityCache<?>> LIZ = new LinkedHashMap();

    public static final IAbility LIZ(FragmentActivity activity, Class clazz) {
        IAbility iAbilityLJFF;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object abilityCache = linkedHashMap.get(clazz);
        if (abilityCache == null) {
            abilityCache = new AbilityCache(clazz);
            linkedHashMap.put(clazz, abilityCache);
        }
        AbilityCache abilityCache2 = (AbilityCache) abilityCache;
        if (((Number) AbilityCacheFixAB.LIZ.getValue()).intValue() == 1) {
            iAbilityLJFF = (IAbility) ((LinkedHashMap) abilityCache2.LIZIZ).get(activity);
            if (iAbilityLJFF == null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                Class<T> cls = abilityCache2.LIZ;
                c788130Up6.getClass();
                iAbilityLJFF = C788130Up6.LJFF(cls, activity);
                if (iAbilityLJFF != null) {
                    abilityCache2.LIZIZ.put(activity, iAbilityLJFF);
                    abilityCache2.LIZ(activity);
                }
            }
        } else {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) abilityCache2.LIZIZ;
            Object objLJFF = linkedHashMap2.get(activity);
            if (objLJFF == null) {
                C788130Up6 c788130Up62 = C788130Up6.LIZ;
                Class<T> cls2 = abilityCache2.LIZ;
                c788130Up62.getClass();
                objLJFF = C788130Up6.LJFF(cls2, activity);
                abilityCache2.LIZIZ.put(activity, objLJFF);
                abilityCache2.LIZ(activity);
                linkedHashMap2.put(activity, objLJFF);
            }
            iAbilityLJFF = (IAbility) objLJFF;
        }
        if (!(iAbilityLJFF instanceof IAbility)) {
            return null;
        }
        return iAbilityLJFF;
    }
}

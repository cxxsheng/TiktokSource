package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505120Jkh {
    public static final Map<String, List<Effect>> LIZ = new ConcurrentHashMap();
    public static final Map<String, List<EffectCategoryModel>> LIZIZ = new ConcurrentHashMap();

    public static boolean LIZJ(String panel) {
        Collection collection;
        Intrinsics.checkNotNullParameter(panel, "panel");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        if (!concurrentHashMap.containsKey(panel) || (collection = (Collection) concurrentHashMap.get(panel)) == null || collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public static List LIZIZ(List effectIds) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        ArrayList arrayList = new ArrayList();
        Iterator it = effectIds.iterator();
        while (it.hasNext()) {
            Effect effectLIZ = LIZ((String) it.next());
            if (effectLIZ != null) {
                arrayList.add(effectLIZ);
            }
        }
        return arrayList;
    }

    public static Effect LIZ(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        if (concurrentHashMap.isEmpty()) {
            return null;
        }
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            for (Effect effect : (List) it.next()) {
                if (Intrinsics.areEqual(effect.getEffect_id(), effectId)) {
                    return effect;
                }
            }
        }
        return null;
    }
}

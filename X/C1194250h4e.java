package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ec_search_ab_animation_guide_settings")
/* renamed from: X.0h4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194250h4e {

    @Group(isDefault = true, value = "默认不生效")
    public static final Map<String, Object> LIZ;
    public static final Map<String, Object> LIZIZ;
    public static final boolean LIZJ;
    public static final Object LIZLLL;
    public static final int LJ;
    public static final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean bool = Boolean.FALSE;
        linkedHashMap.put("is_enable", bool);
        LIZ = linkedHashMap;
        ?? r0 = (Map) ABManager.getInstance().getValueSafely(true, "ec_search_ab_animation_guide_settings", 31744, Map.class, linkedHashMap);
        if (r0 != 0) {
            linkedHashMap = r0;
        }
        LIZIZ = linkedHashMap;
        Object obj = linkedHashMap.get("is_enable");
        if (obj == null) {
            obj = bool;
        }
        LIZJ = ((Boolean) obj).booleanValue();
        LIZLLL = linkedHashMap.get("day_control");
        Object obj2 = linkedHashMap.get("count_control");
        if (obj2 == null) {
            obj2 = 1;
        }
        Integer num = NumberOperationKt.toInt(obj2);
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        LJ = num.intValue();
        ?? r02 = linkedHashMap.get("check_crowd");
        if (r02 != 0) {
            bool = r02;
        }
        LJFF = bool.booleanValue();
    }

    public static void LIZ(String str) {
        C1221010hlo c1221010hloLJ = C2201991Azy.LJ();
        Set<String> stringSet = c1221010hloLJ.LIZ.getStringSet(str, new HashSet());
        stringSet.add(String.valueOf(System.currentTimeMillis()));
        C2201991Azy.LJ().LJ().putStringSet(str, stringSet).apply();
    }
}

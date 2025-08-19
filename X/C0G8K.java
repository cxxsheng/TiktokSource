package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8K, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G8K {
    public static Long LIZJ;
    public static String LIZLLL;
    public static boolean LJFF;
    public static final HashMap<String, Integer> LIZ = new HashMap<>();
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static float LJ = 1.0f;
    public static final Keva LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("new_pendant_playlet_speed_keva", 1);

    public static Float LIZIZ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            LIZLLL = str;
            HashMap<String, Integer> map = LIZ;
            if (!map.keySet().contains(str)) {
                map.put(str, 0);
                LJ = ((Number) list.get(0)).floatValue();
                return (Float) list.get(0);
            }
            return LIZ(str, list);
        }
        return null;
    }

    public static Float LIZ(String seriesId, List list) {
        boolean z;
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        int iIntValue = 0;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        HashMap<String, Integer> map = LIZ;
        if (!map.keySet().contains(seriesId)) {
            return null;
        }
        Integer num = map.get(seriesId);
        if (num != null) {
            iIntValue = num.intValue();
        }
        int i = iIntValue + 1;
        if (i < list.size()) {
            map.put(seriesId, Integer.valueOf(i));
            LJ = ((Number) list.get(i)).floatValue();
            return (Float) list.get(i);
        }
        LJ = ((Number) CollectionsKt___CollectionsKt.last(list)).floatValue();
        return (Float) CollectionsKt___CollectionsKt.last(list);
    }
}

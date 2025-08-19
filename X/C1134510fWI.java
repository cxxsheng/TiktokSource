package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fWI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134510fWI {
    public static volatile boolean LIZ;
    public static Long LIZLLL;
    public static String LJ;
    public static String LJFF;
    public static NormalizedExtendData LJII;
    public static final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public static final HashSet<String> LIZJ = new HashSet<>();
    public static float LJI = 1.0f;
    public static final Keva LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("pendant_playlet_speed_keva", 1);

    public static Float LIZIZ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            LJ = str;
            HashMap<String, Integer> map = LIZIZ;
            if (!map.keySet().contains(str)) {
                map.put(str, 0);
                LJI = ((Number) list.get(0)).floatValue();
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
        HashMap<String, Integer> map = LIZIZ;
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
            LJI = ((Number) list.get(i)).floatValue();
            return (Float) list.get(i);
        }
        LJI = ((Number) CollectionsKt___CollectionsKt.last(list)).floatValue();
        return (Float) CollectionsKt___CollectionsKt.last(list);
    }
}

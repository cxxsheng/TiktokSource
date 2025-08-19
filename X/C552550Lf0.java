package X;

import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552550Lf0 {
    public static final ConcurrentHashMap<Integer, C552500Lev> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C552500Lev> LIZIZ = new ConcurrentHashMap<>();
    public static String LIZJ;

    public static List LIZ() {
        Collection collectionValues = LIZIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    public static HashMap LIZIZ() {
        IMKevaConfig.Companion.getClass();
        HashMap map = (HashMap) GsonUtil.LJIIIIZZ(C1750190vXK.LIZ().getStreakPetWidgetUidMap(), new TypeToken<HashMap<Integer, String>>() { // from class: X.01nv
        }.getType());
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public static void LIZJ(int i, String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (i == 0) {
            return;
        }
        HashMap mapLIZIZ = LIZIZ();
        mapLIZIZ.put(Integer.valueOf(i), secUid);
        String strLJIIIZ = GsonUtil.LJIIIZ(mapLIZIZ);
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setStreakPetWidgetUidMap(strLJIIIZ);
    }
}

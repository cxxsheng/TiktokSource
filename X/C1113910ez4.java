package X;

import com.ss.android.ugc.aweme.profile.api.CollectTabCategorySortApi;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* renamed from: X.0ez4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113910ez4 {
    public static Observable LIZIZ(CollectTabCategorySortApi collectTabCategorySortApi, String str, String str2) {
        return collectTabCategorySortApi.getCollectTabDetail(0, str, str2, true, String.valueOf(C997103oM.LIZ.LJIIIIZZ));
    }

    public static Single LIZ(CollectTabCategorySortApi collectTabCategorySortApi, String str, String str2, boolean z, Map map, int i) {
        Map map2 = map;
        boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        String strValueOf = null;
        if ((i & 16) != 0) {
            map2 = null;
        }
        if ((i & 32) != 0) {
            strValueOf = String.valueOf(C997103oM.LIZ.LJIIIIZZ);
        }
        return collectTabCategorySortApi.getCollectTabCategorySort(str, str2, 0, z2, map2, strValueOf);
    }
}

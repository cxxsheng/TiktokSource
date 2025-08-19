package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.service.SearchAiUiService;

/* renamed from: X.0h0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191840h0l {
    public static final /* synthetic */ int LIZ = 0;

    public static ISearchAiService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAiService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAiService) serviceFromMap;
        }
        return SearchAiService.LJI();
    }

    public static ISearchAiUiService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAiUiService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAiUiService) serviceFromMap;
        }
        return SearchAiUiService.LJFF();
    }
}

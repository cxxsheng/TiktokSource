package X;

import com.ss.android.ugc.aweme.discover.model.SearchMiddlePageInfo;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0gHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163810gHY {
    public static final Map<String, C0ZDI> LIZ;

    static {
        SearchMiddlePageInfo.Companion.getClass();
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(SearchMiddlePageInfo.GENERAL_TAB_SCENE, new C0ZDI() { // from class: X.0gHZ
            @Override // X.C0ZDI
            public final String getEnterPage() {
                return "general_search_middle_page";
            }

            @Override // X.C0ZDI
            public final String getTargetType() {
                return "general";
            }
        }), TuplesKt.to(SearchMiddlePageInfo.POI_TAB_SCENE, new C0ZDI() { // from class: X.0gHb
            @Override // X.C0ZDI
            public final String getEnterPage() {
                return "poi_search_middle_page";
            }

            @Override // X.C0ZDI
            public final String getTargetType() {
                return "poi";
            }
        }), TuplesKt.to(SearchMiddlePageInfo.GOODS_TAB_SCENE, new C0ZDI() { // from class: X.0gHa
            @Override // X.C0ZDI
            public final String getEnterPage() {
                return "ecom_search_middle_page";
            }

            @Override // X.C0ZDI
            public final String getTargetType() {
                return "goods";
            }
        }));
    }
}

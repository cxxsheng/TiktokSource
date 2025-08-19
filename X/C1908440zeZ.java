package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908440zeZ {
    public final DitoPoiApi LIZ(String uuid, Map map) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new DitoPoiApi(uuid, true, map, null);
    }

    public final C1908380zeT LIZIZ(PoiBundle poiBundle, String viewStyle, String layoutStyle, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(viewStyle, "viewStyle");
        Intrinsics.checkNotNullParameter(layoutStyle, "layoutStyle");
        C1908380zeT c1908380zeT = new C1908380zeT(null, 31);
        c1908380zeT.LIZ = "poi_detail";
        c1908380zeT.LIZIZ.putAll(C207647167e.LIZ(poiBundle));
        c1908380zeT.LIZIZ.put("poi_modal_view_style", viewStyle);
        c1908380zeT.LIZIZ.put("poi_page_layout_style", layoutStyle);
        c1908380zeT.LIZIZ.put("font_scale", Float.valueOf(HostServiceUtilsKt.LJIL().LIZJ()));
        if (map != null) {
            c1908380zeT.LIZIZ.putAll(map);
        }
        return c1908380zeT;
    }
}

package X;

import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342251Gfc {
    public C2321491FnE LIZ;
    public final String LIZIZ;
    public boolean LIZJ;

    public final boolean LIZ(Object obj, String str) {
        List<? extends Object> listListOf;
        if (this.LIZ.getLoadStatus() != 2 || !this.LIZJ) {
            return false;
        }
        C2321491FnE c2321491FnE = this.LIZ;
        if (obj != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(obj);
        } else {
            listListOf = null;
        }
        c2321491FnE.onEvent(str, listListOf);
        return true;
    }

    public C2342251Gfc(C2321491FnE trackerView, String uniqueKey) {
        String strLJII;
        Intrinsics.checkNotNullParameter(trackerView, "trackerView");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = trackerView;
        this.LIZIZ = uniqueKey;
        if (trackerView.getLoadStatus() == 3 || this.LIZ.getLoadStatus() == 0) {
            if (C3290019h.LIZ()) {
                strLJII = C2342311Gfi.LJIIIZ();
            } else {
                strLJII = C2342311Gfi.LJII();
            }
            if (strLJII.length() != 0) {
                C2321491FnE.LIZ(this.LIZ, strLJII, null, 0, 6);
            }
        }
        this.LIZJ = C3290019h.LIZ();
    }

    public final boolean LIZIZ(int i, String clickType, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        return LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("index", Integer.valueOf(i)), TuplesKt.to("click_type", clickType), TuplesKt.to("tracking_params", map)), "shelfCardClick");
    }

    public final boolean LIZJ(int i, int i2, int i3, List<? extends Map<String, ? extends Object>> tagsContentViewSizeList) {
        Intrinsics.checkNotNullParameter(tagsContentViewSizeList, "tagsContentViewSizeList");
        if (i2 < 0) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int i4 = i2 + 1;
        while (i < i4) {
            arrayList.add(Integer.valueOf(i));
            i++;
        }
        linkedHashMap.put("index_list", arrayList);
        String str = C2342051GfI.LIZ;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("shelf_cycle_uuid", str);
        linkedHashMap.put("real_card_dynamic_type", String.valueOf(i3));
        linkedHashMap.put("tags_content_view_size_list", tagsContentViewSizeList);
        return LIZ(linkedHashMap, "shelfCardShow");
    }

    public final boolean LIZLLL(C2342241Gfb c2342241Gfb, boolean z, String str, String str2, String str3, String str4) {
        if (c2342241Gfb == null || this.LIZ.getLoadStatus() != 2) {
            return false;
        }
        if (!z && !this.LIZJ) {
            return false;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("server_data", c2342241Gfb.LJI));
        if (z) {
            this.LIZJ = true;
            mapMutableMapOf.put("room_data", C2340461Gcj.LIZ(this.LIZIZ));
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("page_type", Integer.valueOf(c2342241Gfb.LJIIIIZZ));
            pairArr[1] = TuplesKt.to("shelf_action_type", Integer.valueOf(c2342241Gfb.LIZ));
            pairArr[2] = TuplesKt.to("shelf_data_type", Integer.valueOf(c2342241Gfb.LIZIZ));
            pairArr[3] = TuplesKt.to("is_location_enabled", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
            if (str2 == null) {
                str2 = "";
            }
            pairArr[4] = TuplesKt.to("data_cache_type", str2);
            if (str3 == null) {
                str3 = "";
            }
            pairArr[5] = TuplesKt.to("page_source", str3);
            pairArr[6] = TuplesKt.to("room_unique_key", this.LIZIZ);
            pairArr[7] = TuplesKt.to("shelf_id", String.valueOf(c2342241Gfb.LJIIIIZZ));
            if (str4 == null) {
                str4 = "";
            }
            pairArr[8] = TuplesKt.to("shelf_from_position", str4);
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (str != null) {
                mapMutableMapOf2.put("btm_page_id", str);
            }
            Map mapLJIILLIIL = C2342311Gfi.LJIILLIIL();
            if (mapLJIILLIIL != null) {
                mapMutableMapOf2.put("settings", mapLJIILLIIL);
            }
            mapMutableMapOf.put("native_data", mapMutableMapOf2);
        } else {
            if (this.LIZJ) {
            }
            return true;
        }
        this.LIZ.onEvent("shelfDataUpdate", CollectionsKt__CollectionsJVMKt.listOf(mapMutableMapOf));
        return true;
    }
}

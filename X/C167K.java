package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.167K, reason: invalid class name */
/* loaded from: classes38.dex */
public class C167K extends AbstractC781320Ue7 {
    public Map<String, String> LJIJI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public final String LJIILL = "";
    public String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public final JSONObject LJIJ = new JSONObject();
    public String LJIJJ = "";
    public String LJIJJLI = "";

    public final void LJFF() {
        this.LJIJJ = null;
    }

    public void LIZLLL(FeedParam feedParam) {
        Map<String, String> trackerData;
        if (feedParam == null) {
            return;
        }
        this.LJFF = feedParam.getBackendType();
        this.LJII = feedParam.getCityCode();
        this.LJIIZILJ = feedParam.getMentionedUserId();
        PoiFeedParam poiFeedParam = feedParam.getPoiFeedParam();
        if (poiFeedParam != null) {
            trackerData = poiFeedParam.getTrackerData();
        } else {
            trackerData = null;
        }
        this.LJIJI = trackerData;
    }

    public final void LJ(PoiStruct poiStruct) {
        String str;
        String productType;
        if (poiStruct == null) {
            return;
        }
        this.LIZ = poiStruct.poiId;
        this.LJ = String.valueOf(poiStruct.typeCode);
        this.LJFF = "";
        this.LIZIZ = poiStruct.getBackendTypeCode();
        this.LIZJ = poiStruct.getCityCode();
        if (StringsKt__StringsJVMKt.equals(poiStruct.getCityCode(), C1006140cBF.LIZJ(), true)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        this.LIZLLL = str;
        PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
        String productBizline = null;
        if (poiExtJsonStruct != null) {
            productType = poiExtJsonStruct.getProductType();
        } else {
            productType = null;
        }
        this.LJIIIZ = productType;
        PoiExtJsonStruct poiExtJsonStruct2 = poiStruct.poiJsonStruct;
        if (poiExtJsonStruct2 != null) {
            productBizline = poiExtJsonStruct2.getProductBizline();
        }
        this.LJIIJ = productBizline;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C167K.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public void LIZIZ(Map<String, String> map, String str) {
        Set<String> setKeySet;
        String str2;
        String string;
        if (map != null) {
            AbstractC781320Ue7.LIZ(this.LIZ, "poi_id", map);
            AbstractC781320Ue7.LIZ(this.LIZIZ, "poi_backend_type", map);
            AbstractC781320Ue7.LIZ(this.LIZJ, "poi_city", map);
            AbstractC781320Ue7.LIZ(this.LIZLLL, "poi_device_samecity", map);
            AbstractC781320Ue7.LIZ(this.LJ, "poi_type", map);
            AbstractC781320Ue7.LIZ(this.LJFF, "poi_channel", map);
            AbstractC781320Ue7.LIZ(this.LJII, "city_info", map);
            AbstractC781320Ue7.LIZ(this.LJIIIIZZ, "distance_info", map);
            AbstractC781320Ue7.LIZ(this.LJIIJ, "product_bizline", map);
            AbstractC781320Ue7.LIZ(this.LJIIIZ, "product_type", map);
            AbstractC781320Ue7.LIZ(this.LJIIJJI, "page_poi_id", map);
            AbstractC781320Ue7.LIZ(this.LJIIL, "page_poi_backend_type", map);
            AbstractC781320Ue7.LIZ(this.LJIILIIL, "page_poi_device_samecity", map);
            AbstractC781320Ue7.LIZ(this.LJIILJJIL, "page_poi_city", map);
            AbstractC781320Ue7.LIZ(this.LJIILL, "page_type", map);
            Iterator<String> itKeys = this.LJIJ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = this.LJIJ.opt(next);
                if (objOpt != null && (string = objOpt.toString()) != null) {
                    Intrinsics.checkNotNull(next);
                    AbstractC781320Ue7.LIZ(string, next, map);
                }
            }
            Map<String, String> map2 = this.LJIJI;
            if (map2 != null && (setKeySet = map2.keySet()) != null) {
                for (String str3 : setKeySet) {
                    Map<String, String> map3 = this.LJIJI;
                    if (map3 == null || (str2 = map3.get(str3)) == null) {
                        str2 = null;
                    }
                    AbstractC781320Ue7.LIZ(str2, str3, map);
                }
            }
        }
    }
}

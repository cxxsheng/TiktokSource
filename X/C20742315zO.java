package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;

/* renamed from: X.15zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20742315zO {
    public static C20739615yx LIZ(Aweme aweme, Context context, String str, FeedParam feedParam) {
        PoiServiceButtonStruct poiServiceButtonStruct;
        Integer schemaType;
        String url;
        Integer numValueOf;
        String poiId;
        String aid;
        String poiBackendType;
        String cityCode;
        boolean zLIZ;
        String eventType;
        SimplePoiInfoStruct simplePoiInfoStruct;
        SimplePoiInfoStruct simplePoiInfoStruct2;
        SimplePoiInfoStruct simplePoiInfoStruct3;
        SimplePoiInfoStruct simplePoiInfoStruct4;
        String url2 = null;
        if (aweme != null && (simplePoiInfoStruct4 = aweme.getSimplePoiInfoStruct()) != null) {
            poiServiceButtonStruct = simplePoiInfoStruct4.getPoiServiceButtonStruct();
        } else {
            poiServiceButtonStruct = null;
        }
        if (poiServiceButtonStruct != null) {
            schemaType = poiServiceButtonStruct.getSchemaType();
            url = poiServiceButtonStruct.getUrl();
        } else {
            schemaType = null;
            url = null;
        }
        String productId = null;
        Integer productType = null;
        PoiSpu poiSpu = new PoiSpu(schemaType, url, null);
        if (poiServiceButtonStruct != null) {
            productId = poiServiceButtonStruct.getProductId();
            productType = poiServiceButtonStruct.getProductType();
            numValueOf = Integer.valueOf(poiServiceButtonStruct.getPlatformSource());
        } else {
            numValueOf = null;
        }
        C207643167a c207643167a = new C207643167a();
        if (aweme != null && (simplePoiInfoStruct3 = aweme.getSimplePoiInfoStruct()) != null) {
            poiId = simplePoiInfoStruct3.getPoiId();
        } else {
            poiId = null;
        }
        c207643167a.LJII = poiId;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c207643167a.LJJIFFI = aid;
        if (aweme != null && (simplePoiInfoStruct2 = aweme.getSimplePoiInfoStruct()) != null) {
            poiBackendType = simplePoiInfoStruct2.getPoiBackendType();
        } else {
            poiBackendType = null;
        }
        c207643167a.LJJJLIIL = poiBackendType;
        if (aweme != null && (simplePoiInfoStruct = aweme.getSimplePoiInfoStruct()) != null) {
            cityCode = simplePoiInfoStruct.getCityCode();
        } else {
            cityCode = null;
        }
        c207643167a.LJJJLL = cityCode;
        if (aweme != null) {
            zLIZ = C1489110okE.LIZ(aweme);
        } else {
            zLIZ = false;
        }
        c207643167a.LJLJLLL = zLIZ;
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        c207643167a.LJIILIIL = eventType;
        c207643167a.LLJIJIL = str;
        PoiBundle poiBundleLJI = c207643167a.LJI();
        if (poiServiceButtonStruct != null) {
            url2 = poiServiceButtonStruct.getUrl();
        }
        return new C20739615yx(aweme, poiSpu, productId, numValueOf, productType, context, poiBundleLJI, url2, 128);
    }
}

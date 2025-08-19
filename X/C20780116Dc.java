package X;

import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeFeedExtraParams;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedBusinessDiscountReqStruct;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveySourceType;

/* renamed from: X.16Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20780116Dc {
    public static final /* synthetic */ int LJII = 0;
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final PoiAwemeFeedExtraParams LJI;

    public C20780116Dc(C20780616Dh c20780616Dh) {
        String str;
        PoiAwemeFeedExtraParams poiAwemeFeedExtraParams;
        this.LIZJ = 20;
        this.LIZ = c20780616Dh.LIZ;
        this.LIZIZ = c20780616Dh.LIZIZ;
        this.LIZJ = c20780616Dh.LIZJ;
        this.LIZLLL = c20780616Dh.LIZLLL;
        String str2 = c20780616Dh.LJ;
        if (str2 != null && str2.length() != 0) {
            str = c20780616Dh.LJ;
        } else {
            str = "";
        }
        this.LJ = str;
        String str3 = c20780616Dh.LJFF;
        if (str3 != null && str3.length() != 0) {
            String str4 = c20780616Dh.LJFF;
            this.LJFF = str4;
            if (str4 != null) {
                poiAwemeFeedExtraParams = (PoiAwemeFeedExtraParams) GsonProtectorUtils.fromJson(new Gson(), str4, PoiAwemeFeedExtraParams.class);
            } else {
                poiAwemeFeedExtraParams = null;
            }
            this.LJI = poiAwemeFeedExtraParams;
            return;
        }
        PoiAwemeFeedExtraParams poiAwemeFeedExtraParams2 = new PoiAwemeFeedExtraParams(SimpleLocationHelper.Companion.isLocationEnabled(), 0, "", null, null, null, "", new PoiFeedBusinessDiscountReqStruct(c20780616Dh.LJI, c20780616Dh.LJII, c20780616Dh.LJIIIIZZ, c20780616Dh.LJIIIZ), "", 0, TagRateSurveySourceType.TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST.getValue(), 0);
        this.LJI = poiAwemeFeedExtraParams2;
        this.LJFF = SerializeUtilKt.stringify(poiAwemeFeedExtraParams2);
    }
}

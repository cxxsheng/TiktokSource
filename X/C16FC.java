package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItemType;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16FC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FC {
    public final PoiBundle LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;

    public C16FC(PoiBundle poiBundle) {
        this.LIZ = poiBundle;
    }

    public final void LIZ(PoiUgcFeedItem poiUgcFeedItem) {
        String content;
        String str;
        String content2;
        String content3;
        Intrinsics.checkNotNullParameter(poiUgcFeedItem, "poiUgcFeedItem");
        if (poiUgcFeedItem.getItemType() == PoiUgcFeedItemType.POI_TAG_RATE.getValue()) {
            String str2 = "";
            if (C041T.LIZ(poiUgcFeedItem.getMobParams())) {
                String mobParams = poiUgcFeedItem.getMobParams();
                if (mobParams == null) {
                    mobParams = "";
                }
                int iOptInt = new JSONObject(mobParams).optInt("comment_attitude");
                if (iOptInt != 1 && iOptInt != 3) {
                    if (iOptInt == 7 || iOptInt == 10) {
                        this.LIZIZ++;
                    }
                } else {
                    this.LIZJ++;
                }
            }
            List<UrlModel> images = poiUgcFeedItem.getImages();
            if (images != null && images.size() > 0 && ((content3 = poiUgcFeedItem.getContent()) == null || content3.length() < 10)) {
                this.LIZLLL++;
            }
            List<UrlModel> images2 = poiUgcFeedItem.getImages();
            if ((images2 == null || images2.size() == 0) && (content = poiUgcFeedItem.getContent()) != null && content.length() >= 10) {
                this.LJ++;
            }
            List<UrlModel> images3 = poiUgcFeedItem.getImages();
            if (images3 != null && images3.size() > 0 && (content2 = poiUgcFeedItem.getContent()) != null && content2.length() >= 10) {
                this.LJFF++;
            }
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("good_comment_show_cnt", String.valueOf(this.LIZIZ)), TuplesKt.to("bad_comment_show_cnt", String.valueOf(this.LIZJ)), TuplesKt.to("pic_comment_show_cnt", String.valueOf(this.LIZLLL)), TuplesKt.to("rich_text_comment_show_cnt", String.valueOf(this.LJ)), TuplesKt.to("detailed_comment_show_cnt", String.valueOf(this.LJFF)));
            PoiBundle poiBundle = this.LIZ;
            if (poiBundle != null && (str = poiBundle.sessionId) != null) {
                str2 = str;
            }
            C167H.LJII(str2, mapHashMapOf);
        }
    }
}

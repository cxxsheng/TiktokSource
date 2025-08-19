package X;

import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;

/* renamed from: X.16D0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16D0 {
    public static String LIZ(Integer num) {
        if (num == null) {
            return null;
        }
        if (num.intValue() == PoiRankFeedResStruct.RANK_TYPE_IP_SCENE) {
            return "scene_ip";
        }
        if (num.intValue() == PoiRankFeedResStruct.RANK_TYPE_IP_BRAND) {
            return "brand_ip";
        }
        return "stats";
    }
}

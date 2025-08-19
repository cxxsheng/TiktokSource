package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.trackevent.ContentSaleType;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0u01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691100u01 {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Aweme aweme, String str, String str2, String str3, Map map, boolean z) {
        String str4;
        String str5;
        ContentSaleType contentSaleType;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str7 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("previous_page", str2);
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        linkedHashMap.put("enter_from", str4);
        if (aweme == null) {
            return linkedHashMap;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        linkedHashMap.put("is_landscape_status", str5);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("from_group_id", str3);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        linkedHashMap.put("logid", strLIZIZ);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (aweme.isCopyRightLongVideo()) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str6 = episodeInfoStructNew.episodeId) != null) {
                str7 = str6;
            }
            linkedHashMap2.put("episode_id", str7);
            linkedHashMap2.put("album_type", C1695730u7U.LJIJI(aweme));
            linkedHashMap2.put("group_source", String.valueOf(C1695730u7U.LJJIFFI(aweme)));
            linkedHashMap2.put("highlight_id", C1695730u7U.LJIIIIZZ(aweme));
            if (aweme.isCopyRightLongVideo()) {
                if (C1693080u3D.LJIIJ(aweme)) {
                    contentSaleType = ContentSaleType.IAA;
                } else if (C1693080u3D.LIZLLL(aweme)) {
                    contentSaleType = ContentSaleType.IAP;
                } else {
                    contentSaleType = ContentSaleType.FREE;
                }
                linkedHashMap2.put("ce_contentsale_type", contentSaleType.getValue());
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (aweme.isSeriesAweme()) {
            if (PlayletPerfExp.LIZ().LJII()) {
                String strLJIIIZ = C1697090u9g.LJIIIZ(str, "from_ce_item_id");
                if (strLJIIIZ != null) {
                    linkedHashMap.put("from_ce_item_id", strLJIIIZ);
                }
                String strLJIIIZ2 = C1697090u9g.LJIIIZ(str, "from_group_type");
                if (strLJIIIZ2 != null) {
                    linkedHashMap.put("from_group_type", strLJIIIZ2);
                }
            } else {
                MobTracker.INSTANCE.getClass();
                Map mapLJII = MobTracker.LJII(aweme, str, false);
                if (mapLJII != null) {
                    Object obj = mapLJII.get("from_ce_item_id");
                    if (obj != null) {
                        linkedHashMap.put("from_ce_item_id", obj);
                    }
                    Object obj2 = mapLJII.get("from_group_type");
                    if (obj2 != null) {
                        linkedHashMap.put("from_group_type", obj2);
                        return linkedHashMap;
                    }
                }
            }
        }
        return linkedHashMap;
    }
}

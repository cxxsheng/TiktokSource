package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0e3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078460e3t {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jsonObject, Aweme aweme) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            User author = aweme.getAuthor();
            if (author != null) {
                long j = author.roomId;
                if (j != 0) {
                    jsonObject.put("anchor_id", author.getUid());
                    jsonObject.put("room_id", String.valueOf(j));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.ut.com91", "aplivexd", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(JSONObject jsonObject, Aweme aweme) {
        String str;
        String extra;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        String bizId;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            jsonObject.put("group_id", aweme.getGroupIdForMob());
            jsonObject.put("author_id", aweme.getAuthorUid());
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (bizId = poiAnchorInfoExtra.getBizId()) != null) {
                jsonObject.put("groupon_id", bizId);
            }
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    jsonObject.put("groupon_id", ((PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class)).getSpuId());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.ut.com91", "aploclifexd", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null && (str = poiStruct2.poiId) != null) {
                jsonObject.put("poi_id", str);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.com4.ut.com91", "aploclifexd", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}

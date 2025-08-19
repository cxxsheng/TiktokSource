package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0cxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036200cxj {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        AnchorInfo anchorInfo;
        String logExtra;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
            try {
                return new JSONObject(logExtra).optString("life_anchor_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.lo.loc17", "gancenso", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public static String LIZIZ(Aweme aweme) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str = commonAnchorBasicInfoStruct.tracerInfo) != null) {
            try {
                return new JSONObject(str).optString("life_anchor_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.lo.loc17", "gancensov2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1872isFailureimpl(objCreateFailure);
            }
        }
        return null;
    }

    public static void LIZJ(Aweme aweme, String str, String str2, String str3) {
        String string;
        Integer type;
        AnchorInfo anchorInfo;
        String extra;
        String str4;
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, AwemeRawAdExtensions.LIZIZ(aweme), str2, null);
        c19818112ZcLJ.LIZLLL(str3, "refer");
        String groupIdForMob = aweme.getGroupIdForMob();
        String str5 = "";
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        Long l = aweme.authorUserId;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        c19818112ZcLJ.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("group_id", groupIdForMob), TuplesKt.to("author_id", string)));
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null && (str4 = poiStruct.poiId) != null) {
            c19818112ZcLJ.LIZJ(str4, "poi_id");
        }
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        if (anchorInfo2 != null && (type = anchorInfo2.getType()) != null && type.intValue() == 13010 && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                String spuId = ((PoiTradeGoodsLifeComment) GsonUtil.fromJson(extra, PoiTradeGoodsLifeComment.class)).getSpuId();
                if (spuId != null) {
                    str5 = spuId;
                }
                c19818112ZcLJ.LIZJ(str5, "groupon_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.lo.loc17", "m", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        c19818112ZcLJ.LJIIIZ();
    }

    public static void LIZLLL(Aweme aweme, String str, String str2, String str3) {
        String string;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        String str4;
        String str5;
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, AwemeRawAdExtensions.LIZIZ(aweme), str2, null);
        c19818112ZcLJ.LIZLLL(str3, "refer");
        String groupIdForMob = aweme.getGroupIdForMob();
        String str6 = "";
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        Long l = aweme.authorUserId;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        c19818112ZcLJ.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("group_id", groupIdForMob), TuplesKt.to("author_id", string)));
        PoiStruct poiAnchorStructV2 = aweme.getPoiAnchorStructV2();
        if (poiAnchorStructV2 != null && (str5 = poiAnchorStructV2.poiId) != null) {
            c19818112ZcLJ.LIZJ(str5, "poi_id");
        }
        CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
        if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct.type == 13010 && (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) != null && (str4 = commonAnchorBasicInfoStruct2.extra) != null) {
            try {
                String spuId = ((PoiTradeGoodsLifeComment) GsonUtil.fromJson(str4, PoiTradeGoodsLifeComment.class)).getSpuId();
                if (spuId != null) {
                    str6 = spuId;
                }
                c19818112ZcLJ.LIZJ(str6, "groupon_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.lo.loc17", "mpoiancev2", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        c19818112ZcLJ.LJIIIZ();
    }
}

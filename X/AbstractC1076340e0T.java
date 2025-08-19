package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorSceneInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1076340e0T implements ICommentAnchorService {
    public long LIZ;

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final boolean LJIIIZ() {
        return true;
    }

    public static HashMap LJIIJ(C1031970cqu c1031970cqu) {
        String starAtlasLogExtra;
        String aid;
        AwemeStarAtlas starAtlasInfo;
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(c1031970cqu.LIZ);
        if (awemeLIZIZ != null && (starAtlasInfo = awemeLIZIZ.getStarAtlasInfo()) != null) {
            starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra();
        } else {
            starAtlasLogExtra = null;
        }
        HashMap map = new HashMap();
        map.put("is_from_ad", String.valueOf(CommonAdDataBaseUtils.LJIIIZ(awemeLIZIZ)));
        String str = "";
        if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
            aid = "";
        }
        map.put("aweme_id", aid);
        if (starAtlasLogExtra != null) {
            map.put("star_atlas_log_extra", starAtlasLogExtra);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
        if (awemeRawAdLIZIZ != null) {
            map.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (logExtra != null) {
                str = logExtra;
            }
            map.put("log_extra", str);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LIZIZ(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZLLL(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJII(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LJFF(c1031970cqu, commonAnchorStruct);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZLLL(C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct) {
        C1028800cln.LIZIZ(c1031970cqu, commonAnchorStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LIZJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final HashMap<String, String> LJ(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        return LJIIJ(serviceParam);
    }

    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    public final void LJI(C1031970cqu serviceParam, CommonAnchorStruct anchorInfo, boolean z) {
        VideoCommentPageParam videoCommentPageParam;
        String eventType;
        Intrinsics.checkNotNullParameter(serviceParam, "serviceParam");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        C1028800cln.LJ(serviceParam, anchorInfo);
        this.LIZ = System.currentTimeMillis();
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(serviceParam.LIZ);
        InterfaceC1028790clm interfaceC1028790clm = serviceParam.LIZJ;
        if (interfaceC1028790clm instanceof VideoCommentPageParam) {
            videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm;
        } else {
            videoCommentPageParam = null;
        }
        if (AwemeRawAdExtensions.LIZIZ(awemeLIZIZ) != null) {
            if (videoCommentPageParam == null || (eventType = videoCommentPageParam.getEventType()) == null) {
                eventType = "";
            }
            LJIIJJI("anchor_ad_entrance_show", "anchor", awemeLIZIZ, eventType, anchorInfo, "feed_anchor_ad").LJIIIZ();
        }
        C21426618mT.LIZ("锚点", "评论区顶部锚点展示");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    @Override // com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJFF(X.C1031970cqu r17, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag r18, com.ss.ugc.aweme.CommonAnchorStruct r19, X.InterfaceC1028780cll r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1076340e0T.LJFF(X.0cqu, com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag, com.ss.ugc.aweme.CommonAnchorStruct, X.0cll):boolean");
    }

    public final void LJIIL(String str, String str2, C1031970cqu c1031970cqu, CommonAnchorStruct commonAnchorStruct, String str3) {
        VideoCommentPageParam videoCommentPageParam;
        String eventType;
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(c1031970cqu.LIZ);
        if (AwemeRawAdExtensions.LIZIZ(awemeLIZIZ) == null) {
            return;
        }
        InterfaceC1028790clm interfaceC1028790clm = c1031970cqu.LIZJ;
        if (interfaceC1028790clm instanceof VideoCommentPageParam) {
            videoCommentPageParam = (VideoCommentPageParam) interfaceC1028790clm;
        } else {
            videoCommentPageParam = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        if (videoCommentPageParam == null || (eventType = videoCommentPageParam.getEventType()) == null) {
            eventType = "";
        }
        C19818112Zc c19818112ZcLJIIJJI = LJIIJJI(str, str2, awemeLIZIZ, eventType, commonAnchorStruct, str3);
        c19818112ZcLJIIJJI.LIZJ(Long.valueOf(jCurrentTimeMillis), "click_time");
        c19818112ZcLJIIJJI.LIZJ("cardcomment", "click_position");
        c19818112ZcLJIIJJI.LJIIIZ();
    }

    public final C19818112Zc LJIIJJI(String str, String str2, Aweme aweme, String str3, CommonAnchorStruct commonAnchorStruct, String str4) {
        AnchorSceneInfo anchorSceneInfo;
        String str5;
        AwemeRawAd awemeRawAdLIZIZ;
        String authorUid;
        String str6;
        String groupIdForMob;
        Integer numValueOf;
        String hardtosoft;
        String str7;
        String str8;
        HashMap map;
        AnchorTextInfo anchorTextInfo;
        AnchorTextInfo anchorTextInfo2;
        AdEventData adEventData;
        AnchorTextInfo anchorTextInfo3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        List<AnchorSceneInfo> list = commonAnchorStruct.anchorSceneInfoList;
        Unit unit = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AnchorSceneInfo) obj).sceneType == 2) {
                    arrayList.add(obj);
                }
            }
            anchorSceneInfo = (AnchorSceneInfo) arrayList.get(0);
        } else {
            anchorSceneInfo = null;
        }
        if (anchorSceneInfo == null || (anchorTextInfo3 = anchorSceneInfo.subDesc) == null || (str5 = anchorTextInfo3.content) == null) {
            str5 = "";
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ(str2, awemeRawAdLIZIZ, str, null);
        c19818112ZcLJ.LIZLLL("", "enter_method");
        c19818112ZcLJ.LIZJ(str3, "enter_from");
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c19818112ZcLJ.LIZJ(authorUid, "author_id");
        if (commonAnchorBasicInfoStruct != null) {
            str6 = commonAnchorBasicInfoStruct.id;
        } else {
            str6 = null;
        }
        c19818112ZcLJ.LIZJ(str6, "anchor_id");
        if (aweme != null) {
            groupIdForMob = aweme.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        c19818112ZcLJ.LIZJ(groupIdForMob, "group_id");
        c19818112ZcLJ.LIZJ(Integer.valueOf(LIZ().getAnchorType()), "original_anchor_type");
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getStock_type());
        } else {
            numValueOf = null;
        }
        c19818112ZcLJ.LIZJ(numValueOf, "stock_type");
        c19818112ZcLJ.LIZJ(1, "cardcomment");
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (adEventData = awemeRawAdLIZIZ3.getAdEventData()) != null) {
            hardtosoft = adEventData.getHardtosoft();
        } else {
            hardtosoft = null;
        }
        c19818112ZcLJ.LIZJ(hardtosoft, "hardtosoft");
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct.title) != null) {
            str7 = anchorTextInfo2.content;
        } else {
            str7 = null;
        }
        c19818112ZcLJ.LIZJ(str7, "anchor_title_tag");
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str8 = anchorTextInfo.content;
        } else {
            str8 = null;
        }
        c19818112ZcLJ.LIZJ(str8, "anchor_title");
        c19818112ZcLJ.LIZJ(str5, "anchor_second_text");
        c19818112ZcLJ.LIZLLL(str4, "refer");
        if (commonAnchorBasicInfoStruct != null) {
            try {
                String str9 = commonAnchorBasicInfoStruct.tracerInfo;
                if (str9 != null && (map = (HashMap) GsonUtil.fromJson(str9, (Class) new HashMap().getClass())) != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        c19818112ZcLJ.LIZJ(entry.getValue(), (String) entry.getKey());
                    }
                    unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.com4.bar6.bas93", "ccomadl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return c19818112ZcLJ;
            }
        }
        Result.m1866constructorimpl(unit);
        return c19818112ZcLJ;
    }
}

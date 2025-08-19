package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowPassDiffService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaViewProperty;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJI(float f) {
        if (!Float.isNaN(f) && !Float.isInfinite(f)) {
            return String.valueOf(f);
        }
        return "0";
    }

    public static String LIZIZ(Aweme aweme, boolean z) {
        String desc = aweme.getDesc();
        if (desc != null && desc.length() != 0) {
            if (z) {
                return ProfileManager.VERSION;
            }
            return "2";
        }
        return "0";
    }

    public static void LIZLLL(MensaContext context, TextExtraStruct it) {
        String aid;
        int awemeType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(it, "it");
        String hashTagName = it.getHashTagName();
        if (hashTagName != null && hashTagName.length() != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(context));
            String hashTagName2 = it.getHashTagName();
            if (hashTagName2 == null) {
                hashTagName2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("hashtag", hashTagName2);
            String cid = it.getCid();
            if (cid == null) {
                cid = "";
            }
            eventMapBuilderNewBuilder.appendParam("tag_id", cid);
            Aweme awemeLIZIZ = C19RT.LIZIZ(context);
            if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme awemeLIZIZ2 = C19RT.LIZIZ(context);
            if (awemeLIZIZ2 != null) {
                awemeType = awemeLIZIZ2.getAwemeType();
            } else {
                awemeType = 0;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
            if ("".length() > 0) {
                eventMapBuilderNewBuilder.appendParam("enter_from_second", "");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "reportChallengeTitleShow", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJ(MensaContext mensaContext, MensaFunctionType functionType) {
        String str;
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        MensaParams mParams = mensaContext.getMParams();
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ == null) {
            return;
        }
        boolean z = mParams.LJJIII;
        String strLIZIZ = LIZIZ(awemeLIZIZ, z);
        MensaViewProperty mensaViewPropertyLJII = mParams.LJII();
        mParams.LJJJJ = new C21583619Sd(functionType, System.currentTimeMillis());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(mensaContext));
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_fold", str);
        eventMapBuilderNewBuilder.appendParam("title_status", strLIZIZ);
        if (!awemeLIZIZ.isAd()) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("if_ad", str2);
        eventMapBuilderNewBuilder.appendParam("fold_height", LJI(mensaViewPropertyLJII.LJIIJ));
        eventMapBuilderNewBuilder.appendParam("expand_height", LJI(mensaViewPropertyLJII.LJIIJJI));
        eventMapBuilderNewBuilder.appendParam("width", LJI(mensaViewPropertyLJII.LJIIL));
        eventMapBuilderNewBuilder.appendParam("fold_area", LJI(mensaViewPropertyLJII.LJIILIIL));
        eventMapBuilderNewBuilder.appendParam("expand_area", LJI(mensaViewPropertyLJII.LJIILJJIL));
        eventMapBuilderNewBuilder.appendParam("function_type", functionType.getValue());
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLIZIZ.getAwemeType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_video_title_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "reportFeedVideoTitleClick", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaFunctionType;)V", "0");
    }

    public static void LJFF(MensaContext mensaContext, String functionTypes) {
        String str;
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Intrinsics.checkNotNullParameter(functionTypes, "functionTypes");
        MensaParams mParams = mensaContext.getMParams();
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ == null) {
            return;
        }
        boolean z = mParams.LJJIII;
        String strLIZIZ = LIZIZ(awemeLIZIZ, z);
        MensaViewProperty mensaViewPropertyLJII = mParams.LJII();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(mensaContext));
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_fold", str);
        eventMapBuilderNewBuilder.appendParam("title_status", strLIZIZ);
        if (!awemeLIZIZ.isAd()) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("if_ad", str2);
        eventMapBuilderNewBuilder.appendParam("fold_height", LJI(mensaViewPropertyLJII.LJIIJ));
        eventMapBuilderNewBuilder.appendParam("expand_height", LJI(mensaViewPropertyLJII.LJIIJJI));
        eventMapBuilderNewBuilder.appendParam("width", LJI(mensaViewPropertyLJII.LJIIL));
        eventMapBuilderNewBuilder.appendParam("fold_area", LJI(mensaViewPropertyLJII.LJIILIIL));
        eventMapBuilderNewBuilder.appendParam("expand_area", LJI(mensaViewPropertyLJII.LJIILJJIL));
        eventMapBuilderNewBuilder.appendParam("function_type", functionTypes);
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLIZIZ.getAwemeType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_video_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "reportFeedVideoTitleShow", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(MensaContext mensaContext, String clickMethod, String functionName, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        MensaParams mParams = mensaContext.getMParams();
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ == null) {
            return;
        }
        boolean z = mParams.LJJIII;
        String strLIZIZ = LIZIZ(awemeLIZIZ, z);
        if (Intrinsics.areEqual(clickMethod, C19S2.LIZIZ.LIZ())) {
            DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
            if (DppAIPanelExp.LIZ(awemeLIZIZ, C19RT.LJ(mensaContext))) {
                functionName = "ai_parse";
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(mensaContext));
        eventMapBuilderNewBuilder.appendParam("process_id", str);
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_fold", str2);
        eventMapBuilderNewBuilder.appendParam("title_status", strLIZIZ);
        if (!awemeLIZIZ.isAd()) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("if_ad", str3);
        eventMapBuilderNewBuilder.appendParam("click_method", clickMethod);
        eventMapBuilderNewBuilder.appendParam("function_name", functionName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_function_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "com.ss.android.ugc.aweme.feed.mensa.external.MensaEventTracker", "mobTitleClick", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static Map LIZ(MensaContext context, String actionType, String str, int i) {
        String aid;
        int awemeType;
        int size;
        int length;
        int followStatus;
        Object objLJFF;
        String authorUid;
        String str2;
        String str3;
        String processId;
        String fromGroupId;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        User author;
        String desc;
        List<ImageUrlStruct> list;
        String authorUid2;
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Aweme awemeLIZIZ = C19RT.LIZIZ(context);
        MensaParams mParams = context.getMParams();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(context));
        String str4 = "";
        if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (awemeLIZIZ != null && (authorUid2 = awemeLIZIZ.getAuthorUid()) != null) {
            str4 = authorUid2;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        if (awemeLIZIZ != null) {
            awemeType = awemeLIZIZ.getAwemeType();
        } else {
            awemeType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        if (awemeLIZIZ != null && (list = awemeLIZIZ.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        eventMapBuilderNewBuilder.appendParam("pic_cnt", size);
        if (awemeLIZIZ != null && (desc = awemeLIZIZ.getDesc()) != null) {
            length = desc.length();
        } else {
            length = 0;
        }
        eventMapBuilderNewBuilder.appendParam("text_length", length);
        if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = 0;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        if (awemeLIZIZ != null) {
            objLJFF = AwemeUtilKt.LJFF(awemeLIZIZ);
        } else {
            objLJFF = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_note", objLJFF);
        eventMapBuilderNewBuilder.appendParam("fold_row", mParams.LJIJI);
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        if (awemeLIZIZ != null) {
            authorUid = awemeLIZIZ.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zLIZIZ = interfaceC19380410lDLIZ.LIZIZ("MensaEvent", authorUid);
        String str5 = ProfileManager.VERSION;
        if (!zLIZIZ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_friend", str2);
        if (mParams.LIZJ() >= mParams.LJIJ) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_title_fold", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("spread_method", str);
        FamiliarStoryFlowPassDiffService familiarStoryFlowPassDiffService = FamiliarStoryFlowPassDiffService.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("is_waterfall_detail", familiarStoryFlowPassDiffService.storyFlowDetailPageMob(C19RT.LIZ(context), Boolean.FALSE));
        if (!familiarStoryFlowPassDiffService.storyFlowPageMob(C19RT.LIZ(context), Boolean.FALSE)) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", str5);
        C21629519e6.LJJJIL(awemeLIZIZ);
        if (Intrinsics.areEqual("recommend_page", C19RT.LJ(context))) {
            VideoItemParams videoItemParams = mParams.LIZJ;
            if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
                processId = feedParamLJJ2.getProcessId();
            } else {
                processId = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("process_id", processId);
            VideoItemParams videoItemParams2 = mParams.LIZJ;
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                fromGroupId = feedParamLJJ.getFromGroupId();
            } else {
                fromGroupId = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("from_group_id", fromGroupId);
        }
        if (mParams.LJIILL) {
            eventMapBuilderNewBuilder.appendParam("spread_row", mParams.LJIJ);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        String strLJ = C19RT.LJ(context);
        if (awemeLIZIZ != null && awemeLIZIZ.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, awemeLIZIZ, strLJ));
        }
        return eventMapBuilderNewBuilder.builder();
    }
}

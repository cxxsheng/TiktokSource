package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066800dl5 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(BaseNotice baseNotice, INoticeMobParams noticeMobParams) {
        C2242301Cin interactiveGeneralNoticeStruct;
        String strLJJIFFI;
        String enterFrom;
        Map<String, ? extends Map<String, String>> mapLIZJ;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(noticeMobParams, "noticeMobParams");
        Aweme awemeLIZIZ = C2242311Cio.LIZIZ(baseNotice);
        Comment commentLIZJ = C2242311Cio.LIZJ(baseNotice);
        if (baseNotice != null && (interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct()) != null && (strLJJIFFI = interactiveGeneralNoticeStruct.LJJIFFI()) != null && !TextUtils.isEmpty(strLJJIFFI)) {
            if (commentLIZJ != null) {
                enterFrom = commentLIZJ.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (TextUtils.isEmpty(enterFrom)) {
                try {
                    if (NoticeVHDeserializeMobParamOptExperiment.LIZ()) {
                        C2242301Cin interactiveGeneralNoticeStruct2 = baseNotice.getInteractiveGeneralNoticeStruct();
                        if (interactiveGeneralNoticeStruct2 == null || (mapLIZJ = interactiveGeneralNoticeStruct2.f4651t) == null) {
                            mapLIZJ = C2241731Chs.LIZJ(baseNotice);
                        }
                        if (!TextUtils.isEmpty(String.valueOf(mapLIZJ.get("like_comment"))) && (map = mapLIZJ.get("like_comment")) != null && commentLIZJ != null) {
                            commentLIZJ.setEnterFrom(map.get("parent_enter_from"));
                        }
                    } else {
                        mapLIZJ = (Map) GsonUtil.getGson().fromJson(strLJJIFFI, (Type) Map.class);
                    }
                    if (mapLIZJ != null) {
                        if (!TextUtils.isEmpty(String.valueOf(mapLIZJ.get("like_comment")))) {
                            commentLIZJ.setEnterFrom(map.get("parent_enter_from"));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.not26", "mcan1dig", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        CommentServiceImpl.LLLL().LLILZ(noticeMobParams.getEnterFrom(), awemeLIZIZ, commentLIZJ, null, null);
    }

    @JvmStatic
    public static final void LIZIZ(BaseNotice baseNotice, boolean z, INoticeMobParams noticeMobParams) {
        String parentId;
        Integer numValueOf;
        Integer numValueOf2;
        String uid;
        Intrinsics.checkNotNullParameter(noticeMobParams, "noticeMobParams");
        if (baseNotice == null) {
            return;
        }
        Comment commentLIZJ = C2242311Cio.LIZJ(baseNotice);
        Aweme awemeLIZIZ = C2242311Cio.LIZIZ(baseNotice);
        CommentNotice commentNoticeLIZLLL = C2242311Cio.LIZLLL(baseNotice);
        String uid2 = null;
        if (commentLIZJ != null && commentLIZJ.getUser() != null && awemeLIZIZ != null) {
            String str = "";
            if (commentNoticeLIZLLL == null || TextUtils.equals(awemeLIZIZ.getAid(), commentNoticeLIZLLL.getParentId())) {
                parentId = "";
            } else {
                parentId = commentNoticeLIZLLL.getParentId();
            }
            User user = commentLIZJ.getUser();
            if (user != null) {
                numValueOf = Integer.valueOf(user.getFollowStatus());
            } else {
                numValueOf = null;
            }
            User user2 = commentLIZJ.getUser();
            if (user2 != null) {
                numValueOf2 = Integer.valueOf(user2.getFollowerStatus());
            } else {
                numValueOf2 = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            if (numValueOf != null && numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 1) {
                strValueOf = "3";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", noticeMobParams.getEnterFrom());
            eventMapBuilderNewBuilder.appendParamIfNotNull("parent_enter_from", commentLIZJ.getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("previous_page", noticeMobParams.getPreviousPage());
            eventMapBuilderNewBuilder.appendParam("relation_tag_reply", strValueOf);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_notice_like");
            eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
            eventMapBuilderNewBuilder.appendParam("account_type", noticeMobParams.getAccountType());
            eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("comment_id", commentLIZJ.getCid());
            eventMapBuilderNewBuilder.appendParam("parent_comment_id", parentId);
            eventMapBuilderNewBuilder.appendParam("contain_audio", C1044620dBJ.LJ(commentLIZJ));
            eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(awemeLIZIZ));
            eventMapBuilderNewBuilder.appendParam("folder_id", awemeLIZIZ.getFolderId());
            String strLJFF = C2242311Cio.LJFF(baseNotice);
            if (strLJFF != null) {
                str = strLJFF;
            }
            eventMapBuilderNewBuilder.appendParam("inner_message_label", str);
            User user3 = commentLIZJ.getUser();
            if (user3 != null) {
                uid = user3.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("is_high_quality_comment", C1044620dBJ.LJIILIIL(commentLIZJ));
            eventMapBuilderNewBuilder.appendParam("relation_tag", String.valueOf(numValueOf));
            eventMapBuilderNewBuilder.appendParam("is_real_relation", C404380Fmb.LJFF(C1DCZ.LIZIZ.LIZ().LIZJ(commentLIZJ.getUser(), "NoticeHolderMobHelper")));
            if (awemeLIZIZ.getAuthor() != null) {
                User author = awemeLIZIZ.getAuthor();
                if (author != null) {
                    uid2 = author.getUid();
                }
                eventMapBuilderNewBuilder.appendParam("author_id", uid2);
            }
            if (commentLIZJ.getServiceId() == 1201 && commentLIZJ.getGroupId() != null) {
                eventMapBuilderNewBuilder.appendParam("review_id", commentLIZJ.getGroupId());
            }
            C1069970dqC.LIZ(eventMapBuilderNewBuilder, baseNotice, "like_comment");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("like_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeHolderMobHelper", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeHolderMobHelper", "mobLikeCommentEvent", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;ZLcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", ProfileManager.VERSION);
        }
    }
}

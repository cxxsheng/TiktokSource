package X;

import android.app.Activity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054290dQu {
    public Aweme LIZ;
    public Comment LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public Activity LJ;
    public Comment LJFF;
    public Long LJI;
    public Integer LJII;

    public final void LIZ(ICommentInputManager iCommentInputManager, final String str, final String str2) {
        if (iCommentInputManager != null) {
            CommentInputManager commentInputManagerLJIILJJIL = iCommentInputManager.LJIILJJIL();
            if (commentInputManagerLJIILJJIL != null) {
                commentInputManagerLJIILJJIL.build();
            }
            iCommentInputManager.LIZJ(new AbstractC1054300dQv() { // from class: X.0dQs
                @Override // X.AbstractC1054300dQv
                public final Comment LIZ() {
                    return this.LIZ.LIZIZ;
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    String strLJJZZIII;
                    C1054290dQu c1054290dQu = this.LIZ;
                    if (c1054290dQu.LJ != null) {
                        if (CommentFeatureSettingsForPublishTips.LIZ() && (strLJJZZIII = commentResponse.LJJZZIII()) != null && strLJJZZIII.length() != 0) {
                            DmtToast.makeNeutralToast(c1054290dQu.LJ, commentResponse.LJJZZIII()).show();
                        } else {
                            DmtToast.makeNeutralToast(c1054290dQu.LJ, R.string.__res_0x7f1163b0).show();
                        }
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    String str3;
                    VideoCommentPageParam videoCommentPageParam;
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.LJIIJJI = str;
                    param.LJJLIIIJLLLLLLLZ = str2;
                    C1054290dQu c1054290dQu = this.LIZ;
                    int i = c1054290dQu.LIZJ;
                    if (i != 14) {
                        if (i != 15) {
                            str3 = "notification_message_quick_reply";
                        } else {
                            str3 = "click_notice_comment_template";
                        }
                    } else {
                        str3 = "click_notice_reply";
                    }
                    String strLJIJI = C1044620dBJ.LJIJI(c1054290dQu.LIZIZ);
                    if (c1054290dQu.LJFF != null) {
                        strLJIJI = "reply_to_reply";
                    }
                    param.LJ = c1054290dQu.LIZ;
                    param.LJI = c1054290dQu.LIZIZ;
                    param.LJJLJLI = c1054290dQu.LIZLLL;
                    param.LJIIJJI = param.LJFF();
                    param.LJJLIIIJLLLLLLLZ = param.LJIILIIL();
                    param.LJIIL = param.LJFF();
                    param.LJJLIIIJILLIZJL = str3;
                    param.LJJLIIIJ = str3;
                    param.LJJLI = strLJIJI;
                    param.LJIILIIL = "message";
                    param.LJIIIZ = 2;
                    String noticeAccountType = param.LJJL;
                    if (noticeAccountType == null && ((videoCommentPageParam = param.LJII) == null || (noticeAccountType = videoCommentPageParam.getNoticeAccountType()) == null)) {
                        noticeAccountType = "";
                    }
                    if (noticeAccountType.length() == 0) {
                        param.LJJL = UGCMonitor.EVENT_COMMENT;
                    }
                    Integer num = c1054290dQu.LJII;
                    if (num != null && num.intValue() == 1201) {
                        param.LJJJJI = String.valueOf(c1054290dQu.LJI);
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    C1054290dQu c1054290dQu = this.LIZ;
                    Activity activity = c1054290dQu.LJ;
                    if (activity != null) {
                        if (exc instanceof ApiServerException) {
                            CommentService.LIZ.getClass();
                            CommentServiceImpl.LLLL().LJIIZILJ(c1054290dQu.LJ, exc, R.string.__res_0x7f111649, false);
                        } else {
                            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f1163af).show();
                        }
                    }
                }
            });
            iCommentInputManager.LIZJ(new OnKeyBoardService() { // from class: X.0dII
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                    String clickType;
                    Integer numValueOf;
                    String commentCategory;
                    String relationTag;
                    this.LIZ.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "message");
                    String relationTagReply = null;
                    if (commentMobParameters != null) {
                        clickType = commentMobParameters.getClickType();
                    } else {
                        clickType = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_method", clickType);
                    if (commentMobParameters != null) {
                        numValueOf = Integer.valueOf(commentMobParameters.getAwemeType());
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
                    if (commentMobParameters != null) {
                        commentCategory = commentMobParameters.getCommentCategory();
                    } else {
                        commentCategory = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_category", commentCategory);
                    if (commentMobParameters != null) {
                        relationTag = commentMobParameters.getRelationTag();
                    } else {
                        relationTag = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("relation_tag", relationTag);
                    if (commentMobParameters != null) {
                        relationTagReply = commentMobParameters.getRelationTagReply();
                    }
                    eventMapBuilderNewBuilder.appendParam("relation_tag_reply", relationTagReply);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NoticeCommentInputService", "com.ss.android.ugc.aweme.socialnotice.utils.NoticeCommentInputService", "onCommentInputKeyboardShow", "(ZLcom/ss/android/ugc/aweme/comment/statistics/CommentMobParameters;)V", "0");
                }
            });
        }
    }
}

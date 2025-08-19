package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046150dDm {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(CmtModel cmtModel, String str) {
        String groupId;
        String eventType;
        Integer numValueOf;
        String str2;
        VideoCommentPageParam videoCommentPageParam;
        VideoCommentPageParam videoCommentPageParam2;
        User curUser = AccountProxyService.userService().getCurUser();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = null;
        if (cmtModel != null && (videoCommentPageParam2 = cmtModel.h) != null) {
            groupId = videoCommentPageParam2.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        if (cmtModel != null && (videoCommentPageParam = cmtModel.h) != null) {
            eventType = videoCommentPageParam.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", eventType);
        if (curUser != null) {
            numValueOf = Integer.valueOf(curUser.getFollowerCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("fans_num", numValueOf);
        eventMapBuilderNewBuilder.appendParamIfNotNull("button_choice", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("filter_choice", C1047930dGe.LIZ(cmtModel));
        if (cmtModel != null) {
            str2 = cmtModel.f8937m;
        } else {
            str2 = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
            if (cmtModel != null) {
                str3 = cmtModel.f8937m;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_query", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_mgt_click_more_choice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerMoreSelectClick", "(Lcom/ss/android/ugc/aweme/cmtmanager/qmodel/CmtModel;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}

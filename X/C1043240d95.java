package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d95, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043240d95 {
    @JvmStatic
    public static final void LIZ(C1043250d96 param) {
        String zeroPanelUrlText;
        String str;
        String str2;
        String uid;
        User userLIZIZ;
        User userLIZIZ2;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("button_type", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("prompt", param.LJII);
        CommentZeroPanelInfo commentZeroPanelInfo = param.LIZJ;
        String uid2 = null;
        if (commentZeroPanelInfo != null) {
            zeroPanelUrlText = commentZeroPanelInfo.getZeroPanelUrlText();
        } else {
            zeroPanelUrlText = null;
        }
        eventMapBuilderNewBuilder.appendParam("prompt2", zeroPanelUrlText);
        eventMapBuilderNewBuilder.appendParam("one_level_comment_cnt", param.LIZLLL);
        int i = param.LJ;
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "many";
                    }
                } else {
                    str = "some";
                }
            } else {
                str = "few";
            }
        } else {
            str = "zero";
        }
        eventMapBuilderNewBuilder.appendParam("one_level_comment_cnt_level", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LJI);
        CommentRoot<?> commentRoot = param.LJFF;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        CommentRoot<?> commentRoot2 = param.LJFF;
        if (commentRoot2 != null && (userLIZIZ2 = commentRoot2.LIZIZ()) != null) {
            uid = userLIZIZ2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        CommentRoot<?> commentRoot3 = param.LJFF;
        if (commentRoot3 != null && (userLIZIZ = commentRoot3.LIZIZ()) != null) {
            uid2 = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(uid2) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_guide_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentGuideConfigStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentGuideConfigStatistics", "mobCommentGuideShowOrClick", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentGuideMobParam;)V", ProfileManager.VERSION);
    }
}

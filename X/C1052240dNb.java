package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionPanelParam;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionSettingItem;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052240dNb {
    public static final C1052240dNb LIZ = new C1052240dNb();

    @JvmStatic
    public static final String LIZ(Integer num) {
        if (num == null) {
            return null;
        }
        num.intValue();
        CommentProtectionSettingItem[] commentProtectionSettingItemArr = C1052250dNc.LIZ;
        for (CommentProtectionSettingItem commentProtectionSettingItem : C1052250dNc.LIZIZ) {
            if (commentProtectionSettingItem.LIZJ() == num.intValue()) {
                return commentProtectionSettingItem.LIZIZ();
            }
        }
        return null;
    }

    @JvmStatic
    public static final void LIZIZ(CommentProtectionPanelParam commentProtectionPanelParam, boolean z, Integer num, Integer num2) {
        String aid;
        String str;
        Aweme awemeLIZ = commentProtectionPanelParam.LIZ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", commentProtectionPanelParam.LIZJ());
        String authorUid = null;
        if (awemeLIZ != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (awemeLIZ != null) {
            authorUid = awemeLIZ.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("from_status", LIZ(num));
        eventMapBuilderNewBuilder.appendParamIfNotNull("to_status", LIZ(num2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_protect_model", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.util.CommentProtectionManager", "com.ss.android.ugc.aweme.comment.util.CommentProtectionManager", "mob", "(Lcom/ss/android/ugc/aweme/comment/model/CommentProtectionPanelParam;ZLjava/lang/Integer;Ljava/lang/Integer;)V", ProfileManager.VERSION);
    }
}

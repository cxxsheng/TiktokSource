package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21602919Zo {
    public static final void LIZ(FeedShareIconView shareIconView) {
        Intrinsics.checkNotNullParameter(shareIconView, "shareIconView");
    }

    public static final boolean LIZIZ(Aweme aweme) {
        Aweme forwardItem;
        if (aweme.isForwardAweme()) {
            if (aweme.getForwardItem() == null || ((forwardItem = aweme.getForwardItem()) != null && forwardItem.isDelete())) {
                return true;
            }
            if (!PrivacyPermissionService.LIZIZ.LJFF(aweme.getForwardItem())) {
                Intrinsics.checkNotNull(aweme);
                if (!C21629519e6.LJJJJLL(aweme.getForwardItem())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final void LIZJ(String str, String str2, String str3, String iconType, boolean z) {
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str3 == null) {
            str3 = "others_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        eventMapBuilderNewBuilder.appendParam("is_voip_available", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("icon_type", iconType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reply_friend_im", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.FamiliarPageQuickReplyHelperKt", "com.ss.android.ugc.aweme.share.FamiliarPageQuickReplyHelperKt", "logShowReply", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
    }
}

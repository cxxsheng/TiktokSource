package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.command.CommandTransVideo;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.share.command.SchemaDetail;
import com.ss.android.ugc.aweme.share.command.ShareExtraInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350530l8i {
    public static final C1350530l8i LIZ = new C1350530l8i();

    public static void LIZJ(Schema schema, String str, String str2, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (schema == null || str == null || str2 == null) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("token_type", str);
        eventMapBuilder.appendParam("token_form", str2);
        eventMapBuilder.appendParam("event_type", eventType);
        if (schema.getShareUserId() != null) {
            eventMapBuilder.appendParam("from_user_id", schema.getShareUserId());
        }
        if (schema.getSchemeDetail() != null) {
            SchemaDetail schemeDetail = schema.getSchemeDetail();
            Intrinsics.checkNotNull(schemeDetail);
            if (schemeDetail.getVideo() != null) {
                SchemaDetail schemeDetail2 = schema.getSchemeDetail();
                Intrinsics.checkNotNull(schemeDetail2);
                CommandTransVideo video = schemeDetail2.getVideo();
                String awemeId = null;
                if (video != null && video.getAwemeId() != null) {
                    SchemaDetail schemeDetail3 = schema.getSchemeDetail();
                    Intrinsics.checkNotNull(schemeDetail3);
                    CommandTransVideo video2 = schemeDetail3.getVideo();
                    if (video2 != null) {
                        awemeId = video2.getAwemeId();
                    }
                    eventMapBuilder.appendParam("group_id", awemeId);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_follow_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.utils.MobTokenFindClickUtil", "com.ss.android.ugc.aweme.backflow.utils.MobTokenFindClickUtil", "mobFollowClick", "(Lcom/ss/android/ugc/aweme/share/command/Schema;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LIZ(Schema schema, String clickPosition, String str, String str2, String clickTarget) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        LIZIZ(clickPosition, schema, str, str2, null, clickTarget);
    }

    public static void LIZIZ(String clickPosition, Schema schema, String str, String str2, String str3, String clickTarget) {
        String objectId;
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        if (schema == null || str == null || str2 == null) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) schema.getCommonMobParams());
        eventMapBuilder.appendParam("click_position", clickPosition);
        eventMapBuilder.appendParam("click_target", clickTarget);
        ShareExtraInfo shareExtraInfo = schema.getShareExtraInfo();
        if (shareExtraInfo != null) {
            objectId = shareExtraInfo.getObjectId();
        } else {
            objectId = null;
        }
        eventMapBuilder.appendParam("object_id", objectId);
        if (str3 != null) {
            eventMapBuilder.appendParam("relation_tag", str3);
        }
        if (schema.getIsCanShowChat()) {
            eventMapBuilder.appendParam("show_enter_chat", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.utils.MobTokenFindClickUtil", "com.ss.android.ugc.aweme.backflow.utils.MobTokenFindClickUtil", "mob", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/share/command/Schema;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}

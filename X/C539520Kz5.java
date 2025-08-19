package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.ISocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.api.campaign.service.SocialCampaignServiceObj;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.0Kz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539520Kz5 {
    public static String LIZ;
    public static File LIZIZ;
    public static boolean LIZJ;
    public static HashMap<String, String> LIZLLL = new HashMap<>();
    public static boolean LJ = true;
    public static String LJFF = "profile_photo";

    public static void LIZIZ() {
        if (!LIZJ) {
            return;
        }
        LIZJ = false;
        LIZ = null;
        LIZIZ = null;
        LJ = true;
        LIZLLL.clear();
    }

    public static void LIZJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) LIZLLL);
        LIZ(eventMapBuilderNewBuilder);
        C0L4L.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_photo_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.AsyncPublishStoryPresenter", "com.ss.android.ugc.aweme.profile.ui.AsyncPublishStoryPresenter", "onUserUpdateError", "()V", "0");
        LIZIZ();
    }

    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder) {
        ISocialCampaignManager socialCampaignManager = SocialCampaignServiceObj.INSTANCE.getSocialCampaignManager();
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TOPIC, "modify_avatar");
        String enterFrom = socialCampaignManager.getEnterFrom(bundle);
        if (enterFrom != null && enterFrom.length() != 0) {
            eventMapBuilder.appendParam("event_type", enterFrom);
            return eventMapBuilder;
        }
        return eventMapBuilder;
    }
}

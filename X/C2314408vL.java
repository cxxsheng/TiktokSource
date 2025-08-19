package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2314408vL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Aweme aweme, String buttonType, boolean z, String fromPage, Pair pair, Pair pair2) {
        String str2;
        String aid;
        String str3;
        String str4;
        User author;
        String uid;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_pinch_page", str2);
        String str5 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null) {
            str5 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str5);
        eventMapBuilderNewBuilder.appendParam("from_page", fromPage);
        if (pair != null) {
            String str6 = "play";
            if (((Boolean) pair.getFirst()).booleanValue()) {
                str4 = "play";
            } else {
                str4 = "pause";
            }
            eventMapBuilderNewBuilder.appendParam("play_status_before", str4);
            if (!((Boolean) pair.getSecond()).booleanValue()) {
                str6 = "pause";
            }
            eventMapBuilderNewBuilder.appendParam("play_status_after", str6);
        }
        if (pair2 != null) {
            String str7 = "on";
            if (((Boolean) pair2.getFirst()).booleanValue()) {
                str3 = "on";
            } else {
                str3 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("volume_status_before", str3);
            if (!((Boolean) pair2.getSecond()).booleanValue()) {
                str7 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("volume_status_after", str7);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_component_button", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.mob.PhotosMobUtil", "com.bytedance.ies.ugc.aweme.photos.mob.PhotosMobUtil", "mobClickComponentButton", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZLjava/lang/String;Lkotlin/Pair;Lkotlin/Pair;)V", "0");
    }
}

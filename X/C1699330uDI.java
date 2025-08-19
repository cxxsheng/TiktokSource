package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699330uDI {
    public static final String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 2) {
                return "picture";
            }
            if (num.intValue() == 1) {
                return "video_pic_mix";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static final void onVipCompilationActionEvent(MixStruct mixStruct, String actionType, String entranceType, String str) {
        String uid;
        String str2;
        long j;
        String str3;
        User user;
        MixStatisStruct mixStatisStruct;
        User user2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        if (mixStruct == null || (user2 = mixStruct.author) == null || (uid = user2.getUid()) == null) {
            uid = "";
        }
        boolean zIsMe = AccountProxyService.userService().isMe(uid);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (zIsMe) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_author", str2);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("entrance_type", entranceType);
        eventMapBuilderNewBuilder.appendParam("btn_type", str);
        if (mixStruct != null && (mixStatisStruct = mixStruct.statis) != null) {
            j = mixStatisStruct.updatedToEpisode;
        } else {
            j = 0;
        }
        eventMapBuilderNewBuilder.appendParam("video_cnt", j);
        if (!zIsMe) {
            if (mixStruct != null && (user = mixStruct.author) != null && Intrinsics.areEqual(user.isSubscribeMember, Boolean.TRUE)) {
                str3 = "activated";
            } else {
                str3 = "nonactivated";
            }
            eventMapBuilderNewBuilder.appendParam("livevip_status", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_livevip_compilation_manage_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "onVipCompilationActionEvent", "(Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZIZ(String str, String str2, MixStruct mixStruct, String str3, String str4, String str5) {
        String str6;
        String uid;
        if (mixStruct != null) {
            String str7 = mixStruct.mixId;
            Integer numValueOf = Integer.valueOf(mixStruct.mixPicType);
            if (str7 != null) {
                if (C1699130uCy.LJIIL(mixStruct)) {
                    str6 = "slide_video_playlist_all";
                } else {
                    str6 = "slide_video_list";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Pair[] pairArr = new Pair[10];
                pairArr[0] = TuplesKt.to("enter_from", str);
                pairArr[1] = TuplesKt.to("compilation_id", str7);
                pairArr[2] = TuplesKt.to("previous_page", str2);
                pairArr[3] = TuplesKt.to("direction", str4);
                pairArr[4] = TuplesKt.to("pre_compilation_id", str5);
                pairArr[5] = TuplesKt.to("mix_pic_type", LIZ(numValueOf));
                pairArr[6] = TuplesKt.to("playlist_id", str7);
                pairArr[7] = TuplesKt.to("game_content_collection_id", mixStruct.getGameContentCollectionId());
                pairArr[8] = TuplesKt.to("group_id", str3);
                User user = mixStruct.author;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                pairArr[9] = TuplesKt.to("author_id", uid);
                eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, null, mixStruct, 1);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str6, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "slideVideoListEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            }
        }
    }
}

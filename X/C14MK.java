package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutRouteService;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutTagInfo;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14MK {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static boolean LJ;

    public static void LJ(EventMapBuilder eventMapBuilder) {
        if (StringUtilsKt.isNonNullOrEmpty(LIZ)) {
            eventMapBuilder.appendParam("pre_enter_from", LIZ);
        }
        if (StringUtilsKt.isNonNullOrEmpty(LIZIZ)) {
            eventMapBuilder.appendParam("pre_enter_method", LIZIZ);
        }
    }

    public static void LJIIIIZZ(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        HangoutRouteService hangoutRouteService = HangoutRouteService.a;
        C20293314Lw c20293314Lw = HangoutRouteService.e;
        if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZIZ("enter_from", null))) {
            eventMapBuilder.appendParam("pre_enter_from", c20293314Lw.LIZIZ("enter_from", null));
        }
        if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZIZ("enter_method", null))) {
            eventMapBuilder.appendParam("pre_enter_method", c20293314Lw.LIZIZ("enter_method", null));
        }
        if (StringUtilsKt.isNonNullOrEmpty(c20293314Lw.LIZ())) {
            eventMapBuilder.appendParam("from_group_id", c20293314Lw.LIZ());
        }
    }

    public static void LJFF(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (HangoutUtilsKt.LJIIIZ(aweme)) {
            eventMapBuilder.appendParam("is_self_publish", 1);
        } else {
            eventMapBuilder.appendParam("is_self_publish", 0);
        }
    }

    public static void LJI(EventMapBuilder eventMapBuilder, Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        int i = 0;
        if (AwemeUtilKt.isFromNotes(aweme) && (specialImageStruct = aweme.specialImageInfo) != null && specialImageStruct.imageType == 4) {
            i = 1;
        }
        eventMapBuilder.appendParam("is_life_item", i);
    }

    public static void LJII(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Integer numValueOf;
        HangoutClientExtra hangoutClientExtra = aweme.getHangoutClientExtra();
        if (hangoutClientExtra != null && (numValueOf = Integer.valueOf(hangoutClientExtra.LJI())) != null && numValueOf.intValue() == 6) {
            eventMapBuilder.appendParam("is_occupied", 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r3, com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            com.ss.android.ugc.aweme.feed.model.Video r2 = r4.getVideo()
            if (r2 == 0) goto L27
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r2.wannaCover
            if (r0 == 0) goto L27
            java.lang.String r1 = r0.getUri()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r2.getCover()
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.getUri()
        L18:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L27
            r1 = 1
        L1f:
            java.lang.String r0 = "is_cropped_cover"
            r3.appendParam(r0, r1)
            return
        L25:
            r0 = 0
            goto L18
        L27:
            r1 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14MK.LIZJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static EventMapBuilder LIZLLL(EventMapBuilder eventMapBuilder, Aweme aweme) {
        HangoutClientExtra hangoutClientExtra = aweme.getHangoutClientExtra();
        if (hangoutClientExtra == null) {
            return eventMapBuilder;
        }
        eventMapBuilder.appendParam("from_response_duration", (int) ((System.currentTimeMillis() - hangoutClientExtra.LIZLLL()) / 1000.0f));
        eventMapBuilder.appendParam("data_source_type", hangoutClientExtra.LJI());
        return eventMapBuilder;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme, int i) {
        eventMapBuilder.appendParam("show_order", i);
        HangoutClientExtra hangoutClientExtra = aweme.getHangoutClientExtra();
        if (hangoutClientExtra == null) {
            return;
        }
        eventMapBuilder.appendParam("loadmore_cnt", hangoutClientExtra.LIZIZ());
        eventMapBuilder.appendParam("loadmore_order", hangoutClientExtra.LIZJ());
        if (C1BCM.LJIIZILJ(aweme)) {
            eventMapBuilder.appendParam("show_type", "outoftime_refresh");
        }
    }

    public static void LJIIJ(FeedScene scene, String status, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", scene.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("status", status);
        eventMapBuilderNewBuilder.appendParam("is_hangout_showing", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_publish_status", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobPublishStatus", "(Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;Ljava/lang/String;I)V", "0");
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, FeedScene scene, Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        eventMapBuilder.appendParam("enter_from", scene.LIZIZ);
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(scene.LIZJ), aweme.getAid()));
        HangoutTagInfo hangoutTagInfo = aweme.hangoutTagInfo;
        String str = null;
        if (hangoutTagInfo != null) {
            str = hangoutTagInfo.labelType;
        }
        eventMapBuilder.appendParamIfNotNull("hangout_label_type", str);
        C1068800doJ.LJFF(eventMapBuilder, scene.LJ, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilder.builder().remove("pic_from_source");
        if (!C21629519e6.LJJJJ(aweme)) {
            i = 0;
        } else {
            i = aweme.specialImageInfo.imageType;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() > 0) {
            eventMapBuilder.appendParam("pic_from_source", numValueOf.intValue());
        }
        if (C14M7.LIZ[scene.LIZ.ordinal()] == 1) {
            eventMapBuilder.appendParam("is_double_rank", ProfileManager.VERSION);
        }
    }

    public static void LJIIIZ(FeedScene feedScene, Aweme aweme, String str) {
        String str2;
        if (C14M7.LIZ[feedScene.LIZ.ordinal()] == 2) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", feedScene.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(feedScene.LIZJ), aweme.getAid()));
            HangoutTagInfo hangoutTagInfo = aweme.hangoutTagInfo;
            if (hangoutTagInfo != null) {
                str2 = hangoutTagInfo.labelType;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("hangout_label_type", str2);
            InterfaceC1067450dm8 interfaceC1067450dm8 = feedScene.LJ;
            if (interfaceC1067450dm8 != null) {
                C03B7 c03b7 = new C03B7();
                C1067440dm7.LIZ(interfaceC1067450dm8, c03b7);
                eventMapBuilderNewBuilder.appendParamIfNotNull("is_related_sug", (String) C03B7.LIZ(c03b7, "is_related_sug", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("from_detail_gid", (String) C03B7.LIZ(c03b7, "from_detail_gid", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("related_sug_enter_method", (String) C03B7.LIZ(c03b7, "related_sug_enter_method", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("previous_page", (String) C03B7.LIZ(c03b7, "previous_page", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("is_fast_photo", (String) C03B7.LIZ(c03b7, "is_fast_photo", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("tab_name", (String) C03B7.LIZ(c03b7, "tab_name", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("pre_enter_method", (String) C03B7.LIZ(c03b7, "pre_enter_method", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("is_cmt_inflow", (String) C03B7.LIZ(c03b7, "is_cmt_inflow", null, 6));
                eventMapBuilderNewBuilder.appendParamIfNotNull("from_gid", (String) C03B7.LIZ(c03b7, "from_gid", null, 6));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobLFeedShowOrClick", "(Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }
}

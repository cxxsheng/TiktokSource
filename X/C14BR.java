package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14BR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14BR implements IMobService {
    public static final C14BR LIZ = new C14BR();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final FeedLiveShareParams LIZLLL(Fragment fragment) {
        if (fragment instanceof InterfaceC202564147r) {
            return ((InterfaceC202564147r) fragment).NT();
        }
        return new FeedLiveShareParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(android.app.Activity r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof X.InterfaceC1053130dP2
            if (r0 == 0) goto L21
            X.0dP2 r3 = (X.InterfaceC1053130dP2) r3
            com.ss.android.ugc.aweme.live.ShortVideoRoomType r0 = r3.LLJJIJI()
            int[] r1 = X.C1302830jtm.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L1f
            r0 = 2
            if (r1 != r0) goto L21
            r0 = 7
        L19:
            switch(r0) {
                case 4: goto L23;
                case 5: goto L1c;
                case 6: goto L23;
                case 7: goto L26;
                default: goto L1c;
            }
        L1c:
            java.lang.String r0 = ""
            return r0
        L1f:
            r0 = 6
            goto L19
        L21:
            r0 = 0
            goto L19
        L23:
            java.lang.String r0 = "co_play"
            return r0
        L26:
            java.lang.String r0 = "live_watch"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14BR.LIZ(android.app.Activity):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final void LIZJ(Long l, String str, String str2, Long l2, Long l3, String str3, String str4, String str5, String str6) {
        String strLIZ = C19273010Ll.LIZ(l3);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str5);
        eventMapBuilderNewBuilder.appendParam("enter_method", str6);
        eventMapBuilderNewBuilder.appendParam("anchor_id", l);
        eventMapBuilderNewBuilder.appendParam("room_id", l2);
        eventMapBuilderNewBuilder.appendParam("privacy_status", strLIZ);
        eventMapBuilderNewBuilder.appendParam("event_page", str2);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
        eventMapBuilderNewBuilder.appendParam("conversation_id", str4);
        eventMapBuilderNewBuilder.appendParam("platform", "chat_merge");
        eventMapBuilderNewBuilder.appendParam("user_type", C19273010Ll.LIZIZ(String.valueOf(l)));
        eventMapBuilderNewBuilder.appendParam("invite_type", "message");
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_invite", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "onInvitationSendSuccess", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService
    public final void LIZIZ(String enterFrom, String anchorId, String str, String roomId, String privacyStatus, String str2, String str3, String str4, String str5, Integer num, Long l) {
        String str6;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(privacyStatus, "privacyStatus");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("anchor_id", anchorId);
        eventMapBuilderNewBuilder.appendParam("room_id", roomId);
        eventMapBuilderNewBuilder.appendParam("privacy_status", privacyStatus);
        eventMapBuilderNewBuilder.appendParam("user_id", str);
        if (TextUtils.isEmpty(anchorId)) {
            str6 = "";
        } else if (TextUtils.equals(anchorId, str)) {
            str6 = "anchor";
        } else {
            str6 = "chat_guest";
        }
        eventMapBuilderNewBuilder.appendParam("distribute_source", str6);
        eventMapBuilderNewBuilder.appendParam("function_type", str2);
        eventMapBuilderNewBuilder.appendParam("open_status", str5);
        if (Intrinsics.areEqual(str5, "off")) {
            eventMapBuilderNewBuilder.appendParam("is_invitee_join", num);
        }
        eventMapBuilderNewBuilder.appendParam("chat_card_create_ts", l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobFeedLiveShareMessageShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "0");
    }
}

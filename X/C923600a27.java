package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923600a27 extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C923600a27(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        boolean z;
        Aweme aweme;
        String aid;
        String ownerUserIdString;
        Long lValueOf;
        String requestId;
        String aid2;
        String ownerUserIdString2;
        String aid3;
        Room roomLIZ;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme2 = this.h.b;
        if (aweme2 != null && aweme2.isLive()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strLJJIII = CommonAdDataBaseUtils.LJJIII(this.b, this.h.c);
            Aweme aweme3 = this.b;
            if (aweme3 == null || (liveRoom = aweme3.getLiveRoom()) == null || liveRoom.getLiveRoomMode() != 5) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", strLJJIII);
                eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                eventMapBuilderNewBuilder.appendParam("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.b));
                eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.b));
                Room room = this.h.o;
                String str = null;
                if (room != null) {
                    ownerUserIdString = room.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
                Room room2 = this.h.o;
                if (room2 != null) {
                    lValueOf = Long.valueOf(room2.getId());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
                Aweme aweme4 = this.h.b;
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                } else {
                    requestId = null;
                }
                eventMapBuilderNewBuilder.appendParam("request_id", requestId);
                eventMapBuilderNewBuilder.appendParam("request_page", "long_press");
                eventMapBuilderNewBuilder.appendParam("action_type", "click");
                Aweme aweme5 = this.h.b;
                if (aweme5 != null) {
                    aid2 = aweme5.getAid();
                } else {
                    aid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", C16EO.LJIJ(aid2));
                Room room3 = this.h.o;
                if (room3 != null) {
                    ownerUserIdString2 = room3.getOwnerUserIdString();
                } else {
                    ownerUserIdString2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", ownerUserIdString2);
                Aweme aweme6 = this.b;
                if (aweme6 != null) {
                    aid3 = aweme6.getAid();
                } else {
                    aid3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("video_id", aid3);
                eventMapBuilderNewBuilder.appendParam("event_page", "live");
                eventMapBuilderNewBuilder.appendParam("is_fans", ProfileManager.VERSION);
                Aweme aweme7 = this.b;
                if (aweme7 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme7)) != null) {
                    eventMapBuilderNewBuilder.appendParam("visibility_range", String.valueOf(roomLIZ.visibilityRange));
                }
                Room room4 = this.h.o;
                if (room4 != null) {
                    str = room4.itemExplicitInfo;
                }
                String strLIZ = C407440FrX.LIZ(str);
                if (strLIZ != null) {
                    eventMapBuilderNewBuilder.appendParam("is_ecom_live", strLIZ);
                }
                if (AppContextManager.INSTANCE.isHotsoon() && Intrinsics.areEqual(strLJJIII, "homepage_hot")) {
                    eventMapBuilderNewBuilder.appendParam("homepage_hot_scene", "recommend");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_unfollow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.CancelFollowAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.CancelFollowAction", "doClick", "(Landroid/view/View;)V", "0");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_from_graphic_detail", String.valueOf(this.h.LJJJJJL()));
        if (TextUtils.equals(this.c, "homepage_hot") && (aweme = this.b) != null && (aid = aweme.getAid()) != null) {
            linkedHashMap.put("dislike_item_id", aid);
        }
        if (TextUtils.equals(this.c, "homepage_follow") && Intrinsics.areEqual(this.h.h, "follow_new_feed")) {
            linkedHashMap.put("is_follow_outer", ProfileManager.VERSION);
        }
        Aweme aweme8 = this.b;
        if (aweme8 != null && aweme8.isLive()) {
            EventBusWrapper.post(new C2032507qy(this.b, this.h.c, this.d, linkedHashMap, true, 13, 16, 0));
        } else {
            EventBusWrapper.post(new C2032507qy(this.b, this.h.c, this.d, linkedHashMap, 480));
        }
    }
}

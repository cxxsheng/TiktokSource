package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IInnerLiveFloatWindowService;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093290eRo extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1093290eRo(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        final boolean zBooleanValue;
        boolean z;
        String aid;
        String str;
        String str2;
        ILive live;
        Boolean bool;
        Intrinsics.checkNotNullParameter(v, "v");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (bool = (Boolean) live.getLiveSettingValue("live_smooth_enter_feed_voip", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IInnerLiveFloatWindowService iInnerLiveFloatWindowService = (IInnerLiveFloatWindowService) ServiceManager.getService(IInnerLiveFloatWindowService.class);
        if (iInnerLiveFloatWindowService != null && iInnerLiveFloatWindowService.floatWindowIsShowing()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "chat_video";
        if (z) {
            Context context = this.h.f;
            if (context != null) {
                DuxToast.showText(context, "请先关闭直播小窗");
            }
        } else {
            IManageRoomService iManageRoomServiceLJIIJJI = C14BS.LIZIZ.LJIIJJI();
            if (iManageRoomServiceLJIIJJI != null) {
                Context context2 = v.getContext();
                C14K2 c14k2 = new C14K2();
                c14k2.LJJIIZ = "feed";
                if (C21629519e6.LJIJI(this.b)) {
                    MomentService.INSTANCE.LJJJI().LIZLLL();
                } else {
                    Aweme aweme = this.b;
                    Integer numValueOf = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    c14k2.LIZJ = aid;
                    Aweme aweme2 = this.b;
                    if (aweme2 != null) {
                        numValueOf = Integer.valueOf(aweme2.getAwemeType());
                    }
                    c14k2.LIZLLL = numValueOf;
                    c14k2.LJ = this.b;
                }
                C19273510Lq c19273510Lq = new C19273510Lq();
                if (TextUtils.equals(this.c, "chat")) {
                    str = "chat_video";
                } else {
                    str = this.c;
                }
                c19273510Lq.LIZ = str;
                Aweme aweme3 = this.b;
                if (aweme3 == null || !aweme3.isLive()) {
                    str2 = "trans_layer";
                } else {
                    str2 = "live_trans_layer";
                }
                c19273510Lq.LIZIZ = str2;
                c19273510Lq.LJ = "homepage_hot";
                c14k2.LIZIZ = c19273510Lq;
                Aweme aweme4 = this.b;
                if (aweme4 != null && aweme4.isLive()) {
                    c14k2.LJIIIIZZ = LiveOuterService.LLLLLLIL().inLivingRoom();
                    c14k2.LJIIIZ = zBooleanValue;
                    c14k2.LJIIZILJ = new C14K7() { // from class: X.0Ub1
                        @Override // X.C14K7
                        public final void LIZ(Boolean bool2) {
                            Room roomLIZ;
                            Aweme aweme5 = this.LIZ.b;
                            if (aweme5 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme5)) != null) {
                                Long lValueOf = Long.valueOf(roomLIZ.getId());
                                boolean z2 = zBooleanValue;
                                lValueOf.longValue();
                                if (z2) {
                                    long jLongValue = lValueOf.longValue();
                                    ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
                                    if (iLiveOuterServiceLLLLLLIL2 != null) {
                                        iLiveOuterServiceLLLLLLIL2.LJJIJL(jLongValue);
                                    }
                                }
                            }
                        }
                    };
                }
                iManageRoomServiceLJIIJJI.LIZJ(context2, c14k2);
            }
        }
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.equals(this.c, "chat")) {
            str3 = this.c;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
        eventMapBuilderNewBuilder.appendParam("event_page", "trans_layer");
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(this.a.f, this.c, this.b));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.StartFeedLiveShareAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.StartFeedLiveShareAction", "doClick", "(Landroid/view/View;)V", "0");
    }
}

package X;

import Y.ACListenerS43S0100000_6;
import Y.ACListenerS7S0300000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS94S0100000_6;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0B2H, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0B2H extends C0BF6<FeedItem> {
    public static final /* synthetic */ int s = 0;
    public final C0B2W c;
    public final InterfaceC2284511ENi d;
    public final FeedDataKey e;
    public final boolean f;
    public final InterfaceC275120Ajb g;
    public final PublishSubject<FeedItem> h;
    public final PublishSubject<Boolean> i;
    public C2284211EMe j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Map<String, String> f1372m;
    public final InterfaceC2284741EOf n;
    public final C0BEM o;
    public Room p;
    public int q;
    public FeedItem r;

    public abstract void j2(FeedItem feedItem, Room room, int i);

    public String l2() {
        return "";
    }

    @Override // X.C0BF6
    public void onViewAttachedToWindow() {
        this.a = true;
        m2(this.p, new HashMap());
    }

    public String k2() {
        if (TTLiveService.getLiveService() != null) {
            return TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        }
        return "drawer_null";
    }

    public final void p2() throws Resources.NotFoundException {
        if (!this.f) {
            return;
        }
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(this.itemView.getContext());
        long jLJI = sharedPrefHelperLIZIZ.LJI("hotsoon.pref.DISLIKE_TIPS_RECORD_TIME", 0L);
        if (jLJI < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > jLJI && jCurrentTimeMillis - jLJI <= 5500) {
            sharedPrefHelperLIZIZ.LJIIIZ(-1L, "hotsoon.pref.DISLIKE_TIPS_RECORD_TIME");
            sharedPrefHelperLIZIZ.LIZ();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.itemView, iArr);
            int[] iArr2 = new int[2];
            View view = (View) this.itemView.getParent();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr2);
                int iMax = Math.max(0, iArr2[1] - iArr[1]);
                int height = (this.itemView.getHeight() - iMax) - Math.max(0, ((iArr[1] + this.itemView.getHeight()) - iArr2[1]) - view.getHeight());
                int dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b50);
                View viewInflate = View.inflate(this.itemView.getContext(), R.layout.__res_0x7f0d402a, null);
                final LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.awy);
                ((LinearLayout.LayoutParams) lottieAnimationView.getLayoutParams()).topMargin = (int) (((this.itemView.getHeight() / 2.0f) - (dimensionPixelSize / 2.0f)) - iMax);
                LivePopupWindow livePopupWindow = new LivePopupWindow(viewInflate, this.itemView.getWidth(), height, true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS43S0100000_6(livePopupWindow, 644));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(livePopupWindow, this.itemView, 51, iArr[0], iArr[1] + iMax);
                livePopupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0B2K
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        lottieAnimationView.cancelAnimation();
                    }
                });
                lottieAnimationView.setAnimation("dislike_live_tips.json");
                lottieAnimationView.loop(true);
                lottieAnimationView.playAnimation();
            }
        }
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        C2284211EMe c2284211EMeA7;
        FeedItem feedItem2 = feedItem;
        C0BEM c0bem = this.o;
        if (c0bem != null) {
            c2284211EMeA7 = c0bem.a7();
        } else {
            c2284211EMeA7 = null;
        }
        this.j = c2284211EMeA7;
        if (feedItem2 != null) {
            C0B2E c0b2e = feedItem2.item;
            if (c0b2e instanceof Room) {
                this.r = feedItem2;
                this.p = (Room) c0b2e;
                this.q = i;
                if (this.f) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.0B2I
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            C0B2H c0b2h = this.a;
                            Room room = c0b2h.p;
                            if (room == null || room.getOwner() == null) {
                                return false;
                            }
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(c0b2h.itemView, iArr);
                            int[] iArr2 = new int[2];
                            View view2 = (View) c0b2h.itemView.getParent();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
                            int iLIZJ = C1621630sBy.LIZJ(78.0f);
                            int iMax = Math.max(0, iArr2[1] - iArr[1]);
                            int height = (c0b2h.itemView.getHeight() - iMax) - Math.max(0, ((iArr[1] + c0b2h.itemView.getHeight()) - iArr2[1]) - view2.getHeight());
                            float f = iLIZJ / 2.0f;
                            if (height < (c0b2h.itemView.getHeight() / 2.0f) + f) {
                                return false;
                            }
                            View viewInflate = View.inflate(c0b2h.itemView.getContext(), R.layout.__res_0x7f0d3b64, null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f6__res_0x7f0a2bee);
                            ((FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()).topMargin = (int) (((c0b2h.itemView.getHeight() / 2.0f) - f) - iMax);
                            LivePopupWindow livePopupWindow = new LivePopupWindow(viewInflate, c0b2h.itemView.getWidth(), height, true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS43S0100000_6(livePopupWindow, 643));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS7S0300000_6(c0b2h, room, livePopupWindow, 64));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(livePopupWindow, c0b2h.itemView, 51, iArr[0], iArr[1] + iMax);
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    });
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
                }
                j2(feedItem2, this.p, i);
                PublishSubject<Boolean> publishSubject = this.i;
                if (publishSubject != null) {
                    i2(publishSubject.subscribe(new AConsumerS94S0100000_6(this, 421), new AConsumerS176S0000000_6(15)));
                    return;
                }
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
        this.p = null;
    }

    public void m2(Room room, Map<String, String> map) {
        String idStr;
        List<C2284211EMe> listLIZJ;
        String strLJ;
        String str;
        String str2;
        String str3;
        Object obj;
        String str4;
        String str5;
        Object obj2;
        String str6;
        int i;
        String str7;
        String str8;
        String str9;
        if (room == null) {
            return;
        }
        String str10 = "0";
        if (room.getOwner() == null) {
            idStr = "0";
        } else {
            idStr = room.getOwner().getIdStr();
        }
        HashMap map2 = new HashMap();
        map2.putAll(map);
        InterfaceC2284741EOf interfaceC2284741EOf = this.n;
        if (interfaceC2284741EOf != null) {
            listLIZJ = interfaceC2284741EOf.LIZJ();
        } else {
            listLIZJ = C2284831EOo.LJFF().LIZJ();
        }
        if (listLIZJ != null && listLIZJ.size() > 0 && !TextUtils.isEmpty(listLIZJ.get(0).LJ())) {
            strLJ = listLIZJ.get(0).LJ();
        } else {
            strLJ = "live_merge_null";
        }
        if (this.k) {
            map2.put("enter_from_merge", k2());
        } else {
            map2.put("enter_from_merge", strLJ);
        }
        FeedItem feedItem = this.r;
        if (feedItem != null && feedItem.contentCategory == 1) {
            map2.put("is_similar", ProfileManager.VERSION);
        }
        if (this.k) {
            str = "drawer_cover";
        } else {
            str = "live_cover";
        }
        map2.put("enter_method", str);
        map2.put("log_pb", room.getLog_pb());
        map2.put("anchor_id", String.valueOf(idStr));
        map2.put("request_id", room.getRequestId());
        map2.put("room_id", String.valueOf(room.getId()));
        map2.put("show_type", "stay");
        if (room.isLiveTypeAudio()) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        map2.put("live_type", str2);
        if (room.isThirdParty) {
            str3 = "thirdparty";
        } else {
            str3 = "general";
        }
        map2.put("streaming_type", str3);
        map2.put("event_belong", "live_view");
        map2.put("event_page", "live");
        if (!room.isReplay) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_live_recall", obj);
        map2.put("event_type", "core");
        Map<String, String> map3 = this.f1372m;
        String enterFromMerge = "";
        if (map3 == null || TextUtils.isEmpty(map3.get("pull_type"))) {
            str4 = "";
        } else {
            str4 = this.f1372m.get("pull_type");
        }
        map2.put("pull_type", str4);
        map2.put("event_module", "live");
        map2.put("action_type", "click");
        map2.put("is_with_cover", ProfileManager.VERSION);
        map2.put("is_with_title", ProfileManager.VERSION);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter instanceof C274770Aj2) && (str9 = ((C274770Aj2) filter).LJIIIIZZ) != null) {
            map2.put("distribute_source", str9);
        }
        if (this.k) {
            map2.put("live_window_mode", "small_picture");
        }
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = room.sceneTypeInfo;
        if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
            map2.put("joint_anchor_id", String.valueOf(idStr));
            map2.put("is_joint_room", ProfileManager.VERSION);
        }
        map2.put("order", String.valueOf(this.q));
        FeedItem feedItem2 = this.r;
        if (feedItem2 != null && feedItem2.isRecommendCard) {
            map2.put("is_popcard", ProfileManager.VERSION);
        }
        if (room.isMediaRoom()) {
            str5 = "media";
        } else {
            str5 = LiveAudienceAvatarConfig.DEFAULT;
        }
        map2.put("room_layout", str5);
        if (room.getAutoCover() != 0) {
            if (room.getAutoCover() == 1) {
                str8 = "autocover";
            } else {
                str8 = "other";
            }
            map2.put("cover_type", str8);
        }
        FeedItem feedItem3 = this.r;
        if (feedItem3 != null && !TextUtils.isEmpty(feedItem3.liveReason)) {
            map2.put("live_reason", this.r.liveReason);
        }
        FeedItem feedItem4 = this.r;
        if (feedItem4 != null && feedItem4.getRoom() != null && !TextUtils.isEmpty(this.r.getRoom().itemExplicitInfo)) {
            map2.put("live_recommend_info", this.r.getRoom().itemExplicitInfo);
        }
        ImageModel imageModel = room.operationLabel;
        if (imageModel != null) {
            map2.put("sub_info", String.valueOf(imageModel.getImageType()));
        }
        String str11 = "portrait";
        if (OrientationUtils.LJIIL()) {
            obj2 = "landscape";
        } else {
            obj2 = "portrait";
        }
        map2.put("screen_direction", obj2);
        Map<String, String> map4 = this.f1372m;
        if (map4 == null || TextUtils.isEmpty(map4.get("cover_content_category"))) {
            str6 = "";
        } else {
            str6 = this.f1372m.get("cover_content_category");
        }
        map2.put("cover_content_category", str6);
        ImageModel imageModel2 = room.contentLabel;
        if (imageModel2 != null) {
            map2.put("drawer_room_icon_type", String.valueOf(imageModel2.getImageType()));
        }
        C0B3N.LIZJ(this.itemView.getContext(), map2);
        map2.putAll(C0C7G.LIZIZ(room));
        HashMap map5 = new HashMap();
        if (room.getLinkMicInfo() != null) {
            RoomLinkInfo linkMicInfo = room.getLinkMicInfo();
            map5.put("channel_id", String.valueOf(linkMicInfo.channelId));
            map5.put("anchor_connect_status", String.valueOf(linkMicInfo.linkmicAnchorCount));
            map5.put("invite_mode", "connection");
            map5.put("pk_id", "0");
            LinkMicBattleSetting linkMicBattleSetting = linkMicInfo.battleSetting;
            if (linkMicBattleSetting != null && linkMicBattleSetting.finished != 1) {
                long j = linkMicBattleSetting.battleId;
                if (j > 0) {
                    map5.put("pk_id", String.valueOf(j));
                    long j2 = linkMicBattleSetting.playMode;
                    long j3 = linkMicBattleSetting.teamMode;
                    long j4 = linkMicBattleSetting.activityMode;
                    if (j2 == LinkMicBattleSetting.BattlePlayMode_SelfPK) {
                        str7 = "customize_pk";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_Vote) {
                        str7 = "vote";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_Compete) {
                        str7 = "compete";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_SpecifyGift) {
                        str7 = "focus_gift";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_Breakthrough) {
                        str7 = "cooperation";
                    } else if (j4 == LinkMicBattleSetting.ActivityMode_FlexActivity) {
                        str7 = "activity_pk";
                    } else if (j4 == LinkMicBattleSetting.ActivityMode_PkSeason) {
                        str7 = "pk_season";
                    } else if (j3 == LinkMicBattleSetting.TeamMode_Team) {
                        str7 = "team_pk";
                    } else {
                        str7 = "routine_pk";
                    }
                    map5.put("invite_mode", str7);
                }
            }
        }
        map2.putAll(map5);
        RoomContext roomContextVo1 = RoomContext.vo1();
        if (roomContextVo1 != null && roomContextVo1.Tn1()) {
            LiveVSLog.p.getClass();
            LiveVSLog liveVSLogLIZIZ = C930870aDq.LIZIZ(room);
            map2.put("is_vs", ProfileManager.VERSION);
            if (!roomContextVo1.LJJJJZI().getValue().booleanValue()) {
                str11 = "landscape";
            }
            map2.put("vs_screen_type", str11);
            if (TTLiveService.getLiveService() != null) {
                enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
            }
            map2.put("drawer_page", enterFromMerge);
            map2.putAll(liveVSLogLIZIZ.LIZ());
            FeedItem feedItem5 = this.r;
            if (feedItem5 != null) {
                i = feedItem5.cameraType;
            } else {
                i = 0;
            }
            C07WW.LIZ(i, room, map2);
            C921700Zz3.LJFF(map2);
            C0B3N.LIZLLL("livesdk_live_machine_show", map2);
            return;
        }
        if (room.episodeExtra != null && !room.isMergeVSRoom()) {
            VSRoomLog vSRoomLogBuildVSRoomLog = VSRoomLog.LJJIL.buildVSRoomLog(room);
            map2.put("is_vs", ProfileManager.VERSION);
            C18490075x.LIZJ.LIZJ("live_show", map2, vSRoomLogBuildVSRoomLog);
            map2.putAll(vSRoomLogBuildVSRoomLog.LIZIZ());
            return;
        }
        C921700Zz3.LJFF(map2);
        if (room.getOwner() != null && room.getOwner().getFollowInfo() != null) {
            if (room.getOwner().isFollowing()) {
                str10 = ProfileManager.VERSION;
            }
            map2.put("is_fans", str10);
        }
        C0B3N.LIZLLL("livesdk_live_show", map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean o2(com.bytedance.android.live.base.model.feed.FeedItem r33, boolean r34, java.lang.String r35, android.os.Bundle r36) {
        /*
            Method dump skipped, instructions count: 1773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2H.o2(com.bytedance.android.live.base.model.feed.FeedItem, boolean, java.lang.String, android.os.Bundle):boolean");
    }

    public C0B2H(View view, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, C0BEM c0bem) {
        boolean z;
        super(view);
        this.c = c0b2w;
        this.d = interfaceC2284511ENi;
        this.e = feedDataKey;
        if (feedDataKey != null && interfaceC2284741EOf != null && interfaceC2284741EOf.LIZ(feedDataKey.c)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.g = interfaceC275120Ajb;
        this.h = publishSubject;
        this.i = publishSubject2;
        this.o = c0bem;
        this.n = interfaceC2284741EOf;
    }
}

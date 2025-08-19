package Y;

import X.C04SR;
import X.C0C1Q;
import X.C0C5M;
import X.C0C7G;
import X.C0CCE;
import X.C0XNL;
import X.C1485210odw;
import X.C1777306qu;
import X.C1777406qv;
import X.C1777506qw;
import X.C2359291HGy;
import X.C309360Bxj;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702406ep;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACListenerS2S0400000_3 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S0400000_3 aCListenerS2S0400000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0400000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0400000_3.class.getName());
            LIZ$0(aCListenerS2S0400000_3, view);
        }
    }

    public static void LIZ$0(ACListenerS2S0400000_3 aCListenerS2S0400000_3, View view) {
        String interactId;
        String idString;
        String interactId2;
        String str;
        String idString2;
        String idString3;
        String interactId3;
        IBaseUser user;
        IBaseUser user2;
        IBaseUser user3;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        C0CCE value2;
        C0C1Q c0c1q = (C0C1Q) aCListenerS2S0400000_3.l0;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) aCListenerS2S0400000_3.l1;
        String str2 = "";
        if (iLinkPlayerInfoBridge == null || (interactId = iLinkPlayerInfoBridge.getInteractId()) == null) {
            interactId = "";
        }
        String simpleName = null;
        if (c0c1q.LIZLLL(interactId) != ((VideoTalkRoomManageDialog) aCListenerS2S0400000_3.l2).isCameraOpen) {
            ToastUtil.centerToast(R.string.__res_0x7f119ce3);
            ((VideoTalkRoomManageDialog) aCListenerS2S0400000_3.l2).dismiss();
        } else {
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && value2.LJJIII() != null) {
                TalkRoomLogUtils.LJLIIL((Integer) aCListenerS2S0400000_3.l3, null, map);
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
                map.put("play_type", "video_friend");
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) aCListenerS2S0400000_3.l1;
            if (iLinkPlayerInfoBridge2 == null || (user3 = iLinkPlayerInfoBridge2.getUser()) == null || (idString = user3.getIdString()) == null) {
                idString = "";
            }
            map.put("to_user_id", idString);
            C0C1Q c0c1q2 = (C0C1Q) aCListenerS2S0400000_3.l0;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = (ILinkPlayerInfoBridge) aCListenerS2S0400000_3.l1;
            if (iLinkPlayerInfoBridge3 == null || (interactId2 = iLinkPlayerInfoBridge3.getInteractId()) == null) {
                interactId2 = "";
            }
            if (c0c1q2.LIZLLL(interactId2)) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("button_type", str);
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = (ILinkPlayerInfoBridge) aCListenerS2S0400000_3.l1;
            if (iLinkPlayerInfoBridge4 == null || (user2 = iLinkPlayerInfoBridge4.getUser()) == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            TalkRoomLogUtils.LLIIIJ(idString2, map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_user_camera_open_click", map, IRoom.class);
            ((VideoTalkRoomManageDialog) aCListenerS2S0400000_3.l2).dismiss();
            C0C1Q c0c1q3 = (C0C1Q) aCListenerS2S0400000_3.l0;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge5 = (ILinkPlayerInfoBridge) aCListenerS2S0400000_3.l1;
            if (iLinkPlayerInfoBridge5 == null || (user = iLinkPlayerInfoBridge5.getUser()) == null || (idString3 = user.getIdString()) == null) {
                idString3 = "";
            }
            C0C1Q c0c1q4 = (C0C1Q) aCListenerS2S0400000_3.l0;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge6 = (ILinkPlayerInfoBridge) aCListenerS2S0400000_3.l1;
            if (iLinkPlayerInfoBridge6 != null && (interactId3 = iLinkPlayerInfoBridge6.getInteractId()) != null) {
                str2 = interactId3;
            }
            c0c1q3.LIZIZ(idString3, !c0c1q4.LIZLLL(str2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0400000_3.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.di.VideoTalkRoomManageDialog$initViews$2$1", "com_bytedance_android_live_liveinteract_videotalk_dialog_VideoTalkRoomManageDialog$initViews$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$1(ACListenerS2S0400000_3 aCListenerS2S0400000_3, View view) {
        String str;
        final C1777306qu c1777306qu = (C1777306qu) aCListenerS2S0400000_3.l0;
        final User user = (User) aCListenerS2S0400000_3.l1;
        final C1777506qw c1777506qw = (C1777506qw) aCListenerS2S0400000_3.l2;
        final C1777406qv c1777406qv = (C1777406qv) aCListenerS2S0400000_3.l3;
        Disposable disposable = c1777306qu.c;
        if (disposable != null) {
            disposable.dispose();
        }
        String anchorId = user.getIdStr();
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        FollowParams.Builder builder = new FollowParams.Builder();
        builder.setUserId(anchorId);
        FollowParams.Builder builder2 = builder;
        builder2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.RECOMMEND_ANCHOR_CARD));
        Observable<C1485210odw> observableFollow = interfaceC1485280oe3User.follow(builder2.build());
        Intrinsics.checkNotNullExpressionValue(observableFollow, "follow(...)");
        c1777306qu.c = observableFollow.subscribe(new Consumer() { // from class: X.06qs
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C1777306qu c1777306qu2 = c1777306qu;
                C1777506qw c1777506qw2 = c1777506qw;
                C1777406qv c1777406qv2 = c1777406qv;
                User user2 = user;
                c1777306qu2.getClass();
                RxBus.LIZJ().LIZ(new FollowStateChangeEvent((C1485210odw) obj));
                C1777306qu.LJII(false, c1777506qw2, c1777406qv2);
                if (user2.getFollowInfo().getFollowStatus() == 3) {
                    user2.getFollowInfo().setFollowStatus(2L);
                } else {
                    user2.getFollowInfo().setFollowStatus(1L);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("关注成功,id=");
                sb.append(user2.getIdStr());
                ALogger.i("LiveRecommendViewBinder", StringBuilderCache.release(sb));
            }
        }, new AConsumerS91S0100000_3(user, 657));
        DataCenter dataCenter = c1777306qu.b;
        String strValueOf = String.valueOf(user.getIdStr());
        HashMap<String, String> mapLIZ = C04SR.LIZ(dataCenter);
        Room room = (Room) dataCenter.get("data_room", (String) null);
        mapLIZ.put("click_user_position", "anchor_recommend");
        mapLIZ.put("request_page", "anchor_recommend");
        mapLIZ.put("to_user_id", strValueOf);
        if (room != null) {
            mapLIZ.put("live_type", C0C7G.LIZ(room.getStreamType()));
            if (room.isMediaRoom()) {
                str = "media";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            mapLIZ.put("room_layout", str);
            mapLIZ.put("log_pb", room.getLog_pb());
        }
        mapLIZ.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
        mapLIZ.put("anchor_cnt", ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getLinkAnchorCount());
        String str2 = "0";
        if (RoomContext.vo1() == null) {
            mapLIZ.put("if_clear_mode", "0");
        } else {
            if (RoomContext.vo1().LJI().getValue().booleanValue()) {
                str2 = ProfileManager.VERSION;
            }
            mapLIZ.put("if_clear_mode", str2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_follow", mapLIZ, Room.class);
    }

    public ACListenerS2S0400000_3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj4;
    }
}

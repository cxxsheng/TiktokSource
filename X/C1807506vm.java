package X;

import android.content.Context;
import com.bytedance.android.live.base.utils.StringUtils;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IAudienceGameDataService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.06vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1807506vm {
    public final CompositeDisposable LIZ = new CompositeDisposable();

    public final void LIZ(Context context, String str, IRoom iRoom, final InterfaceC1807706vo interfaceC1807706vo) {
        int i;
        Object obj;
        Object obj2;
        if (iRoom == null) {
            return;
        }
        IMiddlewareUserCenter iMiddlewareUserCenterLIZIZ = C1423605ax.LIZIZ();
        FollowParams.Builder builderFollowParams = IMiddlewareUserCenter.CC.followParams();
        builderFollowParams.setUserId(str);
        FollowParams.Builder builder = builderFollowParams;
        builder.setRequestId(iRoom.getRequestId());
        builder.setEnterLiveSource("live_detail");
        String str2 = "live_over";
        builder.setFromLabel("live_over");
        builder.setRoomId(0L);
        builder.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.END_PAGE));
        builder.setRoomLabels(iRoom.getLabels());
        iMiddlewareUserCenterLIZIZ.followWithSync(context, iRoom, builder.build()).subscribe(new Observer<IFollowPair>() { // from class: X.06vn
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                InterfaceC1807706vo interfaceC1807706vo2 = interfaceC1807706vo;
                if (interfaceC1807706vo2 != null) {
                    interfaceC1807706vo2.a6(th);
                }
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                this.b.LIZ.add(disposable);
            }

            @Override // io.reactivex.Observer
            public final void onNext(IFollowPair iFollowPair) {
                IFollowPair iFollowPair2 = iFollowPair;
                InterfaceC1807706vo interfaceC1807706vo2 = interfaceC1807706vo;
                if (interfaceC1807706vo2 != null) {
                    interfaceC1807706vo2.Te(iFollowPair2);
                }
            }
        });
        if (iRoom.getOwner() != null && StringUtils.LIZ(iRoom.getOwner().getIdString(), str)) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            HashMap map = new HashMap();
            map.put("growth_deepevent", String.valueOf(1));
            map.put("is_live_end", ProfileManager.VERSION);
            map.put("live_type", C0C7G.LIZ(iRoom.getStreamType()));
            map.putAll(C0C7G.LIZIZ(iRoom));
            String str3 = "0";
            if (!((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).isPlayingGame()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_gaming", obj);
            if (!LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_screen_clear", obj2);
            IAudienceGameDataService iAudienceGameDataService = (IAudienceGameDataService) ServiceManager.getService(IAudienceGameDataService.class);
            if (iAudienceGameDataService != null) {
                map.put("game_id", String.valueOf(iAudienceGameDataService.getCurrentGameId()));
                map.put("game_name", iAudienceGameDataService.getCurrentGameName());
            }
            map.put("connection_type", ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkConnectionType());
            map.put("anchor_cnt", ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getLinkAnchorCount());
            if (MiddlewareRoomContext.Lm1() != null) {
                if (MiddlewareRoomContext.Lm1().LJI().getValue().booleanValue()) {
                    str3 = ProfileManager.VERSION;
                }
                map.put("if_clear_mode", str3);
            } else {
                map.put("if_clear_mode", "0");
            }
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            Object[] objArr = new Object[7];
            objArr[0] = LiveShareLog.class;
            if (i == 0) {
                str2 = "live_anchor_c_audience";
            }
            FollowLog followLog = new FollowLog(str2, String.valueOf(str), i);
            followLog.setFollowScene(FollowLog.Scene.EndRoomWidget, "audience_to_anchor", ProfileManager.VERSION);
            objArr[1] = followLog;
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live_interact";
            c274780Aj3.LJFF = "core";
            c274780Aj3.LIZIZ = "live_detail";
            objArr[2] = c274780Aj3;
            objArr[3] = Room.class;
            objArr[4] = RecommendSourceLog.class;
            objArr[5] = LiveAdLog.inst();
            objArr[6] = LiveEndPageLog.class;
            middlewareLiveLoggerInst.sendLog("livesdk_follow", map, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.liv569", "fol", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

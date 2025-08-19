package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.config.TEMP_FIX_SHARE_CALLBACK;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0obg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483810obg extends BaseStatefulMethod<LiveWebShareParams, Object> {
    public IShareInfoProvider a;
    public Disposable b;
    public CallContext c;
    public Map<String, String> d;
    public final C1483870obm e = new LiveEmptyObserver<IBaseUser>() { // from class: X.0obm
        @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
        public final void onNext(Object obj) {
            this.a.LJIIJ();
        }
    };

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = null;
    }

    public final void LJIIJ() {
        boolean zBooleanValue;
        final HashMap map = new HashMap();
        final Room currentRoom = C313670CBe.LJ().getCurrentRoom();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null) {
            map.putAll(filter.getMap());
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(Room.class);
        if (filter != null) {
            map.putAll(filter2.getMap());
        }
        C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(currentRoom);
        c20675715oeBuildUponRoom.LJJIIZ = map;
        if (currentRoom != null && currentRoom.getStreamType() == LiveMode.MEDIA) {
            zBooleanValue = C1748406mF.LIZ.getValue().booleanValue();
        } else {
            zBooleanValue = true;
        }
        c20675715oeBuildUponRoom.LJJIJIL = zBooleanValue;
        if (currentRoom != null) {
            ALogger.d("SharePanelMethod", "room not null,start build upon visibility param");
            C04YF c04yf = MiddlewareRoomContext.y8;
            long roomId = currentRoom.getRoomId();
            c04yf.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(roomId, null);
            if (middlewareRoomContextLIZ != null) {
                C1452920nnr.LIZ(middlewareRoomContextLIZ, c20675715oeBuildUponRoom);
            }
        }
        C1873907Fm c1873907Fm = new C1873907Fm();
        C14NT c14nt = new C1483850obk() { // from class: X.0obi
            @Override // X.C1483850obk, X.C14NT
            public final void LIZ(Throwable th) {
                ALogger.e("SharePanelMethod", th);
            }

            @Override // X.C1483850obk, X.C14NT
            public final void onSuccess(String str, String str2) {
                this.LIZJ.LJIIJJI(currentRoom.getId(), str, 1, currentRoom.getLabels());
                C1483810obg c1483810obg = this.LIZJ;
                Room room = currentRoom;
                c1483810obg.getClass();
                C1483810obg.LJIIIIZZ(room, str, str2, "live", null);
                C1483810obg c1483810obg2 = this.LIZJ;
                Map map2 = map;
                c1483810obg2.getClass();
                C1483810obg.LJIIIZ(str, str2, map2);
            }
        };
        if (TEMP_FIX_SHARE_CALLBACK.INSTANCE.getValue().booleanValue()) {
            c14nt = new C14NT() { // from class: X.0obh
                @Override // X.C14NT
                public final boolean LIZJ(ShareParams shareParams) {
                    return false;
                }

                @Override // X.C14NT
                public final void LIZ(Throwable th) {
                    ALogger.e("SharePanelMethod", th);
                }

                @Override // X.C14NT
                public final void onSuccess(String str, String str2) {
                    this.LIZJ.LJIIJJI(currentRoom.getId(), str, 1, currentRoom.getLabels());
                    C1483810obg c1483810obg = this.LIZJ;
                    Room room = currentRoom;
                    c1483810obg.getClass();
                    C1483810obg.LJIIIIZZ(room, str, str2, "live", null);
                    C1483810obg c1483810obg2 = this.LIZJ;
                    Map map2 = map;
                    c1483810obg2.getClass();
                    C1483810obg.LJIIIZ(str, str2, map2);
                }
            };
        }
        ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.getService(ILiveMiddlewareShareService.class);
        c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
        c1873907Fm.LIZIZ = (Activity) this.c.getContext();
        iLiveMiddlewareShareService.share(c1873907Fm.LIZ(), "SharePanelMethod", LiveShareType.SHARE_DIALOG, c14nt);
        finishWithSuccess();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0obm] */
    public C1483810obg(IShareInfoProvider iShareInfoProvider) {
        this.a = iShareInfoProvider;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(LiveWebShareParams liveWebShareParams, CallContext callContext) {
        final C1483860obl c1483860obl;
        boolean zBooleanValue;
        LiveWebShareParams liveWebShareParams2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        final LiveWebShareParams params = liveWebShareParams;
        InterfaceC1484120ocB interfaceC1484120ocB = new InterfaceC1484120ocB() { // from class: X.0obn
            @Override // X.InterfaceC1484120ocB
            public final void LIZ(Object obj) {
                this.LIZ.finishWithRawResult((JSONObject) obj);
            }
        };
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJJJ()) {
            c1483860obl = new UseReturnDataCallbackHandler(interfaceC1484120ocB);
        } else {
            c1483860obl = new C1483860obl();
        }
        this.c = callContext;
        final Room currentRoom = C313670CBe.LJ().getCurrentRoom();
        final HashMap<String, String> map = new HashMap<>();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null) {
            map.putAll(filter.getMap());
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(Room.class);
        if (filter != null) {
            map.putAll(filter2.getMap());
        }
        if (params.LJIJI() != null) {
            map.putAll(params.LJIJI());
        }
        HashMap<String, String> map2 = new HashMap<>();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            String currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            if (!TextUtils.isEmpty(currentUserIdStr)) {
                map2.put("from_user_id", currentUserIdStr);
            }
        }
        String str = map.get("content_type");
        if (!TextUtils.isEmpty(str)) {
            map2.put("content_type", str);
        }
        if (!TextUtils.isEmpty(params.LJJIL())) {
            this.a.getShareInfo();
            ShareInfo shareInfo = new ShareInfo(params.LJJIJIIJIL(), params.LJFF(), params.LJIILJJIL(), params.LJJIL());
            if (!TextUtils.isEmpty(shareInfo.getUrl())) {
                Uri.Builder builderBuildUpon = Uri.parse(shareInfo.getUrl()).buildUpon();
                builderBuildUpon.appendQueryParameter("share_ht_uid", ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
                C20675715oe c20675715oeBuilder = ShareParams.builder();
                c20675715oeBuilder.LJIILL = shareInfo.getTitle();
                c20675715oeBuilder.LJIIZILJ = shareInfo.getDescription();
                c20675715oeBuilder.LJIJ = shareInfo.getImage();
                c20675715oeBuilder.LJIILJJIL = builderBuildUpon.toString();
                c20675715oeBuilder.LJJIIZ = map;
                c20675715oeBuilder.LJJJI = map;
                c20675715oeBuilder.LJJJ = map2;
                if (currentRoom != null && currentRoom.getStreamType() == LiveMode.MEDIA) {
                    zBooleanValue = C1748406mF.LIZ.getValue().booleanValue();
                } else {
                    zBooleanValue = true;
                }
                c20675715oeBuilder.LJJIJIL = zBooleanValue;
                c20675715oeBuilder.LIZIZ = params.LJJIII();
                if (!TextUtils.isEmpty(params.LJJI())) {
                    liveWebShareParams2 = params;
                } else {
                    liveWebShareParams2 = null;
                }
                c20675715oeBuilder.LJJJJLL = liveWebShareParams2;
                c20675715oeBuilder.LIZIZ().putString("key_share_from_method_tag", "SharePanelMethod");
                C1873907Fm c1873907Fm = new C1873907Fm();
                ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.getService(ILiveMiddlewareShareService.class);
                c1873907Fm.LIZLLL = c20675715oeBuilder.LIZ();
                c1873907Fm.LIZIZ = (Activity) callContext.getContext();
                iLiveMiddlewareShareService.share(c1873907Fm.LIZ(), "SharePanelMethod", LiveShareType.SHARE_DIALOG, new C1483860obl() { // from class: X.0obj
                    @Override // X.C1483860obl
                    public final void LJFF() {
                        c1483860obl.LJFF();
                    }

                    @Override // X.C1483860obl
                    public final void LJI() {
                        c1483860obl.LJI();
                    }

                    @Override // X.C1483860obl
                    public final void LJII() {
                        IShareInfoProvider iShareInfoProvider = this.LJ.a;
                        if (iShareInfoProvider != null) {
                            iShareInfoProvider.refreshFromShare();
                        }
                    }

                    @Override // X.C1483860obl, X.C1483850obk
                    public final void LIZLLL(String str2) {
                        c1483860obl.LIZLLL(str2);
                    }

                    @Override // X.C1483860obl
                    public final void LJ(boolean z) {
                        c1483860obl.LJ(z);
                    }

                    @Override // X.C1483850obk, X.C14NT
                    public final void LIZ(Throwable th) {
                        c1483860obl.LIZ(th);
                        ALogger.e("SharePanelMethod", th);
                    }

                    @Override // X.C1483850obk, X.C14NT
                    public final void onSuccess(String str2, String str3) {
                        String labels;
                        c1483860obl.onSuccess(str2, str3);
                        if (str2 != "chat_merge") {
                            C1483810obg c1483810obg = this.LJ;
                            Room room = currentRoom;
                            if (room == null) {
                                labels = "";
                            } else {
                                labels = room.getLabels();
                            }
                            c1483810obg.LJIIJJI(0L, str2, 1, labels);
                            C1483810obg c1483810obg2 = this.LJ;
                            Room room2 = currentRoom;
                            LiveWebShareParams liveWebShareParams3 = params;
                            c1483810obg2.getClass();
                            C1483810obg.LJIIIIZZ(room2, str2, str3, "URL", liveWebShareParams3);
                            C1483810obg c1483810obg3 = this.LJ;
                            HashMap map3 = map;
                            c1483810obg3.getClass();
                            C1483810obg.LJIIIZ(str2, str3, map3);
                        }
                    }

                    @Override // X.C1483850obk, X.InterfaceC1440310nTW
                    public final void LIZIZ(String str2, String str3, Map<String, List<String>> map3) {
                        String labels;
                        c1483860obl.LIZIZ(str2, str3, map3);
                        if (C1HO4.LIZ(str2, map3)) {
                            return;
                        }
                        C1483810obg c1483810obg = this.LJ;
                        Room room = currentRoom;
                        if (room == null) {
                            labels = "";
                        } else {
                            labels = room.getLabels();
                        }
                        c1483810obg.LJIIJJI(0L, str2, 1, labels);
                        C1483810obg c1483810obg2 = this.LJ;
                        Room room2 = currentRoom;
                        LiveWebShareParams liveWebShareParams3 = params;
                        c1483810obg2.getClass();
                        C1483810obg.LJIIIIZZ(room2, str2, str3, "URL", liveWebShareParams3);
                    }
                });
                if (!params.LJJJ()) {
                    finishWithSuccess();
                    return;
                }
                return;
            }
            return;
        }
        if (currentRoom != null) {
            if (params.LJIJJLI()) {
                if (!((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isLogin()) {
                    this.d = map;
                    ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().login(callContext.getContext(), MiddlewareLoginParams.builder().build()).subscribe(this.e);
                    return;
                } else {
                    LJIIJ();
                    return;
                }
            }
            LJIIJ();
            return;
        }
        finishWithFailure();
    }

    public static void LJIIIZ(String str, String str2, Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("share_type", str2);
        map2.put("platform", str);
        MiddlewareLiveLogger.inst().sendLog("share_all_theme", map2, new Object[0]);
    }

    public final void LJIIJJI(long j, String str, int i, String str2) {
        int iLIZIZ = C1HO4.LIZIZ(str);
        this.b = ((C940080aSh) ((IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)).roomInteractService()).LIZ(new InterfaceC940090aSi() { // from class: X.05xs
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC940090aSi
            public final void invoke(Object obj) {
                T t2;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                if (c1430760nE7 != null && (t2 = c1430760nE7.data) != 0 && ((ShareReportResult) t2).getDeltaIntimacy() > 0) {
                    RxBus.LIZJ().LIZ(new C1533005sb((ShareReportResult) c1430760nE7.data));
                }
            }
        }, j, iLIZIZ, 1, str2);
    }

    public static void LJIIIIZZ(Room room, String str, String str2, String str3, LiveWebShareParams liveWebShareParams) {
        HashMap map = new HashMap();
        map.put("share_platform", str);
        map.put("is_pyramid_sale", "0");
        map.put("share_type", str2);
        if (room != null) {
            map.put("log_pb", room.getLog_pb());
        }
        map.put("share_content", str3);
        if (liveWebShareParams != null) {
            String customParams = liveWebShareParams.getCustomParams();
            HashMap map2 = new HashMap();
            if (!TextUtils.isEmpty(customParams)) {
                if (room != null) {
                    try {
                        map2.put("life_share_id", room.lifeShareId);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.j.sha47", "gloclifshp", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(customParams).optJSONObject("local_life_params");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("share_info");
                    if (!TextUtils.isEmpty(strOptString)) {
                        Map<String, String> localLifeShareParams = ((ILiveMiddlewareShareService) ServiceManager.getService(ILiveMiddlewareShareService.class)).getLocalLifeShareParams(strOptString);
                        if (!localLifeShareParams.isEmpty()) {
                            map2.putAll(localLifeShareParams);
                        }
                    }
                }
            }
            map.putAll(map2);
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LJI = "click";
        c274780Aj3.LIZIZ = "H5";
        middlewareLiveLoggerInst.sendLog("share", map, c274780Aj3, Room.class);
    }
}

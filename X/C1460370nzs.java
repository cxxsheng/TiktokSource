package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameDataChannelConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460370nzs implements C078W {
    public DataCenter a;
    public Context b;
    public View c;
    public final InterfaceC1460390nzu d;
    public boolean e;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public C1460370nzs() {
        InterfaceC1460390nzu interfaceC1460390nzuNewGPViewAppearObserver$default;
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
            interfaceC1460390nzuNewGPViewAppearObserver$default = IGameCPTrackService.CC.newGPViewAppearObserver$default(iGameCPTrackServiceLLLILZ, 0L, true, 0.0f, true, 5, null);
        } else {
            interfaceC1460390nzuNewGPViewAppearObserver$default = null;
        }
        this.d = interfaceC1460390nzuNewGPViewAppearObserver$default;
        C1673506aA.LIZJ().LJ(ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE.extended());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1460370nzs.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(String str) {
        Room room;
        String idString;
        IUser iUserAuthor;
        DataCenter dataCenter = this.a;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            HashMap map = new HashMap();
            if (room == null || (iUserAuthor = room.author()) == null || (idString = iUserAuthor.getIdString()) == null) {
                idString = "0";
            }
            map.put("promote_id", idString);
            map.put("btn_type", "promote_icon");
            iHostGameCP.LLLLLLLZIL(0, str, map, false);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.e = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0nzt] */
    @Override // X.C078W
    public final void LLLLLLIL(final View view, DataCenter dataCenter) throws JSONException {
        String currentUserIdStr;
        IGameCpLiveService gameCpLiveService;
        Boolean bool;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.c = view;
        this.a = dataCenter;
        Context context = view.getContext();
        if (!(context instanceof Activity)) {
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
                if (!(context instanceof Activity)) {
                    context = view.getContext();
                }
            } else {
                context = view.getContext();
            }
        }
        Intrinsics.checkNotNull(context);
        this.b = context;
        InterfaceC1460390nzu interfaceC1460390nzu = this.d;
        if (interfaceC1460390nzu != null) {
            interfaceC1460390nzu.LIZ();
        }
        InterfaceC1460390nzu interfaceC1460390nzu2 = this.d;
        if (interfaceC1460390nzu2 != 0) {
            interfaceC1460390nzu2.LIZIZ(view, new Function2<Boolean, Float, Unit>() { // from class: X.0nzt
                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(Boolean bool2, Float f) {
                    boolean zBooleanValue;
                    IGameCPTrackService iGameCPTrackServiceLLLILZ;
                    IGameCPTrackService iGameCPTrackServiceLLLILZ2;
                    IGameCpLiveService gameCpLiveService2;
                    Boolean bool3;
                    boolean zBooleanValue2 = bool2.booleanValue();
                    float fFloatValue = f.floatValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    DataCenter dataCenter2 = this.a.a;
                    if (dataCenter2 != null && (bool3 = (Boolean) dataCenter2.get("data_current_is_preview", (String) Boolean.FALSE)) != null) {
                        zBooleanValue = bool3.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
                    if (iMiddlewareHostGameCP != null && (gameCpLiveService2 = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
                        DataCenter dataCenter3 = this.a.a;
                        String strLIZ = null;
                        if (dataCenter3 != null) {
                            strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter3);
                        }
                        gameCpLiveService2.fillGameCpTrackAttrMap(linkedHashMap, strLIZ, zBooleanValue);
                    }
                    if (zBooleanValue2) {
                        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ2 = iHostGameCP.LLLILZ()) != null) {
                            iGameCPTrackServiceLLLILZ2.LJIIL(view, "dygame_module_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("route", SerializeUtilKt.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "live_detail")))), TuplesKt.to("location", SerializeUtilKt.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_page", "live_more")))), TuplesKt.to("module_name", "promote_icon"), TuplesKt.to("attr", SerializeUtilKt.toJson(linkedHashMap))));
                        }
                    } else {
                        linkedHashMap.put("duration", String.valueOf(fFloatValue));
                        IHostGameCP iHostGameCP2 = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                        if (iHostGameCP2 != null && (iGameCPTrackServiceLLLILZ = iHostGameCP2.LLLILZ()) != null) {
                            iGameCPTrackServiceLLLILZ.LJIIL(view, "dygame_module_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("route", SerializeUtilKt.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "live_detail")))), TuplesKt.to("location", SerializeUtilKt.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_page", "live_more")))), TuplesKt.to("module_name", "promote_icon"), TuplesKt.to("attr", SerializeUtilKt.toJson(linkedHashMap))));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        if (!this.e) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "more");
            LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            String strLIZ = null;
            C0B0G.LIZIZ(100, jSONObject, null, eventType);
            Pair[] pairArr = new Pair[2];
            boolean zBooleanValue = false;
            pairArr[0] = TuplesKt.to("enter_from", "more");
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            pairArr[1] = TuplesKt.to("user_id", currentUserIdStr);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            if (currentScene != 4) {
                if (currentScene != 5) {
                    if (currentScene != 12) {
                        switch (currentScene) {
                            case 8:
                                mapMutableMapOf.put("function_type", "radio");
                                break;
                            case 9:
                                mapMutableMapOf.put("function_type", "ktv");
                                break;
                            case 10:
                                mapMutableMapOf.put("function_type", "watch");
                                break;
                        }
                    } else {
                        mapMutableMapOf.put("function_type", "party");
                    }
                } else {
                    mapMutableMapOf.put("function_type", "radio");
                    C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
                    if (!(c1627510sLSLJFF instanceof RoomContext)) {
                        c1627510sLSLJFF = null;
                    }
                    CommonRoomContext commonRoomContext = (CommonRoomContext) c1627510sLSLJFF;
                    if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                        mapMutableMapOf.put("function_type", "party");
                    }
                }
            } else {
                mapMutableMapOf.put("function_type", "audience");
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_game_promote_user_promote_icon_show", mapMutableMapOf, Room.class, C274780Aj3.class, LiveAdLog.inst());
            LIZIZ("livesdk_game_promote_user_btn_show");
            DataCenter dataCenter2 = this.a;
            if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_current_is_preview", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            }
            IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
                Context context2 = this.b;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context2 = null;
                }
                DataCenter dataCenter3 = this.a;
                if (dataCenter3 != null) {
                    strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter3);
                }
                gameCpLiveService.LIZ(context2, strLIZ, zBooleanValue);
            }
            this.e = true;
        }
    }

    public static void LIZ(C1460370nzs c1460370nzs, View view) throws JSONException {
        boolean zBooleanValue;
        String strLIZ;
        boolean zIsCardVisible;
        Object obj;
        Room room;
        RoomGameData roomGameData;
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        String gameId;
        String fusionTagId;
        Object obj2;
        String idString;
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IGameCpLiveService gameCpLiveService;
        IGameCpLiveService gameCpLiveService2;
        IGameCpLiveService gameCpLiveService3;
        String strLIZ2;
        Boolean bool;
        DataCenter dataCenter = c1460370nzs.a;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_current_is_preview", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        String currentUserIdStr = null;
        if (iMiddlewareHostGameCP != null && (gameCpLiveService3 = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
            Context context = c1460370nzs.b;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            DataCenter dataCenter2 = c1460370nzs.a;
            if (dataCenter2 != null) {
                strLIZ2 = DataCenterExtensionsKt.LIZ(null, dataCenter2);
            } else {
                strLIZ2 = null;
            }
            gameCpLiveService3.onAudienceClickMoreIcon(context, strLIZ2, zBooleanValue);
        }
        DataCenter dataCenter3 = c1460370nzs.a;
        if (dataCenter3 != null) {
            strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter3);
        } else {
            strLIZ = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMiddlewareHostGameCP iMiddlewareHostGameCP2 = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP2 != null && (gameCpLiveService2 = iMiddlewareHostGameCP2.getGameCpLiveService()) != null) {
            gameCpLiveService2.fillGameCpTrackAttrMap(linkedHashMap, strLIZ, zBooleanValue);
        }
        Pair[] pairArr = new Pair[4];
        IMiddlewareHostGameCP iMiddlewareHostGameCP3 = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP3 != null && (gameCpLiveService = iMiddlewareHostGameCP3.getGameCpLiveService()) != null) {
            zIsCardVisible = gameCpLiveService.isCardVisible();
        } else {
            zIsCardVisible = false;
        }
        if (!zIsCardVisible) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_introduce", obj);
        pairArr[1] = TuplesKt.to("enter_from", "more");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        pairArr[2] = TuplesKt.to("user_id", currentUserIdStr);
        pairArr[3] = TuplesKt.to("if_clear_mode", ClearScreenLogUtils.Companion.LIZ());
        C2359291HGy.LIZLLL().sendLog("livesdk_game_promote_user_promote_icon_click", MapsKt__MapsKt.mutableMapOf(pairArr), Room.class, C274780Aj3.class, LiveAdLog.inst());
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
            iGameCPTrackServiceLLLILZ.LJIIL(view, "dygame_module_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("route", SerializeUtilKt.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "live_detail")))), TuplesKt.to("location", SerializeUtilKt.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_page", "live_more")))), TuplesKt.to("module_name", "promote_icon"), TuplesKt.to("attr", SerializeUtilKt.toJson(linkedHashMap))));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "more");
        LiveTracingMonitor.EventType eventType = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String simpleName = null;
        C0B0G.LIZIZ(102, jSONObject, null, eventType);
        c1460370nzs.LIZIZ("livesdk_game_promote_user_btn_click");
        DataCenter dataCenter4 = c1460370nzs.a;
        if (dataCenter4 != null && (room = DataCenterExtensionsKt.room(dataCenter4)) != null && (roomGameData = room.roomGameData) != null && (roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig()) != null && (gameId = roomGameDataChannelConfig.getGameId()) != null && gameId.length() != 0 && (fusionTagId = roomGameDataChannelConfig.getFusionTagId()) != null && fusionTagId.length() != 0) {
            HashMap map = new HashMap();
            String gameId2 = roomGameDataChannelConfig.getGameId();
            String str = "";
            if (gameId2 == null) {
                gameId2 = "";
            }
            map.put("game_id", gameId2);
            map.put("action_type", "promote_icon_click");
            String creativeId = LiveAdLog.inst().getCreativeId();
            if (creativeId == null || creativeId.length() <= 0 || creativeId.length() <= 0) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_ads", obj2);
            IUser iUserAuthor = room.author();
            if (iUserAuthor == null || (idString = iUserAuthor.getIdString()) == null) {
                idString = "0";
            }
            map.put("host_id", idString);
            map.put("content_id", String.valueOf(room.getId()));
            map.put(Scene.SCENE_SERVICE, "0");
            String requestId = room.getRequestId();
            if (requestId != null) {
                str = requestId;
            }
            map.put("req_id", str);
            map.put("if_promote_icon", "0");
            IHostGameCP iHostGameCP2 = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iHostGameCP2 != null) {
                iHostGameCP2.LLLLLILLIL("douyin_game_content_consume_click_monitor", map);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1460370nzs.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.r.pla20.beh.AudienceGameCpMoreWrapper", "com_bytedance_android_livesdk_room_placeholder_behavior_AudienceGameCpMoreWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

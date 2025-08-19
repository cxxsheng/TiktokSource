package com.bytedance.android.livesdk.interactivity;

import X.AbstractC1443570nYm;
import X.AbstractC1586930rI0;
import X.C04W4;
import X.C04YG;
import X.C0AOS;
import X.C0ATI;
import X.C0C5M;
import X.C0CCE;
import X.C1295704vQ;
import X.C1469610oEm;
import X.C1469740oEz;
import X.C1578850r4y;
import X.C1578910r54;
import X.C1579190r5W;
import X.C1579700r6L;
import X.C1579790r6U;
import X.C1580160r75;
import X.C1580190r78;
import X.C1580720r7z;
import X.C1585780rG9;
import X.C1585840rGF;
import X.C1585850rGG;
import X.C1585870rGI;
import X.C1585890rGK;
import X.C1606010rmm;
import X.C1627510sLS;
import X.C1749706mS;
import X.C1756906nc;
import X.C1770006pj;
import X.C2359291HGy;
import X.C266750AQs;
import X.C269600Aah;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429040nBL;
import X.InterfaceC1575470qzW;
import X.InterfaceC1575560qzf;
import X.InterfaceC1576000r0N;
import X.InterfaceC1578460r4L;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1580710r7y;
import X.InterfaceC1585910rGM;
import X.InterfaceC1585920rGN;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1876707Go;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS1S0200200_32;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.data.ShareItemStyle;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.utils.SafeGetPlayerClient;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.event.SendInfoToJsonList;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.api.RoomChannelRetrofitApi;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentBusinessType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentContentType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentEntry;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentScene;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InteractionInfoResult;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.api.IPSOperatePanelService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.paas.HostInfoPresenterKt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.android.livesdkapi.depend.model.live.Against;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.MatchRoomData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameDataChannelConfig;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.kmp.live.base.RoomBaseContextKmpExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class InteractivityInjectService implements IInteractivityInjectService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void reportAdEvent(DataCenter dataCenter, String event, String lable, String anchorId, long j) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(lable, "lable");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public RedDot audienceRoomBarrageSetting() {
        return C1770006pj.LJIIIZ;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Class<?> getBackendModelClass() {
        return InteractionInfoResult.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public ILivePlayerClient currentClient() {
        return LivePlatformPlayerManager.getCurrentClient();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean enableToolbarFastGiftOptimize() {
        return C1749706mS.LIZ();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public long getCurrentChatChannelId() {
        return ChatChannelUtils.LIZLLL(null);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void muteLivePlayerClient() {
        LivePlatformPlayerManager.safeCurrentClient(new SafeGetPlayerClient() { // from class: X.0ZSM
            @Override // com.bytedance.android.live.platformplayer.utils.SafeGetPlayerClient
            public final void onGet(ILivePlayerClient client) {
                Intrinsics.checkNotNullParameter(client, "client");
                client.mute("InteractivityInjectService.muteLivePlayerClient");
            }
        });
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void unmuteLivePlayerClient() {
        LivePlatformPlayerManager.safeCurrentClient(new SafeGetPlayerClient() { // from class: X.0ZSN
            @Override // com.bytedance.android.live.platformplayer.utils.SafeGetPlayerClient
            public final void onGet(ILivePlayerClient client) {
                Intrinsics.checkNotNullParameter(client, "client");
                client.unmute("InteractivityInjectService.unmuteLivePlayerClient");
            }
        });
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean isUserEnterMessage() {
        return LIVE_WELFARE_CONFIG.INSTANCE.getValue().isUserEnterMessage();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean currentInSubMatchCamera() {
        Room value;
        InterfaceC1162204Zt<Long> cameraId;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null) {
            C04YG c04yg = RoomContext.R9;
            Long value2 = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (cameraId = roomContextLIZLLL2.getCameraId()) != null) {
                value2 = cameraId.getValue();
            }
            if (interfaceC1876707GoLJIIJJI.LJJII(value, value2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean isShowWebAnim() {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        DataCenter value;
        Boolean bool;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null && (bool = (Boolean) value.get("cmd_notify_web_dialog_status", (String) Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public C1578910r54 getCurrentChannelTrackInfo() {
        PropertyOwner propertyOwnerX3;
        AbstractC1443570nYm abstractC1443570nYm;
        InterfaceC1579180r5V interfaceC1579180r5V;
        String string;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(null);
        if (interfaceC1579000r5DLIZIZ != null && (propertyOwnerX3 = interfaceC1579000r5DLIZIZ.x3()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) propertyOwnerX3.c) != null && (interfaceC1579180r5V = (InterfaceC1579180r5V) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
            String strValueOf = String.valueOf(interfaceC1579180r5V.LJIIL());
            boolean zBooleanValue = ((Boolean) interfaceC1579180r5V.LIZ().c).booleanValue();
            C266750AQs c266750AQsLJIILIIL = interfaceC1579180r5V.LJIILIIL();
            if (c266750AQsLJIILIIL == null || (string = Long.valueOf(c266750AQsLJIILIIL.LIZ).toString()) == null) {
                string = "0";
            }
            return new C1578910r54(strValueOf, string, String.valueOf(interfaceC1579180r5V.getChannelId()), zBooleanValue, String.valueOf(interfaceC1579180r5V.LIZLLL()), interfaceC1579180r5V.LJIIZILJ());
        }
        return new C1578910r54(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Pair] */
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Pair<String, JSONObject> createSamiTokenParams() throws JSONException {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String sessionKey;
        Object next;
        String value;
        JSONObject jSONObject = new JSONObject();
        CallScope callScope = new CallScope();
        HostInfoPresenterKt.onSaaS(callScope, new ALambdaS861S0100000_30(jSONObject, 686));
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
            if (interfaceC1429040nBL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain());
                Map<String, String> mapM2 = interfaceC1429040nBL.M2(StringBuilderCache.release(sb));
                if (mapM2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                        String key = entry.getKey();
                        if (key != null && key.length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.keySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (StringsKt__StringsJVMKt.equals((String) next, "X-Tt-Token", true)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Object obj = "";
                    if (next != null) {
                        Object obj2 = linkedHashMap.get(next);
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        jSONObject.put("x-tt-token", obj2);
                    }
                    Iterator it2 = linkedHashMap.keySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (StringsKt__StringsJVMKt.equals((String) next2, "sdk-version", true)) {
                            if (next2 != null) {
                                Object obj3 = linkedHashMap.get(next2);
                                if (obj3 != null) {
                                    obj = obj3;
                                }
                                jSONObject.put("sdk-version", obj);
                            }
                        }
                    }
                }
            }
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (sessionKey = iMiddlewareUserCenterUser.getSessionKey()) != null && sessionKey.length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sessionid=");
                sb2.append(sessionKey);
                jSONObject.put("cookie", StringBuilderCache.release(sb2));
            }
            jSONObject.put("passport-auth", "session");
            callResult.value = new Pair("KHBEDXeGDw", jSONObject);
        }
        return (Pair) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public float getScore(boolean z) {
        return DeviceScoreHelper.getScore(z);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public String getVrMachineLogStr(DataCenter dataCenter) {
        return VrUtils.LJIIJJI(dataCenter);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean isInVrLandscape(DataCenter dataCenter) {
        return VrUtils.LJIILLIIL(dataCenter, false);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public InterfaceC1162204Zt<Boolean> getLandscapeDialogState(C1627510sLS c1627510sLS) {
        RoomContext roomContext;
        if (c1627510sLS instanceof RoomContext) {
            roomContext = (RoomContext) c1627510sLS;
        } else {
            roomContext = null;
        }
        return ChatChannelUtils.LJ(roomContext);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void handleLiveAdExtraData(JSONObject adExtra) {
        Intrinsics.checkNotNullParameter(adExtra, "adExtra");
        LiveRoomEventParamUtils.handleLiveAdExtraData(adExtra);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void openMiniAppFromPublicScreen(String schema) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1585840rGF.LIZLLL(schema);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void appendCastSDKLogCommonParams(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (ServiceManager.getService(ILiveByteCastService.class) != null) {
            ((ILiveByteCastService) ServiceManager.LJIIJ(ILiveByteCastService.class)).appendCastSDKLogCommonParams(extra);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Map<String, String> getLiveAnchorChooseButtonReportParam(String str) throws JSONException {
        Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str, "solid_entrance", "live_take_page", "comment_share", "comment_share", LaunchParamConstant$Scene.LIZ, false);
        if (pairLIZ != null) {
            return pairLIZ.getSecond();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public C1627510sLS getLiveVisibilityControlContext(DataCenter dataCenter) {
        IVisibilityControlService iVisibilityControlServiceProvideVisibilityControlService;
        IVisibilityControlBrickService iVisibilityControlBrickService = (IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class);
        if (iVisibilityControlBrickService != null && (iVisibilityControlServiceProvideVisibilityControlService = iVisibilityControlBrickService.provideVisibilityControlService(dataCenter)) != null) {
            return iVisibilityControlServiceProvideVisibilityControlService.provideContext();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean isInMultiTabMode(C1627510sLS c1627510sLS) {
        RoomContext roomContext;
        C1579190r5W config;
        ContainerType containerType = null;
        if (c1627510sLS instanceof RoomContext) {
            roomContext = (RoomContext) c1627510sLS;
        } else {
            roomContext = null;
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContext);
        if (interfaceC1579000r5DLIZIZ != null && (config = interfaceC1579000r5DLIZIZ.getConfig()) != null) {
            containerType = config.LIZ;
        }
        if (containerType == ContainerType.MultiTab) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void preloadMiniApp(String str) {
        InterfaceC1702406ep<C1585850rGG> interfaceC1702406epFq;
        C1585850rGG value;
        InterfaceC1580710r7y interfaceC1580710r7yLIZIZ = C1580720r7z.LIZIZ();
        if (interfaceC1580710r7yLIZIZ != null && (interfaceC1702406epFq = interfaceC1580710r7yLIZIZ.Fq()) != null && (value = interfaceC1702406epFq.getValue()) != null) {
            value.LIZ(str);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean trySwitchToChannel(long j) {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(null);
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.sI0(j, PublicScreenAreaPageChangeSource.SecretChat);
            interfaceC1579000r5DLIZIZ.g80(j);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public boolean canShowCastDanmakuBtn(DataCenter dataCenter) {
        Room room;
        ILiveByteCastService.Companion companion = ILiveByteCastService.LLLLII;
        companion.getClass();
        ILiveByteCastService value = ILiveByteCastService.Companion.LIZJ.getValue(companion, ILiveByteCastService.Companion.LIZIZ[0]);
        if (value == null) {
            return false;
        }
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        return value.LJJIJL(room);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Pair<Boolean, String> getChannelValidStatus(long j) {
        InterfaceC1579180r5V interfaceC1579180r5VPB;
        PropertyOwner<String> propertyOwnerLJIIJJI;
        InterfaceC1579180r5V interfaceC1579180r5VPB2;
        String str = null;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(null);
        boolean z = false;
        if (interfaceC1579000r5DLIZIZ != null && (interfaceC1579180r5VPB2 = interfaceC1579000r5DLIZIZ.PB(j)) != null && interfaceC1579180r5VPB2.LJIIZILJ()) {
            z = true;
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ2 = ChatChannelUtils.LIZIZ(null);
        if (interfaceC1579000r5DLIZIZ2 != null && (interfaceC1579180r5VPB = interfaceC1579000r5DLIZIZ2.PB(j)) != null && (propertyOwnerLJIIJJI = interfaceC1579180r5VPB.LJIIJJI()) != null) {
            str = propertyOwnerLJIIJJI.c;
        }
        return new Pair<>(Boolean.valueOf(z), str);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public String getMatchAgainstLeftName(DataCenter dataCenter) {
        MatchRoomData matchRoomData;
        MatchData match;
        Against against;
        String leftName;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Room room = DataCenterExtensionsKt.room(dataCenter);
        if (room == null || (matchRoomData = room.matchRoomData) == null || (match = matchRoomData.getMatch()) == null || (against = match.getAgainst()) == null || (leftName = against.getLeftName()) == null) {
            return "";
        }
        return leftName;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public String getMatchAgainstRightName(DataCenter dataCenter) {
        MatchRoomData matchRoomData;
        MatchData match;
        Against against;
        String rightName;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Room room = DataCenterExtensionsKt.room(dataCenter);
        if (room == null || (matchRoomData = room.matchRoomData) == null || (match = matchRoomData.getMatch()) == null || (against = match.getAgainst()) == null || (rightName = against.getRightName()) == null) {
            return "";
        }
        return rightName;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Integer getVideoTalkRoomSubScene(DataCenter dataCenter) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epHn1 = roomContextLIZLLL.hn1()) != null && (value = interfaceC1702406epHn1.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            return Integer.valueOf(c0c5mLJJIII.LIZ);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void sendMessageBoardPin(IMessageBoardInfo messageBoardInfo) {
        Intrinsics.checkNotNullParameter(messageBoardInfo, "messageBoardInfo");
        C0AOS c0aos = new C0AOS();
        c0aos.LIZ = messageBoardInfo.getMsgBoardContent();
        c0aos.LIZJ = messageBoardInfo.getId();
        c0aos.LIZLLL = messageBoardInfo.getSenderNickName();
        c0aos.LIZIZ(messageBoardInfo.getSenderId());
        c0aos.LJIIIIZZ = "gift_msg_board";
        c0aos.LJIIIZ = "gift_word";
        C269600Aah.LIZ(new C1585780rG9(c0aos));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0rGH] */
    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void onMessageSendSuccess(Room room) {
        IUserRealtimeSignalFeature iUserRealtimeSignalFeature = (IUserRealtimeSignalFeature) ServiceManager.getService(IUserRealtimeSignalFeature.class);
        if (room != null && iUserRealtimeSignalFeature != null) {
            final long id = room.getId();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final C1585890rGK c1585890rGK = C1585870rGI.LIZ;
            iUserRealtimeSignalFeature.getCenter().LIZ(new InterfaceC1585920rGN(id, jCurrentTimeMillis, c1585890rGK) { // from class: X.0rGH
                public final long LIZ;
                public final long LIZIZ;
                public final InterfaceC1585880rGJ LIZJ;

                public final Object[] LIZ() {
                    return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C1585860rGH) {
                        return CheckNpe.checkEqual(((C1585860rGH) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("CommentRealtimeSignal:%s,%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(c1585890rGK, "source");
                    this.LIZ = id;
                    this.LIZIZ = jCurrentTimeMillis;
                    this.LIZJ = c1585890rGK;
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCommentRealtimeSignal() >>> failed due to room=");
        sb.append(room);
        sb.append("\tliveService=");
        sb.append(iUserRealtimeSignalFeature);
        ALogger.w("RealtimeSignal", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void onShowMiniAppItem(String str) throws JSONException {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (str == null) {
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str, "solid_entrance", "live_take_page", "comment_share", "comment_share", LaunchParamConstant$Scene.LIZ, true);
        if (pairLIZ == null) {
            return;
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("mp_show", pairLIZ.getSecond(), Room.class);
        C1606010rmm.LIZIZ.LJIJJ().preloadMiniApp(pairLIZ.getFirst());
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void openMiniAppToShare(String str) throws JSONException {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (str == null) {
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str, "solid_entrance", "live_take_page", "comment_share", "comment_share", LaunchParamConstant$Scene.LIZ, true);
        if (pairLIZ == null) {
            return;
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("mp_click", pairLIZ.getSecond(), Room.class);
        C1606010rmm.LIZIZ.LJIJJ().openMiniApp(pairLIZ.getFirst(), null);
        if (zBooleanValue) {
            LIVE_ANCHOR_SHARE_MINI_APP_RELEASE_SENSITIVE_PERMISSION.INSTANCE.getValue().booleanValue();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void preloadMiniAPPForInteractivityShare(String str) throws JSONException {
        InterfaceC1702406ep<C1585850rGG> interfaceC1702406epFq;
        C1585850rGG value;
        if (str == null) {
            return;
        }
        InterfaceC1580710r7y interfaceC1580710r7yLIZIZ = C1580720r7z.LIZIZ();
        if (interfaceC1580710r7yLIZIZ != null && (interfaceC1702406epFq = interfaceC1580710r7yLIZIZ.Fq()) != null && (value = interfaceC1702406epFq.getValue()) != null) {
            value.LIZ(str);
        }
        String liveRoomEnterFromMerge = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
        Intrinsics.checkNotNullExpressionValue(liveRoomEnterFromMerge, "getLiveRoomEnterFromMerge(...)");
        Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str, "live_other", liveRoomEnterFromMerge, "comment_card", "comment_card", LaunchParamConstant$Scene.LIZJ, false);
        if (pairLIZ == null) {
            return;
        }
        MiddlewareLiveLogger.inst().sendLogNoPrefix("mp_show", pairLIZ.getSecond(), Room.class);
        C1606010rmm.LIZIZ.LJIJJ().preloadMiniApp(pairLIZ.getFirst());
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void dataChannelMonitorLink(DataCenter dataCenter) {
        Room room;
        RoomGameData roomGameData;
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        String str;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL == null) {
            return;
        }
        Room value = roomContextLIZLLL.getRoom().getValue();
        if (!(value instanceof Room) || (room = value) == null || (roomGameData = room.roomGameData) == null || (roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig()) == null) {
            return;
        }
        String gameId = roomGameDataChannelConfig.getGameId();
        String fusionTagId = roomGameDataChannelConfig.getFusionTagId();
        if (gameId != null && gameId.length() != 0 && fusionTagId != null && fusionTagId.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("game_id", gameId);
            linkedHashMap.put("action_type", UGCMonitor.EVENT_COMMENT);
            String creativeId = LiveAdLog.inst().getCreativeId();
            if (creativeId == null || creativeId.length() == 0) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_ads", str);
            User owner = room.getOwner();
            if (owner != null && owner.getIdString() != null) {
                String idString = owner.getIdString();
                Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                linkedHashMap.put("host_id", idString);
            }
            if (room.getIdStr() != null) {
                String idStr = room.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                linkedHashMap.put("content_id", idStr);
            }
            linkedHashMap.put(Scene.SCENE_SERVICE, "0");
            if (room.getRequestId() != null) {
                String requestId = room.getRequestId();
                Intrinsics.checkNotNullExpressionValue(requestId, "getRequestId(...)");
                linkedHashMap.put("req_id", requestId);
            }
            IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
            if (iHostGameCP != null) {
                iHostGameCP.LLLLLILLIL("douyin_game_content_consume_click_monitor", linkedHashMap);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public ILivePlayerClient currentPlayer(long j, boolean z) {
        return LivePlatformPlayerManager.curPlayer(j, z);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void createChatChannel(C1579700r6L roomChannelInfo, boolean z) {
        Intrinsics.checkNotNullParameter(roomChannelInfo, "roomChannelInfo");
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(null);
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.vj0(roomChannelInfo);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void initKmpRoomMessageCenter(long j, IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        RoomBaseContextKmpExt.LIZIZ(j, messageManager);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void getChannelGreetingManager(C1627510sLS c1627510sLS, Function1<? super InterfaceC1575560qzf, Unit> callback) {
        RoomContext roomContext;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (c1627510sLS instanceof RoomContext) {
            roomContext = (RoomContext) c1627510sLS;
        } else {
            roomContext = null;
        }
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(roomContext);
        if (interfaceC1702406epLJIILL != null) {
            interfaceC1702406epLJIILL.LIZ(new ALambdaS916S0100000_32((Function1) callback, 468));
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void buildVsRoomLog(DataCenter dataCenter, Map<String, String> map) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(map, "map");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            map.putAll(VSRoomLog.LJJIL.buildVSRoomLog(value).LIZIZ());
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Disposable subscribeSEITimePair(long j, Function1<? super C04W4, Unit> callback) {
        InterfaceC1162204Zt<C04W4> interfaceC1162204ZtKm1;
        Observable<C04W4> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, j, 1);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtKm1 = roomContextLIZLLL.Km1()) == null || (observableOnValueChanged = interfaceC1162204ZtKm1.onValueChanged()) == null) {
            return null;
        }
        return observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((Function1) callback, 469), 254));
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void checkThenDoInjectMiniAppParams(IItemShareMessage message, Map<String, String> map) {
        String str;
        String str2;
        String str3;
        Object objCreateFailure;
        String strLJFF;
        String strLJI;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(map, "map");
        ShareItemStyle itemStyle = message.getItemStyle();
        if (itemStyle != null) {
            str = itemStyle.itemType;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "micro_app")) {
            ShareItemStyle itemStyle2 = message.getItemStyle();
            String str4 = "";
            if (itemStyle2 == null || (str2 = itemStyle2.itemId) == null) {
                str2 = "";
            }
            map.put("mp_id", str2);
            ShareItemStyle itemStyle3 = message.getItemStyle();
            if (itemStyle3 != null && (str3 = itemStyle3.schema) != null) {
                try {
                    JSONObject jSONObject = SchemaInfo.LJIILL;
                    SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str3);
                    if (schemaInfoLIZ == null || (strLJFF = schemaInfoLIZ.LJFF()) == null) {
                        strLJFF = "";
                    }
                    map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLJFF);
                    if (schemaInfoLIZ != null && (strLJI = schemaInfoLIZ.LJI()) != null) {
                        str4 = strLJI;
                    }
                    map.put("query", str4);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.int.int93", "chthe2doinjmiappp", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public IMessage mockChatTextMessageWithResponse(long j, ChannelChatResponse response) {
        User user;
        Intrinsics.checkNotNullParameter(response, "response");
        C1580190r78 c1580190r78 = new C1580190r78();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.messageId = response.b;
        commonMessageData.channelId = j;
        IText iText = response.d;
        Text text = null;
        if (!(iText instanceof Text)) {
            iText = null;
        }
        commonMessageData.setDisplayText(iText);
        c1580190r78.baseMessage = commonMessageData;
        c1580190r78.e = response.i;
        IBaseUser iBaseUser = response.g;
        if (iBaseUser instanceof User) {
            user = (User) iBaseUser;
        } else {
            user = null;
        }
        c1580190r78.b = user;
        c1580190r78.c = response.c;
        IText iText2 = response.e;
        if (iText2 instanceof Text) {
            text = (Text) iText2;
        }
        c1580190r78.d = text;
        c1580190r78.g = true;
        return c1580190r78;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public long hasSecretChatChannel(String currentUserId, String guestUserId) {
        List<InterfaceC1579180r5V> listI30;
        Long lValueOf;
        Long lValueOf2;
        C0ATI c0atiLJIIIIZZ;
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        Intrinsics.checkNotNullParameter(guestUserId, "guestUserId");
        Object obj = null;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(null);
        if (interfaceC1579000r5DLIZIZ != null && (listI30 = interfaceC1579000r5DLIZIZ.I30()) != null) {
            Iterator<T> it = listI30.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) next;
                String[] strArr = new String[2];
                C0ATI c0atiLJIIIIZZ2 = interfaceC1579180r5V.LJIIIIZZ();
                if (c0atiLJIIIIZZ2 != null) {
                    lValueOf = Long.valueOf(c0atiLJIIIIZZ2.LIZIZ);
                } else {
                    lValueOf = null;
                }
                strArr[0] = String.valueOf(lValueOf);
                C0ATI c0atiLJIIIIZZ3 = interfaceC1579180r5V.LJIIIIZZ();
                if (c0atiLJIIIIZZ3 != null) {
                    lValueOf2 = Long.valueOf(c0atiLJIIIIZZ3.LIZ);
                } else {
                    lValueOf2 = null;
                }
                strArr[1] = String.valueOf(lValueOf2);
                if (interfaceC1579180r5V.LJIIL() == 1 && (c0atiLJIIIIZZ = interfaceC1579180r5V.LJIIIIZZ()) != null && c0atiLJIIIIZZ.LIZJ == 1 && ArraysKt___ArraysKt.contains(strArr, currentUserId) && ArraysKt___ArraysKt.contains(strArr, guestUserId)) {
                    obj = next;
                    break;
                }
            }
            InterfaceC1579180r5V interfaceC1579180r5V2 = (InterfaceC1579180r5V) obj;
            if (interfaceC1579180r5V2 != null) {
                return interfaceC1579180r5V2.getChannelId();
            }
            return -1L;
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public InterfaceC1575470qzW getChatChannelCommentFlowPlugin(C1627510sLS roomContext, final InterfaceC1576000r0N sender, final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        final RoomContext roomContext2 = (RoomContext) roomContext;
        return new InterfaceC1575470qzW(roomContext2, sender, dataCenter) { // from class: X.0r1D
            public final RoomContext LIZ;
            public final InterfaceC1576000r0N LIZIZ;
            public final DataCenter LIZJ;
            public final CommentInputConfig LIZLLL;
            public final String LJ;

            @Override // X.InterfaceC1575470qzW
            public final void destroy() {
            }

            @Override // X.InterfaceC1575470qzW
            public final String getName() {
                return this.LJ;
            }

            public final InterfaceC1579000r5D LJI() {
                return ChatChannelUtils.LIZIZ(this.LIZ);
            }

            @Override // X.InterfaceC1575470qzW
            public final CommentInputConfig LIZIZ(CommentFlowContext commentContext) {
                Intrinsics.checkNotNullParameter(commentContext, "commentContext");
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1575470qzW
            public final boolean LIZ(CommentFlowContext commentContext) {
                long currentChatChannelId;
                Pair<Boolean, String> channelValidStatus;
                Intrinsics.checkNotNullParameter(commentContext, "commentContext");
                if (commentContext.LJ != CommentScene.ChatChannel) {
                    return false;
                }
                IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService != null) {
                    currentChatChannelId = iInteractivityInjectService.getCurrentChatChannelId();
                } else {
                    currentChatChannelId = -1;
                }
                IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
                if (iInteractivityInjectService2 == null || (channelValidStatus = iInteractivityInjectService2.getChannelValidStatus(currentChatChannelId)) == null || channelValidStatus.getFirst().booleanValue()) {
                    return false;
                }
                String second = channelValidStatus.getSecond();
                if (second != null) {
                    ToastUtil.centerToast(second);
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1575470qzW
            public final void LIZLLL(CommentFlowContext commentContext) {
                String str;
                long emojiId;
                InterfaceC1579180r5V interfaceC1579180r5VPB;
                String str2;
                Intrinsics.checkNotNullParameter(commentContext, "commentContext");
                long j = commentContext.LIZ;
                C1576530r1E c1576530r1E = commentContext.LJIIIIZZ;
                if (c1576530r1E == null || (str = c1576530r1E.LIZ) == null) {
                    str = "";
                }
                SendSubscribeEmojiEvent sendSubscribeEmojiEvent = commentContext.LJIIIZ;
                if (sendSubscribeEmojiEvent != null) {
                    emojiId = sendSubscribeEmojiEvent.getEmojiId();
                } else {
                    emojiId = 0;
                }
                C1578850r4y.LIZJ(j, str, emojiId, "", commentContext.LJIIJJI);
                Boolean bool = C1578830r4w.LIZ;
                InterfaceC1579000r5D interfaceC1579000r5DLJI = LJI();
                if (interfaceC1579000r5DLJI != null) {
                    interfaceC1579180r5VPB = interfaceC1579000r5DLJI.PB(commentContext.LIZ);
                } else {
                    interfaceC1579180r5VPB = null;
                }
                if (commentContext.LJI == CommentContentType.Image) {
                    str2 = "emoji";
                } else {
                    str2 = "word";
                }
                C1578830r4w.LIZ(interfaceC1579180r5VPB, str2, commentContext.LJIIJJI, commentContext.LJIIL);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1575470qzW
            public final void LIZJ(CommentFlowContext commentContext) {
                String str;
                long emojiId;
                String str2;
                String str3;
                long emojiId2;
                boolean zBooleanValue;
                String string;
                String string2;
                InterfaceC1579180r5V interfaceC1579180r5VPB;
                InterfaceC1579180r5V interfaceC1579180r5VPB2;
                InterfaceC1579180r5V interfaceC1579180r5VPB3;
                PropertyOwner propertyOwnerLIZ;
                AbstractC1579450r5w abstractC1579450r5w;
                InterfaceC1579000r5D interfaceC1579000r5DLJI;
                Intrinsics.checkNotNullParameter(commentContext, "commentContext");
                IMessage iMessage = commentContext.LJIIJ;
                InterfaceC1579180r5V interfaceC1579180r5VPB4 = null;
                if ((iMessage instanceof AbstractC1579450r5w) && (abstractC1579450r5w = (AbstractC1579450r5w) iMessage) != null && (interfaceC1579000r5DLJI = LJI()) != null) {
                    interfaceC1579000r5DLJI.hL(abstractC1579450r5w);
                }
                long j = commentContext.LIZ;
                C1576530r1E c1576530r1E = commentContext.LJIIIIZZ;
                String str4 = "";
                if (c1576530r1E == null || (str = c1576530r1E.LIZ) == null) {
                    str = "";
                }
                SendSubscribeEmojiEvent sendSubscribeEmojiEvent = commentContext.LJIIIZ;
                long jLJIIL = 0;
                if (sendSubscribeEmojiEvent != null) {
                    emojiId = sendSubscribeEmojiEvent.getEmojiId();
                } else {
                    emojiId = 0;
                }
                C1578850r4y.LIZLLL(j, emojiId, str, "");
                C1576530r1E c1576530r1E2 = commentContext.LJIIIIZZ;
                if (c1576530r1E2 == null || (str2 = c1576530r1E2.LIZ) == null) {
                    str2 = "";
                }
                CommentContentType commentContentType = commentContext.LJI;
                CommentContentType commentContentType2 = CommentContentType.Image;
                String str5 = "emoji";
                if (commentContentType == commentContentType2) {
                    str3 = "emoji";
                } else {
                    str3 = "word";
                }
                SendSubscribeEmojiEvent sendSubscribeEmojiEvent2 = commentContext.LJIIIZ;
                if (sendSubscribeEmojiEvent2 != null) {
                    emojiId2 = sendSubscribeEmojiEvent2.getEmojiId();
                } else {
                    emojiId2 = 0;
                }
                String strValueOf = String.valueOf(commentContext.LIZ);
                InterfaceC1579000r5D interfaceC1579000r5DLJI2 = LJI();
                if (interfaceC1579000r5DLJI2 != null && (interfaceC1579180r5VPB3 = interfaceC1579000r5DLJI2.PB(commentContext.LIZ)) != null && (propertyOwnerLIZ = interfaceC1579180r5VPB3.LIZ()) != null) {
                    zBooleanValue = ((Boolean) propertyOwnerLIZ.c).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC1579000r5D interfaceC1579000r5DLJI3 = LJI();
                if (interfaceC1579000r5DLJI3 != null && (interfaceC1579180r5VPB2 = interfaceC1579000r5DLJI3.PB(commentContext.LIZ)) != null) {
                    jLJIIL = interfaceC1579180r5VPB2.LJIIL();
                }
                InterfaceC1579000r5D interfaceC1579000r5DLJI4 = LJI();
                if (interfaceC1579000r5DLJI4 == null || (interfaceC1579180r5VPB = interfaceC1579000r5DLJI4.PB(commentContext.LIZ)) == null || (string = Long.valueOf(interfaceC1579180r5VPB.LIZLLL()).toString()) == null) {
                    string = "";
                }
                C1578730r4m.LJI(str2, str3, strValueOf, emojiId2, jLJIIL, zBooleanValue, string);
                Boolean bool = C1578830r4w.LIZ;
                InterfaceC1579000r5D interfaceC1579000r5DLJI5 = LJI();
                if (interfaceC1579000r5DLJI5 != null) {
                    interfaceC1579180r5VPB4 = interfaceC1579000r5DLJI5.PB(commentContext.LIZ);
                }
                if (commentContext.LJI != commentContentType2) {
                    str5 = "word";
                }
                IMessage iMessage2 = commentContext.LJIIJ;
                if (iMessage2 != null && (string2 = Long.valueOf(iMessage2.getMessageId()).toString()) != null) {
                    str4 = string2;
                }
                C1578830r4w.LIZIZ(interfaceC1579180r5VPB4, str5, str4, commentContext.LJIIL);
            }

            @Override // X.InterfaceC1575470qzW
            public final void LJFF(final CommentFlowContext commentContext) {
                ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI;
                final C1576430r14 c1576430r14;
                String str;
                String jsonArray;
                MentionInfo mentionInfo;
                long emojiId;
                Intrinsics.checkNotNullParameter(commentContext, "commentContext");
                if (commentContext.LJII == CommentBusinessType.Normal) {
                    CommentContentType commentContentType = commentContext.LJI;
                    CommentContentType commentContentType2 = CommentContentType.Image;
                    if ((commentContentType == commentContentType2 || commentContentType == CommentContentType.Text || (commentContentType == CommentContentType.RichText && this.LIZLLL.LJIJ)) && (c1576430r14 = (viewOnClickListenerC1575330qzI = (ViewOnClickListenerC1575330qzI) this.LIZIZ).x) != null) {
                        final long j = commentContext.LIZ;
                        if (commentContentType == commentContentType2) {
                            SendSubscribeEmojiEvent sendSubscribeEmojiEvent = commentContext.LJIIIZ;
                            if (sendSubscribeEmojiEvent != null) {
                                emojiId = sendSubscribeEmojiEvent.getEmojiId();
                            } else {
                                emojiId = 0;
                            }
                            final C1576430r14 c1576430r142 = viewOnClickListenerC1575330qzI.x;
                            c1576430r142.getClass();
                            C1578240r3z.LIZJ("room_channel_comment");
                            if (c1576430r142.j != null && c1576430r142.d && c1576430r142.f != null) {
                                c1576430r142.d = false;
                                final long jCurrentTimeMillis = System.currentTimeMillis();
                                Observable<C941030aUE<ChannelChatResponse>> observableChannelChat = ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).channelChat(c1576430r142.f.getId(), j, "", 1, emojiId, "", "");
                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                final long j2 = emojiId;
                                c1576430r142.j.add(observableChannelChat.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.0r0t
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // io.reactivex.functions.Consumer
                                    public final void accept(Object obj) {
                                        C1576430r14 c1576430r143 = c1576430r142;
                                        long j3 = j;
                                        long j4 = j2;
                                        long j5 = jCurrentTimeMillis;
                                        CommentFlowContext commentFlowContext = commentContext;
                                        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                                        c1576430r143.d = true;
                                        if (c1576430r143.getViewInterface() == 0) {
                                            C1578240r3z.LIZLLL("room_channel_comment", "request success but view interface is null");
                                        } else {
                                            if (c1430760nE7.data == 0) {
                                                C1578240r3z.LIZLLL("room_channel_comment", "empty data");
                                                return;
                                            }
                                            IMessage iMessageMockChatEmojiMessageWithResponse = ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).mockChatEmojiMessageWithResponse(j3, j4, (ChannelChatResponse) c1430760nE7.data);
                                            iMessageMockChatEmojiMessageWithResponse.setHttpSendTime(j5);
                                            ((InterfaceC1576300r0r) c1576430r143.getViewInterface()).Z51(commentFlowContext, iMessageMockChatEmojiMessageWithResponse);
                                        }
                                    }
                                }, new AConsumerS1S0200200_32(c1576430r142, j, emojiId, commentContext, 2)));
                                return;
                            }
                            return;
                        }
                        C1576530r1E c1576530r1E = commentContext.LJIIIIZZ;
                        String str2 = "";
                        if (c1576530r1E == null || (str = c1576530r1E.LIZ) == null) {
                            str = "";
                        }
                        C1578240r3z.LIZJ("room_channel_comment");
                        if (c1576430r14.j == null || !c1576430r14.d || c1576430r14.f == null) {
                            return;
                        }
                        c1576430r14.d = false;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        C1576530r1E c1576530r1E2 = commentContext.LJIIIIZZ;
                        if (c1576530r1E2 == null || (mentionInfo = c1576530r1E2.LIZIZ) == null) {
                            jsonArray = "";
                        } else {
                            jsonArray = new SendInfoToJsonList(null, mentionInfo.getInfoList()).toJsonArray();
                            if (jsonArray != null) {
                            }
                            Observable<C941030aUE<ChannelChatResponse>> observableChannelChat2 = ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).channelChat(c1576430r14.f.getId(), j, str, 0, 0L, "", str2);
                            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                            final String str3 = str;
                            c1576430r14.j.add(observableChannelChat2.compose(new C945080aal()).subscribe(new AConsumerS1S0200200_32(c1576430r14, j, jCurrentTimeMillis2, commentContext, 3), new Consumer() { // from class: X.0r0s
                                @Override // io.reactivex.functions.Consumer
                                public final void accept(Object obj) {
                                    C1576430r14 c1576430r143 = c1576430r14;
                                    long j3 = j;
                                    String str4 = str3;
                                    CommentFlowContext commentFlowContext = commentContext;
                                    Throwable th = (Throwable) obj;
                                    c1576430r143.d = true;
                                    ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).traceChatFailed(j3, str4, 0L, "", th);
                                    C1578240r3z.LJ("room_channel_comment", th.getMessage(), th);
                                    if (c1576430r143.getViewInterface() != 0 && (th instanceof Exception)) {
                                        ((InterfaceC1576300r0r) c1576430r143.getViewInterface()).OT0(commentFlowContext, (Exception) th);
                                    }
                                }
                            }));
                        }
                        str2 = jsonArray;
                        Observable<C941030aUE<ChannelChatResponse>> observableChannelChat22 = ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).channelChat(c1576430r14.f.getId(), j, str, 0, 0L, "", str2);
                        C1637570sbg c1637570sbg22 = RxUtil.LIZ;
                        final String str32 = str;
                        c1576430r14.j.add(observableChannelChat22.compose(new C945080aal()).subscribe(new AConsumerS1S0200200_32(c1576430r14, j, jCurrentTimeMillis2, commentContext, 3), new Consumer() { // from class: X.0r0s
                            @Override // io.reactivex.functions.Consumer
                            public final void accept(Object obj) {
                                C1576430r14 c1576430r143 = c1576430r14;
                                long j3 = j;
                                String str4 = str32;
                                CommentFlowContext commentFlowContext = commentContext;
                                Throwable th = (Throwable) obj;
                                c1576430r143.d = true;
                                ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).traceChatFailed(j3, str4, 0L, "", th);
                                C1578240r3z.LJ("room_channel_comment", th.getMessage(), th);
                                if (c1576430r143.getViewInterface() != 0 && (th instanceof Exception)) {
                                    ((InterfaceC1576300r0r) c1576430r143.getViewInterface()).OT0(commentFlowContext, (Exception) th);
                                }
                            }
                        }));
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(roomContext2, "roomContext");
                Intrinsics.checkNotNullParameter(sender, "sender");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LIZ = roomContext2;
                this.LIZIZ = sender;
                this.LIZJ = dataCenter;
                CommentInputConfig.State state = CommentInputConfig.State.ForeClose;
                this.LIZLLL = new CommentInputConfig(state, CommentInputConfig.State.ForceOpen, state, state, state, state, state, state, state, state, null, true, true, true, true, state, C1621630sBy.LJJIII(R.string.__res_0x7f11931f), C636650OrM.LIZLLL, state, state, state, 2056);
                this.LJ = "ChatChannelCommentFlowPlugin";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1575470qzW
            public final CommentFlowContext LJ(CommentEntry entry, OpenInputSource openInputSource, Map<Object, ? extends Object> map) {
                long channelId;
                boolean z;
                PropertyOwner propertyOwnerX3;
                AbstractC1443570nYm abstractC1443570nYm;
                InterfaceC1579180r5V interfaceC1579180r5V;
                Intrinsics.checkNotNullParameter(entry, "entry");
                InterfaceC1579000r5D interfaceC1579000r5DLJI = LJI();
                if (interfaceC1579000r5DLJI != null && (propertyOwnerX3 = interfaceC1579000r5DLJI.x3()) != null && (abstractC1443570nYm = (AbstractC1443570nYm) propertyOwnerX3.c) != null && (interfaceC1579180r5V = (InterfaceC1579180r5V) C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
                    channelId = interfaceC1579180r5V.getChannelId();
                } else {
                    channelId = -1;
                }
                if (channelId < 0) {
                    return null;
                }
                if (ChatChannelUtils.LIZ(this.LIZ) == ContainerType.MultiTab) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zLJIIJJI = ChatChannelUtils.LJIIJJI(this.LIZ);
                boolean zLJIIL = ChatChannelUtils.LJIIL(this.LIZ, this.LIZJ);
                if (z) {
                    if (entry == CommentEntry.ChatChannelWannaEvent) {
                        return new CommentFlowContext(this, entry, CommentScene.ChatChannel, channelId, map);
                    }
                    if (zLJIIJJI && zLJIIL && entry == CommentEntry.WannaSendAtEvent) {
                        return new CommentFlowContext(this, entry, CommentScene.ChatChannel, channelId, map);
                    }
                } else {
                    if (entry == CommentEntry.ChatChannelWannaEvent) {
                        return new CommentFlowContext(this, entry, CommentScene.ChatChannel, channelId, map);
                    }
                    if (zLJIIJJI && zLJIIL && (entry == CommentEntry.Click || entry == CommentEntry.WannaSendAtEvent)) {
                        return new CommentFlowContext(this, entry, CommentScene.ChatChannel, channelId, map);
                    }
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void changeDrawCleanScreen(DataCenter dataCenter, View containerView, IRoom room) {
        InterfaceC1162704Zy<DrawCleanScreenViewModel> interfaceC1162704ZyDo1;
        DrawCleanScreenViewModel value;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(room, "room");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyDo1 = roomContextLIZLLL.do1()) != null && (value = interfaceC1162704ZyDo1.getValue()) != null) {
            boolean z = room instanceof Room;
            value.Zk1(containerView);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void showLiveFloatWindow(Context context, String requestPage, HashMap<String, String> map) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Activity activityLIZ = C1295704vQ.LIZ(context);
        if (activityLIZ != null && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setRequestPage(requestPage);
            innerFloatExtra.setExtParams(map);
            if (map != null) {
                z = true;
            } else {
                z = false;
            }
            innerFloatExtra.setEnableExtParams(z);
            iLiveVideoFloatWindowService.startShowFloatInNextLifecycle(activityLIZ, innerFloatExtra);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void subscribeVideoTalkRoomSubScene(DataCenter dataCenter, CompositeDisposable cd, InterfaceC1585910rGM callback) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epHn1;
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epHn1 = roomContextLIZLLL.hn1()) != null) {
            interfaceC1702406epHn1.LIZ(new ALambdaS505S0200000_32(cd, callback, 143));
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public IMessage mockChatEmojiMessageWithResponse(long j, long j2, ChannelChatResponse response) {
        User user;
        Text text;
        Intrinsics.checkNotNullParameter(response, "response");
        long j3 = response.b;
        IBaseUser iBaseUser = response.g;
        IText iText = null;
        if (iBaseUser instanceof User) {
            user = (User) iBaseUser;
        } else {
            user = null;
        }
        IText iText2 = response.f;
        if (iText2 instanceof Text) {
            text = (Text) iText2;
        } else {
            text = null;
        }
        String str = response.c;
        IText iText3 = response.d;
        if (iText3 instanceof Text) {
            iText = iText3;
        }
        C1580160r75 c1580160r75 = new C1580160r75();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.messageId = j3;
        commonMessageData.channelId = j;
        commonMessageData.setDisplayText(iText);
        c1580160r75.baseMessage = commonMessageData;
        c1580160r75.b = user;
        c1580160r75.c = j2;
        c1580160r75.d = text;
        c1580160r75.e = str;
        c1580160r75.f = true;
        return c1580160r75;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void openPSOperatePanel(IBaseLiveMessage message, Context context, AbstractC1586930rI0 abstractC1586930rI0, InterfaceC1578460r4L interfaceC1578460r4L) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        IPSOperatePanelService iPSOperatePanelService = (IPSOperatePanelService) ServiceManager.getService(IPSOperatePanelService.class);
        if (iPSOperatePanelService != null) {
            iPSOperatePanelService.openOperatePanel(message, context, abstractC1586930rI0, interfaceC1578460r4L);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void logHighScoreSongLabelClick(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.logHighScoreSongLabelClick(requestPage, toUserId, toUserType, liveType);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void logHighScoreSongLabelShow(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.logHighScoreSongLabelClick(requestPage, toUserId, toUserType, liveType);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public void traceChatFailed(long j, String content, long j2, String emojiName, Throwable th) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(emojiName, "emojiName");
        C1578850r4y.LIZJ(j, content, j2, emojiName, th);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService
    public Observable<C941030aUE<ChannelChatResponse>> channelChat(long j, long j2, String content, int i, long j3, String imEmojiDisplayName, String rtfContent) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imEmojiDisplayName, "imEmojiDisplayName");
        Intrinsics.checkNotNullParameter(rtfContent, "rtfContent");
        return ((RoomChannelRetrofitApi) LiveClient.get().getService(RoomChannelRetrofitApi.class)).channelChat(j, j2, content, i, j3, imEmojiDisplayName, rtfContent);
    }
}

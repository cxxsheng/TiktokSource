package com.bytedance.android.live.broadcast;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1447840nff;
import X.AbstractC1459490nyS;
import X.AbstractC15790060b;
import X.AnonymousClass0632;
import X.C04YG;
import X.C063G;
import X.C067E;
import X.C06D1;
import X.C06FY;
import X.C078W;
import X.C09T8;
import X.C0C78;
import X.C0CDJ;
import X.C0H50;
import X.C0PDT;
import X.C0PF0;
import X.C0PL2;
import X.C0PLW;
import X.C0PMI;
import X.C0QCN;
import X.C0QK2;
import X.C12M5;
import X.C1302780jth;
import X.C1410530mhU;
import X.C1419490mvw;
import X.C1425110n50;
import X.C1440800nUJ;
import X.C1441520nVT;
import X.C1442240nWd;
import X.C1443400nYV;
import X.C1444670naY;
import X.C1445000nb5;
import X.C1445430nbm;
import X.C1445830ncQ;
import X.C1445990ncg;
import X.C1447710nfS;
import X.C1447720nfT;
import X.C1447890nfk;
import X.C1447960nfr;
import X.C1449230nhu;
import X.C1451910nmE;
import X.C1453650np2;
import X.C1454900nr3;
import X.C1455550ns6;
import X.C1456640ntr;
import X.C1567205y7;
import X.C1567305y8;
import X.C15940065v;
import X.C17JI;
import X.C1869907Dy;
import X.C1887107Ko;
import X.C1903407Qv;
import X.C1954007eJ;
import X.C20990416yJ;
import X.C20990516yK;
import X.C21049917Iw;
import X.C2359291HGy;
import X.C2549909sE;
import X.C280640AsV;
import X.C303170Bnk;
import X.C312720C7n;
import X.C518760KFz;
import X.C637590Oss;
import X.C638710Oug;
import X.C639220OvV;
import X.C639520Ovz;
import X.C645890PEy;
import X.C659710PnS;
import X.C903790ZQw;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1369305Hk;
import X.InterfaceC1407450mcW;
import X.InterfaceC1419550mw2;
import X.InterfaceC1433370nIK;
import X.InterfaceC1440780nUH;
import X.InterfaceC1443380nYT;
import X.InterfaceC1443940nZN;
import X.InterfaceC1446410ndM;
import X.InterfaceC1446490ndU;
import X.InterfaceC1447000neJ;
import X.InterfaceC1447470nf4;
import X.InterfaceC1447700nfR;
import X.InterfaceC1447900nfl;
import X.InterfaceC1447920nfn;
import X.InterfaceC1447930nfo;
import X.InterfaceC1447940nfp;
import X.InterfaceC1447950nfq;
import X.InterfaceC1447970nfs;
import X.InterfaceC1447990nfu;
import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import X.InterfaceC1448020nfx;
import X.InterfaceC1448630ngw;
import X.InterfaceC1448780nhB;
import X.InterfaceC1450060njF;
import X.InterfaceC1450420njp;
import X.InterfaceC1453760npD;
import X.InterfaceC1454910nr4;
import X.InterfaceC1455860nsb;
import X.InterfaceC1456630ntq;
import X.InterfaceC1485280oe3;
import X.InterfaceC1519505qQ;
import X.InterfaceC15845062e;
import X.InterfaceC15942065x;
import X.InterfaceC1702306eo;
import X.InterfaceC18593079w;
import X.InterfaceC21050717Je;
import X.InterfaceC21052417Jv;
import X.InterfaceC2213791Bdu;
import X.InterfaceC269820Ab3;
import X.InterfaceC313390CAc;
import X.InterfaceC314190CDe;
import X.InterfaceC314930CGa;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC639530Ow0;
import X.InterfaceC645240PCl;
import X.InterfaceC659480Pn5;
import X.InterfaceC670560QBv;
import X.InterfaceC672850QKq;
import X.InterfaceC819210Vy8;
import Y.AConsumerS144S0300000_30;
import Y.AConsumerS47S0400000_30;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.PixelCopy;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IAnchorBizPanelService;
import com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IGameCPPreviewService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.IXTBroadcastService;
import com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState;
import com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.api.model.LiveToolbarMountType;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenControlWidget;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastRestartLoadingDialog;
import com.bytedance.android.live.broadcast.jsb.OpenLiveVisiblePageActionHandler;
import com.bytedance.android.live.broadcast.jsb.UpdateReplaySettingMethod;
import com.bytedance.android.live.broadcast.monitor.NewMonitorDepend;
import com.bytedance.android.live.broadcast.perftools.BroadcastKevaHelper;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.LivePreviewContainerFragment;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.broadcast.utils.LiveToolbarPermissionCheckHelper;
import com.bytedance.android.live.broadcast.widget.InteractToolInfoUploadServiceWidget;
import com.bytedance.android.live.broadcast.widget.InteractToolPerformanceWidget;
import com.bytedance.android.live.broadcast.widget.LiveAnchorTrialServiceWidget;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetReplaySettingResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveOpenRoomMemberLimitExemptionDialogResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveUpdateReplaySettingResultModel;
import com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel;
import com.bytedance.android.live.core.broadcast.IBroadcastCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.StreamHeapOptConfig;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.SingleLineInputDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotListData;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotPanelInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class BroadcastService implements IBroadcastCoreService, IBroadcastService {
    public static final C638710Oug Companion = new Object() { // from class: X.0Oug
    };
    public static final InterfaceC1454910nr4 diComponent;
    public static volatile BroadcastService singletonServiceImplInstanceOfSPI;
    public IAnchorBizPanelService anchorBizPanelService;
    public C06D1 anchorStatusPanelService;
    public InterfaceC1447940nfp bgBroadcastGameService;
    public IBroadcastInteractToolsService broadcastAnchorInteractToolsService;
    public InterfaceC1447930nfo broadcastByteCastService;
    public InterfaceC1447950nfq broadcastCastService;
    public InterfaceC1447900nfl broadcastCommonService;
    public C0QCN broadcastEffectService;
    public InterfaceC1450420njp broadcastFloatWindowService;
    public InterfaceC1447470nf4 broadcastLiveCoreService;
    public InterfaceC672850QKq broadcastPreviewBaseService;
    public InterfaceC1447700nfR broadcastPreviewService;
    public InterfaceC1447920nfn broadcastRoomCoreService;
    public InterfaceC1447000neJ broadcastStartLiveService;
    public InterfaceC1440780nUH broadcastStartLiveVisibilityService;
    public InterfaceC1448020nfx broadcastXTMediaService;
    public C0PLW byteCastSinkService;
    public InterfaceC1447970nfs gameDiscoveryService;

    public static BroadcastService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BroadcastService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BroadcastService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C280640AsV createStartLiveActivityProxy(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    public final InterfaceC1448020nfx getBroadcastXTMediaService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1407450mcW getXTMediaBroadcastService() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void onInnerPushViewClick(int i) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void recyclerPreviewBitmap() {
        C1445990ncg.LIZ = null;
    }

    public final void setBroadcastXTMediaService(InterfaceC1448020nfx interfaceC1448020nfx) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IAnchorBizPanelService fetchAnchorBizPanelService() {
        return this.anchorBizPanelService;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C06D1 fetchAnchorStatusPanelService() {
        return this.anchorStatusPanelService;
    }

    public final IAnchorBizPanelService getAnchorBizPanelService() {
        return this.anchorBizPanelService;
    }

    public final C06D1 getAnchorStatusPanelService() {
        return this.anchorStatusPanelService;
    }

    public final IBroadcastInteractToolsService getBroadcastAnchorInteractToolsService() {
        return this.broadcastAnchorInteractToolsService;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC18593079w getBroadcastBubbleManager() {
        return C1954007eJ.LIZ;
    }

    public final InterfaceC1447930nfo getBroadcastByteCastService() {
        return this.broadcastByteCastService;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1443380nYT getBroadcastDotManager() {
        return new InterfaceC1443380nYT() { // from class: X.07Ql
            public static boolean LJIIIIZZ() {
                InterfaceC1702406ep<C0C5F> interfaceC1702406epBm1;
                C0C5F value;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702406epBm1 = roomContextLIZLLL.Bm1()) != null && (value = interfaceC1702406epBm1.getValue()) != null) {
                    return value.LJIIIIZZ;
                }
                return false;
            }

            @Override // X.InterfaceC1443380nYT
            public final boolean LIZ(CommonDot commonDot) {
                if (commonDot == null) {
                    return false;
                }
                return LJI(commonDot.getDisappearMode(), String.valueOf(commonDot.getId()));
            }

            @Override // X.InterfaceC1443380nYT
            public final void LJ(String dotId) {
                Intrinsics.checkNotNullParameter(dotId, "dotId");
                PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_DOT_PLATFORM_SHOW_COUNT;
                HashMap<String, String> mapLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(dotId, "10000000");
                C289910BHu.LJ(pluginProperty, mapLIZ);
            }

            @Override // X.InterfaceC1443380nYT
            public final void LJFF(String dotId) throws NumberFormatException {
                int i;
                Intrinsics.checkNotNullParameter(dotId, "dotId");
                PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_DOT_PLATFORM_SHOW_COUNT;
                HashMap<String, String> mapLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNull(mapLIZ);
                String str = mapLIZ.get(dotId);
                if (str != null) {
                    i = Integer.parseInt(str);
                } else {
                    i = 0;
                }
                mapLIZ.put(dotId, String.valueOf(i + 1));
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, mapLIZ);
            }

            public static boolean LJI(int i, String str) throws NumberFormatException {
                int i2;
                int i3;
                String str2 = LivePluginProperties.LIVE_BROADCAST_DOT_PLATFORM_SHOW_COUNT.LIZ().get(str);
                if (str2 != null) {
                    i2 = Integer.parseInt(str2);
                } else {
                    i2 = 0;
                }
                if (i != 0) {
                    if (i != 1) {
                        i3 = 1;
                    } else {
                        i3 = 2;
                    }
                } else {
                    i3 = 10000000;
                }
                if (i2 >= i3) {
                    return false;
                }
                return true;
            }

            public static CommonDot LJII(String str, String str2) {
                InterfaceC1702406ep<C0C5F> interfaceC1702406epBm1;
                C0C5F value;
                BubbleDotListData bubbleDotListData;
                Map<String, BubbleDotPanelInfo> listData;
                BubbleDotPanelInfo bubbleDotPanelInfo;
                Map<String, ItemDotInfo> itemDots;
                ItemDotInfo itemDotInfo;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL == null || (interfaceC1702406epBm1 = roomContextLIZLLL.Bm1()) == null || (value = interfaceC1702406epBm1.getValue()) == null || (bubbleDotListData = value.LJI) == null || (listData = bubbleDotListData.getListData()) == null || (bubbleDotPanelInfo = listData.get(str)) == null || (itemDots = bubbleDotPanelInfo.getItemDots()) == null || (itemDotInfo = itemDots.get(str2)) == null) {
                    return null;
                }
                return itemDotInfo.getDot();
            }

            @Override // X.InterfaceC1443380nYT
            public final void LIZJ(String showPath, String key) {
                CommonDot commonDotLJII;
                Intrinsics.checkNotNullParameter(showPath, "showPath");
                Intrinsics.checkNotNullParameter(key, "key");
                if ((C06BI.LIZ.getValue().booleanValue() && !LJIIIIZZ()) || (commonDotLJII = LJII(showPath, key)) == null) {
                    return;
                }
                PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_DOT_PLATFORM_SHOW_COUNT;
                HashMap<String, String> mapLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(String.valueOf(commonDotLJII.getId()), "10000000");
                C289910BHu.LJ(pluginProperty, mapLIZ);
            }

            @Override // X.InterfaceC1443380nYT
            public final void LIZLLL(String showPath, String key) throws NumberFormatException {
                CommonDot commonDotLJII;
                int i;
                Intrinsics.checkNotNullParameter(showPath, "showPath");
                Intrinsics.checkNotNullParameter(key, "key");
                if ((C06BI.LIZ.getValue().booleanValue() && !LJIIIIZZ()) || (commonDotLJII = LJII(showPath, key)) == null) {
                    return;
                }
                PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_DOT_PLATFORM_SHOW_COUNT;
                HashMap<String, String> mapLIZ = pluginProperty.LIZ();
                String str = mapLIZ.get(String.valueOf(commonDotLJII.getId()));
                if (str != null) {
                    i = Integer.parseInt(str);
                } else {
                    i = 0;
                }
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(String.valueOf(commonDotLJII.getId()), String.valueOf(i + 1));
                C289910BHu.LJ(pluginProperty, mapLIZ);
            }

            /* JADX WARN: Removed duplicated region for block: B:78:0x0151  */
            @Override // X.InterfaceC1443380nYT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Boolean LIZIZ(java.lang.String r12, java.lang.String r13, java.lang.ref.WeakReference<X.AbstractC1799506uU> r14) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 406
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1902407Ql.LIZIZ(java.lang.String, java.lang.String, java.lang.ref.WeakReference):java.lang.Boolean");
            }
        };
    }

    public final C0QCN getBroadcastEffectService() {
        return this.broadcastEffectService;
    }

    public final InterfaceC1450420njp getBroadcastFloatWindowService() {
        return this.broadcastFloatWindowService;
    }

    public final InterfaceC672850QKq getBroadcastPreviewBaseService() {
        return this.broadcastPreviewBaseService;
    }

    public final InterfaceC1447000neJ getBroadcastStartLiveService() {
        return this.broadcastStartLiveService;
    }

    public final InterfaceC1440780nUH getBroadcastStartLiveVisibilityService() {
        return this.broadcastStartLiveVisibilityService;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1443940nZN getDotManager() {
        return new InterfaceC1443940nZN() { // from class: X.0nZp
            public static boolean LIZIZ;

            public static void LJ() throws NumberFormatException {
                int i;
                List<String> list = C1443930nZM.LIZ;
                try {
                    C1444230nZq c1444230nZqLIZ = C1444240nZr.LIZ();
                    boolean zContains = c1444230nZqLIZ.LIZ.contains(c1444230nZqLIZ.LIZIZ);
                    LIZIZ = zContains;
                    if (!zContains) {
                        HashMap<String, String> mapLIZ = LivePluginProperties.LIVE_BROADCAST_DOT_PLATFORM_SHOW_COUNT.LIZ();
                        Iterator<String> it = mapLIZ.keySet().iterator();
                        while (true) {
                            int i2 = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            String next = it.next();
                            String str = mapLIZ.get(next);
                            if (str != null) {
                                i2 = Integer.parseInt(str);
                            }
                            Intrinsics.checkNotNull(next);
                            c1444230nZqLIZ.LIZIZ(next, new C959100axN(i2));
                        }
                        HashMap<String, String> mapLIZ2 = LivePluginProperties.LIVE_PREVIEW_TOOLBAR_DOT_SHOW_MAP.LIZ();
                        for (String str2 : mapLIZ2.keySet()) {
                            String str3 = mapLIZ2.get(str2);
                            if (str3 != null) {
                                i = Integer.parseInt(str3);
                            } else {
                                i = 0;
                            }
                            Intrinsics.checkNotNull(str2);
                            c1444230nZqLIZ.LIZIZ(str2, new C959100axN(i));
                        }
                        c1444230nZqLIZ.LIZ.storeBoolean(c1444230nZqLIZ.LIZIZ, true);
                        LIZIZ = true;
                        List<String> list2 = C1443930nZM.LIZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.dotmanager.DotManager", "initState", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            public static boolean LJFF(C1443960nZP c1443960nZP) {
                List<String> list = C1443930nZM.LIZ;
                C1443950nZO.LIZIZ(c1443960nZP, "DotManager#singleItemCanShow");
                String dotId = c1443960nZP.LIZ;
                Intrinsics.checkNotNullParameter(dotId, "dotId");
                InterfaceC1444250nZs interfaceC1444250nZs = (InterfaceC1444250nZs) ((LinkedHashMap) C2033107r4.LIZ).get(dotId);
                if (interfaceC1444250nZs != null) {
                    return interfaceC1444250nZs.LIZ();
                }
                C959100axN dotState = C1444240nZr.LIZ().LIZ(c1443960nZP.LIZ);
                Intrinsics.checkNotNullParameter(dotState, "dotState");
                int i = c1443960nZP.LIZJ;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 999 && dotState.LIZ < 1) {
                            return true;
                        }
                        return false;
                    }
                    if (dotState.LIZ < 2) {
                        return true;
                    }
                    return false;
                }
                if (dotState.LIZ < 10000000) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1443940nZN
            public final void LIZ(C1443960nZP dot) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(dot, "dot");
                List<String> list = C1443930nZM.LIZ;
                C1443950nZO.LIZIZ(dot, "DotManager#onClick");
                if (!LIZIZ) {
                    LJ();
                }
                String dotId = dot.LIZ;
                Intrinsics.checkNotNullParameter(dotId, "dotId");
                InterfaceC1444250nZs interfaceC1444250nZs = (InterfaceC1444250nZs) ((LinkedHashMap) C2033107r4.LIZ).get(dotId);
                if (interfaceC1444250nZs != null) {
                    interfaceC1444250nZs.onClick();
                    return;
                }
                C1444230nZq c1444230nZqLIZ = C1444240nZr.LIZ();
                c1444230nZqLIZ.LIZ(dot.LIZ);
                c1444230nZqLIZ.LIZIZ(dot.LIZ, new C959100axN(10000000));
            }

            @Override // X.InterfaceC1443940nZN
            public final void LIZJ(C1443960nZP dot) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(dot, "dot");
                List<String> list = C1443930nZM.LIZ;
                C1443950nZO.LIZIZ(dot, "DotManager#onShow");
                if (!LIZIZ) {
                    LJ();
                }
                String dotId = dot.LIZ;
                Intrinsics.checkNotNullParameter(dotId, "dotId");
                InterfaceC1444250nZs interfaceC1444250nZs = (InterfaceC1444250nZs) ((LinkedHashMap) C2033107r4.LIZ).get(dotId);
                if (interfaceC1444250nZs != null) {
                    C1443950nZO.LIZ(dot, "invoke dotConfig.onShow()");
                    interfaceC1444250nZs.onShow();
                    return;
                }
                C1444230nZq c1444230nZqLIZ = C1444240nZr.LIZ();
                C959100axN c959100axNLIZ = c1444230nZqLIZ.LIZ(dot.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onShow: current dot.keva_key is ");
                sb.append(dot.LIZ);
                sb.append(" current.showCount is ");
                sb.append(c959100axNLIZ.LIZ);
                C1443950nZO.LIZ(dot, StringBuilderCache.release(sb));
                c1444230nZqLIZ.LIZIZ(dot.LIZ, new C959100axN(c959100axNLIZ.LIZ + 1));
            }

            public static boolean LIZLLL(C1443960nZP c1443960nZP, int i) {
                List<C1443960nZP> list;
                if (i > 2) {
                    return false;
                }
                int i2 = c1443960nZP.LIZIZ;
                if (i2 != 0) {
                    if (i2 == 1 && (list = c1443960nZP.LIZLLL) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (LIZLLL((C1443960nZP) it.next(), i + 1)) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                return LJFF(c1443960nZP);
            }

            @Override // X.InterfaceC1443940nZN
            public final boolean LIZIZ(C1443960nZP dot, Function0<Boolean> function0) throws NumberFormatException {
                boolean z;
                Intrinsics.checkNotNullParameter(dot, "dot");
                List<String> list = C1443930nZM.LIZ;
                C1443950nZO.LIZIZ(dot, "DotManager#couldShow");
                if (!LIZIZ) {
                    LJ();
                }
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC1444260nZt) it.next()).LIZ()) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                } else {
                    z = true;
                }
                List<String> list2 = C1443930nZM.LIZ;
                C1443950nZO.LIZ(dot, "strategyPass is " + z);
                if (!z) {
                    return false;
                }
                if (function0 != null) {
                    C1443950nZO.LIZ(dot, "invoke injectFunc()");
                    return function0.invoke().booleanValue();
                }
                if (dot.LIZIZ == 1) {
                    return LIZLLL(dot, 0);
                }
                return LJFF(dot);
            }
        };
    }

    public final InterfaceC1447970nfs getGameDiscoveryService() {
        return this.gameDiscoveryService;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Bitmap getPreviewBitmap() {
        return C1445990ncg.LIZ;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void handleLowMemory() {
        C1447710nfS.LIZLLL();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1433370nIK createStickerStatusReportUtil() {
        return new C1302780jth();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public BaseStatefulMethod<JsonObject, LiveGetReplaySettingResultModel> getGetReplaySettingMethod() {
        return new C645890PEy();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getInteractToolInfoUploadServiceWidgetDescriptor() {
        return new C06FY<C1567305y8>() { // from class: X.06Ei
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return InteractToolInfoUploadServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return C06AF.LIZ(layerContext2);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLLIILIL;
            }
        };
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getInteractToolPerformanceWidgetDescriptor() {
        return new C067E<C1567205y7>() { // from class: X.06Hm
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return InteractToolPerformanceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_0;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LLLIL;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Room roomLJIJ;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C1624406Hn.LIZ.getValue().booleanValue() || !C1618306Fe.LIZJ(layerContext2) || (roomLJIJ = C1618306Fe.LJIJ(layerContext2)) == null || roomLJIJ.visibilityRange != 11) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getLiveAnchorTrialServiceWidget() {
        return new C06FY<C1567205y7>() { // from class: X.06Ay
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return LiveAnchorTrialServiceWidget.class;
            }

            @Override // X.C06FY, com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_12;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Room roomLJIJ;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (!C1618306Fe.LIZJ(layerContext2) || (roomLJIJ = C1618306Fe.LJIJ(layerContext2)) == null || roomLJIJ.visibilityRange != 11) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.LJLLL;
            }
        };
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C0PLW getLiveByteCastSinkService() {
        return getByteCastSinkService();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IBaseSchemaHandler<?> getOpenLiveVisiblePageActionHandler() {
        return new OpenLiveVisiblePageActionHandler();
    }

    public BaseStatefulMethod<JsonObject, LiveOpenRoomMemberLimitExemptionDialogResultModel> getOpenRoomMemberLimitExemptionDialogMethod() {
        return new C0PMI();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getScreenRecordMonitorWidgetDescriptor() {
        return new C15940065v();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public BaseStatefulMethod<C0PF0, LiveUpdateReplaySettingResultModel> getUpdateReplaySettingMethod() {
        return new UpdateReplaySettingMethod();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService, com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void init() {
        getBroadcastCommonService().init();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isInAudioPlayBackCapture() {
        return AudioPlayBackCaptureManager.LIZIZ.get();
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void minimizeCast() {
        getBroadcastCastService().minimizeCast();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopBrowseMirror() {
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.stopBrowseMirror();
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService, com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC1450060njF broadcastFloatWindowManager() {
        InterfaceC1450420njp interfaceC1450420njp = this.broadcastFloatWindowService;
        if (interfaceC1450420njp != null) {
            return interfaceC1450420njp.broadcastFloatWindowManager();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<C1449230nhu<Room>> checkGameRoomState() {
        return getBgBroadcastGameService().checkGameRoomState();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AbstractBinderC1450780nkP createBgBroadcastBinder() {
        return getBgBroadcastGameService().createBgBroadcastBinder();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1453760npD createStartLiveFragment() {
        InterfaceC1453760npD interfaceC1453760npDCreateStartLiveFragment = getBroadcastPreviewService().createStartLiveFragment();
        Intrinsics.checkNotNullExpressionValue(interfaceC1453760npDCreateStartLiveFragment, "createStartLiveFragment(...)");
        return interfaceC1453760npDCreateStartLiveFragment;
    }

    public InterfaceC659480Pn5 digitAvatarEffectHelper() {
        return getBroadcastCommonService().LIZJ();
    }

    public Observable<C1449230nhu<Room>> fetchContinueRoom() {
        return getBroadcastRoomCoreService().LIZ();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<C12M5<Room>> fetchContinueRoomWithPb() {
        return getBroadcastRoomCoreService().fetchContinueRoomWithPb();
    }

    public final InterfaceC1447940nfp getBgBroadcastGameService() {
        InterfaceC1447940nfp interfaceC1447940nfp = this.bgBroadcastGameService;
        if (interfaceC1447940nfp != null) {
            return interfaceC1447940nfp;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bgBroadcastGameService");
        return null;
    }

    public final InterfaceC1447950nfq getBroadcastCastService() {
        InterfaceC1447950nfq interfaceC1447950nfq = this.broadcastCastService;
        if (interfaceC1447950nfq != null) {
            return interfaceC1447950nfq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("broadcastCastService");
        return null;
    }

    public final InterfaceC1447900nfl getBroadcastCommonService() {
        InterfaceC1447900nfl interfaceC1447900nfl = this.broadcastCommonService;
        if (interfaceC1447900nfl != null) {
            return interfaceC1447900nfl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
        return null;
    }

    public final InterfaceC1447470nf4 getBroadcastLiveCoreService() {
        InterfaceC1447470nf4 interfaceC1447470nf4 = this.broadcastLiveCoreService;
        if (interfaceC1447470nf4 != null) {
            return interfaceC1447470nf4;
        }
        Intrinsics.throwUninitializedPropertyAccessException("broadcastLiveCoreService");
        return null;
    }

    public final InterfaceC1447700nfR getBroadcastPreviewService() {
        InterfaceC1447700nfR interfaceC1447700nfR = this.broadcastPreviewService;
        if (interfaceC1447700nfR != null) {
            return interfaceC1447700nfR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("broadcastPreviewService");
        return null;
    }

    public final InterfaceC1447920nfn getBroadcastRoomCoreService() {
        InterfaceC1447920nfn interfaceC1447920nfn = this.broadcastRoomCoreService;
        if (interfaceC1447920nfn != null) {
            return interfaceC1447920nfn;
        }
        Intrinsics.throwUninitializedPropertyAccessException("broadcastRoomCoreService");
        return null;
    }

    public final C0PLW getByteCastSinkService() {
        C0PLW c0plw = this.byteCastSinkService;
        if (c0plw != null) {
            return c0plw;
        }
        Intrinsics.throwUninitializedPropertyAccessException("byteCastSinkService");
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public int getCastingType() {
        return getBroadcastCastService().getCastingType();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IGameCPPreviewService getGameCPPreviewService() {
        return getBroadcastPreviewService().getGameCPPreviewService();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LiveWidget getInteractToolsServiceWidget() {
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService != null) {
            return iBroadcastInteractToolsService.getInteractToolsServiceWidget();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public String getLiveCoreVersion() {
        return getBroadcastCommonService().getLiveCoreVersion();
    }

    @Override // com.bytedance.android.live.core.broadcast.IBroadcastCoreService
    public InterfaceC645240PCl getLiveEffectAbHelper() {
        C0QCN c0qcn = this.broadcastEffectService;
        if (c0qcn != null) {
            return c0qcn.getLiveEffectAbHelper();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public BaseStatefulMethod<C1440800nUJ, PaidPreviewVisibilityOptionsResultModel> getPaidPreviewVisibilityOptionsMethod() {
        InterfaceC1440780nUH interfaceC1440780nUH = this.broadcastStartLiveVisibilityService;
        if (interfaceC1440780nUH != null) {
            return interfaceC1440780nUH.getPaidPreviewVisibilityOptionsMethod();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Map<String, String> getRestartContinueLogExtra() {
        return getBroadcastRoomCoreService().getRestartContinueLogExtra();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Room getRestartContinueRoom() {
        return getBroadcastRoomCoreService().getRestartContinueRoom();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public List<String> getRunningInteractPluginIds() {
        List<String> runningInteractToolsIds;
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService == null || (runningInteractToolsIds = iBroadcastInteractToolsService.getRunningInteractToolsIds()) == null) {
            return new ArrayList();
        }
        return runningInteractToolsIds;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Set<String> getRunningInteractPlugins() {
        Set<String> runningInteractPlugins;
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService == null || (runningInteractPlugins = iBroadcastInteractToolsService.getRunningInteractPlugins()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return runningInteractPlugins;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Class<? extends Widget> getStartLiveVisibilityTransformWidgetClass() {
        return getBroadcastRoomCoreService().getStartLiveVisibilityTransformWidgetClass();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IXTBroadcastService getXTBroadcastService() {
        return getBroadcastPreviewService().getXTBroadcastService();
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean isPlayingGame() {
        InteractGameContext.o.getClass();
        return InteractGameContext.Companion.LIZLLL();
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC670560QBv linkEffectHelper() {
        return getBroadcastCommonService().linkEffectHelper();
    }

    public Observable<Integer> loadShortVideoRes() {
        return getBroadcastCommonService().LJIILIIL();
    }

    public void registerScopeService() {
        C1453650np2 c1453650np2 = C1453650np2.LIZIZ;
        c1453650np2.getClass();
        ScopeManager.LIZ.registerModule(c1453650np2);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC639530Ow0 startLiveManager() {
        C639520Ovz c639520OvzStartLiveManager = getBroadcastPreviewService().startLiveManager();
        Intrinsics.checkNotNullExpressionValue(c639520OvzStartLiveManager, "startLiveManager(...)");
        return c639520OvzStartLiveManager;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Oug] */
    static {
        C1454900nr3 c1454900nr3LIZ = C1455550ns6.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1454900nr3LIZ, "create(...)");
        diComponent = c1454900nr3LIZ;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LiveMode getPreviewLiveMode() {
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        LiveMode value;
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ == null || (interfaceC1162204ZtGl1 = previewWidgetContextLIZ.gl1()) == null || (value = interfaceC1162204ZtGl1.getValue()) == null) {
            return LiveMode.UNDEFINED;
        }
        return value;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean isAudienceCasting() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtYn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtYn1 = roomContextLIZLLL.yn1()) != null) {
            return interfaceC1162204ZtYn1.getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean isCasting() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtIsCasting = roomContextLIZLLL.isCasting()) != null) {
            return interfaceC1162204ZtIsCasting.getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean hasPoiPermission() {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (!(currentUser instanceof User)) {
            return false;
        }
        User user = (User) currentUser;
        if (user.getPoiInfo() != null && user.getPoiInfo().isPoiPermission() && user.getSecret() != 1) {
            return true;
        }
        if ((!C1441520nVT.LIZJ().booleanValue() && !C1443400nYV.LIZ.getValue().booleanValue()) || user.getPoiInfo() == null || !user.getPoiInfo().isFollowPermission() || user.getSecret() == 1) {
            return false;
        }
        return true;
    }

    public BroadcastService() {
        IBroadcastInitService iBroadcastInitService = (IBroadcastInitService) ServiceManager.getService(IBroadcastInitService.class);
        if (iBroadcastInitService != null) {
            iBroadcastInitService.start("BroadcastServiceInit");
        }
        C1454900nr3 c1454900nr3 = (C1454900nr3) diComponent;
        this.broadcastCommonService = c1454900nr3.LIZIZ.get();
        this.broadcastPreviewService = c1454900nr3.LIZJ.get();
        this.byteCastSinkService = c1454900nr3.LIZLLL.get();
        this.broadcastRoomCoreService = c1454900nr3.LJ.get();
        this.bgBroadcastGameService = c1454900nr3.LJFF.get();
        this.broadcastCastService = c1454900nr3.LJI.get();
        this.broadcastLiveCoreService = c1454900nr3.LJII.get();
        setBroadcastStartLiveService(c1454900nr3.LJIIIIZZ.get());
        setBroadcastFloatWindowService(c1454900nr3.LJIIIZ.get());
        setBroadcastEffectService(c1454900nr3.LJIIJ.get());
        setBroadcastPreviewBaseService(c1454900nr3.LJIIJJI.get());
        setGameDiscoveryService(c1454900nr3.LJIIL.get());
        setBroadcastStartLiveVisibilityService(c1454900nr3.LJIILIIL.get());
        setAnchorBizPanelService(c1454900nr3.LJIILJJIL.get());
        setAnchorStatusPanelService(c1454900nr3.LJIILL.get());
        setBroadcastByteCastService(c1454900nr3.LJIILLIIL.get());
        setBroadcastAnchorInteractToolsService(c1454900nr3.LJIIZILJ.get());
        ServiceManager.registerService(IBroadcastService.class, this);
        ServiceManager.registerService(IBroadcastCoreService.class, this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C09T8.LIZ();
        C2549909sE.LJ.LIZIZ();
        INetworkService iNetworkService = (INetworkService) ServiceManager.getService(INetworkService.class);
        if (iNetworkService != null) {
            iNetworkService.injectProtoDecoders(linkedHashMap);
        }
        Boolean bool = NewBroadcastMonitor.LIZ;
        NewBroadcastMonitor.LIZIZ = NewMonitorDepend.LIZ;
    }

    public final void setAnchorBizPanelService(IAnchorBizPanelService iAnchorBizPanelService) {
        this.anchorBizPanelService = iAnchorBizPanelService;
    }

    public final void setAnchorStatusPanelService(C06D1 c06d1) {
        this.anchorStatusPanelService = c06d1;
    }

    public final void setBroadcastAnchorInteractToolsService(IBroadcastInteractToolsService iBroadcastInteractToolsService) {
        this.broadcastAnchorInteractToolsService = iBroadcastInteractToolsService;
    }

    public final void setBroadcastByteCastService(InterfaceC1447930nfo interfaceC1447930nfo) {
        this.broadcastByteCastService = interfaceC1447930nfo;
    }

    public final void setBroadcastEffectService(C0QCN c0qcn) {
        this.broadcastEffectService = c0qcn;
    }

    public final void setBroadcastFloatWindowService(InterfaceC1450420njp interfaceC1450420njp) {
        this.broadcastFloatWindowService = interfaceC1450420njp;
    }

    public final void setBroadcastPreviewBaseService(InterfaceC672850QKq interfaceC672850QKq) {
        this.broadcastPreviewBaseService = interfaceC672850QKq;
    }

    public final void setBroadcastStartLiveService(InterfaceC1447000neJ interfaceC1447000neJ) {
        this.broadcastStartLiveService = interfaceC1447000neJ;
    }

    public final void setBroadcastStartLiveVisibilityService(InterfaceC1440780nUH interfaceC1440780nUH) {
        this.broadcastStartLiveVisibilityService = interfaceC1440780nUH;
    }

    public final void setGameDiscoveryService(InterfaceC1447970nfs interfaceC1447970nfs) {
        this.gameDiscoveryService = interfaceC1447970nfs;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Widget createScreenLiveWidget(InterfaceC316240CLb interfaceC316240CLb) {
        return new ScreenLiveLinkWidget(interfaceC316240CLb);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void destroyInitStartLiveData(boolean z) {
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.destroyInitStartLiveData(z);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void downloadRequirements(List<String> list) {
        getBroadcastPreviewService().downloadRequirements(list);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void handleAnchorPerformanceLevel(int i) {
        getBroadcastRoomCoreService().handleAnchorPerformanceLevel(i);
    }

    public void installPlugin(InterfaceC2213791Bdu interfaceC2213791Bdu) {
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.LIZIZ(interfaceC2213791Bdu);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void markEnterSceneFromJsb(int i) {
        getBroadcastCommonService().markEnterSceneFromJsb(i);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void markPopupShown(int i) {
        getBroadcastCommonService().markPopupShown(i);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openPreviewSettingDialog(Context context) {
        getBroadcastPreviewService().openPreviewSettingDialog(context);
    }

    public void openPrivilegeDetailSettingDialog(Context context) {
        getBroadcastPreviewService().LJ(context);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void pauseCast(Integer num) {
        getBroadcastCastService().pauseCast(num);
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void restoreVideoRecordActivity(Context context) {
        C1445000nb5.LIZ = new WeakReference<>(context);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void resumeCast(Integer num) {
        getBroadcastCastService().resumeCast(num);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void savePerfKeva(JSONObject jSONObject) {
        if (jSONObject != null) {
            BroadcastKevaHelper.LIZLLL("performance_key", jSONObject);
        }
    }

    public final void setBgBroadcastGameService(InterfaceC1447940nfp interfaceC1447940nfp) {
        Intrinsics.checkNotNullParameter(interfaceC1447940nfp, "<set-?>");
        this.bgBroadcastGameService = interfaceC1447940nfp;
    }

    public final void setBroadcastCastService(InterfaceC1447950nfq interfaceC1447950nfq) {
        Intrinsics.checkNotNullParameter(interfaceC1447950nfq, "<set-?>");
        this.broadcastCastService = interfaceC1447950nfq;
    }

    public final void setBroadcastCommonService(InterfaceC1447900nfl interfaceC1447900nfl) {
        Intrinsics.checkNotNullParameter(interfaceC1447900nfl, "<set-?>");
        this.broadcastCommonService = interfaceC1447900nfl;
    }

    public final void setBroadcastLiveCoreService(InterfaceC1447470nf4 interfaceC1447470nf4) {
        Intrinsics.checkNotNullParameter(interfaceC1447470nf4, "<set-?>");
        this.broadcastLiveCoreService = interfaceC1447470nf4;
    }

    public final void setBroadcastPreviewService(InterfaceC1447700nfR interfaceC1447700nfR) {
        Intrinsics.checkNotNullParameter(interfaceC1447700nfR, "<set-?>");
        this.broadcastPreviewService = interfaceC1447700nfR;
    }

    public final void setBroadcastRoomCoreService(InterfaceC1447920nfn interfaceC1447920nfn) {
        Intrinsics.checkNotNullParameter(interfaceC1447920nfn, "<set-?>");
        this.broadcastRoomCoreService = interfaceC1447920nfn;
    }

    public final void setByteCastSinkService(C0PLW c0plw) {
        Intrinsics.checkNotNullParameter(c0plw, "<set-?>");
        this.byteCastSinkService = c0plw;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void startCast(C639220OvV c639220OvV) {
        getBroadcastCastService().startCast(c639220OvV);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void stopCast(Integer num) {
        getBroadcastCastService().stopCast(num);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitBrowseCastService(InterfaceC2213791Bdu interfaceC2213791Bdu) {
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.tryInitBrowseCastService(interfaceC2213791Bdu);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitWirelessCastService(InterfaceC2213791Bdu interfaceC2213791Bdu) {
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.tryInitWirelessCastService(interfaceC2213791Bdu);
        }
    }

    public void updateGameMsgViewUserCount(long j) {
        getBgBroadcastGameService().LIZ(j);
    }

    public static IBroadcastService createIBroadcastServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBroadcastService.class, z);
        if (serviceFromMap != null) {
            return (IBroadcastService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public static IMiddlewareBroadcastService createIMiddlewareBroadcastServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiddlewareBroadcastService.class, z);
        if (serviceFromMap != null) {
            return (IMiddlewareBroadcastService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean closeAllInteractPlugin(boolean z) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService != null) {
            return iBroadcastInteractToolsService.closeAllInteractPlugin(z);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC819210Vy8 createBgBrowseFragment(Bundle bundle) {
        return getBgBroadcastGameService().createBgBrowseFragment(bundle);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC819210Vy8 createBgMirrorFragment(Bundle bundle) {
        return getBgBroadcastGameService().createBgMirrorFragment(bundle);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC314930CGa createDigitAvatarPreView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getBroadcastCommonService().createDigitAvatarPreView(context);
    }

    public InterfaceC15845062e createEffectGestureDetector(Context context) {
        C0QCN c0qcn = this.broadcastEffectService;
        if (c0qcn != null) {
            return c0qcn.LLILL(context);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public ILivePreviewContainer createPreviewContainerFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LivePreviewContainerFragment livePreviewContainerFragment = new LivePreviewContainerFragment();
        livePreviewContainerFragment.setArguments(bundle);
        return livePreviewContainerFragment;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void exitStableModel(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        getBroadcastRoomCoreService().exitStableModel(from);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public String getAuthString(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return getBroadcastLiveCoreService().getAuthString(string);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public String getDeviceNum(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            return interfaceC1447930nfo.getDeviceNum(version);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C1425110n50 getInteractToolsMobInfo(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService != null) {
            return iBroadcastInteractToolsService.getInteractToolsMobInfo(pluginId);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1455860nsb getStableManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return getBroadcastRoomCoreService().getStableManager(dataCenter);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public <T> Class<T> getWidgetClass(int i) {
        return getBroadcastCommonService().getWidgetClass(i);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isRequirementsDownloaded(List<String> list) {
        C0QCN c0qcn = this.broadcastEffectService;
        if (c0qcn != null) {
            return c0qcn.isRequirementsDownloaded(list);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isUserInAnchorLink(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return isUserInMultiAnchorLinkByScene(14, uid);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isWiredCasting(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            return interfaceC1447930nfo.isWiredCasting(version);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openStableModeDialog(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        getBroadcastRoomCoreService().openStableModeDialog(from);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void preInitStartLiveData(String[] apiNames) {
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.preInitStartLiveData(apiNames);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void removeInteractToolsMobInfo(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService != null) {
            iBroadcastInteractToolsService.removeInteractToolsMobInfo(pluginId);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void removeToolbarComponent(int i) {
        InterfaceC1447700nfR broadcastPreviewService = getBroadcastPreviewService();
        if (broadcastPreviewService != null) {
            broadcastPreviewService.removeToolbarComponent(i);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void setOnInvitedListener(InterfaceC21052417Jv interfaceC21052417Jv) {
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        if (interfaceC1456630ntqLIZ == null) {
            return;
        }
        interfaceC1456630ntqLIZ.setOnInvitedListener(interfaceC21052417Jv);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean shouldShowGuidePromptBubble(int i) {
        return getBroadcastCommonService().LIZLLL(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void showRestartBroadcastConfirmDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1447710nfS.LJII(context);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void startBrowse(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.startBrowse(version);
        }
    }

    public void stopBrowse(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.LIZ(version);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopPoll(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.stopPoll(version);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopWirelessMirror(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.stopWirelessMirror(version);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm c1445430nbm) {
        Observable<Integer> observableUpdateBroadcastRoomHashTag = getBroadcastPreviewService().updateBroadcastRoomHashTag(c1445430nbm);
        Intrinsics.checkNotNullExpressionValue(observableUpdateBroadcastRoomHashTag, "updateBroadcastRoomHashTag(...)");
        return observableUpdateBroadcastRoomHashTag;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public /* bridge */ /* synthetic */ void updateGameMsgViewUserCount(Long l) {
        updateGameMsgViewUserCount(l.longValue());
    }

    private final C17JI getLinkUserCenter(int i) {
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        if (interfaceC1456630ntqLIZ != null) {
            return interfaceC1456630ntqLIZ.getLinkUserCenter();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean closeLynxPlugin(C0PDT paramModel) {
        Intrinsics.checkNotNullParameter(paramModel, "paramModel");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            return iInteractPluginService.closePlugin(paramModel);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public ArrayList<String> getDeviceNumList(String version) {
        ArrayList<String> deviceNumList;
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            deviceNumList = interfaceC1447930nfo.getDeviceNumList(version);
        } else {
            deviceNumList = null;
        }
        Intrinsics.checkNotNull(deviceNumList);
        return deviceNumList;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void hideInteractPluginCard(String pluginId) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (pluginId.length() != 0 && (iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService) != null) {
            iBroadcastInteractToolsService.hideInteractPluginCard(pluginId);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isPluginRunning(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            return iInteractPluginService.isPluginRunning(pluginId);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void markDotClicked(String str) {
        if (str != null) {
            HashMap<String, String> mapLIZ = LivePluginProperties.LIVE_PREVIEW_TOOLBAR_DOT_SHOW_MAP.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(str, "2");
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean showInteractPluginCard(String pluginId) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (pluginId.length() == 0 || (iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService) == null) {
            return false;
        }
        return iBroadcastInteractToolsService.showInteractPluginCard(pluginId);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean startLynxPlugin(C0PDT paramModel) {
        Intrinsics.checkNotNullParameter(paramModel, "paramModel");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            return iInteractPluginService.startPlugin(paramModel);
        }
        return false;
    }

    public Observable<String> updateForenoticeInfo(ScheduledSettingInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Observable<String> observableLIZLLL = getBroadcastPreviewService().LIZLLL(info);
        Intrinsics.checkNotNullExpressionValue(observableLIZLLL, "updateForenoticeInfo(...)");
        return observableLIZLLL;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean updateLynxPlugin(C0PDT paramModel) {
        Intrinsics.checkNotNullParameter(paramModel, "paramModel");
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            return iInteractPluginService.updatePlugin(paramModel);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void onSaveInstanceState(Bundle outBundle) {
        Long lValueOf;
        String str;
        String string;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        if (!C1447960nfr.LIZ.getValue().booleanValue()) {
            return;
        }
        boolean z = outBundle.getBoolean("live_anchor_page_restore_opt", false);
        C04YG c04yg = RoomContext.R9;
        LiveMode value2 = null;
        long createTime = 0;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoFn1 = roomContextLIZLLL2.Fn1()) != null && interfaceC1702306eoFn1.getValue().booleanValue()) {
            if (z) {
                outBundle.remove("extra_start_live_room_ready_intent");
                return;
            }
            return;
        }
        if (z && (C04YG.LIZLLL(c04yg, null, 0L, 3) == null || (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) == null || (room2 = roomContextLIZLLL.getRoom()) == null || room2.getValue() == null)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState: ");
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (room = roomContextLIZLLL3.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.e("LiveBroadcastActivity", StringBuilderCache.release(sb));
        outBundle.putBoolean("extra_start_live_rebuild", true);
        C1447710nfS.LIZ = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        if (C1887107Ko.LIZ().getCurrentIsBackground()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_background", str);
        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL4 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL4.Yl1()) != null) {
            value2 = interfaceC1702306eoYl1.getValue();
        }
        linkedHashMap.put("live_mode", C1444670naY.LIZJ(value2));
        Room room3 = C1447710nfS.LIZ;
        if (room3 == null || (string = Long.valueOf(room3.getRoomId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Room room4 = C1447710nfS.LIZ;
        if (room4 != null) {
            createTime = room4.getCreateTime();
        }
        linkedHashMap.put("rebuild_duration", String.valueOf(jCurrentTimeMillis - createTime));
        System.currentTimeMillis();
        C1447710nfS.LIZIZ = linkedHashMap;
        if (!C1887107Ko.LIZ().getCurrentIsBackground()) {
            ALogger.e("LiveBroadcastActivity", "onSaveInstance");
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void cameraDirtyDetect(float f, int i) {
        C659710PnS.LIZ(i, "live_take_page", false, f);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig) {
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.fastStartLivePreLoad(fragmentActivity, fastStartLiveConfig);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isInterceptOnClickToolBar(DataCenter dataCenter, ToolbarButton toolbarButton) {
        return C1903407Qv.LIZ(dataCenter, toolbarButton);
    }

    public void openAnnouncementPushDialog(Context context, boolean z) {
        getBroadcastCommonService().LJFF(context, z);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public /* bridge */ /* synthetic */ void preInitStartLiveData(Long l, String[] strArr) {
        preInitStartLiveData(l.longValue(), strArr);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public /* bridge */ /* synthetic */ void preInitStartLiveOnComponentCreate(Long l, String[] strArr) {
        preInitStartLiveOnComponentCreate(l.longValue(), strArr);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void showLiveGameDiscoveryDialog(Context context, Bundle bundle) {
        InterfaceC1447970nfs interfaceC1447970nfs = this.gameDiscoveryService;
        if (interfaceC1447970nfs != null) {
            interfaceC1447970nfs.LJJLIIJ(context, bundle);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu) {
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.tryInitCastService(intent, interfaceC2213791Bdu);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitWiredCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu) {
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.tryInitWiredCastService(intent, interfaceC2213791Bdu);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createBgBroadcastFragment(C0QK2 c0qk2, Bundle bundle) {
        return getBgBroadcastGameService().createBgBroadcastFragment(c0qk2, bundle);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1519505qQ createCoverController(Fragment fragment, Room room) {
        C1451910nmE c1451910nmECreateCoverController = getBroadcastPreviewService().createCoverController(fragment, room);
        Intrinsics.checkNotNullExpressionValue(c1451910nmECreateCoverController, "createCoverController(...)");
        return c1451910nmECreateCoverController;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C078W createReplayVisibilityBehavior(Context context, Episode episode) {
        InterfaceC1440780nUH interfaceC1440780nUH = this.broadcastStartLiveVisibilityService;
        if (interfaceC1440780nUH != null) {
            return interfaceC1440780nUH.LIZIZ(context, episode);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public C0CDJ createVoiceRoomVideoView(Context context, String str) {
        return getBroadcastCommonService().createVoiceRoomVideoView(context, str);
    }

    public Fragment createXTMediaBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        return getBroadcastRoomCoreService().LIZLLL(interfaceC15942065x, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void enterStableModel(boolean z, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        getBroadcastRoomCoreService().enterStableModel(z, from);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AbstractC1459490nyS getInteractPluginWidget(Fragment fragment, FragmentManager fragmentManager) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService;
        if (fragment == null || fragmentManager == null || (iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService) == null) {
            return null;
        }
        return iBroadcastInteractToolsService.getInteractPluginWidget(fragment, fragmentManager);
    }

    public C063G getInteractionScopeManager(long j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return getBroadcastRoomCoreService().LJIIIIZZ(j, dataCenter);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void mountToolbarComponent(int i, LiveToolbarMountType mountType) {
        Intrinsics.checkNotNullParameter(mountType, "mountType");
        InterfaceC1447700nfR broadcastPreviewService = getBroadcastPreviewService();
        if (broadcastPreviewService != null) {
            broadcastPreviewService.mountToolbarComponent(i, mountType);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public /* bridge */ /* synthetic */ void openAnnouncementPushDialog(Context context, Boolean bool) {
        openAnnouncementPushDialog(context, bool.booleanValue());
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openPosterGenerateDialog(Context context, C1410530mhU posterInfo) {
        Intrinsics.checkNotNullParameter(posterInfo, "posterInfo");
        getBroadcastCommonService().openPosterGenerateDialog(context, posterInfo);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openVideoCategoryDialog(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        getBroadcastPreviewService().openVideoCategoryDialog(context, str);
    }

    public void preInitStartLiveOnComponentCreate(long j, String[] apis) {
        Intrinsics.checkNotNullParameter(apis, "apis");
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.LJI(apis);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Object provideToolbarBehavior(int i, List<? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return getBroadcastCommonService().provideToolbarBehavior(i, args);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void startWirelessMirror(HashMap<String, Object> map, String version) {
        InterfaceC1447930nfo interfaceC1447930nfo;
        Intrinsics.checkNotNullParameter(version, "version");
        if (map != null && (interfaceC1447930nfo = this.broadcastByteCastService) != null) {
            interfaceC1447930nfo.startWirelessMirror(map, version);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void stopCast(Integer num, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        getBroadcastCastService().stopCast(num, appId);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean closeInteractPluginCard(String str, boolean z) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService;
        if (str == null || str.length() == 0 || (iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService) == null) {
            return false;
        }
        return iBroadcastInteractToolsService.closeInteractPluginCard(str, z);
    }

    public void createInteractPluginCard(String str, View view) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService;
        if (str != null && str.length() != 0 && view != null && (iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService) != null) {
            iBroadcastInteractToolsService.createInteractPluginCard(str, view);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastServiceForSaas
    public void createStartLiveFragment(Context context, InterfaceC1448010nfw interfaceC1448010nfw) {
        if (interfaceC1448010nfw != null) {
            Intrinsics.checkNotNullExpressionValue(createStartLiveFragment().getFragment(), "getFragment(...)");
            interfaceC1448010nfw.onSuccess();
        }
    }

    public boolean fastStartLivePreCheck(FragmentActivity fragmentActivity, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ == null) {
            return false;
        }
        Intrinsics.checkNotNull(interfaceC1447000neJ);
        interfaceC1447000neJ.LJIIIIZZ();
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public /* bridge */ /* synthetic */ C063G getInteractionScopeManager(Long l, DataCenter dataCenter) {
        return getInteractionScopeManager(l.longValue(), dataCenter);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean handlerRestartBroadcastActivity(Context context, String config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        getBroadcastRoomCoreService().LIZJ(context, config);
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openCategoryDialog(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        getBroadcastPreviewService().openCategoryDialog(context, dataCenter);
    }

    public void preInitStartLiveData(long j, String[] apiNames) {
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.LIZIZ(j, apiNames);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void putInteractToolsMobInfo(String pluginId, C1425110n50 info) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(info, "info");
        IBroadcastInteractToolsService iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService;
        if (iBroadcastInteractToolsService != null) {
            iBroadcastInteractToolsService.putInteractToolsMobInfo(pluginId, info);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void startWirelessBrowse(String config, String version) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(version, "version");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.startWirelessBrowse(config, version);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopCastWithDialog(Context context, String closeFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeFrom, "closeFrom");
        getBroadcastCastService().stopCastWithDialog(context, closeFrom);
    }

    private final boolean isUserInMultiAnchorLinkByScene(int i, String str) {
        String idString;
        User user;
        C17JI linkUserCenter = getLinkUserCenter(i);
        if (linkUserCenter == null || Lists.isEmpty(linkUserCenter.getOnlineUserList())) {
            return false;
        }
        for (AnchorLinkUser anchorLinkUser : linkUserCenter.getOnlineUserList()) {
            if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void resetHeap(LiveMode liveMode, final Context context) {
        double dLIZ = C0H50.LIZ();
        final StreamHeapOptConfig value = AnonymousClass0632.LIZ.getValue();
        if (dLIZ > 500.0d && liveMode == LiveMode.VIDEO && value.getEnable()) {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.1I1u
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (value.isV2()) {
                        HeapGCOptimizerV2.optimize(context, value.getResetTriggerValue(), 0, 0);
                    } else {
                        HeapGCOptimizer.optimize(context, 1.0f, 1.0f, 1.0f);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean getPreviewToolbarDotInfo(java.lang.String r6, int r7) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L3e
            if (r7 == 0) goto L3e
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.HashMap<java.lang.String, java.lang.String>> r1 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_PREVIEW_TOOLBAR_DOT_SHOW_MAP
            java.lang.Object r0 = r1.LIZ()
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L48
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L48
            int r3 = r0.intValue()
        L1f:
            java.lang.Object r2 = r1.LIZ()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.util.Map r2 = (java.util.Map) r2
            r0 = 1
            r1 = 2
            if (r3 >= r1) goto L46
            if (r7 == r0) goto L43
            if (r7 != r1) goto L46
            int r0 = r3 + 1
        L34:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.put(r6, r0)
            if (r3 >= r1) goto L3e
            r4 = 1
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L43:
            int r0 = r3 + 2
            goto L34
        L46:
            r0 = r3
            goto L34
        L48:
            r3 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.BroadcastService.getPreviewToolbarDotInfo(java.lang.String, int):java.lang.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void startMultiProcessContinueBroadcastActivity(final Activity activity, String config) {
        final AbstractC1447840nff abstractC1447840nff;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        int intExtra = activity.getIntent().getIntExtra("multi_process_extra_scene", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startContinueBroadcastActivity scene is ");
        sb.append(intExtra);
        ALogger.i("LiveBroadcastMultiProcessRestartHelper", StringBuilderCache.release(sb));
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_RESTART_MULTIPROCESS_SUCCESS, MapsKt__MapsKt.emptyMap());
        if (intExtra != 1) {
            if (intExtra != 2 && intExtra != 3) {
                return;
            } else {
                abstractC1447840nff = new AbstractC1447840nff() { // from class: X.0nfc
                    @Override // X.AbstractC1447840nff
                    public final C1447890nfk LIZ(Activity activity2, String config2) {
                        Room roomLIZIZ;
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter(config2, "config");
                        try {
                            C1447890nfk c1447890nfk = (C1447890nfk) GsonHelper.get().fromJson(config2, C1447890nfk.class);
                            if (c1447890nfk != null && (roomLIZIZ = c1447890nfk.LIZIZ()) != null) {
                                PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_BROADCAST_RESTART_ROOM_ID;
                                Long lValueOf = Long.valueOf(roomLIZIZ.getId());
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, lValueOf);
                                return c1447890nfk;
                            }
                            return c1447890nfk;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.multiprocess.MultiProcessSceneScreenRecordRestartHandler", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                            ALogger.e("LiveBroadcastMultiProcessRestartHelper", "restartConfig from json", th);
                            return null;
                        }
                    }

                    @Override // X.AbstractC1447840nff
                    public final Intent LIZIZ(Context context, Room room, C1447890nfk restartConfig) {
                        String str;
                        InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
                        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
                        MiniAppEntrancePermissionResponse value;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(room, "room");
                        Intrinsics.checkNotNullParameter(restartConfig, "restartConfig");
                        Intent intent = new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(6));
                        Boolean boolLIZ = LivePluginProperties.LJJIJIL.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                        Intent intentPutExtra = intent.putExtra("hotsoon.intent.extra.IS_LANDSCAPE", boolLIZ.booleanValue());
                        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                        intentPutExtra.putExtra("extra_start_live_restart_initial_time", restartConfig.LIZJ());
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk1.getValue()) != null) {
                            intentPutExtra.putExtra("extra_mini_app_mounted_params", value2);
                        }
                        MemoryStatus memoryStatus = ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getMemoryStatus();
                        if (memoryStatus != null) {
                            intentPutExtra.putExtra("extra_mini_app_memory_switch_status", memoryStatus);
                        }
                        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ2.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                            intentPutExtra.putExtra("extra_mini_app_entrance_info", value);
                        }
                        C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ3 != null && (interfaceC1162204ZtEl1 = c1462200o2pLIZ3.el1()) != null) {
                            intentPutExtra.putExtra("extra_mini_app_support_component_coexist", interfaceC1162204ZtEl1.getValue().booleanValue());
                        }
                        intentPutExtra.putExtra("extra_mini_app_coexist_component_before_start", ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getCoexistComponent());
                        Map<String, String> map = room.anchorAbMap;
                        if (map != null) {
                            str = map.get("audience_linkmic_continue");
                        } else {
                            str = null;
                        }
                        intentPutExtra.putExtra("data_live_has_continue_room_data", Intrinsics.areEqual(str, "2"));
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_AUTO_GL_RECYCLER_SP;
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        intentPutExtra.putExtra("extra_start_live_mode_intent", "SCREEN_RECORD");
                        intentPutExtra.putExtra("hotsoon.intent.extra.PROJECTION_INTENT", BgBroadcastServiceImpl.getProjectionIntentForRestart());
                        intentPutExtra.putExtra("extra_start_live_room_ready_intent", true);
                        C659710PnS.LIZIZ();
                        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(room);
                        if (ServiceManager.getService(IHostGameCP.class) != null) {
                            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).s(room);
                        }
                        ((InterfaceC940870aTy) ServiceManager.LJIIJ(InterfaceC940870aTy.class)).LLIIJI().LJ();
                        ((Activity) context).overridePendingTransition(0, 0);
                        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                        if (iBroadcastService != null && (interfaceC639530Ow0StartLiveManager = iBroadcastService.startLiveManager()) != null) {
                            ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZIZ();
                        }
                        intentPutExtra.putExtra("extra_start_live_restart", true);
                        intentPutExtra.putExtra("extra_start_live_restart_finish_other", true);
                        intentPutExtra.putExtra("extra_start_live_multi_process_restart", true);
                        return intentPutExtra;
                    }
                };
            }
        } else {
            abstractC1447840nff = new AbstractC1447840nff() { // from class: X.0nfd
                @Override // X.AbstractC1447840nff
                public final C1447890nfk LIZ(Activity activity2, String config2) {
                    Room roomLIZIZ;
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(config2, "config");
                    try {
                        C1447870nfi c1447870nfi = (C1447870nfi) GsonHelper.get().fromJson(config2, C1447870nfi.class);
                        if (c1447870nfi != null && (roomLIZIZ = c1447870nfi.LIZIZ()) != null) {
                            PluginProperty<List<String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_RESTART_EFFECT_ID;
                            Intrinsics.checkNotNull(c1447870nfi);
                            List<Long> listLJI = c1447870nfi.LJI();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
                            Iterator<T> it = listLJI.iterator();
                            while (it.hasNext()) {
                                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                            }
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, arrayList);
                            PluginProperty<String> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_RESTART_COMMON_INTERACT_EFFECT_MSG_ARG3;
                            String strLJII = c1447870nfi.LJII();
                            pluginProperty2.getClass();
                            C289910BHu.LJ(pluginProperty2, strLJII);
                            PluginProperty<Long> pluginProperty3 = LivePluginProperties.LIVE_BROADCAST_RESTART_ROOM_ID;
                            Long lValueOf = Long.valueOf(roomLIZIZ.getId());
                            pluginProperty3.getClass();
                            C289910BHu.LJ(pluginProperty3, lValueOf);
                            return c1447870nfi;
                        }
                        return c1447870nfi;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro.multiprocess.MultiProcessSceneVideoRestartHandler", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("LiveBroadcastMultiProcessRestartHelper", "restartConfig from json", th);
                        return null;
                    }
                }

                @Override // X.AbstractC1447840nff
                public final Intent LIZIZ(Context context, Room room, C1447890nfk restartConfig) {
                    String str;
                    InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
                    InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
                    MiniAppEntrancePermissionResponse value;
                    InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                    ShelfInfo value2;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(room, "room");
                    Intrinsics.checkNotNullParameter(restartConfig, "restartConfig");
                    Intent intent = new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(5));
                    intent.putExtra("extra_start_live_restart_initial_time", restartConfig.LIZJ());
                    C1462200o2p.o.getClass();
                    C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                    if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk1.getValue()) != null) {
                        intent.putExtra("extra_mini_app_mounted_params", value2);
                    }
                    MemoryStatus memoryStatus = ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getMemoryStatus();
                    if (memoryStatus != null) {
                        intent.putExtra("extra_mini_app_memory_switch_status", memoryStatus);
                    }
                    C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                    if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ2.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                        intent.putExtra("extra_mini_app_entrance_info", value);
                    }
                    C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
                    if (c1462200o2pLIZ3 != null && (interfaceC1162204ZtEl1 = c1462200o2pLIZ3.el1()) != null) {
                        intent.putExtra("extra_mini_app_support_component_coexist", interfaceC1162204ZtEl1.getValue().booleanValue());
                    }
                    intent.putExtra("extra_mini_app_coexist_component_before_start", ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getCoexistComponent());
                    Map<String, String> map = room.anchorAbMap;
                    if (map != null) {
                        str = map.get("audience_linkmic_continue");
                    } else {
                        str = null;
                    }
                    intent.putExtra("data_live_has_continue_room_data", Intrinsics.areEqual(str, "2"));
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_AUTO_GL_RECYCLER_SP;
                    Boolean bool = Boolean.FALSE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    intent.putExtra("extra_start_live_mode_intent", "VIDEO");
                    intent.putExtra("extra_start_live_room_ready_intent", true);
                    C659710PnS.LIZIZ();
                    ((IGameRoomSaveState) C1566205xx.LIZ.LIZIZ(IGameRoomSaveState.class)).H0(room);
                    ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(room);
                    if (ServiceManager.getService(IHostGameCP.class) != null) {
                        ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).s(room);
                    }
                    ((InterfaceC940870aTy) ServiceManager.LJIIJ(InterfaceC940870aTy.class)).LLIIJI().LJ();
                    ((Activity) context).overridePendingTransition(0, 0);
                    IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                    if (iBroadcastService != null && (interfaceC639530Ow0StartLiveManager = iBroadcastService.startLiveManager()) != null) {
                        ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZIZ();
                    }
                    intent.putExtra("extra_start_live_restart", true);
                    intent.putExtra("extra_start_live_restart_finish_other", true);
                    intent.putExtra("extra_start_live_multi_process_restart", true);
                    return intent;
                }
            };
        }
        final C1447890nfk c1447890nfkLIZ = abstractC1447840nff.LIZ(activity, config);
        if (c1447890nfkLIZ != null) {
            final Room roomLIZIZ = c1447890nfkLIZ.LIZIZ();
            if (roomLIZIZ != null) {
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0nfg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
                        AbstractC1447840nff abstractC1447840nff2 = abstractC1447840nff;
                        Activity activity2 = activity;
                        Room room = roomLIZIZ;
                        C1447890nfk restartConfig = c1447890nfkLIZ;
                        abstractC1447840nff2.getClass();
                        Intrinsics.checkNotNullParameter(activity2, "activity");
                        Intrinsics.checkNotNullParameter(room, "room");
                        Intrinsics.checkNotNullParameter(restartConfig, "restartConfig");
                        ALogger.i("LiveBroadcastMultiProcessRestartHelper", "openActivity");
                        C1447710nfS.LIZ = room;
                        C1447880nfj c1447880nfjLIZ = restartConfig.LIZ();
                        if (c1447880nfjLIZ != null) {
                            Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
                            if ((objLIZIZ instanceof AnchorVideoResolutionImpl) && (anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ) != null) {
                                List<C0ACJ> value = c1447880nfjLIZ.LIZJ();
                                Intrinsics.checkNotNullParameter(value, "value");
                                anchorVideoResolutionImpl.c = value;
                                anchorVideoResolutionImpl.b.setValue(Boolean.valueOf(!value.isEmpty()));
                            }
                            AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
                            boolean zLIZIZ = c1447880nfjLIZ.LIZIZ();
                            anchorVideoResolutionManager.getClass();
                            AnchorVideoResolutionManager.LJIIIIZZ = zLIZIZ;
                            AnchorVideoResolutionManager.LJIL(c1447880nfjLIZ.LIZ());
                        }
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, abstractC1447840nff2.LIZIZ(activity2, room, restartConfig));
                            activity2.overridePendingTransition(0, 0);
                            AbstractC1447840nff.LIZLLL(activity2, room, restartConfig);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.multiprocess.MultiProcessSceneBaseHandler", "opac", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        activity2.finish();
                    }
                });
                return;
            } else {
                AbstractC1447840nff.LIZJ(activity);
                activity.finish();
                return;
            }
        }
        AbstractC1447840nff.LIZJ(activity);
        activity.finish();
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [X.0ZQx] */
    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void closeAndRestartBroadcast(Context context, boolean z) {
        Context context2;
        View currentDisplay;
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(context, "context");
        C903790ZQw.LIZ = z;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (context instanceof Activity) {
            context2 = context;
        } else {
            context2 = null;
        }
        if (context2 != null) {
            Activity activity = (Activity) context;
            try {
                InterfaceC639450Ovs pushLiveStream = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getPushLiveStream();
                if (pushLiveStream != null && (liveCore = pushLiveStream.getLiveCore()) != null) {
                    currentDisplay = liveCore.getCurrentDisplay();
                } else {
                    currentDisplay = null;
                }
                Intrinsics.checkNotNull(currentDisplay, "null cannot be cast to non-null type android.view.SurfaceView");
                SurfaceView surfaceView = (SurfaceView) currentDisplay;
                SurfaceHolder holder = surfaceView.getHolder();
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
                Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache(false);
                if (drawingCache != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                }
                C903790ZQw.LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                if (Build.VERSION.SDK_INT >= 26) {
                    C903790ZQw.LIZ(holder.getSurface(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0ZQx
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            if (i == 0) {
                                Bitmap bitmap = C903790ZQw.LIZIZ;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                C903790ZQw.LIZIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
                            }
                            RxBus.LIZJ().LIZ(new LiveEvent(69));
                        }
                    }, GlobalHandler.LIZIZ());
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.res29.liv367", "takscrsho6", "java/lang/Throwable", ProfileManager.VERSION);
                RxBus.LIZJ().LIZ(new LiveEvent(69));
                return;
            }
        }
        RxBus.LIZJ().LIZ(new LiveEvent(69));
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AbstractC15790060b createScreenControlWidget(InterfaceC1448780nhB interfaceC1448780nhB, ViewGroup viewGroup, IMessage iMessage) {
        return new ScreenControlWidget(interfaceC1448780nhB, viewGroup, iMessage);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openRoomChoosePVCountDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
        getBroadcastCommonService().openRoomChoosePVCountDialog(fragmentActivity, room, liveMode);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openRoomIntroMediaDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
        getBroadcastCommonService().openRoomIntroMediaDialog(fragmentActivity, room, liveMode);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC314190CDe createLinkInRoomView(InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i) {
        return getBroadcastCommonService().createLinkInRoomView(interfaceC639450Ovs, context, i);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createLiveBroadcastFragment(C0QK2 c0qk2, InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        return getBroadcastRoomCoreService().createLiveBroadcastFragment(c0qk2, interfaceC15942065x, bundle);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastServiceForSaas
    public void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (interfaceC1448000nfv != null) {
            createPreviewContainerFragment(bundle);
            interfaceC1448000nfv.onSuccess();
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void preInitStartLiveDataWithBundle(Bundle bundle, Long l, String[] apiNames) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(apiNames, "apiNames");
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            interfaceC1447000neJ.LIZLLL(bundle, jLongValue, apiNames);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void setMetadata(String srcPath, String dstPath, Map<String, String> metadata) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(dstPath, "dstPath");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        C518760KFz.LIZIZ(srcPath, dstPath, metadata);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean showMultiCameraConnectionPanel(Context context, DataCenter dataCenter, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (context == null) {
            return false;
        }
        IBroadcastMultiCameraService iBroadcastMultiCameraService = (IBroadcastMultiCameraService) ServiceManager.getService(IBroadcastMultiCameraService.class);
        if (iBroadcastMultiCameraService != null) {
            iBroadcastMultiCameraService.showConnectSubDevicePanel(context, dataCenter, params);
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0nfT] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Object] */
    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void startContinueBroadcastActivity(final Activity activity, String config, final InterfaceC1446490ndU callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C1447720nfT();
        try {
            ?? FromJson = GsonHelper.get().fromJson(config, C1447720nfT.class);
            Intrinsics.checkNotNullExpressionValue(FromJson, "fromJson(...)");
            objectRef.element = FromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.res29.liv658", "stcon20bro1ac", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!((C1447720nfT) objectRef.element).LIZLLL() && C1447710nfS.LIZ != null) {
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0mw3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity2 = activity;
                    InterfaceC1446490ndU interfaceC1446490ndU = callback;
                    Room room = C1447710nfS.LIZ;
                    Intrinsics.checkNotNull(room);
                    C1447710nfS.LJIIIIZZ(activity2, interfaceC1446490ndU, room, objectRef.element, false);
                }
            }, 2 * C637590Oss.LIZ.getValue().intValue());
            return;
        }
        C1869907Dy c1869907Dy = LiveBroadcastRestartLoadingDialog.Companion;
        if (C1447710nfS.LJFF == LiveMode.SCREEN_RECORD) {
            z = true;
        } else {
            z = false;
        }
        c1869907Dy.getClass();
        LiveBroadcastRestartLoadingDialog liveBroadcastRestartLoadingDialog = new LiveBroadcastRestartLoadingDialog(activity, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveBroadcastRestartLoadingDialog);
        C1447710nfS.LIZIZ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS47S0400000_30(liveBroadcastRestartLoadingDialog, activity, objectRef, callback, 1), new AConsumerS144S0300000_30(liveBroadcastRestartLoadingDialog, callback, activity, 1));
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void fastStartLive(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig, ArrayList<InterfaceC1446410ndM> arrayList, InterfaceC1446490ndU interfaceC1446490ndU) {
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.LJ(fragmentActivity, fastStartLiveConfig, interfaceC1446490ndU);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void fastStartLiveForSchema(Context context, FastStartLiveConfig fastStartLiveConfig, ArrayList<InterfaceC1446410ndM> arrayList, InterfaceC1446490ndU interfaceC1446490ndU) {
        InterfaceC1447000neJ interfaceC1447000neJ = this.broadcastStartLiveService;
        if (interfaceC1447000neJ != null) {
            interfaceC1447000neJ.LIZ(context, fastStartLiveConfig, interfaceC1446490ndU);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public Disposable checkToolbarPermission(Context context, Long l, String str, InterfaceC269820Ab3 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LiveToolbarPermissionCheckHelper.LIZ(context, l, str, callback);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public C0C78 createLinkVideoView(Context context, C312720C7n c312720C7n, String str, boolean z) {
        return getBroadcastCommonService().createLinkVideoView(context, c312720C7n, str, z);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void onActivityResult(int i, int i2, Intent intent, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1447930nfo interfaceC1447930nfo = this.broadcastByteCastService;
        if (interfaceC1447930nfo != null) {
            interfaceC1447930nfo.onActivityResult(i, i2, intent, type);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void showAddAnchorShowDialog(Context context, int i, int i2, InterfaceC1369305Hk interfaceC1369305Hk) {
        if (context != null) {
            getBroadcastCommonService().showAddAnchorShowDialog(context, i, i2, interfaceC1369305Hk);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void justReportRoomEvent(int i, long j, int i2, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Observable<C941030aUE<Object>> observableReportRoomEvent = reportRoomEvent(i, j, i2, extra);
        if (i == 9 && !LiveFlavorUtils.isDouyinOrHuoshan) {
            return;
        }
        observableReportRoomEvent.subscribe(RxUtil.LIZJ, RxUtil.LIZIZ);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean openPluginMiniApp(String str, String str2, String str3, Map<String, String> map) {
        IBroadcastInteractToolsService iBroadcastInteractToolsService;
        if (str == null || str.length() == 0 || (iBroadcastInteractToolsService = this.broadcastAnchorInteractToolsService) == null) {
            return false;
        }
        return iBroadcastInteractToolsService.openPluginMiniApp(str, str2, str3, map);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return getBroadcastRoomCoreService().reportRoomEvent(i, j, i2, extra);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void showAnchorManagerInputDialog(Context context, int i, String str, InterfaceC1447990nfu callBack) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            SingleLineInputDialog singleLineInputDialog = new SingleLineInputDialog();
            singleLineInputDialog.setOnInput(new ALambdaS914S0100000_30(callBack, 10));
            singleLineInputDialog.setOnDismiss(new ALambdaS914S0100000_30(callBack, 11));
            if (str == null) {
                str = "";
            }
            singleLineInputDialog.setCustomHint(str);
            singleLineInputDialog.setCustomMaxLength(i);
            singleLineInputDialog.show(fragmentActivity.getSupportFragmentManager(), "BlockWordFlowController");
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createBroadcastStreamFragment(C0QK2 bridge, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
        InterfaceC1447470nf4 broadcastLiveCoreService = getBroadcastLiveCoreService();
        if (broadcastLiveCoreService != null) {
            return broadcastLiveCoreService.createBroadcastStreamFragment(bridge, liveMode, streamUrlExtra, str, new Bundle());
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void checkAndRequestBroadcastPermission(FragmentActivity activity, LiveMode liveMode, String checkScene, C1419490mvw c1419490mvw, InterfaceC1419550mw2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(checkScene, "checkScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getBroadcastPreviewService().checkAndRequestBroadcastPermission(activity, liveMode, checkScene, c1419490mvw, callback);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createBroadcastStreamFragment(C0QK2 bridge, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str, Bundle extraParams) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        InterfaceC1447470nf4 broadcastLiveCoreService = getBroadcastLiveCoreService();
        if (broadcastLiveCoreService != null) {
            return broadcastLiveCoreService.createBroadcastStreamFragment(bridge, liveMode, streamUrlExtra, str, extraParams);
        }
        return null;
    }

    public void checkAndRequestBroadcastPermission(Fragment fragment, LiveMode liveMode, String checkScene, C1419490mvw c1419490mvw, InterfaceC1419550mw2 callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(checkScene, "checkScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getBroadcastPreviewService().LIZIZ(fragment, liveMode, checkScene, c1419490mvw, callback);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService, com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2) {
        return getBroadcastCommonService().createVideoTalkView(context, str, z, z2, z3, c0pl2);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void updateCastSize(float f, float f2, float f3, float f4, int i, int i2) {
        getBroadcastCastService().updateCast(f, f2, f3, f4, i, i2);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AnnieXWebKit loadAnnieXWebKit(Context context, Uri uri, String str, MethodFinder methodFinder, Map<String, Object> map, Function2<? super String, ? super WebView, Void> function2, Function2<? super String, ? super Throwable, Void> function22) {
        return getBroadcastCommonService().loadAnnieXWebKit(context, uri, str, methodFinder, map, function2, function22);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openForenoticeDialog(Context context, boolean z, boolean z2, ScheduledSettingInfo scheduledSettingInfo, InterfaceC1448630ngw interfaceC1448630ngw, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        getBroadcastPreviewService().openForenoticeDialog(context, z, z2, scheduledSettingInfo, interfaceC1448630ngw, i, str);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void openRoomIntroDialog(FragmentActivity fragmentActivity, IRoom iRoom, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Room room;
        InterfaceC1447900nfl broadcastCommonService = getBroadcastCommonService();
        if (iRoom != null) {
            room = (Room) ModelXCastToKt.toModel(iRoom);
        } else {
            room = null;
        }
        broadcastCommonService.openRoomIntroDialog(fragmentActivity, room, liveMode, l, c1442240nWd, function1, function12);
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void updateCastSize(String pluginId, float f, float f2, float f3, float f4, int i, int i2) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        getBroadcastCastService().updateCast(pluginId, f, f2, f3, f4, i, i2);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void reply(String str, int i, int i2, boolean z, long j, long j2, int i3, String inviteUid, String str2, C21049917Iw c21049917Iw) {
        InterfaceC21050717Je linkOutManager;
        String string;
        String str3;
        Room value;
        String str4;
        InterfaceC1162204Zt<Room> room;
        C1445830ncQ c1445830ncQ;
        String strLIZJ;
        AnchorLinkUserCenter linkUserCenter;
        String str5 = str;
        Intrinsics.checkNotNullParameter(inviteUid, "inviteUid");
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        if (interfaceC1456630ntqLIZ != null && (linkOutManager = interfaceC1456630ntqLIZ.getLinkOutManager()) != null) {
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            if (Intrinsics.areEqual(str5, "entrance_game_floating_window")) {
                HashMap map = new HashMap();
                InterfaceC1456630ntq interfaceC1456630ntqLIZ2 = C1456640ntr.LIZ();
                if (interfaceC1456630ntqLIZ2 == null || (linkUserCenter = interfaceC1456630ntqLIZ2.getLinkUserCenter()) == null || (string = Integer.valueOf(linkUserCenter.LLILZ()).toString()) == null) {
                    string = "";
                }
                map.put("anchor_connect_status", string);
                map.put("connection_type", "game_anchor_connection");
                map.put("is_game_room", "yes");
                if (c21049917Iw == null || (str3 = c21049917Iw.LJFF) == null) {
                    str3 = "";
                }
                map.put("inviter_game_name", str3);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                    if (value != null && (c1445830ncQ = value.gameCategoryInfo) != null && (strLIZJ = c1445830ncQ.LIZJ()) != null) {
                        str6 = strLIZJ;
                    }
                } else {
                    value = null;
                }
                map.put("invitee_game_name", str6);
                map.put("source_type", "floating_window");
                map.put("inviter_id", inviteUid);
                map.put("invitee_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                if (i3 == 1) {
                    str4 = "accept";
                } else {
                    str4 = "reject";
                }
                map.put("selection", str4);
                map.put("invitee_list", UserListInviteType.LIZ(i, null));
                map.put("channel_id", String.valueOf(j));
                C2359291HGy.LIZLLL().sendLog("livesdk_connection_invited", map, value);
            }
            linkOutManager.LIZIZ(new C20990516yK(i2, j, j2, i3, inviteUid, str2, Boolean.valueOf(z), null, new C20990416yJ(0)));
            return;
        }
        ALogger.w("ttlive_anchor", "reply service null, abort", null);
    }
}

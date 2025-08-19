package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.OpenPlatformShelfInfoMessage;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.OpenPlatformHostInfoPresenter;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.comment.AudienceCommentContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.EntranceSource;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.EntranceType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.ShowEntranceTask;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceLynxExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.important.AudienceImportantCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.openapi.MiniAppAudienceOpenApiHandler;
import com.bytedance.android.live.openplatform.impl.miniappaudience.privatemsg.AudiencePrivateMsgContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService$enterRoomShelfInfoStateListener$1;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.EnterRoomShelfInfoStateMachine;
import com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar.SnowToolbarContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.MiniGameAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.AudienceMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.launch.AudienceLaunchMgContextService;
import com.bytedance.android.live.openplatform.impl.openapi.AbsOpenApiHandler;
import com.bytedance.android.live.room.api.messagewindow.state.CardAction;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.message.model.OpenPlatformHighValueUserDataMessage;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import dagger.internal.Preconditions;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469280oEF implements InterfaceC1469320oEJ {
    public final C1469280oEF LIZ = this;
    public InterfaceC343270DRa<InterfaceC1469380oEP> LIZIZ;
    public InterfaceC343270DRa<InterfaceC1469430oEU> LIZJ;
    public InterfaceC343270DRa<InterfaceC1470050oFU> LIZLLL;
    public InterfaceC343270DRa<InterfaceC1468110oCM> LJ;
    public InterfaceC343270DRa<InterfaceC1469140oE1> LJFF;

    public final C1469330oEK LIZ() {
        return new C1469330oEK(this.LIZ);
    }

    public C1469280oEF(final C1477440oRP c1477440oRP, final C1477410oRM c1477410oRM, final C1477380oRJ c1477380oRJ, final C1477420oRN c1477420oRN, final C1477430oRO c1477430oRO) {
        this.LIZIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1469380oEP>(c1477440oRP) { // from class: X.0oEE
            public final C1477440oRP LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1469380oEP interfaceC1469380oEP = new InterfaceC1469380oEP() { // from class: X.0oDR
                    public OpenPlatformContext LIZ;

                    @Override // X.InterfaceC1469390oEQ
                    public final OpenPlatformContext LIZ() {
                        return this.LIZ;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.069Z] */
                    @Override // X.InterfaceC1469380oEP
                    public final C069Z getAnchorMiniAppWidgetDescriptor() {
                        return new C067E<C1567205y7>() { // from class: X.069Z
                            @Override // X.C06LK
                            public final boolean loadAsync() {
                                return true;
                            }

                            @Override // X.C06LK
                            public final Class<? extends Widget> LIZIZ() {
                                return C1468850oDY.class;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                                return LayerIndex.INDEX_6;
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
                                return MiddlewareBaseLayerContext.MiddlewareElements.f;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final boolean LJIILL(LayerContext layerContext) {
                                Object obj;
                                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                                if (C06AF.LIZ(layerContext2) && OpenPlatformHostInfoPresenter.LIZ()) {
                                    DataCenter dataCenter = layerContext2.getDataCenter();
                                    if (dataCenter != null) {
                                        obj = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
                                    } else {
                                        obj = null;
                                    }
                                    if (obj == LiveMode.VIDEO || obj == LiveMode.AUDIO || obj == LiveMode.SCREEN_RECORD) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                        };
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void clickAnchorToolbarMiniApp() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AnchorShelfContextService) openPlatformContext.LIZIZ(AnchorShelfContextService.class)).clickAnchorToolbarMiniApp();
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void closeShelfManagementPage() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AnchorShelfContextService) openPlatformContext.LIZIZ(AnchorShelfContextService.class)).closeShelfManagementPage();
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final String getPreviewStarOrderId() {
                        C1468740oDN c1468740oDN;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (!(openPlatformContext instanceof C1468740oDN) || (c1468740oDN = (C1468740oDN) openPlatformContext) == null) {
                            return null;
                        }
                        return c1468740oDN.s;
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void openLiveCastingMiniApp() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((LiveAnchorLaunchContextService) openPlatformContext.LIZIZ(LiveAnchorLaunchContextService.class)).openLiveCastingMiniApp();
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final boolean LJ() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            return ((AnchorShelfContextService) openPlatformContext.LIZIZ(AnchorShelfContextService.class)).isMounted();
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final Map<String, String> getCommonEventParams() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            return ((AbstractC1469250oEC) openPlatformContext.LIZIZ(AbstractC1469250oEC.class)).getCommonEventParams();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final MemoryStatus getMemoryStatus() {
                        MemoryStatus memoryStatus;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null && (memoryStatus = ((MemoryContextService) openPlatformContext.LIZIZ(MemoryContextService.class)).a) != null) {
                            return memoryStatus;
                        }
                        return new MemoryStatus(0);
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void unmount() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorShelfContextService.offShelf$default((AnchorShelfContextService) openPlatformContext.LIZIZ(AnchorShelfContextService.class), null, null, 3, null);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void openShelfManagementPage() {
                        ShelfInfo value;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE);
                        c1470080oFXLIZIZ.LJIILL();
                        C1473370oKq.LIZ(c1470080oFXLIZIZ, "take_page_miniapp");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorShelfContextService anchorShelfContextService = (AnchorShelfContextService) openPlatformContext.LIZIZ(AnchorShelfContextService.class);
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
                                value = interfaceC1162704ZyZk1.getValue();
                            } else {
                                value = null;
                            }
                            AnchorShelfContextService.openShelfManagementPage$default(anchorShelfContextService, value, null, 2, null);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void reportMpClick() {
                        String str;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                str = "";
                            }
                            anchorMiniAppAppLogContextService.reportMpClick(str, "shelf_show_page");
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void reportMpShow() {
                        String str;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                str = "";
                            }
                            anchorMiniAppAppLogContextService.reportMpShow(str, "shelf_show_page");
                        }
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final Map LIZJ() {
                        int i;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (getMemoryStatus().c == 1 && C1470590oGM.LIZ.getValue().LJIJI() == 2) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        linkedHashMap.put("show_live_data", Integer.valueOf(i));
                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                        if (iHostContext != null && iHostContext.isOpSandboxDevMode()) {
                            linkedHashMap.put("is_sandbox_dev_mode", ProfileManager.VERSION);
                        }
                        return linkedHashMap;
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final int getCoexistComponent() {
                        C1468740oDN c1468740oDN;
                        InterfaceC1468860oDZ interfaceC1468860oDZ;
                        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext == null) {
                            return 0;
                        }
                        InterfaceC1618680s7D value = null;
                        if (openPlatformContext.LJ()) {
                            AbstractC1461890o2K.d.getClass();
                            ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
                            if (shelfInfoLIZIZ != null) {
                                return shelfInfoLIZIZ.l;
                            }
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null && (interfaceC1702406epNl1 = roomContextLIZLLL.nl1()) != null) {
                                value = interfaceC1702406epNl1.getValue();
                            }
                            if (!(value instanceof InterfaceC1618680s7D) || value == null || !value.oe(1)) {
                                return 0;
                            }
                            return 1;
                        }
                        if (!(openPlatformContext instanceof C1468740oDN) || (c1468740oDN = (C1468740oDN) openPlatformContext) == null || (interfaceC1468860oDZ = c1468740oDN.r) == null) {
                            return 0;
                        }
                        return interfaceC1468860oDZ.getCoexistComponent();
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final C0CHD getMiniAppLiveCastEntranceInfo() {
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        List<String> urls;
                        String str;
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
                            String str2 = shelfMicroAppInfo.a;
                            String str3 = "";
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str4 = shelfMicroAppInfo.b;
                            if (str4 == null) {
                                str4 = "";
                            }
                            ImageModel imageModel = shelfMicroAppInfo.c;
                            if (imageModel != null && (urls = imageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null) {
                                str3 = str;
                            }
                            return new C0CHD(str2, str4, str3);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final void LIZIZ(OpenPlatformContext openPlatformContext) {
                        this.LIZ = openPlatformContext;
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void mount(ShelfInfo shelfInfo) {
                        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorShelfContextService.modifyShelf$default((AnchorShelfContextService) openPlatformContext.LIZIZ(AnchorShelfContextService.class), shelfInfo, false, null, null, 14, null);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void resumeLinkCastWhenSceneSwitched(InterfaceC1462230o2s interfaceC1462230o2s) {
                        String str;
                        String str2;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) openPlatformContext.LIZIZ(AnchorCastContextService.class);
                            if (!((AnchorShelfContextService) anchorCastContextService.getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).isMounted()) {
                                C268930AZc.LIZJ("AnchorCastContextService", "resumeLinkCastWhenSceneSwitched no app mounted");
                                if (interfaceC1462230o2s != null) {
                                    interfaceC1462230o2s.LIZ();
                                    return;
                                }
                                return;
                            }
                            AbstractC1468660oDF strategy = anchorCastContextService.LJII();
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            String str3 = null;
                            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                str = "";
                            }
                            synchronized (C1468590oD8.class) {
                                Intrinsics.checkNotNullParameter(strategy, "strategy");
                                C1468770oDQ c1468770oDQ = C1468590oD8.LIZIZ;
                                if (c1468770oDQ == null) {
                                    C268930AZc.LIZJ("LiveCastSwitcher", "resume cast fail castConfigCache is null");
                                    if (interfaceC1462230o2s != null) {
                                        interfaceC1462230o2s.LIZ();
                                    }
                                    return;
                                }
                                if (!Intrinsics.areEqual(str, c1468770oDQ.LIZ)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("resume cast fail appId:");
                                    sb.append(str);
                                    sb.append(" not matched castConfig appId:");
                                    C1468770oDQ c1468770oDQ2 = C1468590oD8.LIZIZ;
                                    if (c1468770oDQ2 != null) {
                                        str3 = c1468770oDQ2.LIZ;
                                    }
                                    sb.append(str3);
                                    String strRelease = StringBuilderCache.release(sb);
                                    if (interfaceC1462230o2s != null) {
                                        interfaceC1462230o2s.LIZ();
                                    }
                                    C268930AZc.LIZJ("LiveCastSwitcher", strRelease);
                                    return;
                                }
                                C1468540oD3 c1468540oD3 = C1468590oD8.LIZJ;
                                if (c1468540oD3 == null) {
                                    if (interfaceC1462230o2s != null) {
                                        interfaceC1462230o2s.LIZ();
                                    }
                                    C268930AZc.LIZJ("LiveCastSwitcher", "There is no pause lock object");
                                    return;
                                }
                                c1468540oD3.LIZJ = interfaceC1462230o2s;
                                C1468770oDQ c1468770oDQ3 = C1468590oD8.LIZIZ;
                                Intrinsics.checkNotNull(c1468770oDQ3);
                                int i = c1468770oDQ3.LIZIZ;
                                C1468770oDQ c1468770oDQ4 = C1468590oD8.LIZIZ;
                                Intrinsics.checkNotNull(c1468770oDQ4);
                                strategy.LJII(str, i, c1468770oDQ4.LIZJ, LinkScreenCastType.CAST_TYPE_MINI_APP, true);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("resumeLinkCastWhenSceneSwitched appId:");
                                sb2.append(str);
                                sb2.append(" cacheAppId:");
                                C1468770oDQ c1468770oDQ5 = C1468590oD8.LIZIZ;
                                if (c1468770oDQ5 != null) {
                                    str2 = c1468770oDQ5.LIZ;
                                } else {
                                    str2 = null;
                                }
                                sb2.append(str2);
                                sb2.append(" lockId:");
                                C1468540oD3 c1468540oD32 = C1468590oD8.LIZJ;
                                if (c1468540oD32 != null) {
                                    str3 = c1468540oD32.LIZ;
                                }
                                sb2.append(str3);
                                C268930AZc.LIZJ("LiveCastSwitcher", StringBuilderCache.release(sb2));
                            }
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void openExplainCardSettingDialog(JSONObject mountData) {
                        Object objCreateFailure;
                        C1468740oDN c1468740oDN;
                        PreviewSourceParam previewSourceParam;
                        C1468740oDN c1468740oDN2;
                        Object objLIZ;
                        Intrinsics.checkNotNullParameter(mountData, "mountData");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openExplainCardSettingDialog, params = ");
                        sb.append(mountData);
                        C268930AZc.LIZJ("MiniAppAnchorServiceImpl", StringBuilderCache.release(sb));
                        try {
                            objCreateFailure = (C1470640oGR) GsonHelper.get().fromJson(mountData.optString("open_platform"), C1470640oGR.class);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.min40", "opexp13carsetdi", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        C1470640oGR c1470640oGR = (C1470640oGR) objCreateFailure;
                        if (c1470640oGR == null) {
                            return;
                        }
                        c1470640oGR.LJII("taskset");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext == null || !openPlatformContext.LJ()) {
                            OpenPlatformContext openPlatformContext2 = this.LIZ;
                            if ((openPlatformContext2 instanceof C1468740oDN) && (c1468740oDN = (C1468740oDN) openPlatformContext2) != null && (previewSourceParam = c1468740oDN.p) != null) {
                                String strOptString = mountData.optString("payload");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                List list = (List) GsonProtectorUtils.fromJson(GsonHelper.get(), strOptString, new TypeToken<List<? extends List<? extends Object>>>() { // from class: X.01jm
                                }.getType());
                                if (list != null) {
                                    Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(list).iterator();
                                    while (it.hasNext()) {
                                        int iNextInt = ((IntIterator) it).nextInt();
                                        List list2 = (List) list.get(iNextInt);
                                        try {
                                            previewSourceParam.getPayLoadArray().LIZIZ(list2.get(2), list2.get(0).toString(), list2.get(1).toString());
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.min40", "pupay2", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("get item error:index[");
                                            sb2.append(iNextInt);
                                            sb2.append("] for ");
                                            sb2.append(strOptString);
                                            C268930AZc.LIZIZ("ExplainCardSettingContextService", StringBuilderCache.release(sb2), null);
                                        }
                                    }
                                }
                                OpenPlatformContext openPlatformContext3 = this.LIZ;
                                if ((openPlatformContext3 instanceof C1468740oDN) && (c1468740oDN2 = (C1468740oDN) openPlatformContext3) != null) {
                                    C908070Zd4 c908070Zd4 = (C908070Zd4) ((LinkedHashMap) previewSourceParam.getPayLoadArray().LIZ).get("commerce");
                                    Object obj = "";
                                    if (c908070Zd4 != null && (objLIZ = c908070Zd4.LIZ(String.class, "", "star_order_id")) != null) {
                                        obj = objLIZ;
                                    }
                                    c1468740oDN2.s = (String) obj;
                                }
                            } else {
                                return;
                            }
                        }
                        OpenPlatformContext openPlatformContext4 = this.LIZ;
                        if (openPlatformContext4 != null) {
                            ((ExplainCardSettingContextService) openPlatformContext4.LIZIZ(ExplainCardSettingContextService.class)).LJI(c1470640oGR);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void updateMemoryStatus(int i, boolean z) {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((MemoryContextService) openPlatformContext.LIZIZ(MemoryContextService.class)).LJIIJ(i, z);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void LJI(String schema, C1469600oEl launchParams) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((PreviewAnchorLaunchContextService) openPlatformContext.LIZIZ(PreviewAnchorLaunchContextService.class)).clickMiniApp(schema, launchParams);
                        }
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final void openLiveMicroApp(String schema, C1412410mkW c1412410mkW) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            CommonLaunchContextService.openMicroApp$default((CommonLaunchContextService) openPlatformContext.LIZIZ(CommonLaunchContextService.class), schema, c1412410mkW, null, 4, null);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void openMiniApp(String schema, C1469600oEl launchParams) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AbstractC1469590oEk.openMiniApp$default((AbstractC1469590oEk) openPlatformContext.LIZIZ(AbstractC1469590oEk.class), schema, launchParams, null, 4, null);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void reportBubbleShow(String mpId, String type) {
                        Intrinsics.checkNotNullParameter(mpId, "mpId");
                        Intrinsics.checkNotNullParameter(type, "type");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AnchorMiniAppAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportPageShelfBubblePush(mpId, type);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void reportDefaultOpenFirstExplainCardOn(String mpId, String source) {
                        Intrinsics.checkNotNullParameter(mpId, "mpId");
                        Intrinsics.checkNotNullParameter(source, "source");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AnchorMiniAppAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportDefaultOpenFirstExplainCardOn(mpId, source);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void pauseLinkCastWhenSceneSwitched(int i, InterfaceC1462230o2s interfaceC1462230o2s) {
                        boolean z;
                        String str;
                        String str2;
                        String str3;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) openPlatformContext.LIZIZ(AnchorCastContextService.class);
                            if (!((AnchorShelfContextService) anchorCastContextService.getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).isMounted()) {
                                C268930AZc.LIZJ("AnchorCastContextService", "pauseLinkCastWhenSceneSwitched no app mounted");
                                if (interfaceC1462230o2s != null) {
                                    interfaceC1462230o2s.LIZ();
                                    return;
                                }
                                return;
                            }
                            int i2 = 0;
                            if (i == 0) {
                                z = true;
                                i2 = 8;
                            } else {
                                z = false;
                            }
                            AbstractC1468660oDF abstractC1468660oDFLJIIJ = anchorCastContextService.LJIIJ(i2);
                            boolean zLIZ = abstractC1468660oDFLJIIJ.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pauseLinkCastWhenSceneSwitched newScene:");
                            sb.append(i);
                            sb.append(" currentScene:");
                            sb.append(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
                            sb.append(" singleLiveRoom:");
                            sb.append(z);
                            sb.append(" liveCasting:");
                            sb.append(zLIZ);
                            C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb));
                            if (!zLIZ) {
                                C268930AZc.LIZJ("AnchorCastContextService", "no need to stop casting");
                                if (interfaceC1462230o2s == null) {
                                    return;
                                }
                                interfaceC1462230o2s.LIZ();
                                return;
                            }
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            String str4 = null;
                            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                str = "";
                            }
                            synchronized (C1468590oD8.class) {
                                C1468770oDQ c1468770oDQ = C1468590oD8.LIZIZ;
                                if (c1468770oDQ != null) {
                                    str2 = c1468770oDQ.LIZ;
                                } else {
                                    str2 = null;
                                }
                                if (!Intrinsics.areEqual(str, str2)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("pauseLinkCastWhenSceneSwitched appId:");
                                    sb2.append(str);
                                    sb2.append(" not matched castConfig appId:");
                                    C1468770oDQ c1468770oDQ2 = C1468590oD8.LIZIZ;
                                    if (c1468770oDQ2 != null) {
                                        str4 = c1468770oDQ2.LIZ;
                                    }
                                    sb2.append(str4);
                                    C268930AZc.LIZJ("LiveCastSwitcher", StringBuilderCache.release(sb2));
                                    if (interfaceC1462230o2s != null) {
                                        interfaceC1462230o2s.LIZ();
                                    }
                                    return;
                                }
                                C1468540oD3 c1468540oD3 = C1468590oD8.LIZJ;
                                if (c1468540oD3 != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("lock object already exists:");
                                    sb3.append(c1468540oD3.LIZ);
                                    sb3.append(" unlock it first");
                                    String strRelease = StringBuilderCache.release(sb3);
                                    if (strRelease == null) {
                                        strRelease = "";
                                    }
                                    C268930AZc.LIZJ("LiveCastSwitcher", strRelease);
                                    if (interfaceC1462230o2s != null) {
                                        interfaceC1462230o2s.LIZ();
                                    }
                                    return;
                                }
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                C1468540oD3 c1468540oD32 = new C1468540oD3(string);
                                c1468540oD32.LIZIZ = interfaceC1462230o2s;
                                C1468590oD8.LIZJ = c1468540oD32;
                                abstractC1468660oDFLJIIJ.LJIIIIZZ(LinkScreenCastType.CAST_TYPE_MINI_APP, str, true);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("pauseLinkCastWhenSceneSwitched appId:");
                                sb4.append(str);
                                sb4.append(" cacheAppId:");
                                C1468770oDQ c1468770oDQ3 = C1468590oD8.LIZIZ;
                                if (c1468770oDQ3 != null) {
                                    str3 = c1468770oDQ3.LIZ;
                                } else {
                                    str3 = null;
                                }
                                sb4.append(str3);
                                sb4.append(" lockId:");
                                C1468540oD3 c1468540oD33 = C1468590oD8.LIZJ;
                                if (c1468540oD33 != null) {
                                    str4 = c1468540oD33.LIZ;
                                }
                                sb4.append(str4);
                                C268930AZc.LIZJ("LiveCastSwitcher", StringBuilderCache.release(sb4));
                            }
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void LIZLLL(JSONObject jSONObject, boolean z, boolean z2) {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            openPlatformContext.LIZIZ(AnchorCastContextService.class);
                            AnchorCastContextService.LJIIIZ(jSONObject, z, z2);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void openCouponPage(Context context, int i, List<String> list) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AnchorCouponContextService) openPlatformContext.LIZIZ(AnchorCouponContextService.class)).LJIIIIZZ(context, i, list);
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void reportExitMpBind(String mpId, String enterPosition, String exitSource) {
                        Intrinsics.checkNotNullParameter(mpId, "mpId");
                        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
                        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AnchorMiniAppAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportAnchorExitBindSuccess(mpId, enterPosition, exitSource, "app");
                        }
                    }

                    @Override // X.InterfaceC1469380oEP
                    public final void notifyMiniAppStartLinkCastResult(boolean z, Surface surface, int i) {
                        OpenPlatformContext openPlatformContext;
                        String str;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        OpenPlatformContext openPlatformContext2 = this.LIZ;
                        if (openPlatformContext2 != null) {
                            ((AnchorCastContextService) openPlatformContext2.LIZIZ(AnchorCastContextService.class)).LJIIIIZZ(surface, z);
                        }
                        if (z && (openPlatformContext = this.LIZ) != null) {
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) openPlatformContext.LIZIZ(AnchorCastContextService.class);
                            if (i > 0 && anchorCastContextService.LJII().LIZ()) {
                                IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
                                C1462200o2p.o.getClass();
                                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                                if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                    str = "";
                                }
                                Bundle bundle = new Bundle();
                                bundle.putInt("key_fps", i);
                                iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(str, "command_live_cast_set_fps", bundle);
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:42:0x00f3  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x0150  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x01cd  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x01d2  */
                    @Override // X.InterfaceC1469380oEP
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void openChoosePage(java.lang.String r18, java.lang.String r19, X.InterfaceC1462190o2o r20) {
                        /*
                            Method dump skipped, instructions count: 489
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1468780oDR.openChoosePage(java.lang.String, java.lang.String, X.0o2o):void");
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0oDO] */
                    @Override // X.InterfaceC1469380oEP
                    public final C1468750oDO getPreviewMiniAppWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam, String shootWay, InterfaceC1468860oDZ previewMiniAppWidget) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                        Intrinsics.checkNotNullParameter(previewMiniAppWidget, "previewMiniAppWidget");
                        return new LifecycleObserver(context, viewGroup, previewSourceParam, shootWay, previewMiniAppWidget) { // from class: X.0oDO
                            public final C1468740oDN a;

                            @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
                            private final void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                this.a.LIZ(event);
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    lifecycleOwner.getLifecycle().removeObserver(this);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                                Intrinsics.checkNotNullParameter(previewMiniAppWidget, "previewMiniAppWidget");
                                this.a = new C1468740oDN(context, viewGroup, previewSourceParam, shootWay, previewMiniAppWidget);
                            }
                        };
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1469380oEP);
                return interfaceC1469380oEP;
            }

            {
                this.LIZ = c1477440oRP;
            }
        });
        this.LIZJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1469430oEU>(c1477430oRO) { // from class: X.0oEI
            public final C1477430oRO LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1469430oEU interfaceC1469430oEU = new InterfaceC1469430oEU() { // from class: X.0oM6
                    public final ConcurrentHashMap<String, InterfaceC1474230oME> LIZ = new ConcurrentHashMap<>();

                    @Override // X.InterfaceC1469430oEU
                    public final void LIZIZ(String appId) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        this.LIZ.remove(appId);
                    }

                    @Override // X.InterfaceC1469430oEU
                    public final void LIZJ(AbsOpenApiHandler handler) {
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        this.LIZ.put(handler.LIZIZ, handler);
                    }

                    @Override // X.InterfaceC1469430oEU
                    public final void LIZ(String appId, String eventName, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        InterfaceC1474230oME interfaceC1474230oME = this.LIZ.get(appId);
                        if (interfaceC1474230oME == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("无法处理该事件发送，params = ");
                            sb.append(jSONObject);
                            C268930AZc.LIZIZ("OpenApiService", StringBuilderCache.release(sb), null);
                            return;
                        }
                        interfaceC1474230oME.sendEvent(eventName, jSONObject);
                    }

                    @Override // X.InterfaceC1469430oEU
                    public final void LIZLLL(String appId, JSONObject params, InterfaceC1474210oMC callback) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        InterfaceC1474230oME interfaceC1474230oME = this.LIZ.get(appId);
                        if (interfaceC1474230oME == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("无法处理该方法调用，params = ");
                            sb.append(params);
                            C268930AZc.LIZIZ("OpenApiService", StringBuilderCache.release(sb), null);
                            callback.LIZ(C1474200oMB.LIZIZ(OpenApiErrorInfo.INTERNAL_ERROR, null).LIZ());
                            return;
                        }
                        interfaceC1474230oME.LIZ(params, callback);
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1469430oEU);
                return interfaceC1469430oEU;
            }

            {
                this.LIZ = c1477430oRO;
            }
        });
        this.LIZLLL = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1470050oFU>(c1477410oRM) { // from class: X.0oEG
            public final C1477410oRM LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1470050oFU interfaceC1470050oFU = new InterfaceC1470050oFU() { // from class: X.0oFS
                    public OpenPlatformContext LIZ;

                    @Override // X.InterfaceC1469390oEQ
                    public final OpenPlatformContext LIZ() {
                        return this.LIZ;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.06K7] */
                    @Override // X.InterfaceC1470050oFU
                    public final C06K7 getAudienceMiniAppWidgetDescriptor() {
                        return new C067E<C1567205y7>() { // from class: X.06K7
                            @Override // X.C06LK
                            public final boolean loadAsync() {
                                return true;
                            }

                            @Override // X.C06LK
                            public final Class<? extends Widget> LIZIZ() {
                                return C1469800oF5.class;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                                return LayerIndex.INDEX_6;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final ElementType LJIILLIIL(LayerContext layerContext) {
                                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                                return layerContext2.getElementList().getAudienceMiniApp();
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                            public final ElementConstraint LJIJI(LayerContext layerContext) {
                                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                                return C15961066q.LIZ();
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final boolean LJIILL(LayerContext layerContext) {
                                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                                if (!C06AF.LIZ(layerContext2) && OpenPlatformHostInfoPresenter.LIZ() && C1618306Fe.LJIIJ(layerContext2)) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
                            public final double audiencePortraitPriority(LayerContext layerContext) {
                                List<String> listLIZ;
                                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                                Room roomLJIJ = C1618306Fe.LJIJ(layerContext2);
                                C06K8 c06k8 = C1732906jk.LIZ;
                                boolean z = false;
                                if (roomLJIJ != null && !roomLJIJ.isVsRoom() && !roomLJIJ.isMergeVSRoom() && !roomLJIJ.isMediaRoom()) {
                                    C06K8 c06k82 = C1732906jk.LIZ;
                                    if (c06k82.LIZIZ() && roomLJIJ.isGameRoom() == 1 && (listLIZ = c06k82.LIZ()) != null && listLIZ.contains("AudienceMiniApp")) {
                                        z = true;
                                    }
                                }
                                if (z || !C06KA.LIZ.getValue().LJIILIIL()) {
                                    return 1.1d;
                                }
                                return 0.2d;
                            }
                        };
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oLO] */
                    @Override // X.InterfaceC1470050oFU
                    public final C1473710oLO getShelfInfoBackendHandler() {
                        return new IBackendHandler() { // from class: X.0oLO
                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final String LIZIZ() {
                                return "microAppShelfInfo";
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final /* synthetic */ boolean LIZJ() {
                                return IBackendHandler.CC.$default$isList(this);
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final boolean LJFF() {
                                return true;
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final String getPath() {
                                return "backend_microapp_shelf_info_request";
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final /* synthetic */ boolean isPBWithoutBody() {
                                return IBackendHandler.CC.$default$isPBWithoutBody(this);
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final /* synthetic */ boolean returnOriginalResponse() {
                                return IBackendHandler.CC.$default$returnOriginalResponse(this);
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final Class<GetShelfInfoResponse> LIZLLL() {
                                return GetShelfInfoResponse.class;
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final boolean enable() {
                                return C06KA.LIZ.getValue().LJIILL();
                            }

                            @Override // com.bytedance.android.livesdk.room.api.IBackendHandler
                            public final JSONObject LIZ(Bundle bundle) throws JSONException {
                                String string;
                                JSONObject jSONObject = new JSONObject();
                                BaseMonitor.LJIILLIIL(jSONObject, "open", true);
                                BaseMonitor.LJIIL(jSONObject, "biz_data_type", 2);
                                JSONObject jSONObject2 = new JSONObject();
                                if (bundle == null || (string = bundle.getString("live.intent.extra.REQUEST_ID")) == null) {
                                    string = "";
                                }
                                BaseMonitor.LJIILJJIL(jSONObject2, "req_id", string);
                                BaseMonitor.LJIILJJIL(jSONObject, "client_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                                if (iHostContext != null && iHostContext.isOpSandboxDevMode()) {
                                    BaseMonitor.LJIILJJIL(jSONObject, "rpc-persist-sandbox", ProfileManager.VERSION);
                                }
                                return jSONObject;
                            }
                        };
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void onDestroy() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            openPlatformContext.LIZ(Lifecycle.Event.ON_DESTROY);
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void openSnowFlake() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((SnowToolbarContextService) openPlatformContext.LIZIZ(SnowToolbarContextService.class)).LJIIL();
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void reportMpLiveLinkShow() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((SnowToolbarContextService) openPlatformContext.LIZIZ(SnowToolbarContextService.class)).LJIILIIL();
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void reportSnowFlakeAnimShow() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportSnowFlakeAnimShow();
                        }
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final Map<String, String> getCommonEventParams() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            return ((AbstractC1469250oEC) openPlatformContext.LIZIZ(AbstractC1469250oEC.class)).getCommonEventParams();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void hideMiniAppExplainCard() {
                        C1471820oIL c1471820oIL;
                        if (C1624460sGX.LIZJ(10)) {
                            OpenPlatformContext openPlatformContext = this.LIZ;
                            if (openPlatformContext != null && (c1471820oIL = ((AudienceLynxExplainCardContextService) openPlatformContext.LIZIZ(AudienceLynxExplainCardContextService.class)).a) != null) {
                                C1626160sJH c1626160sJH = c1471820oIL.LIZ;
                                c1626160sJH.getClass();
                                RxBus.LIZJ().LIZ(new C1471830oIM(CardAction.HIDE, c1626160sJH));
                                return;
                            }
                            return;
                        }
                        OpenPlatformContext openPlatformContext2 = this.LIZ;
                        if (openPlatformContext2 == null) {
                            return;
                        }
                        ((AudienceExplainCardContextService) openPlatformContext2.LIZIZ(AudienceExplainCardContextService.class)).LJI(false);
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final boolean isMiniAppExplainCardShowing() {
                        if (C1624460sGX.LIZJ(10)) {
                            OpenPlatformContext openPlatformContext = this.LIZ;
                            if (openPlatformContext != null) {
                                return ((AudienceLynxExplainCardContextService) openPlatformContext.LIZIZ(AudienceLynxExplainCardContextService.class)).b;
                            }
                            return false;
                        }
                        OpenPlatformContext openPlatformContext2 = this.LIZ;
                        if (openPlatformContext2 != null) {
                            return ((AudienceExplainCardContextService) openPlatformContext2.LIZIZ(AudienceExplainCardContextService.class)).b;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void reportMpLiveLinkClick() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AbstractC1465370o7w abstractC1465370o7wLIZIZ = openPlatformContext.LIZIZ(SnowToolbarContextService.class);
                            if (!SnowToolbarContextService.LJIIJJI()) {
                                ((AudienceMiniAppAppLogContextService) abstractC1465370o7wLIZIZ.getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkClick(MountedMiniAppSource.ToolbarDirectMicroApp);
                            } else {
                                ((AudienceMiniAppAppLogContextService) abstractC1465370o7wLIZIZ.getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkClick("live_shelf_card");
                            }
                        }
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final Map LIZJ() {
                        Object objCreateFailure;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        try {
                            objCreateFailure = FastJSONObject.anyToJSONObject(GsonHelper.get(), C1558205wf.LIZ.getValue());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.min130", "gmiappcomcarexp", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = jSONObject;
                        }
                        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
                        linkedHashMap.put("live_micro_app_explain_card_settings", objCreateFailure);
                        return linkedHashMap;
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void LJII() {
                        C1471820oIL c1471820oIL;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            SnowToolbarContextService snowToolbarContextService = (SnowToolbarContextService) openPlatformContext.LIZIZ(SnowToolbarContextService.class);
                            C1470170oFg c1470170oFg = snowToolbarContextService.a;
                            if (c1470170oFg != null) {
                                IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
                                DataCenter dataCenter = snowToolbarContextService.getOpenPlatformContext().c;
                                companion.getClass();
                                IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
                                if (iAnimationSchedulerLIZ != null) {
                                    iAnimationSchedulerLIZ.F11(c1470170oFg);
                                }
                            }
                            snowToolbarContextService.a = null;
                            Disposable disposable = snowToolbarContextService.b;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            HybridDialog hybridDialog = snowToolbarContextService.c.LIZJ;
                            if (hybridDialog != null) {
                                hybridDialog.close();
                            }
                        }
                        OpenPlatformContext openPlatformContext2 = this.LIZ;
                        if (openPlatformContext2 != null && (c1471820oIL = ((AudienceImportantCardContextService) openPlatformContext2.LIZIZ(AudienceImportantCardContextService.class)).b) != null) {
                            c1471820oIL.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final C0CHD getMiniAppLiveCastEntranceInfo() {
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        List<String> urls;
                        String str;
                        C1469760oF1.j.getClass();
                        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
                            String str2 = shelfMicroAppInfo.a;
                            String str3 = "";
                            if (str2 == null) {
                                str2 = "";
                            }
                            String str4 = shelfMicroAppInfo.b;
                            if (str4 == null) {
                                str4 = "";
                            }
                            ImageModel imageModel = shelfMicroAppInfo.c;
                            if (imageModel != null && (urls = imageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null) {
                                str3 = str;
                            }
                            return new C0CHD(str2, str4, str3);
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void showMiniAppExplainCard() {
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value;
                        if (C1624460sGX.LIZJ(10)) {
                            OpenPlatformContext openPlatformContext = this.LIZ;
                            if (openPlatformContext != null) {
                                AudienceLynxExplainCardContextService.LJI((AudienceLynxExplainCardContextService) openPlatformContext.LIZIZ(AudienceLynxExplainCardContextService.class), false, null, 3);
                                return;
                            }
                            return;
                        }
                        OpenPlatformContext openPlatformContext2 = this.LIZ;
                        if (openPlatformContext2 == null) {
                            return;
                        }
                        AudienceExplainCardContextService audienceExplainCardContextService = (AudienceExplainCardContextService) openPlatformContext2.LIZIZ(AudienceExplainCardContextService.class);
                        C1469760oF1.j.getClass();
                        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                        if (c1469760oF1LIZ == null || (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null) {
                            return;
                        }
                        AudienceExplainCardContextService.LJIIIZ(audienceExplainCardContextService, value, false, false, 6);
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final void LIZIZ(OpenPlatformContext openPlatformContext) {
                        this.LIZ = openPlatformContext;
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void reportAudienceLiveProjectionWatch(boolean z) {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportAudienceLiveProjectionWatch(z);
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void openMountedMiniApp(MountedMiniAppSource source) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceLaunchContextService) openPlatformContext.LIZIZ(AudienceLaunchContextService.class)).openMiniApp(source, MapsKt__MapsKt.emptyMap());
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void openMountedMiniApp(String location) {
                        Intrinsics.checkNotNullParameter(location, "location");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceLaunchContextService) openPlatformContext.LIZIZ(AudienceLaunchContextService.class)).openMiniApp(location);
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void onSei(String sei) {
                        Object objCreateFailure;
                        Map linkedHashMap;
                        Intrinsics.checkNotNullParameter(sei, "sei");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AbstractC1468530oD2 abstractC1468530oD2 = (AbstractC1468530oD2) openPlatformContext.LIZIZ(C1468550oD4.class);
                            try {
                                objCreateFailure = new JSONObject(sei).optJSONObject("miniapp_anchor_operation_page_sei");
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.cas.aud70", "orec1sei", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            JSONObject jSONObject = (JSONObject) objCreateFailure;
                            if (jSONObject != null) {
                                String strOptString = jSONObject.optString(Constants.APP_ID);
                                String strOptString2 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query");
                                if (jSONObjectOptJSONObject != null) {
                                    linkedHashMap = KtExtensionKt.LJII(jSONObjectOptJSONObject);
                                } else {
                                    linkedHashMap = new LinkedHashMap();
                                }
                                Intrinsics.checkNotNull(strOptString);
                                Intrinsics.checkNotNull(strOptString2);
                                abstractC1468530oD2.a = new C1468580oD7(strOptString, strOptString2, linkedHashMap);
                            }
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r2v0, types: [X.07c7, X.0oFg] */
                    @Override // X.InterfaceC1470050oFU
                    public final void onSnowFlakeShow(C1888507Lc c1888507Lc) {
                        final boolean z;
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            final SnowToolbarContextService snowToolbarContextService = (SnowToolbarContextService) openPlatformContext.LIZIZ(SnowToolbarContextService.class);
                            snowToolbarContextService.LJIILIIL();
                            if (c1888507Lc != null && !c1888507Lc.LJIIJJI.LIZIZ) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (C1470190oFi.LIZIZ() && snowToolbarContextService.a == null) {
                                ?? r2 = new InterfaceC1940407c7() { // from class: X.0oFg
                                    @Override // X.InterfaceC1940407c7
                                    public final boolean LIZJ() {
                                        return false;
                                    }

                                    @Override // X.InterfaceC1940407c7
                                    public final ToolbarButton LIZIZ() {
                                        return ToolbarButton.OPEN_PLATFORM_MINI_APP;
                                    }

                                    @Override // X.InterfaceC1940407c7
                                    public final AbstractC1938307bm getInfo() {
                                        return new AbstractC1938307bm() { // from class: X.07bt
                                        };
                                    }

                                    @Override // X.InterfaceC1940407c7
                                    public final boolean LIZ(long j) {
                                        boolean z2;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("on schedule: ");
                                        sb.append(j);
                                        C268930AZc.LIZJ("SnowToolbarContextService", StringBuilderCache.release(sb));
                                        SnowToolbarContextService snowToolbarContextService2 = snowToolbarContextService;
                                        if (j == 0 && z) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        snowToolbarContextService2.getClass();
                                        C1469760oF1.j.getClass();
                                        C1469770oF2 c1469770oF2LIZIZ = C1469750oF0.LIZIZ();
                                        if (c1469770oF2LIZIZ != null && c1469770oF2LIZIZ.LIZ) {
                                            return false;
                                        }
                                        AbstractC1461890o2K.d.getClass();
                                        if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ())) {
                                            return false;
                                        }
                                        if (z2 && C1469960oFL.LIZ(C1461940o2P.LIZIZ()) != null) {
                                            return false;
                                        }
                                        int iLIZ = C1470190oFi.LIZ();
                                        int iLJI = C1470200oFj.LIZ.getValue().LJI() / 1000;
                                        if (iLIZ != 1) {
                                            if (iLIZ != 2 || j % iLJI != 0 || j == 0) {
                                                return false;
                                            }
                                        } else if (j % iLJI != 0 || ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).isMiniAppExplainCardShowing()) {
                                            return false;
                                        }
                                        snowToolbarContextService.getClass();
                                        SnowToolbarContextService.LJIIIIZZ();
                                        return true;
                                    }
                                };
                                snowToolbarContextService.a = r2;
                                IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
                                DataCenter dataCenter = snowToolbarContextService.getOpenPlatformContext().c;
                                companion.getClass();
                                IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
                                if (iAnimationSchedulerLIZ != 0) {
                                    iAnimationSchedulerLIZ.Yj(r2);
                                }
                            }
                            if (C1624460sGX.LIZJ(10)) {
                                Disposable disposable = snowToolbarContextService.b;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                                snowToolbarContextService.b = ((AudienceLynxExplainCardContextService) snowToolbarContextService.getOpenPlatformContext().LIZIZ(AudienceLynxExplainCardContextService.class)).LJII();
                            }
                        }
                        OpenPlatformContext openPlatformContext2 = this.LIZ;
                        if (openPlatformContext2 != null) {
                            ((AudienceImportantCardContextService) openPlatformContext2.LIZIZ(AudienceImportantCardContextService.class)).LJI();
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void reportAudienceLiveProjectionWatchDuration(long j, boolean z) {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportAudienceLiveProjectionWatchDuration(j, z);
                        }
                    }

                    @Override // X.InterfaceC1469390oEQ
                    public final void openLiveMicroApp(String schema, C1412410mkW c1412410mkW) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            CommonLaunchContextService.openMicroApp$default((CommonLaunchContextService) openPlatformContext.LIZIZ(CommonLaunchContextService.class), schema, c1412410mkW, null, 4, null);
                        }
                    }

                    @Override // X.InterfaceC1470050oFU
                    public final void LJFF(Context context, DataCenter dataCenter) {
                        long timeStamp;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        if (this.LIZ == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("init mini app context, curr time: ");
                            sb.append(SystemClock.uptimeMillis());
                            C268930AZc.LIZJ("Perf", StringBuilderCache.release(sb));
                            ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class);
                            long jUptimeMillis = 0;
                            if (iLiveUxTracer != null) {
                                timeStamp = iLiveUxTracer.getTimeStamp("enter_room", "start");
                            } else {
                                timeStamp = 0;
                            }
                            PerformanceScene performanceScene = PerformanceScene.MINI_APP_CONTEXT;
                            C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(performanceScene);
                            c1470080oFXLIZIZ.LJIILL();
                            if (timeStamp > 0) {
                                jUptimeMillis = SystemClock.uptimeMillis() - timeStamp;
                            }
                            synchronized (c1470080oFXLIZIZ) {
                                c1470080oFXLIZIZ.LIZJ.putLong("audience_enter_room_duration", jUptimeMillis);
                            }
                            this.LIZ = new MiniAppContext(context, dataCenter) { // from class: X.0oF4

                                /* renamed from: m, reason: collision with root package name */
                                public InterfaceC1470050oFU f3385m;
                                public InterfaceC1469430oEU n;
                                public final boolean o;

                                @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
                                public final boolean LIZLLL() {
                                    return false;
                                }

                                @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
                                public final boolean LJ() {
                                    return this.o;
                                }

                                @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
                                public final void LJI() {
                                    InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                                    InterfaceC1470050oFU interfaceC1470050oFU2 = this.f3385m;
                                    if (interfaceC1470050oFU2 != null) {
                                        interfaceC1470050oFU2.LIZIZ(null);
                                    }
                                    C1469760oF1.j.getClass();
                                    C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
                                    if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
                                        interfaceC1162704ZyZk1.setValue(null);
                                    }
                                    super.LJI();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onDestroy, room id: ");
                                    sb2.append(this.f);
                                    C268930AZc.LIZJ("AudienceMiniAppContext", StringBuilderCache.release(sb2));
                                }

                                @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext
                                public final void LJIIJ() {
                                    InterfaceC1469430oEU interfaceC1469430oEU;
                                    String appId;
                                    super.LJIIJ();
                                    if (!C1470590oGM.LIZ.getValue().LIZJ() && (interfaceC1469430oEU = this.n) != null) {
                                        InterfaceC1459970nzE interfaceC1459970nzE = this.i;
                                        if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                            appId = "";
                                        }
                                        interfaceC1469430oEU.LIZIZ(appId);
                                    }
                                    ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIZ("on_mini_app_clue_complete");
                                }

                                /* JADX WARN: Type inference failed for: r3v0, types: [X.0oFw] */
                                /* JADX WARN: Type inference failed for: r4v0, types: [X.04YE, X.0o7p] */
                                @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
                                public final void LJFF() throws NumberFormatException {
                                    List<C0C2R> roomStamps;
                                    C0C2R c0c2r;
                                    super.LJFF();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onCreate, room id: ");
                                    sb2.append(this.f);
                                    C268930AZc.LIZJ("AudienceMiniAppContext", StringBuilderCache.release(sb2));
                                    OpenPlatformAudienceServiceImpl.Companion.getClass();
                                    C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformAudienceServiceImpl.diComponent;
                                    c1469280oEF.getClass();
                                    C1469280oEF c1469280oEF2 = c1469280oEF.LIZ;
                                    this.f3385m = c1469280oEF2.LIZLLL.get();
                                    this.n = c1469280oEF2.LIZJ.get();
                                    Room room = this.g;
                                    ?? r3 = new C04YE() { // from class: X.0oFw
                                        @Override // X.C04YE, io.reactivex.functions.Consumer
                                        public final void accept(Object obj) {
                                            String strLIZIZ;
                                            ShowEntranceTask showEntranceTaskLJI = ((C1471960oIZ) LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf);
                                            String mpId = ((C0C2R) obj).LIZIZ();
                                            EntranceSource entranceSource = EntranceSource.EnterRoom;
                                            Intrinsics.checkNotNullParameter(mpId, "mpId");
                                            Intrinsics.checkNotNullParameter(entranceSource, "entranceSource");
                                            showEntranceTaskLJI.LJFF.transition(C1479740oV7.LIZ, null);
                                            showEntranceTaskLJI.LIZLLL = mpId;
                                            showEntranceTaskLJI.LJ = entranceSource;
                                            showEntranceTaskLJI.LJFF.transition(C1479730oV6.LIZ, null);
                                            final AudienceExplainCardContextService audienceExplainCardContextService = (AudienceExplainCardContextService) LIZIZ(AudienceExplainCardContextService.class);
                                            C06KA c06ka = C06KA.LIZ;
                                            if (c06ka.getValue().LJFF()) {
                                                new AsyncLayoutInflater(audienceExplainCardContextService.getOpenPlatformContext().b).inflate(C1470430oG6.LIZIZ(), new FrameLayout(audienceExplainCardContextService.getOpenPlatformContext().b), new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.0oGC
                                                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                                    public final /* synthetic */ void onCancel(int i) {
                                                        AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
                                                    }

                                                    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
                                                    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                                                        Intrinsics.checkNotNullParameter(view, "view");
                                                        C268930AZc.LIZJ("AudienceExplainCardContextService", "preload card layout success");
                                                        audienceExplainCardContextService.a = view;
                                                    }
                                                });
                                            }
                                            if (c06ka.getValue().LJIIJ() == 1) {
                                                C1470200oFj c1470200oFj = C1470200oFj.LIZ;
                                                String strLJII = c1470200oFj.getValue().LJII();
                                                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJII) && strLJII != null) {
                                                    ImageLoader.LJ(strLJII);
                                                }
                                                String strLIZJ = c1470200oFj.getValue().LIZJ();
                                                if (c06ka.getValue().LJIIIIZZ() == 1 && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZJ) && strLIZJ != null) {
                                                    ImageLoader.LJ(strLIZJ);
                                                }
                                            }
                                            if (c06ka.getValue().LJIIJJI() == 1 && (strLIZIZ = C1470200oFj.LIZ.getValue().LIZIZ()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLIZIZ)) {
                                                ImageLoader.LJ(strLIZIZ);
                                            }
                                        }
                                    };
                                    if (room != null && (roomStamps = room.getRoomStamps()) != null && (c0c2r = (C0C2R) CollectionsKt___CollectionsKt.getOrNull(roomStamps, 0)) != null && c0c2r.LJ() == 4 && (c0c2r.LIZLLL() == 0 || c0c2r.LIZLLL() == 1)) {
                                        r3.accept(c0c2r);
                                    }
                                    final AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) LIZIZ(AudienceShelfInfoService.class);
                                    EnterRoomShelfInfoStateMachine enterRoomShelfInfoStateMachine = audienceShelfInfoService.a;
                                    AudienceShelfInfoService$enterRoomShelfInfoStateListener$1 listener = audienceShelfInfoService.b;
                                    enterRoomShelfInfoStateMachine.getClass();
                                    Intrinsics.checkNotNullParameter(listener, "listener");
                                    enterRoomShelfInfoStateMachine.LIZJ = listener;
                                    audienceShelfInfoService.a.LIZIZ.transition(C1470410oG4.LIZ, null);
                                    Lazy lazy = ToolbarComponentCheckManager.LIZ;
                                    ToolbarComponentCheckManager.LJ(audienceShelfInfoService.getOpenPlatformContext().c, NewToolbarButtonConstants.MiniApp.LJ, new ToolbarComponentCheckInterface() { // from class: X.0oFx
                                        @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                                        public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                                            Object objCreateFailure;
                                            ShelfInfo shelfInfo;
                                            String str;
                                            Intrinsics.checkNotNullParameter(model, "model");
                                            Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                                            Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                                            AudienceShelfInfoService audienceShelfInfoService2 = audienceShelfInfoService;
                                            audienceShelfInfoService2.getClass();
                                            String componentExtra = model.getComponentExtra();
                                            int source = model.getSource();
                                            if (source != 0) {
                                                if (source == 1) {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("shelf toolbar message from im, extras: ");
                                                    sb3.append(componentExtra);
                                                    C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb3));
                                                    try {
                                                        objCreateFailure = (OpenPlatformShelfInfoMessage) GsonHelper.get().fromJson(componentExtra, OpenPlatformShelfInfoMessage.class);
                                                        Result.m1866constructorimpl(objCreateFailure);
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.she.aud33", "orec1too2d", "java/lang/Throwable", ProfileManager.VERSION);
                                                        objCreateFailure = ResultKt.createFailure(th);
                                                        Result.m1866constructorimpl(objCreateFailure);
                                                    }
                                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                                        objCreateFailure = null;
                                                    }
                                                    OpenPlatformShelfInfoMessage openPlatformShelfInfoMessage = (OpenPlatformShelfInfoMessage) objCreateFailure;
                                                    if (openPlatformShelfInfoMessage != null && (shelfInfo = openPlatformShelfInfoMessage.a) != null) {
                                                        if (shelfInfo.e == 1) {
                                                            ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
                                                            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                                                                str = "";
                                                            }
                                                            EntranceSource entranceSource = EntranceSource.ImMessage;
                                                            ShowEntranceTask showEntranceTaskLJI = ((C1471960oIZ) audienceShelfInfoService2.getOpenPlatformContext().LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf);
                                                            Intrinsics.checkNotNullParameter(entranceSource, "entranceSource");
                                                            showEntranceTaskLJI.LJFF.transition(C1479740oV7.LIZ, null);
                                                            showEntranceTaskLJI.LIZLLL = str;
                                                            showEntranceTaskLJI.LJ = entranceSource;
                                                            showEntranceTaskLJI.LJFF.transition(C1479730oV6.LIZ, null);
                                                        }
                                                        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILL();
                                                        audienceShelfInfoService2.LJII(true, loadButton, new ALambdaS503S0200000_30(audienceShelfInfoService2, (AudienceShelfInfoService) stopLoadCallback, (Function1<? super String, Unit>) 102));
                                                        return true;
                                                    }
                                                    stopLoadCallback.invoke("shelf info is null");
                                                    C268930AZc.LIZJ("AudienceShelfInfoService", "shelf info is null");
                                                    return true;
                                                }
                                            } else {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("shelf toolbar message from enter room, extras: ");
                                                sb4.append(componentExtra);
                                                C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb4));
                                                ALambdaS503S0200000_30 aLambdaS503S0200000_30 = new ALambdaS503S0200000_30(audienceShelfInfoService2, (AudienceShelfInfoService) stopLoadCallback, (Function1<? super String, Unit>) 103);
                                                EnterRoomShelfInfoStateMachine enterRoomShelfInfoStateMachine2 = audienceShelfInfoService2.a;
                                                ALambdaS555S0200000_30 aLambdaS555S0200000_30 = new ALambdaS555S0200000_30((Function0) loadButton, (Function0<Unit>) audienceShelfInfoService2, (AudienceShelfInfoService) 89);
                                                enterRoomShelfInfoStateMachine2.getClass();
                                                enterRoomShelfInfoStateMachine2.LIZIZ.transition(new C1470390oG2(new C1470350oFy(model, aLambdaS555S0200000_30, aLambdaS503S0200000_30)), null);
                                            }
                                            return true;
                                        }
                                    });
                                    ((AudienceCommentContextService) LIZIZ(AudienceCommentContextService.class)).LJI();
                                    ((C1473510oL4) LIZIZ(C1473510oL4.class)).LJII();
                                    ((AudienceShelfSupplementInfoContextService) LIZIZ(AudienceShelfSupplementInfoContextService.class)).LJIIIIZZ();
                                    ((AudiencePrivateMsgContextService) LIZIZ(AudiencePrivateMsgContextService.class)).LJII();
                                    ?? r4 = new C04YE() { // from class: X.0o7p
                                        @Override // X.C04YE, io.reactivex.functions.Consumer
                                        public final void accept(Object obj) throws NumberFormatException {
                                            InterfaceC1162204Zt<Room> room2;
                                            Room value;
                                            String str;
                                            long j;
                                            Map<String, String> map;
                                            String str2;
                                            Map<String, String> map2;
                                            String str3;
                                            Map<String, String> map3;
                                            String str4;
                                            Map<String, String> map4;
                                            String str5;
                                            Map<String, String> map5;
                                            AbstractC1525340pgf abstractC1525340pgf = (AbstractC1525340pgf) LIZIZ(C1465340o7t.class);
                                            new LinkedHashMap();
                                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                            if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value = room2.getValue()) != null) {
                                                C0AGM c0agm = value.interactOpenExtra;
                                                if (c0agm == null || (map5 = c0agm.LIZ) == null || (str = map5.get(Constants.APP_ID)) == null) {
                                                    str = "";
                                                }
                                                abstractC1525340pgf.b = str;
                                                C0AGM c0agm2 = value.interactOpenExtra;
                                                if (c0agm2 != null && (map4 = c0agm2.LIZ) != null && (str5 = map4.get("debug_game_id")) != null) {
                                                    Long.parseLong(str5);
                                                }
                                                C0AGM c0agm3 = value.interactOpenExtra;
                                                if (c0agm3 != null && (map3 = c0agm3.LIZ) != null && (str4 = map3.get("app_kind")) != null) {
                                                    j = Long.parseLong(str4);
                                                } else {
                                                    j = -1;
                                                }
                                                long id = value.getId();
                                                String str6 = abstractC1525340pgf.b;
                                                C0AGM c0agm4 = value.interactOpenExtra;
                                                if (c0agm4 != null && (map = c0agm4.LIZ) != null && (str2 = map.get("develop")) != null) {
                                                    int i = Integer.parseInt(str2);
                                                    C0AGM c0agm5 = value.interactOpenExtra;
                                                    if (c0agm5 != null && (map2 = c0agm5.LIZ) != null && (str3 = map2.get("sign")) != null && !abstractC1525340pgf.LJI(i, str6, id, str3, j)) {
                                                        abstractC1525340pgf.b = "";
                                                    }
                                                }
                                            }
                                        }
                                    };
                                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                    if (roomContextLIZLLL != null) {
                                        Room value = roomContextLIZLLL.getInteractionDataPrepared().getValue();
                                        if (value != null) {
                                            r4.accept(value);
                                            return;
                                        }
                                        Disposable disposableSubscribe = roomContextLIZLLL.getInteractionDataPrepared().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2((C04YE) r4, (C04YE<Room>) 51), 409));
                                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                                        this.a.LIZ(disposableSubscribe);
                                    }
                                }

                                @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
                                public final void LJII(C1469020oDp manager) {
                                    Intrinsics.checkNotNullParameter(manager, "manager");
                                    AbstractC1465370o7w abstractC1465370o7wLIZIZ = LIZIZ(C1474280oMJ.class);
                                    manager.LIZ(new AbstractC1469030oDq<ToolBarControlMessage>(abstractC1465370o7wLIZIZ.getOpenPlatformContext()) { // from class: X.0oEN
                                        public final MessageType LIZLLL;

                                        @Override // X.AbstractC1469030oDq
                                        public final MessageType LIZ() {
                                            return this.LIZLLL;
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(openPlatformContext);
                                            Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                                            this.LIZLLL = MessageType.TOOLBAR_CONTROL_MESSAGE;
                                        }

                                        @Override // X.AbstractC1469030oDq
                                        public final void LIZIZ(IMessage iMessage) {
                                            Object objCreateFailure;
                                            ShelfInfo shelfInfo;
                                            ToolBarControlMessage message = (ToolBarControlMessage) iMessage;
                                            Intrinsics.checkNotNullParameter(message, "message");
                                            if (message.componentType == 3) {
                                                try {
                                                    objCreateFailure = (OpenPlatformShelfInfoMessage) GsonHelper.get().fromJson(message.extraData, OpenPlatformShelfInfoMessage.class);
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.she.aud59", "orec1me", "java/lang/Throwable", ProfileManager.VERSION);
                                                    objCreateFailure = ResultKt.createFailure(th);
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                }
                                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                                    objCreateFailure = null;
                                                }
                                                OpenPlatformShelfInfoMessage openPlatformShelfInfoMessage = (OpenPlatformShelfInfoMessage) objCreateFailure;
                                                if (openPlatformShelfInfoMessage != null && (shelfInfo = openPlatformShelfInfoMessage.a) != null && shelfInfo.e == 3) {
                                                    ((AudienceShelfInfoService) this.LIZIZ.LIZIZ(AudienceShelfInfoService.class)).LJI();
                                                }
                                            }
                                        }
                                    });
                                    manager.LIZ(new AbstractC1469030oDq<OpenPlatformHighValueUserDataMessage>(abstractC1465370o7wLIZIZ.getOpenPlatformContext()) { // from class: X.0ASo
                                        public final MessageType LIZLLL;

                                        @Override // X.AbstractC1469030oDq
                                        public final MessageType LIZ() {
                                            return this.LIZLLL;
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(openPlatformContext);
                                            Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                                            this.LIZLLL = MessageType.OPEN_PLATFORM_HIGH_VALUE_USER_DATA_MESSAGE;
                                        }

                                        @Override // X.AbstractC1469030oDq
                                        public final void LIZIZ(IMessage iMessage) {
                                            String currentUserIdStr;
                                            DataCenter dataCenter2;
                                            InterfaceC1485280oe3 interfaceC1485280oe3User;
                                            OpenPlatformHighValueUserDataMessage message = (OpenPlatformHighValueUserDataMessage) iMessage;
                                            Intrinsics.checkNotNullParameter(message, "message");
                                            C2423509Uw c2423509Uw = message.b;
                                            if (c2423509Uw != null) {
                                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                                                    currentUserIdStr = "0";
                                                }
                                                UserIdCompat.Companion companion = UserIdCompat.Companion;
                                                if (C280530AsK.LIZIZ(companion.userId(Long.valueOf(c2423509Uw.b), c2423509Uw.c)) && Intrinsics.areEqual(companion.userId(Long.valueOf(c2423509Uw.b), c2423509Uw.c), currentUserIdStr) && (dataCenter2 = this.LIZIZ.c) != null) {
                                                    dataCenter2.lambda$put$1("open_platform_high_value_comment_user", Boolean.valueOf(c2423509Uw.d));
                                                }
                                            }
                                        }
                                    });
                                }

                                @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext
                                public final void LJIIIZ(InterfaceC1459970nzE instance) {
                                    InterfaceC1469430oEU interfaceC1469430oEU;
                                    Intrinsics.checkNotNullParameter(instance, "instance");
                                    super.LJIIIZ(instance);
                                    if (!C1470590oGM.LIZ.getValue().LIZJ() && (interfaceC1469430oEU = this.n) != null) {
                                        interfaceC1469430oEU.LIZJ(new MiniAppAudienceOpenApiHandler(this, instance.getAppId()));
                                    }
                                    ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_mini_app_clue_complete", new AbstractC1468760oDP(this) { // from class: X.0oF6
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(this);
                                            Intrinsics.checkNotNullParameter(this, "miniAppContext");
                                        }

                                        @Override // X.InterfaceC2350361Gsh
                                        public final Bundle LIZ(Bundle bundle) {
                                            if (bundle == null) {
                                                return null;
                                            }
                                            String mpId = bundle.getString("mpId", "");
                                            String pagePath = bundle.getString("pagePath", "");
                                            String roomId = bundle.getString("roomId", "");
                                            C1473510oL4 c1473510oL4 = (C1473510oL4) this.LIZ.LIZIZ(C1473510oL4.class);
                                            Intrinsics.checkNotNull(mpId);
                                            Intrinsics.checkNotNull(pagePath);
                                            Intrinsics.checkNotNull(roomId);
                                            Intrinsics.checkNotNullParameter(mpId, "mpId");
                                            Intrinsics.checkNotNullParameter(pagePath, "pagePath");
                                            Intrinsics.checkNotNullParameter(roomId, "roomId");
                                            C268930AZc.LIZJ("AudienceHighIntentionContextService", "onClueComplete");
                                            c1473510oL4.b.LIZLLL(1L, "clue_complete_records", String.valueOf(c1473510oL4.e));
                                            return null;
                                        }
                                    });
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context, dataCenter);
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    this.o = true;
                                }
                            };
                            OpenPlatformContext openPlatformContext = this.LIZ;
                            if (openPlatformContext != null) {
                                openPlatformContext.LIZ(Lifecycle.Event.ON_CREATE);
                            }
                            C1473370oKq.LIZIZ(performanceScene).LJIIL(null, "context_initialized");
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mini app context is already inited, curr time: ");
                        sb2.append(SystemClock.uptimeMillis());
                        C268930AZc.LIZJ("Perf", StringBuilderCache.release(sb2));
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1470050oFU);
                return interfaceC1470050oFU;
            }

            {
                this.LIZ = c1477410oRM;
            }
        });
        this.LJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1468110oCM>(c1477380oRJ) { // from class: X.0oCN
            public final C1477380oRJ LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                MiniGameAnchorServiceImpl miniGameAnchorServiceImpl = new MiniGameAnchorServiceImpl();
                Preconditions.checkNotNullFromProvides(miniGameAnchorServiceImpl);
                return miniGameAnchorServiceImpl;
            }

            {
                this.LIZ = c1477380oRJ;
            }
        });
        this.LJFF = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1469140oE1>(c1477420oRN) { // from class: X.0oEH
            public final C1477420oRN LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1469140oE1 interfaceC1469140oE1 = new InterfaceC1469140oE1() { // from class: X.0oEa
                    public OpenPlatformContext LIZ;

                    @Override // X.InterfaceC1467700oBh
                    public final OpenPlatformContext LIZ() {
                        return this.LIZ;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.069a] */
                    @Override // X.InterfaceC1469140oE1
                    public final C16023069a getAudienceMiniGameWidgetDescriptor() {
                        return new C067E<C1567205y7>() { // from class: X.069a
                            @Override // X.C06LK
                            public final boolean loadAsync() {
                                return true;
                            }

                            @Override // X.C06LK
                            public final Class<? extends Widget> LIZIZ() {
                                return C301010BkG.class;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                                return LayerIndex.INDEX_6;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final ElementType LJIILLIIL(LayerContext layerContext) {
                                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                                return layerContext2.getElementList().getAudienceMiniGame();
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                            public final ElementConstraint LJIJI(LayerContext layerContext) {
                                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                                return C15961066q.LIZ();
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
                            public final double audiencePortraitPriority(LayerContext layerContext) {
                                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                                return 0.2d;
                            }

                            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                            public final boolean LJIILL(LayerContext layerContext) {
                                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                                if (!C06AF.LIZ(layerContext2) && OpenPlatformHostInfoPresenter.LIZ()) {
                                    return true;
                                }
                                return false;
                            }
                        };
                    }

                    @Override // X.InterfaceC1469140oE1
                    public final void reportMpShow() {
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceMiniGameAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniGameAppLogContextService.class)).LJIIIIZZ("mp_show", null);
                        }
                    }

                    @Override // X.InterfaceC1467700oBh
                    public final void LIZIZ(OpenPlatformContext openPlatformContext) {
                        this.LIZ = openPlatformContext;
                    }

                    @Override // X.InterfaceC1469140oE1
                    public final void reportMpClick(MountedMiniGameSource source) {
                        String strLIZ;
                        Intrinsics.checkNotNullParameter(source, "source");
                        int i = C1469500oEb.LIZ[source.ordinal()];
                        boolean z = true;
                        if (i != 1) {
                            if (i != 2) {
                                strLIZ = "";
                            } else {
                                strLIZ = C0B1Z.LIZ("mg_card");
                            }
                        } else {
                            strLIZ = C0B1Z.LIZ("mg_link");
                        }
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniGameAppLogContextService.class);
                            HashMap<String, String> map = new HashMap<>();
                            map.put("location", strLIZ);
                            C1469660oEr.LJFF(map);
                            OpenPlatformContext openPlatformContext2 = this.LIZ;
                            if (openPlatformContext2 == null || !((AudienceLaunchMgContextService) openPlatformContext2.LIZIZ(AudienceLaunchMgContextService.class)).d) {
                                z = false;
                            }
                            if (z) {
                                map.put("is_mg_dail_page", ProfileManager.VERSION);
                            } else {
                                map.put("is_mg_dail_page", "0");
                            }
                            audienceMiniGameAppLogContextService.LJIIIIZZ("mp_click", map);
                        }
                    }

                    @Override // X.InterfaceC1469140oE1
                    public final void openMountedMiniGame(MountedMiniGameSource source, String str) {
                        HashMap<String, String> mapHashMapOf;
                        Intrinsics.checkNotNullParameter(source, "source");
                        if (str == null || (mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("schema", str))) == null) {
                            mapHashMapOf = null;
                        }
                        OpenPlatformContext openPlatformContext = this.LIZ;
                        if (openPlatformContext != null) {
                            ((AudienceLaunchMgContextService) openPlatformContext.LIZIZ(AudienceLaunchMgContextService.class)).LJIIJ(source, mapHashMapOf, null);
                        }
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1469140oE1);
                return interfaceC1469140oE1;
            }

            {
                this.LIZ = c1477420oRN;
            }
        });
    }
}

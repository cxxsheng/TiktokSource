package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.OpenPlatformShelfInfoMessage;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.important.AnchorImportantCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.openapi.MiniAppAnchorOpenApiHandler;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.LiveMountMicroAppLimitDataMessage;
import com.bytedance.android.livesdk.message.model.OpenPlatformCouponInvalidMessage;
import com.bytedance.android.livesdk.message.model.OpenPlatformLiveBindMicroAppMessage;
import com.bytedance.android.livesdk.message.model.OpenPlatformShelfTradeDataMessage;
import com.bytedance.android.livesdk.message.model.ShelfTradeData;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0oDY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468850oDY extends LiveWidget {
    public C1468690oDI a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1468690oDI c1468690oDI = this.a;
        if (c1468690oDI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("miniAppContext");
            c1468690oDI = null;
        }
        c1468690oDI.LIZ(Lifecycle.Event.ON_DESTROY);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0oDI, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        PerformanceScene performanceScene = PerformanceScene.MINI_APP_CONTEXT;
        C1473370oKq.LIZIZ(performanceScene).LJIILL();
        final Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        final DataCenter dataCenter = this.dataCenter;
        final ViewGroup viewGroup = this.containerView;
        ?? r3 = new AbstractC1468920oDf(context, viewGroup, dataCenter) { // from class: X.0oDI
            public InterfaceC1469430oEU p;
            public final boolean q;

            @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final boolean LJ() {
                return this.q;
            }

            @Override // X.AbstractC1468920oDf, com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJI() throws JSONException {
                ShelfInfo value;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                MemoryContextService memoryContextService = (MemoryContextService) LIZIZ(MemoryContextService.class);
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
                    value = interfaceC1162704ZyZk1.getValue();
                } else {
                    value = null;
                }
                memoryContextService.LJIIIIZZ(value);
                ((AnchorShelfAppLogContextService) LIZIZ(AnchorShelfAppLogContextService.class)).reportWhenEndLive();
                super.LJI();
            }

            @Override // X.AbstractC1468920oDf, com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext
            public final void LJIIJ() {
                InterfaceC1469430oEU interfaceC1469430oEU;
                String appId;
                super.LJIIJ();
                if (!C1470590oGM.LIZ.getValue().LIZJ() && (interfaceC1469430oEU = this.p) != null) {
                    InterfaceC1459970nzE interfaceC1459970nzE = this.i;
                    if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                        appId = "";
                    }
                    interfaceC1469430oEU.LIZIZ(appId);
                }
            }

            @Override // X.AbstractC1468920oDf, com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJFF() {
                Intent intent;
                MemoryStatus memoryStatus;
                Activity activity;
                Intent intent2;
                List<C0C2R> roomStamps;
                C0C2R c0c2r;
                InterfaceC1162304Zu interfaceC1162304Zu;
                int intExtra;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
                boolean booleanExtra;
                InterfaceC1162304Zu interfaceC1162304ZuAl1;
                Serializable miniAppEntrancePermissionResponse;
                Activity activity2;
                super.LJFF();
                C268930AZc.LIZJ("LiveAnchorMiniAppContext", "onCreate");
                OpenPlatformAnchorServiceImpl.Companion.getClass();
                C1469330oEK c1469330oEKLIZ = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ();
                this.n = c1469330oEKLIZ.LIZ.LIZIZ.get();
                this.p = c1469330oEKLIZ.LIZ.LIZJ.get();
                C1454270nq2 c1454270nq2 = C1454270nq2.LIZIZ;
                c1454270nq2.getClass();
                ScopeManager.LIZ.registerModule(c1454270nq2);
                Context context2 = this.b;
                ShelfInfo shelfInfo = null;
                if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null) {
                    intent = activity2.getIntent();
                } else {
                    intent = null;
                }
                MemoryContextService memoryContextService = (MemoryContextService) LIZIZ(MemoryContextService.class);
                boolean z = false;
                if (intent == null || (memoryStatus = (MemoryStatus) intent.getParcelableExtra("extra_mini_app_memory_switch_status")) == null) {
                    memoryStatus = new MemoryStatus(0);
                }
                memoryContextService.a = memoryStatus;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init, memory status: ");
                sb.append(memoryContextService.a);
                C268930AZc.LIZJ("MemoryContextService", StringBuilderCache.release(sb));
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                if (c1462200o2pLIZ != null && (interfaceC1162304ZuAl1 = c1462200o2pLIZ.al1()) != null) {
                    if (intent != null) {
                        miniAppEntrancePermissionResponse = intent.getSerializableExtra("extra_mini_app_entrance_info");
                    } else {
                        miniAppEntrancePermissionResponse = null;
                    }
                    if (!(miniAppEntrancePermissionResponse instanceof MiniAppEntrancePermissionResponse) || miniAppEntrancePermissionResponse == null) {
                        miniAppEntrancePermissionResponse = new MiniAppEntrancePermissionResponse();
                    }
                    interfaceC1162304ZuAl1.setValue(miniAppEntrancePermissionResponse);
                }
                C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                if (c1462200o2pLIZ2 != null && (interfaceC1162204ZtEl1 = c1462200o2pLIZ2.el1()) != null) {
                    if (intent != null) {
                        booleanExtra = intent.getBooleanExtra("extra_mini_app_support_component_coexist", false);
                    } else {
                        booleanExtra = false;
                    }
                    interfaceC1162204ZtEl1.setValue(Boolean.valueOf(booleanExtra));
                }
                C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
                if (c1462200o2pLIZ3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462200o2pLIZ3.h.LIZ(c1462200o2pLIZ3, C1462200o2p.p[2])) != null) {
                    if (intent != null) {
                        intExtra = intent.getIntExtra("extra_mini_app_coexist_component_before_start", 0);
                    } else {
                        intExtra = 0;
                    }
                    interfaceC1162304Zu.setValue(Integer.valueOf(intExtra));
                }
                Room room = this.g;
                if (room == null || (roomStamps = room.getRoomStamps()) == null || (c0c2r = (C0C2R) CollectionsKt___CollectionsKt.firstOrNull((List) roomStamps)) == null || c0c2r.LJ() != 4) {
                    Context context3 = this.b;
                    if ((context3 instanceof Activity) && (activity = (Activity) context3) != null && (intent2 = activity.getIntent()) != null) {
                        shelfInfo = (ShelfInfo) intent2.getParcelableExtra("extra_mini_app_mounted_params");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preMount params: ");
                    sb2.append(shelfInfo);
                    C268930AZc.LIZJ("LiveAnchorMiniAppContext", StringBuilderCache.release(sb2));
                    if (shelfInfo != null) {
                        AnchorShelfContextService.modifyShelf$default((AnchorShelfContextService) LIZIZ(AnchorShelfContextService.class), shelfInfo, true, null, null, 12, null);
                        z = true;
                    }
                }
                ((LiveAnchorShelfContextService) LIZIZ(LiveAnchorShelfContextService.class)).initShelfInfo(z);
                ((AnchorCouponContextService) LIZIZ(AnchorCouponContextService.class)).LJII();
                ((AnchorExplainCardContextService) LIZIZ(AnchorExplainCardContextService.class)).LJI();
                ((AnchorImportantCardContextService) LIZIZ(AnchorImportantCardContextService.class)).LJI();
            }

            @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
            public final void LJII(C1469020oDp manager) {
                InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
                PreviewSourceParam value;
                Intrinsics.checkNotNullParameter(manager, "manager");
                AbstractC1465370o7w abstractC1465370o7wLIZIZ = LIZIZ(C1474300oML.class);
                final OpenPlatformContext openPlatformContext = abstractC1465370o7wLIZIZ.getOpenPlatformContext();
                manager.LIZ(new AbstractC1469030oDq<ToolBarControlMessage>(openPlatformContext) { // from class: X.0oEM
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
                    public final void LIZIZ(IMessage iMessage) throws JSONException {
                        Object objCreateFailure;
                        ShelfInfo shelfInfo;
                        boolean z;
                        String str;
                        String strLIZJ;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                        ShelfInfo value2;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
                        ShelfInfo value3;
                        ShelfMicroAppInfo shelfMicroAppInfo;
                        List<ShelfCardInfo> list;
                        String str2;
                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
                        ShelfInfo value4;
                        ToolBarControlMessage message = (ToolBarControlMessage) iMessage;
                        Intrinsics.checkNotNullParameter(message, "message");
                        if (message.componentType == 3) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onReceiveMessage: ");
                            sb.append(message);
                            C268930AZc.LIZJ("AnchorShelfInfoMessageListener", StringBuilderCache.release(sb));
                            try {
                                objCreateFailure = (OpenPlatformShelfInfoMessage) GsonHelper.get().fromJson(message.extraData, OpenPlatformShelfInfoMessage.class);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.anc108", "orec1me", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            OpenPlatformShelfInfoMessage openPlatformShelfInfoMessage = (OpenPlatformShelfInfoMessage) objCreateFailure;
                            if (openPlatformShelfInfoMessage != null && (shelfInfo = openPlatformShelfInfoMessage.a) != null) {
                                long j = shelfInfo.e;
                                if (j != 3 && j != 4) {
                                    ((MemoryContextService) this.LIZIZ.LIZIZ(MemoryContextService.class)).LJIIIIZZ(shelfInfo);
                                } else {
                                    ((MemoryContextService) this.LIZIZ.LIZIZ(MemoryContextService.class)).LJIIIIZZ(null);
                                }
                                C1462200o2p.o.getClass();
                                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                                if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk13 = c1462200o2pLIZ.Zk1()) == null || (value4 = interfaceC1162704ZyZk13.getValue()) == null || shelfInfo.f != value4.f) {
                                    if (C1654106Sy.LIZ.getValue().booleanValue()) {
                                        RxBus.LIZJ().LIZ(new C1468870oDa());
                                    } else {
                                        DataCenter dataCenter2 = this.LIZIZ.c;
                                        if (dataCenter2 != null) {
                                            dataCenter2.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
                                        }
                                    }
                                    DataCenter dataCenter3 = this.LIZIZ.c;
                                    if (dataCenter3 != null) {
                                        dataCenter3.lambda$put$1("cmd_live_shelf_display_dialog_dismiss", 0);
                                    }
                                    DataCenter dataCenter4 = this.LIZIZ.c;
                                    if (dataCenter4 != null) {
                                        dataCenter4.lambda$put$1("shelf_management_dismiss", 0);
                                    }
                                }
                                if (shelfInfo.d != 0) {
                                    long j2 = shelfInfo.e;
                                    if (j2 != 3 && j2 != 4) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    String str3 = "";
                                    if (!z) {
                                        if (j2 == 1) {
                                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) this.LIZIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                                            String strLIZJ2 = shelfInfo.LIZJ();
                                            ShelfMicroAppInfo shelfMicroAppInfo2 = shelfInfo.a;
                                            if (shelfMicroAppInfo2 != null && (str2 = shelfMicroAppInfo2.a) != null) {
                                                str3 = str2;
                                            }
                                            anchorMiniAppAppLogContextService.reportAddShelfPageSuccess(strLIZJ2, false, str3, "live_assistant");
                                        }
                                        ShelfInfo curShelfInfo = ((AnchorShelfContextService) this.LIZIZ.LIZIZ(AnchorShelfContextService.class)).getCurShelfInfo();
                                        if (curShelfInfo != null && (list = curShelfInfo.b) != null && list.size() > 1 && !C1469960oFL.LIZJ(curShelfInfo) && C1469960oFL.LIZJ(shelfInfo)) {
                                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a67e));
                                        }
                                        AnchorShelfContextService.onModifyShelfSuccess$default((AnchorShelfContextService) this.LIZIZ.LIZIZ(AnchorShelfContextService.class), shelfInfo, null, false, 6, null);
                                        return;
                                    }
                                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService2 = (AnchorMiniAppAppLogContextService) this.LIZIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                                    C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                                    if (c1462200o2pLIZ2 == null || (interfaceC1162704ZyZk12 = c1462200o2pLIZ2.Zk1()) == null || (value3 = interfaceC1162704ZyZk12.getValue()) == null || (shelfMicroAppInfo = value3.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                        str = "";
                                    }
                                    C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
                                    if (c1462200o2pLIZ3 == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ3.Zk1()) == null || (value2 = interfaceC1162704ZyZk1.getValue()) == null) {
                                        strLIZJ = "";
                                    } else {
                                        strLIZJ = value2.LIZJ();
                                    }
                                    anchorMiniAppAppLogContextService2.reportAnchorExitBindSuccess(str, strLIZJ, "", "live_assistant");
                                    AnchorShelfContextService.onOffShelfSuccess$default((AnchorShelfContextService) this.LIZIZ.LIZIZ(AnchorShelfContextService.class), null, 1, null);
                                    return;
                                }
                                return;
                            }
                            C268930AZc.LIZJ("AnchorShelfInfoMessageListener", "shelf info is null");
                        }
                    }
                });
                manager.LIZ(new AbstractC1469030oDq<OpenPlatformCouponInvalidMessage>(abstractC1465370o7wLIZIZ.getOpenPlatformContext()) { // from class: X.09wP
                    @Override // X.AbstractC1469030oDq
                    public final MessageType LIZ() {
                        return MessageType.OPEN_PLATFORM_COUPON_INVALID_MESSAGE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(openPlatformContext);
                        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                    }

                    @Override // X.AbstractC1469030oDq
                    public final void LIZIZ(IMessage iMessage) {
                        OpenPlatformCouponInvalidMessage message = (OpenPlatformCouponInvalidMessage) iMessage;
                        Intrinsics.checkNotNullParameter(message, "message");
                        if (message.b != OpenPlatformCouponInvalidMessage.InvalidType.UnknownInvalidType.getValue()) {
                            ToastUtil.centerToast(message.c);
                        }
                    }
                });
                manager.LIZ(new AbstractC1469030oDq<OpenPlatformLiveBindMicroAppMessage>(abstractC1465370o7wLIZIZ.getOpenPlatformContext()) { // from class: X.0o2r
                    @Override // X.AbstractC1469030oDq
                    public final MessageType LIZ() {
                        return MessageType.OPEN_PLATFORM_LIVE_BIND_MICRO_APP_MESSAGE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(openPlatformContext);
                        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                    }

                    @Override // X.AbstractC1469030oDq
                    public final void LIZIZ(IMessage iMessage) {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
                        OpenPlatformLiveBindMicroAppMessage message = (OpenPlatformLiveBindMicroAppMessage) iMessage;
                        Intrinsics.checkNotNullParameter(message, "message");
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ != null && (interfaceC1162204ZtBl1 = c1462200o2pLIZ.bl1()) != null) {
                            interfaceC1162204ZtBl1.setValue(Boolean.valueOf(!message.b));
                        }
                    }
                });
                manager.LIZ(new AbstractC1469030oDq<LiveMountMicroAppLimitDataMessage>(abstractC1465370o7wLIZIZ.getOpenPlatformContext()) { // from class: X.0o2q
                    @Override // X.AbstractC1469030oDq
                    public final MessageType LIZ() {
                        return MessageType.LIVE_MOUNT_MICRO_APP_LIMIT_DATA_MESSAGE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(openPlatformContext);
                        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                    }

                    @Override // X.AbstractC1469030oDq
                    public final void LIZIZ(IMessage iMessage) {
                        InterfaceC1162304Zu interfaceC1162304Zu;
                        LiveMountMicroAppLimitDataMessage message = (LiveMountMicroAppLimitDataMessage) iMessage;
                        Intrinsics.checkNotNullParameter(message, "message");
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462200o2pLIZ.f3368m.LIZ(c1462200o2pLIZ, C1462200o2p.p[7])) != null) {
                            interfaceC1162304Zu.setValue(message.a);
                        }
                    }
                });
                if (C1470590oGM.LIZ.getValue().LJIJJ() == 1) {
                    final OpenPlatformContext openPlatformContext2 = abstractC1465370o7wLIZIZ.getOpenPlatformContext();
                    manager.LIZ(new AbstractC1469030oDq<OpenPlatformShelfTradeDataMessage>(openPlatformContext2) { // from class: X.0oDM
                        @Override // X.AbstractC1469030oDq
                        public final MessageType LIZ() {
                            return MessageType.OPEN_PLATFORM_SHELF_TRADE_DATA_MESSAGE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(openPlatformContext2);
                            Intrinsics.checkNotNullParameter(openPlatformContext2, "openPlatformContext");
                        }

                        @Override // X.AbstractC1469030oDq
                        public final void LIZIZ(IMessage iMessage) {
                            InterfaceC1162704Zy<ShelfTradeData> interfaceC1162704ZyDl1;
                            OpenPlatformShelfTradeDataMessage message = (OpenPlatformShelfTradeDataMessage) iMessage;
                            Intrinsics.checkNotNullParameter(message, "message");
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            if (c1462200o2pLIZ != null && (interfaceC1162704ZyDl1 = c1462200o2pLIZ.dl1()) != null) {
                                interfaceC1162704ZyDl1.setValue(message.b);
                            }
                        }
                    });
                }
                C1465330o7s c1465330o7s = (C1465330o7s) LIZIZ(C1465330o7s.class);
                Pair[] pairArr = new Pair[1];
                String originalRawString = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702406epRo1 = roomContextLIZLLL.ro1()) != null && (value = interfaceC1702406epRo1.getValue()) != null) {
                    originalRawString = value.getOriginalRawString();
                }
                pairArr[0] = TuplesKt.to("source_params", originalRawString);
                c1465330o7s.LJIIJ(MapsKt__MapsKt.mutableMapOf(pairArr));
            }

            @Override // X.AbstractC1468920oDf, com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext
            public final void LJIIIZ(InterfaceC1459970nzE instance) {
                InterfaceC1469430oEU interfaceC1469430oEU;
                Intrinsics.checkNotNullParameter(instance, "instance");
                super.LJIIIZ(instance);
                if (!C1470590oGM.LIZ.getValue().LIZJ() && (interfaceC1469430oEU = this.p) != null) {
                    interfaceC1469430oEU.LIZJ(new MiniAppAnchorOpenApiHandler(this, instance.getAppId()));
                }
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_mini_app_resume", new C1468890oDc(this) { // from class: X.0oDB
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
                    @Override // X.C1468890oDc, X.InterfaceC2350361Gsh
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final android.os.Bundle LIZ(android.os.Bundle r13) {
                        /*
                            r12 = this;
                            java.lang.Class<com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService> r0 = com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService.class
                            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                            com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService r0 = (com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService) r0
                            r5 = 1
                            if (r0 == 0) goto Le
                            r0.setMiniAppActivityStatue(r5)
                        Le:
                            com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext r0 = r12.LIZ
                            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.g
                            r2 = 0
                            if (r0 == 0) goto Lc0
                            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r0.getStreamType()
                        L19:
                            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.SCREEN_RECORD
                            if (r1 == r0) goto L73
                            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
                            r3 = 0
                            r0 = 3
                            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r1, r2, r3, r0)
                            if (r0 == 0) goto L73
                            X.06ep r0 = r0.getLiveStream()
                            if (r0 == 0) goto L73
                            java.lang.Object r8 = r0.getValue()
                            X.0OtP r8 = (X.InterfaceC637920OtP) r8
                            if (r8 == 0) goto L73
                            r4 = 9200004(0x8c6184, float:1.2891951E-38)
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
                            java.lang.String r1 = "mini app event"
                            if (r0 != 0) goto Lbc
                            java.lang.Object[] r9 = new java.lang.Object[r5]
                            r3 = 0
                            r9[r3] = r1
                            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
                            if (r0 != 0) goto Lbc
                            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                            r4.<init>()
                            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                            java.lang.String r0 = "(Ljava/lang/String;)V"
                            r11.<init>(r3, r0)
                            r0 = 848741990(0x3296c666, float:1.755252E-8)
                            r11.setHashTokenValue(r0)
                            r11.psm = r3
                            r5 = 9200004(0x8c6184, float:1.2891951E-38)
                            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
                            java.lang.String r7 = "resume"
                            java.lang.String r10 = "void"
                            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                            boolean r0 = r0.isIntercept()
                            if (r0 == 0) goto Lbc
                        L73:
                            com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext r1 = r12.LIZ
                            java.lang.Class<com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService> r0 = com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService.class
                            X.0o7w r1 = r1.LIZIZ(r0)
                            com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService r1 = (com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService) r1
                            X.0oDF r0 = r1.LJII()
                            boolean r0 = r0.LIZ()
                            if (r0 == 0) goto Lb8
                            com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext r0 = r12.LIZ
                            X.0nzE r0 = r0.i
                            if (r0 == 0) goto L93
                            java.lang.String r5 = r0.getAppId()
                            if (r5 != 0) goto L95
                        L93:
                            java.lang.String r5 = ""
                        L95:
                            com.bytedance.android.live.liveinteract.model.LinkScreenCastType r4 = com.bytedance.android.live.liveinteract.model.LinkScreenCastType.CAST_TYPE_MINI_APP
                            java.lang.String r0 = "castType"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            X.0oDF r3 = r1.LJII()
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "resumeLiveCast by Strategy:"
                            r1.append(r0)
                            r1.append(r3)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "AnchorCastContextService"
                            X.C268930AZc.LIZJ(r0, r1)
                            r3.LJFF(r4, r5)
                        Lb8:
                            super.LIZ(r13)
                            return r2
                        Lbc:
                            r8.resume(r1)
                            goto L73
                        Lc0:
                            r1 = r2
                            goto L19
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1468620oDB.LIZ(android.os.Bundle):android.os.Bundle");
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_mini_app_stop", new C1468900oDd(this) { // from class: X.0oD9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.C1468900oDd, X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String string;
                        String appId;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtWn1;
                        RoomContext roomContextLIZLLL;
                        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                        InterfaceC639450Ovs value;
                        ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
                        if (iLiveMiniAppService != null) {
                            iLiveMiniAppService.setMiniAppActivityStatue(false);
                        }
                        C04YG c04yg = RoomContext.R9;
                        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtWn1 = roomContextLIZLLL2.wn1()) != null && interfaceC1162204ZtWn1.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                            value.pause("mini app event");
                        }
                        if (bundle != null) {
                            string = bundle.getString("exit_reason");
                            if (!Intrinsics.areEqual(string, "api-navigateToMiniProgram") && !Intrinsics.areEqual(string, "api-openSchema")) {
                                ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramHide();
                            }
                        } else {
                            string = null;
                        }
                        AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                        if (anchorCastContextService.LJII().LIZ()) {
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.i;
                            if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                appId = "";
                            }
                            LinkScreenCastType castType = LinkScreenCastType.CAST_TYPE_MINI_APP;
                            Intrinsics.checkNotNullParameter(castType, "castType");
                            AbstractC1468660oDF abstractC1468660oDFLJII = anchorCastContextService.LJII();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pauseLiveCast by Strategy:");
                            sb.append(abstractC1468660oDFLJII);
                            sb.append(" reason:");
                            sb.append(string);
                            C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb));
                            abstractC1468660oDFLJII.LJ(castType, appId, string);
                        }
                        super.LIZ(bundle);
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_update_screen_page", new AbstractC1468760oDP(this) { // from class: X.0oDJ
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        Object objCreateFailure;
                        String path;
                        Object objCreateFailure2;
                        String query;
                        List listSplit$default;
                        if (bundle != null) {
                            String string = bundle.getString("current_page");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("anchor page: ");
                            sb.append(string);
                            C268930AZc.LIZJ("OnUpdateScreenPageEventListener", StringBuilderCache.release(sb));
                            AbstractC1468530oD2 abstractC1468530oD2 = (AbstractC1468530oD2) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            if (string == null) {
                                string = "";
                            }
                            C1468580oD7 c1468580oD7 = abstractC1468530oD2.a;
                            if (c1468580oD7 != null) {
                                try {
                                    objCreateFailure = Uri.parse(string);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.cas.anc46", "gpat", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                Uri uri = (Uri) objCreateFailure;
                                if (uri == null || (path = uri.getPath()) == null) {
                                    path = "";
                                }
                                c1468580oD7.LIZIZ = path;
                            }
                            C1468580oD7 c1468580oD72 = abstractC1468530oD2.a;
                            if (c1468580oD72 != null) {
                                try {
                                    objCreateFailure2 = Uri.parse(string);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min6.cas.anc46", "gq", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                    objCreateFailure2 = null;
                                }
                                Uri uri2 = (Uri) objCreateFailure2;
                                if (uri2 != null) {
                                    query = uri2.getQuery();
                                } else {
                                    query = null;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (query != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
                                    Iterator it = listSplit$default.iterator();
                                    while (it.hasNext()) {
                                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                                        if (listSplit$default2.size() == 2) {
                                            linkedHashMap.put(listSplit$default2.get(0), listSplit$default2.get(1));
                                        }
                                        if (listSplit$default2.size() == 1) {
                                            linkedHashMap.put(listSplit$default2.get(0), "");
                                        }
                                    }
                                }
                                c1468580oD72.LIZJ = linkedHashMap;
                            }
                        }
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_biz_start_cast", new AbstractC1468760oDP(this) { // from class: X.0oDA
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String appId;
                        String appId2;
                        String appId3;
                        if (((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).isMounted()) {
                            if (bundle != null) {
                                int i = bundle.getInt("cast_width");
                                int i2 = bundle.getInt("cast_height");
                                C268930AZc.LIZJ("OnLiveBizStartCastEventListener", "ON_LIVE_BIZ_START_CAST");
                                AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                                InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.i;
                                if (interfaceC1459970nzE == null || (appId2 = interfaceC1459970nzE.getAppId()) == null) {
                                    appId2 = "";
                                }
                                LinkScreenCastType castType = LinkScreenCastType.CAST_TYPE_MINI_APP;
                                Intrinsics.checkNotNullParameter(castType, "castType");
                                if (C1468590oD8.LIZ()) {
                                    C1468370oCm.LIZ(appId2, "live cast switching");
                                    ToastUtil.centerToast("直播间切换中，请勿手动开启投屏");
                                } else {
                                    AbstractC1468660oDF abstractC1468660oDFLJII = anchorCastContextService.LJII();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("startLiveCast by Strategy:");
                                    sb.append(abstractC1468660oDFLJII);
                                    C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb));
                                    abstractC1468660oDFLJII.LJII(appId2, i, i2, castType, false);
                                    synchronized (C1468590oD8.LIZ) {
                                        C1468590oD8.LIZIZ = new C1468770oDQ(appId2, i, i2);
                                    }
                                }
                                AnchorCastContextService anchorCastContextService2 = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                                InterfaceC1459970nzE interfaceC1459970nzE2 = this.LIZ.i;
                                if (interfaceC1459970nzE2 == null || (appId3 = interfaceC1459970nzE2.getAppId()) == null) {
                                    appId3 = "";
                                }
                                anchorCastContextService2.LJIIJJI(appId3);
                            }
                            return null;
                        }
                        ToastUtil.centerToast("将应用添加到直播后才可操作");
                        InterfaceC1459970nzE interfaceC1459970nzE3 = this.LIZ.i;
                        if (interfaceC1459970nzE3 == null || (appId = interfaceC1459970nzE3.getAppId()) == null) {
                            appId = "";
                        }
                        C1468370oCm.LIZ(appId, "app is not mounted");
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_biz_stop_cast", new AbstractC1468760oDP(this) { // from class: X.0oDC
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String appId;
                        String appId2;
                        String str = "";
                        if (((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).isMounted()) {
                            C268930AZc.LIZJ("OnLiveBizStopCastEventListener", "ON_LIVE_BIZ_STOP_CAST");
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.i;
                            if (interfaceC1459970nzE != null && (appId2 = interfaceC1459970nzE.getAppId()) != null) {
                                str = appId2;
                            }
                            anchorCastContextService.LJIIL(LinkScreenCastType.CAST_TYPE_MINI_APP, str, "user trigger");
                            AnchorCastContextService anchorCastContextService2 = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            anchorCastContextService2.a = null;
                            Disposable disposable = anchorCastContextService2.b;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            return null;
                        }
                        ToastUtil.centerToast("将应用添加到直播后才可操作");
                        InterfaceC1459970nzE interfaceC1459970nzE2 = this.LIZ.i;
                        if (interfaceC1459970nzE2 != null && (appId = interfaceC1459970nzE2.getAppId()) != null) {
                            str = appId;
                        }
                        C1468370oCm.LIZIZ(str, "app is not mounted");
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_biz_error", new AbstractC1468760oDP(this) { // from class: X.0oDD
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        if (((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).isMounted()) {
                            C268930AZc.LIZJ("OnLiveBizErrorEventListener", "ON_LIVE_BIZ_ERROR");
                            AbstractC1468660oDF abstractC1468660oDFLJII = ((AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class)).LJII();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sendLiveCastError by Strategy:");
                            sb.append(abstractC1468660oDFLJII);
                            C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb));
                            abstractC1468660oDFLJII.LJI();
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            anchorCastContextService.a = null;
                            Disposable disposable = anchorCastContextService.b;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                        }
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("is_live_casting", new AbstractC1468760oDP(this) { // from class: X.0oDE
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("is_live_casting", anchorCastContextService.LJII().LIZ());
                        return bundle2;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_cast_button_show", new AbstractC1468760oDP(this) { // from class: X.0oDL
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String appId;
                        if (bundle != null) {
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.i;
                            String str = "";
                            if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                appId = "";
                            }
                            String string = bundle.getString("app_name");
                            if (string != null) {
                                str = string;
                            }
                            anchorCastContextService.LJII().LIZJ(appId, str, bundle.getBoolean("cancel"));
                            return null;
                        }
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_cast_button_click", new AbstractC1468760oDP(this) { // from class: X.0oDG
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String appId;
                        if (bundle != null) {
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.i;
                            String str = "";
                            if (interfaceC1459970nzE == null || (appId = interfaceC1459970nzE.getAppId()) == null) {
                                appId = "";
                            }
                            String string = bundle.getString("app_name");
                            if (string != null) {
                                str = string;
                            }
                            anchorCastContextService.LJII().LIZIZ(appId, str, bundle.getBoolean("cancel"));
                            return null;
                        }
                        return null;
                    }
                });
                ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_cast_dialog_action", new AbstractC1468760oDP(this) { // from class: X.0oDH
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "miniAppContext");
                    }

                    @Override // X.InterfaceC2350361Gsh
                    public final Bundle LIZ(Bundle bundle) {
                        String appId;
                        if (bundle != null) {
                            String string = bundle.getString("app_name");
                            String str = "";
                            if (string == null) {
                                string = "";
                            }
                            String action = bundle.getString("dialog_action", "");
                            bundle.getBoolean("never_ask", false);
                            AnchorCastContextService anchorCastContextService = (AnchorCastContextService) this.LIZ.LIZIZ(AnchorCastContextService.class);
                            InterfaceC1459970nzE interfaceC1459970nzE = this.LIZ.i;
                            if (interfaceC1459970nzE != null && (appId = interfaceC1459970nzE.getAppId()) != null) {
                                str = appId;
                            }
                            Intrinsics.checkNotNull(action);
                            Intrinsics.checkNotNullParameter(action, "action");
                            anchorCastContextService.LJII().LIZLLL(str, string, action);
                            return null;
                        }
                        return null;
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, viewGroup, dataCenter);
                Intrinsics.checkNotNullParameter(context, "context");
                this.q = true;
            }
        };
        this.a = r3;
        r3.LIZ(Lifecycle.Event.ON_CREATE);
        C1473370oKq.LIZIZ(performanceScene).LJIIL(null, "context_initialized");
    }
}

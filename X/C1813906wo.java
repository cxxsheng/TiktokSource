package X;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.multicamera.MultiCameraInfoList;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.model.shelf.OpenPlatformShelfInfoMessage;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config.GroupPurchaseConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.config.RoomChannelConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarMultiCameraBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarOpenPlatformMiniGameBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarPreviewGiftBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarTransformWidgetBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVrModeBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.WatchLaterBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAnchorWelfareBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAudienceWelfareBehavior;
import com.bytedance.android.livesdk.config.LIVE_DYNAMIC_TOOLBAR_LINKMIC_DOUBLE_CHECK;
import com.bytedance.android.livesdk.interactivity.api.IIMService;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.06wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1813906wo implements InterfaceC1808906w0 {
    public final SparseArray<AbstractC1941107cE> a = new SparseArray<>();
    public InterfaceC1808906w0 b;

    @Override // X.InterfaceC1808906w0
    public final AbstractC1941107cE D3(int i) {
        return this.a.get(i);
    }

    @Override // X.InterfaceC1808906w0
    public final void gh(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LJFF(config);
    }

    public static C078V LIZLLL(boolean z) {
        if (z) {
            return C1673506aA.LIZJ();
        }
        C078V c078vLJFF = C1673506aA.LJFF();
        if (c078vLJFF instanceof C078V) {
            return c078vLJFF;
        }
        return null;
    }

    public final void LJFF(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1808906w0 interfaceC1808906w0 = this.b;
        if (interfaceC1808906w0 != null) {
            interfaceC1808906w0.gh(config);
            return;
        }
        int id = ((NewToolbarButtonConstants) config.LIZLLL.getValue()).getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register config id: ");
        sb.append(id);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        this.a.put(id, config);
    }

    public final ToolbarButton LIZJ(C1888507Lc model, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        AbstractC1941107cE abstractC1941107cE = this.a.get(model.LIZ);
        if (abstractC1941107cE != null) {
            return abstractC1941107cE.LJIIJJI(z2, z);
        }
        return null;
    }

    public final C078W LIZ(C1888507Lc model, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.a.get(model.LIZ) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(model);
            sb.append(" can't find Config");
            ALogger.e("NewToolbarLog", StringBuilderCache.release(sb));
            return null;
        }
        ToolbarButton toolbarButtonLIZJ = LIZJ(model, z, z2);
        if (toolbarButtonLIZJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(toolbarButtonLIZJ);
            sb2.append(" can't find ToolbarButton");
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb2));
            return null;
        }
        C078V c078vLIZLLL = LIZLLL(z);
        if (c078vLIZLLL == null) {
            return null;
        }
        return c078vLIZLLL.LJIILIIL(toolbarButtonLIZJ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010f, code lost:
    
        if (r2 == null) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C078W LIZIZ(X.C1888507Lc r7, boolean r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1813906wo.LIZIZ(X.07Lc, boolean, boolean):X.078W");
    }

    public final void LJ(final DataCenter dataCenter, final Context context, InterfaceC1808906w0 interfaceC1808906w0) {
        List<Object> listJ3;
        AbstractC1941107cE abstractC1941107cE;
        C1755906nS c1755906nSLIZJ;
        C1764806ot c1764806otLIZJ;
        C18460074t c18460074tLJFF;
        C18461074u c18461074uLIZIZ;
        C1764906ou c1764906ouLIZLLL;
        C1810606wH c1810606wHLIZ;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = interfaceC1808906w0;
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.07LV
            public final Context LJFF;
            public final DataCenter LJI;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return NewToolbarButtonConstants.MiniApp.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton;
                ToolbarButton toolbarButton2 = ToolbarButton.OPEN_PLATFORM_MINI_APP;
                if (C1654106Sy.LIZ.getValue().booleanValue()) {
                    toolbarButton = ToolbarButton.OPEN_PLATFORM_MINI_APP_MORE;
                } else {
                    toolbarButton = null;
                }
                return new C1940907cC(toolbarButton2, null, toolbarButton2, toolbarButton);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                RoomContext roomContextLIZLLL;
                InterfaceC1162204Zt<Room> room;
                Room value;
                List<C0C2R> roomStamps;
                C0C2R c0c2r;
                IOpenPlatformAudienceService iOpenPlatformAudienceService;
                super(null, null, 6);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = context;
                this.LJI = dataCenter;
                ALogger.i("OpenPlatformLog_MiniAppConfig", "init");
                C07LX.LIZ.put(3, new C07LY() { // from class: X.07LW
                    @Override // X.C07LY
                    public final boolean LIZ(C1888507Lc model) {
                        Object objCreateFailure;
                        Intrinsics.checkNotNullParameter(model, "model");
                        try {
                            objCreateFailure = (OpenPlatformShelfInfoMessage) GsonHelper.get().fromJson(model.LIZLLL, OpenPlatformShelfInfoMessage.class);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.to.dy.con1.min81", "films", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        OpenPlatformShelfInfoMessage openPlatformShelfInfoMessage = (OpenPlatformShelfInfoMessage) objCreateFailure;
                        if (openPlatformShelfInfoMessage != null && openPlatformShelfInfoMessage.a != null) {
                            return false;
                        }
                        return true;
                    }
                });
                if (LiveFlavorUtils.isDouyin && !DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (roomStamps = value.getRoomStamps()) != null && (c0c2r = (C0C2R) CollectionsKt___CollectionsKt.getOrNull(roomStamps, 0)) != null && c0c2r.LJ() == 4) {
                    if ((c0c2r.LIZLLL() == 0 || c0c2r.LIZLLL() == 1) && C06KA.LIZ.getValue().LIZIZ() == 1 && (iOpenPlatformAudienceService = (IOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)) != null) {
                        iOpenPlatformAudienceService.preloadMiniAppContext(context, dataCenter);
                    }
                }
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (z2) {
                    if (z) {
                        return new C1654006Sx(this.LJFF, this.LJI);
                    }
                    return new C304920BqZ(this.LJFF);
                }
                return new C1470530oGG(this.LJFF);
            }
        });
        LJFF(new C07HO(context, dataCenter));
        LJFF(new AbstractC1941107cE() { // from class: X.077q
            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return NewToolbarButtonConstants.Welfare.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.WELFARE;
                return new C1940907cC(toolbarButton, null, toolbarButton, ToolbarButton.WELFARE_FOLD);
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (z2) {
                    if (!C06TQ.LIZ().booleanValue()) {
                        return null;
                    }
                    return new ToolbarAnchorWelfareBehavior(z);
                }
                if (z || !C06TQ.LIZ().booleanValue()) {
                    return null;
                }
                return new ToolbarAudienceWelfareBehavior();
            }
        });
        LJFF(new C1939207bv(context, dataCenter));
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.07LJ
            public final Context LJFF;
            public final DataCenter LJI;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C18537077s.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.LITTLE_GAME;
                return new C1940907cC(toolbarButton, null, toolbarButton, null);
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJ(C1888507Lc button) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (LiveFlavorUtils.isDouyinOrHuoshan) {
                    return new ToolbarOpenPlatformMiniGameBehavior(this.LJFF, true);
                }
                return null;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJFF(C1888507Lc button) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (!LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite) {
                    return null;
                }
                return new ToolbarOpenPlatformMiniGameBehavior(this.LJFF, false);
            }

            @Override // X.AbstractC1941107cE
            public final void LIZ(ToolbarButton toolbarButton) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
                if (ToolbarButton.LITTLE_GAME == toolbarButton && !DataCenterExtensionsKt.isAnchor(this.LJI, false)) {
                    C1469120oDz.e.getClass();
                    C1469120oDz c1469120oDzLIZ = C1469130oE0.LIZ();
                    if (c1469120oDzLIZ != null && (interfaceC1162204ZtZk1 = c1469120oDzLIZ.Zk1()) != null) {
                        interfaceC1162204ZtZk1.setValue(Boolean.TRUE);
                    }
                }
            }

            @Override // X.AbstractC1941107cE
            public final void LIZIZ(ToolbarButton toolbarButton) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
                if (ToolbarButton.LITTLE_GAME == toolbarButton && !DataCenterExtensionsKt.isAnchor(this.LJI, false)) {
                    C1469120oDz.e.getClass();
                    C1469120oDz c1469120oDzLIZ = C1469130oE0.LIZ();
                    if (c1469120oDzLIZ != null && (interfaceC1162204ZtZk1 = c1469120oDzLIZ.Zk1()) != null) {
                        interfaceC1162204ZtZk1.setValue(Boolean.FALSE);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = context;
                this.LJI = dataCenter;
            }
        });
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.077o
            public final Context LJFF;
            public final DataCenter LJI;

            @Override // X.AbstractC1941107cE
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C18568078x.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1940907cC(ToolbarButton.COMMERCE_LIVE_AD, ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE, ToolbarButton.TRANSFORM_WIDGET, ToolbarButton.TRANSFORM_WIDGET_MORE);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                this.LJFF = context;
                this.LJI = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                IExternalButton iExternalButton;
                LiveMode liveMode;
                Intrinsics.checkNotNullParameter(button, "button");
                if (z2) {
                    DataCenter dataCenter2 = this.LJI;
                    if (dataCenter2 != null) {
                        liveMode = (LiveMode) dataCenter2.get("data_live_mode", (String) LiveMode.VIDEO);
                    } else {
                        liveMode = null;
                    }
                    if (!C277080Aml.LJIIIIZZ(liveMode)) {
                        return null;
                    }
                    return new ToolbarTransformWidgetBehavior(this.LJFF, this.LJI, z);
                }
                if (z) {
                    return null;
                }
                Object obj = button.LJIIJJI.LIZJ;
                if (!(obj instanceof IExternalButton) || (iExternalButton = (IExternalButton) obj) == null) {
                    return null;
                }
                return new C1937807bh(iExternalButton);
            }
        });
        LJFF(new GroupPurchaseConfig(context, dataCenter));
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.077W
            public final Context LJFF;
            public final DataCenter LJI;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return NewToolbarButtonConstants.TicketSale.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1940907cC(ToolbarButton.TICKET_SALE, null, ToolbarButton.TICKET_SALE_ANCHOR, ToolbarButton.TICKET_SALE_ANCHOR_MORE);
            }

            @Override // X.AbstractC1941107cE
            public final C078W LIZLLL(C1888507Lc button) {
                Intrinsics.checkNotNullParameter(button, "button");
                return new C1460080nzP(this.LJFF, true);
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJ(C1888507Lc button) {
                Intrinsics.checkNotNullParameter(button, "button");
                return new C1460080nzP(this.LJFF, false);
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJFF(C1888507Lc button) {
                IEpisodeExtraInfo episodeComponentData;
                List<? extends IVSCameraInfo> cameraInfos;
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI2;
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI3;
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI4;
                Intrinsics.checkNotNullParameter(button, "button");
                IRoom iRoomLJ = C1883907Ji.LJ(this.LJI);
                if (iRoomLJ == null || (episodeComponentData = iRoomLJ.getEpisodeComponentData()) == null || (cameraInfos = episodeComponentData.getCameraInfos()) == null || !(!cameraInfos.isEmpty()) || ((!C1883907Ji.LJ(this.LJI).isPaidRoom() && !C1883907Ji.LIZJ(C1883907Ji.LJ(this.LJI))) || (((interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) != null && !interfaceC1876707GoLJIIJJI.LIZ(this.LJI) && C07NN.LIZLLL(this.LJI).ch()) || (((interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI()) != null && interfaceC1876707GoLJIIJJI2.LJFF(this.LJI)) || (((interfaceC1876707GoLJIIJJI3 = C1756906nc.LJIIJJI()) != null && interfaceC1876707GoLJIIJJI3.LIZ(this.LJI) && C07NN.LIZLLL(this.LJI).mg(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) || ((interfaceC1876707GoLJIIJJI4 = C1756906nc.LJIIJJI()) != null && !interfaceC1876707GoLJIIJJI4.LIZ(this.LJI) && C07NN.LIZLLL(this.LJI).ch())))))) {
                    return ((InterfaceC18559078o) ServiceManager.LJIIJ(InterfaceC18559078o.class)).toolbarBehaviorProvider().LIZ(this.LJFF, this.LJI);
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = context;
                this.LJI = dataCenter;
            }
        });
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.077v
            public final CompositeDisposable LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C18539077u.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final void LJIILL() {
                this.LJFF.clear();
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1940907cC(ToolbarButton.CASH_EXCHANGE, null, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = new CompositeDisposable();
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LJ(dataCenter, C18539077u.LJ, new ToolbarComponentCheckInterface() { // from class: X.05uw
                    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                    public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                            loadButton.invoke();
                            return true;
                        }
                        stopLoadCallback.invoke("ExchangeConfig: User is not logged in");
                        return true;
                    }
                });
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
                Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
                View.OnClickListener behavior = ((InterfaceC18544077z) ((InterfaceC18542077x) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC18542077x.class))).LJJJLZIJ(InterfaceC18544077z.class)).getBehavior();
                if (behavior instanceof C078W) {
                    return (C078W) behavior;
                }
                return null;
            }
        });
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.06ov
            public final CompositeDisposable LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1765406oz.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final void LJIILL() {
                this.LJFF.clear();
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1940907cC(ToolbarButton.COUPON_EXCHANGE, null, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = new CompositeDisposable();
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LJ(dataCenter, C1765406oz.LJ, new ToolbarComponentCheckInterface() { // from class: X.05wV
                    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                    public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                            loadButton.invoke();
                            return true;
                        }
                        stopLoadCallback.invoke("no login");
                        return true;
                    }
                });
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                return new C1675606aV();
            }
        });
        LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.077w
            @Override // X.AbstractC1941107cE
            public final void LJIILL() {
            }

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return NewToolbarButtonConstants.ToolbarTreasureBox.INSTANCE;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1940907cC(ToolbarButton.TREASURE_BOX, null, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LJ(dataCenter, NewToolbarButtonConstants.ToolbarTreasureBox.INSTANCE, new ToolbarComponentCheckInterface() { // from class: X.05ux
                    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                    public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
                            loadButton.invoke();
                            return true;
                        }
                        stopLoadCallback.invoke("TreasureBoxConfig: User is not logged in");
                        return true;
                    }
                });
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
                Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
                View.OnClickListener behavior = ((AnonymousClass0780) ((InterfaceC18542077x) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC18542077x.class))).LJJJLZIJ(AnonymousClass0780.class)).getBehavior();
                if (behavior instanceof C078W) {
                    return (C078W) behavior;
                }
                return null;
            }
        });
        if (ToolbarDynamicConfig.isRoomChannelDynamic()) {
            LJFF(new RoomChannelConfig(context, dataCenter));
        }
        LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06wq
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1814306ws.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.VS_MESSAGE_BOARD;
                return new C1940907cC(toolbarButton, toolbarButton, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                InterfaceC1613306Dg interfaceC1613306DgLJIILIIL = C1756906nc.LJIILIIL();
                if (interfaceC1613306DgLJIILIIL != null && interfaceC1613306DgLJIILIIL.canShowMsgBoard(this.LJFF)) {
                    return new ToolbarVSMsgBoardBehavior(z, this.LJFF);
                }
                return null;
            }
        });
        VSScopeUtil vSScopeUtil = VSScopeUtil.INSTANCE;
        InterfaceC1754606nF interfaceC1754606nF = (InterfaceC1754606nF) vSScopeUtil.provideService(InterfaceC1754606nF.class);
        if (interfaceC1754606nF != null && (c1810606wHLIZ = interfaceC1754606nF.LIZ(dataCenter)) != null) {
            LJFF(c1810606wHLIZ);
        }
        InterfaceC1608806Bn interfaceC1608806BnLJIILLIIL = C1756906nc.LJIILLIIL();
        if (interfaceC1608806BnLJIILLIIL != null && (c1764906ouLIZLLL = interfaceC1608806BnLJIILLIIL.LIZLLL(context, dataCenter)) != null) {
            LJFF(c1764906ouLIZLLL);
        }
        C06E2 c06e2LJIIZILJ = C1756906nc.LJIIZILJ();
        if (c06e2LJIIZILJ != null && (c18461074uLIZIZ = c06e2LJIIZILJ.LIZIZ(dataCenter)) != null) {
            LJFF(c18461074uLIZIZ);
        }
        LJFF(new C1765606p1(context, dataCenter));
        C06E2 c06e2LJIIZILJ2 = C1756906nc.LJIIZILJ();
        if (c06e2LJIIZILJ2 != null && (c18460074tLJFF = c06e2LJIIZILJ2.LJFF(dataCenter)) != null) {
            LJFF(c18460074tLJFF);
        }
        InterfaceC1754606nF interfaceC1754606nF2 = (InterfaceC1754606nF) vSScopeUtil.provideService(InterfaceC1754606nF.class);
        if (interfaceC1754606nF2 != null && (c1764806otLIZJ = interfaceC1754606nF2.LIZJ(dataCenter)) != null) {
            LJFF(c1764806otLIZJ);
        }
        if (ToolbarDynamicConfig.isV1Open()) {
            LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.06wp
                public final Context LJFF;
                public final DataCenter LJI;

                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return C18560078p.LJ;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    ToolbarButton toolbarButton = ToolbarButton.MORE;
                    return new C1940907cC(toolbarButton, null, toolbarButton, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 7);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    this.LJFF = context;
                    this.LJI = dataCenter;
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    if (DataCenterExtensionsKt.isPortrait(this.LJI, false)) {
                        return new C1862007Ax(this.LJFF, this.LJI);
                    }
                    return null;
                }
            });
            LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06wm
                public final DataCenter LJFF;

                @Override // X.AbstractC1941107cE
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return NewToolbarButtonConstants.ToolbarVR.LJ;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    return new C1940907cC(ToolbarButton.VR_MODE, null, null, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 7);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    this.LJFF = dataCenter;
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    if (VrUtils.LIZJ(this.LJFF) && VrUtils.LJIL(this.LJFF)) {
                        return new ToolbarVrModeBehavior(this.LJFF);
                    }
                    return null;
                }
            });
            LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06wK
                public final DataCenter LJFF;

                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return NewToolbarButtonConstants.ToolbarMultiCamera.INSTANCE;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    ToolbarButton toolbarButton = ToolbarButton.MULTI_CAMERA;
                    return new C1940907cC(toolbarButton, toolbarButton, null, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 7);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    this.LJFF = dataCenter;
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    if (z2) {
                        return null;
                    }
                    return new ToolbarMultiCameraBehavior(this.LJFF);
                }

                @Override // X.AbstractC1941107cE
                public final boolean LIZJ(C1888507Lc button, boolean z, boolean z2) {
                    int iIntValue;
                    Integer bizType;
                    Intrinsics.checkNotNullParameter(button, "button");
                    MultiCameraInfoList multiCameraInfoList = (MultiCameraInfoList) GsonProtectorUtils.fromJson(GsonHelper.get(), button.LIZLLL, MultiCameraInfoList.class);
                    if (multiCameraInfoList != null && (bizType = multiCameraInfoList.getBizType()) != null) {
                        iIntValue = bizType.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (!z2 && C06CA.LIZ.getValue().booleanValue()) {
                        if (iIntValue == 1) {
                            if (new SettingKey<Boolean>() { // from class: X.06wM
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue().booleanValue()) {
                                return true;
                            }
                        } else if (iIntValue == 0 && new SettingKey<Boolean>() { // from class: X.06wL
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            return true;
                        }
                    }
                    return false;
                }
            });
            LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06wv
                @Override // X.AbstractC1941107cE
                public final boolean LJIILJJIL() {
                    return true;
                }

                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return C1861907Aw.LJ;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    ToolbarButton toolbarButton = ToolbarButton.LIVE_IM_ENTRANCE;
                    return new C1940907cC(toolbarButton, ToolbarButton.LIVE_IM_ENTRANCE_MORE, toolbarButton, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 7);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Object obj;
                    Intrinsics.checkNotNullParameter(button, "button");
                    C1888607Ld c1888607Ld = button.LJIIJJI;
                    if (c1888607Ld == null || (obj = c1888607Ld.LIZJ) == null || !(obj instanceof BitmapDrawable)) {
                        return null;
                    }
                    if (z && !z2 && ToolbarDynamicConfig.useNewLoad(z2)) {
                        IIMService iIMService = (IIMService) ServiceManager.getService(IIMService.class);
                        if (iIMService == null) {
                            return null;
                        }
                        return iIMService.getImBehaviorInMore((BitmapDrawable) obj);
                    }
                    IIMService iIMService2 = (IIMService) ServiceManager.getService(IIMService.class);
                    if (iIMService2 == null) {
                        return null;
                    }
                    return iIMService2.getImBehavior((BitmapDrawable) obj);
                }
            });
        }
        if (C669060Q6b.LIZ.getValue().booleanValue()) {
            LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06wu
                public static final /* synthetic */ int LJFF = 0;

                @Override // X.AbstractC1941107cE
                public final boolean LJIILJJIL() {
                    return true;
                }

                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return C1861807Av.LJ;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    ToolbarButton toolbarButton = ToolbarButton.SHARE;
                    return new C1940907cC(toolbarButton, toolbarButton, null, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 7);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    Object obj = button.LJIIJJI.LIZJ;
                    if (obj instanceof C078W) {
                        return (C078W) obj;
                    }
                    return null;
                }
            });
        }
        if (ToolbarDynamicConfig.isLinkmicOpen()) {
            LiveMode liveMode = DataCenterExtensionsKt.getLiveMode(dataCenter);
            if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.THIRD_PARTY) {
                if (liveMode == LiveMode.AUDIO) {
                    LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.078g
                        @Override // X.AbstractC1941107cE
                        public final NewToolbarButtonConstants LJIIJ() {
                            return C18553078i.LJ;
                        }

                        @Override // X.AbstractC1941107cE
                        public final C1940907cC LJIIIZ() {
                            ToolbarButton toolbarButton;
                            if (LinkPanelUtilKt.LIZJ() != 0 && LinkPanelUtilKt.LIZLLL() != 29) {
                                toolbarButton = null;
                            } else {
                                toolbarButton = ToolbarButton.INTERACTION_MORE;
                            }
                            return new C1940907cC(ToolbarButton.INTERACTION_AUDIENCE, toolbarButton, null, null);
                        }

                        @Override // X.AbstractC1941107cE
                        public final boolean LJIIL() {
                            if (LIVE_DYNAMIC_TOOLBAR_LINKMIC_DOUBLE_CHECK.INSTANCE.getValue().booleanValue()) {
                                return false;
                            }
                            return super.LJIIL();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null, null, 6);
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            Lazy lazy = ToolbarComponentCheckManager.LIZ;
                            ToolbarComponentCheckManager.LJ(dataCenter, C18553078i.LJ, new ToolbarComponentCheckInterface() { // from class: X.06s0
                                @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                                public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                                    Intrinsics.checkNotNullParameter(model, "model");
                                    Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                                    Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                                    if (C310600Bzj.LIZ()) {
                                        stopLoadCallback.invoke("stop By rtChorus");
                                        return true;
                                    }
                                    loadButton.invoke();
                                    return true;
                                }
                            });
                        }

                        @Override // X.AbstractC1941107cE
                        public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                            Intrinsics.checkNotNullParameter(button, "button");
                            if (!z2) {
                                return ((C18555078k) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkToolbarService()).LIZ;
                            }
                            return null;
                        }
                    });
                }
            } else {
                LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.078h
                    public final DataCenter LJFF;

                    @Override // X.AbstractC1941107cE
                    public final NewToolbarButtonConstants LJIIJ() {
                        return C18553078i.LJ;
                    }

                    @Override // X.AbstractC1941107cE
                    public final C1940907cC LJIIIZ() {
                        return new C1940907cC(ToolbarButton.INTERACTION, ToolbarButton.INTERACTION_MORE, null, null);
                    }

                    @Override // X.AbstractC1941107cE
                    public final boolean LJIIL() {
                        if (LIVE_DYNAMIC_TOOLBAR_LINKMIC_DOUBLE_CHECK.INSTANCE.getValue().booleanValue()) {
                            return false;
                        }
                        return super.LJIIL();
                    }

                    @Override // X.AbstractC1941107cE
                    public final void LJIILIIL(boolean z) {
                        this.LJFF.lambda$put$1("data_more_dialog_is_show_interact_more", Boolean.valueOf(z));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, null, 6);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        this.LJFF = dataCenter;
                    }

                    @Override // X.AbstractC1941107cE
                    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(button, "button");
                        if (ToolbarDynamicConfig.useNewLoad(z2)) {
                            if (z2) {
                                return null;
                            }
                            if (z) {
                                return ((C18555078k) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkToolbarService()).LIZIZ;
                            }
                            return ((C18555078k) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkToolbarService()).LIZIZ;
                        }
                        if (z2) {
                            return null;
                        }
                        return ((C18555078k) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkToolbarService()).LIZIZ;
                    }
                });
            }
        }
        InterfaceC1754706nG interfaceC1754706nGLJIILJJIL = C1756906nc.LJIILJJIL();
        C1765806p3 c1765806p3LIZ = null;
        if (interfaceC1754706nGLJIILJJIL != null && (c1755906nSLIZJ = interfaceC1754706nGLJIILJJIL.LIZJ()) != null) {
            c1765806p3LIZ = c1755906nSLIZJ.LIZ(dataCenter);
        }
        if ((c1765806p3LIZ instanceof AbstractC1941107cE) && c1765806p3LIZ != null) {
            LJFF(c1765806p3LIZ);
        }
        LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06ow
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1765206ox.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1940907cC(null, ToolbarButton.UNION_LIVE, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 6);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (!DataCenterExtensionsKt.isPortrait(this.LJFF, true)) {
                    return null;
                }
                return new C06PJ();
            }
        });
        Boolean bool = (Boolean) dataCenter.get("data_current_is_preview", (String) Boolean.FALSE);
        if (bool != null && bool.booleanValue()) {
            LJFF(new AbstractC1941107cE(dataCenter) { // from class: X.06ww
                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return C1814806wx.LJ;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    return new C1940907cC(ToolbarButton.GIFT, null, null, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 6);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    return new ToolbarPreviewGiftBehavior();
                }
            });
        } else {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1814206wr interfaceC1814206wr = (InterfaceC1814206wr) C1486650ogG.LIZ(C15979067i.LIZ(), InterfaceC1814206wr.class);
            if (interfaceC1814206wr != null && (listJ3 = interfaceC1814206wr.J3()) != null) {
                for (Object obj : listJ3) {
                    if ((obj instanceof AbstractC1941107cE) && (abstractC1941107cE = (AbstractC1941107cE) obj) != null) {
                        LJFF(abstractC1941107cE);
                    }
                }
            }
        }
        if (C07NA.LIZ.getValue().LIZ()) {
            LJFF(new AbstractC1941107cE(context, dataCenter) { // from class: X.06yk
                public final DataCenter LJFF;
                public final Context LJI;

                @Override // X.AbstractC1941107cE
                public final NewToolbarButtonConstants LJIIJ() {
                    return C1826006yl.LJ;
                }

                @Override // X.AbstractC1941107cE
                public final C1940907cC LJIIIZ() {
                    ToolbarButton toolbarButton = ToolbarButton.WATCH_LATER;
                    return new C1940907cC(toolbarButton, toolbarButton, null, null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, null, 7);
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LJFF = dataCenter;
                    this.LJI = context;
                }

                @Override // X.AbstractC1941107cE
                public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(button, "button");
                    return new WatchLaterBehavior(button, this.LJFF, this.LJI);
                }
            });
        }
    }
}

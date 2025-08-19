package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data;

import X.AbstractC1792006tH;
import X.C04TP;
import X.C06RT;
import X.C06RW;
import X.C078V;
import X.C1551105vW;
import X.C1646630sqI;
import X.C1673506aA;
import X.C1711806gL;
import X.C1789106so;
import X.C1791206t9;
import X.C1791306tA;
import X.C1791406tB;
import X.C1791806tF;
import X.C1792306tK;
import X.C1792406tL;
import X.C1792506tM;
import X.C1806206vZ;
import X.C1808806vz;
import X.C1817106xK;
import X.InterfaceC1754606nF;
import X.InterfaceC1772306q6;
import X.InterfaceC1791606tD;
import X.InterfaceC1792106tI;
import X.InterfaceC1792206tJ;
import X.InterfaceC1792606tN;
import X.InterfaceC18579079i;
import Y.ACListenerS17S0200000_3;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcastgame.api.IGameManagerService$OpenPlatformAppState;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostMarketing;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.castscreen.api.CastScreenDependence;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.views.bytecast.ToolbarGameCastBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ext.ExtShareEnhancePanel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.AddWidgetLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.AdminRecordUpdateLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.AssembledSettingLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.OpenInteractGameLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.PadAndPcPlayLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.PlayQualityOptLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.SwitchAccountLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader.TempAreaDynamicLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarShakeMatchBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.helper.ManageRoomButtonHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_NEW_MORE_PANEL;
import com.bytedance.android.livesdk.config.LIVE_MINOR_REFUND_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_PLUGIN_GUARD;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vipim.VipIMManager;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.im.IMIndustryServiceInfo;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class AudienceMoreDialogDataManagerImpl implements InterfaceC18579079i {
    public final DataCenter LIZ;
    public final Context LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public C1792506tM LJFF;
    public final C1791306tA<InterfaceC1792606tN, C1806206vZ> LJI;
    public Function1<? super String, Unit> LJII;

    public void LIZLLL() {
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA = this.LJI;
        InterfaceC1792206tJ<C1806206vZ> interfaceC1792206tJ = new InterfaceC1792206tJ<C1806206vZ>() { // from class: X.06v3
            @Override // X.InterfaceC1792206tJ
            public final void LIZ(List<C1806206vZ> list) {
                InterfaceC1806606vd interfaceC1806606vd;
                Intrinsics.checkNotNullParameter(list, "list");
                AudienceMoreDialogDataManagerImpl audienceMoreDialogDataManagerImpl = this.LIZ;
                Unit unit = null;
                if (!audienceMoreDialogDataManagerImpl.LIZLLL && C18581079k.LIZIZ() && (interfaceC1806606vd = (InterfaceC1806606vd) MorePanelDynamicControllerViewModel.w.getInstance(audienceMoreDialogDataManagerImpl.LIZ)) != null && interfaceC1806606vd.yI()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (C1806206vZ c1806206vZ : list) {
                        if (c1806206vZ.j == 1) {
                            arrayList2.add(c1806206vZ);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        C1806206vZ c1806206vZ2 = (C1806206vZ) it.next();
                        ((ArrayList) list).remove(c1806206vZ2);
                        if (C1789106so.LIZ()) {
                            c1806206vZ2.j = 2;
                        }
                        arrayList.add(c1806206vZ2);
                    }
                    AudienceMoreDialogDataManagerImpl audienceMoreDialogDataManagerImpl2 = this.LIZ;
                    audienceMoreDialogDataManagerImpl2.getClass();
                    try {
                        InterfaceC1806606vd interfaceC1806606vd2 = (InterfaceC1806606vd) MorePanelDynamicControllerViewModel.w.getInstance(audienceMoreDialogDataManagerImpl2.LIZ);
                        if (interfaceC1806606vd2 != null) {
                            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.IDynamicComponentBase>");
                            interfaceC1806606vd2.Bl0(TypeIntrinsics.asMutableList(list));
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.to.dat.aud76", "dysorli", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    Iterator it2 = CollectionsKt___CollectionsKt.reversed(arrayList).iterator();
                    while (it2.hasNext()) {
                        ((ArrayList) list).add(0, it2.next());
                    }
                    return;
                }
                ArrayList arrayList3 = new ArrayList(list);
                this.LIZ.getClass();
                ArrayList arrayList4 = (ArrayList) list;
                arrayList4.clear();
                LinkedList linkedList = new LinkedList(arrayList3);
                for (ToolbarButton toolbarButton : C077D.a.LIZ()) {
                    Iterator it3 = linkedList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            C1806206vZ c1806206vZ3 = (C1806206vZ) next;
                            if (c1806206vZ3 != null && c1806206vZ3.LIZ() == toolbarButton) {
                                if (next != null) {
                                    linkedList.remove(next);
                                    arrayList4.add(next);
                                }
                            }
                        }
                    }
                }
                if (C1789106so.LIZ()) {
                    for (C1806206vZ c1806206vZ4 : CollectionsKt___CollectionsKt.reversed(linkedList)) {
                        if (c1806206vZ4.j == 1) {
                            Intrinsics.checkNotNull(c1806206vZ4);
                            arrayList4.add(0, c1806206vZ4);
                        } else {
                            Intrinsics.checkNotNull(c1806206vZ4);
                            arrayList4.add(c1806206vZ4);
                        }
                    }
                    for (C1806206vZ c1806206vZ5 : list) {
                        if (c1806206vZ5.j == 1) {
                            c1806206vZ5.j = 2;
                        }
                    }
                    return;
                }
                Iterator it4 = linkedList.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    Intrinsics.checkNotNull(next2);
                    arrayList4.add(next2);
                }
            }
        };
        c1791306tA.getClass();
        c1791306tA.LIZLLL = interfaceC1792206tJ;
    }

    @Override // X.InterfaceC18579079i
    public final void LIZ() {
        this.LIZJ.clear();
        Iterator it = this.LJI.LIZ.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1791606tD) it.next()).onUnLoad();
        }
    }

    public final C078V LIZIZ() {
        if (this.LJ) {
            C06RT c06rtLIZJ = C1673506aA.LIZJ();
            Intrinsics.checkNotNull(c06rtLIZJ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
            return c06rtLIZJ;
        }
        C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        Intrinsics.checkNotNull(c06rtLIZLLL, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        return c06rtLIZLLL;
    }

    @Override // X.InterfaceC18579079i
    public final void onDialogShow() {
        Iterator it = this.LJI.LIZ.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1791606tD) it.next()).LIZLLL();
        }
    }

    @Override // X.InterfaceC18579079i
    public final List<C1806206vZ> getData() {
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA = this.LJI;
        c1791306tA.getClass();
        ArrayList arrayList = new ArrayList();
        AbstractC1792006tH abstractC1792006tH = c1791306tA.LIZ;
        abstractC1792006tH.getClass();
        Iterator it = abstractC1792006tH.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1791606tD interfaceC1791606tD = (InterfaceC1791606tD) it.next();
            List listLJ = interfaceC1791606tD.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Loader ");
            sb.append(interfaceC1791606tD.debugName());
            sb.append(" load data:");
            C1791406tB.LIZ(StringBuilderCache.release(sb), listLJ);
            arrayList.addAll(listLJ);
        }
        if (LIVE_ANCHOR_NEW_MORE_PANEL.INSTANCE.getValue().booleanValue()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList);
            arrayList.clear();
            arrayList.addAll(linkedHashSet);
        }
        c1791306tA.LIZIZ.LIZ(arrayList);
        C1791806tF<T, R> c1791806tF = c1791306tA.LJ;
        c1791806tF.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC1792606tN interfaceC1792606tN = (InterfaceC1792606tN) it2.next();
            InterfaceC1792106tI<R> interfaceC1792106tI = c1791806tF.LIZ;
            if (interfaceC1792106tI != 0) {
                Intrinsics.checkNotNull(interfaceC1792606tN, "null cannot be cast to non-null type kotlin.Any");
                C1806206vZ c1806206vZLIZ = interfaceC1792106tI.LIZ(interfaceC1792606tN);
                if (c1806206vZLIZ != null) {
                    arrayList2.add(c1806206vZLIZ);
                }
            }
        }
        c1791306tA.LIZJ.LIZ(arrayList2);
        InterfaceC1792206tJ<R> interfaceC1792206tJ = c1791306tA.LIZLLL;
        if (interfaceC1792206tJ != 0) {
            interfaceC1792206tJ.LIZ(arrayList2);
        }
        C1791406tB.LIZ("Final Data:", arrayList2);
        return arrayList2;
    }

    public void LIZJ() {
        InterfaceC1754606nF interfaceC1754606nF;
        C1711806gL c1711806gLLIZIZ;
        final C1792506tM c1792506tM = this.LJFF;
        if (c1792506tM == null) {
            return;
        }
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tr
            public static final /* synthetic */ int i = 0;
            public ArrayList<ToolbarButton> h;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                this.h = new ArrayList<>();
                C1713006gX.LIZLLL().LJFF().LJFF(this.b, this.h);
                C1713006gX.LIZLLL().LJFF().LIZJ();
                if (this.h.contains(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE)) {
                    this.b.lambda$put$1("data_dou_plus_share_entry_enable", Boolean.FALSE);
                }
                if (C669060Q6b.LIZ.getValue().booleanValue()) {
                    ArrayList<ToolbarButton> arrayList = this.h;
                    ToolbarButton toolbarButton = ToolbarButton.SHARE;
                    if (!arrayList.contains(toolbarButton)) {
                        this.h.add(toolbarButton);
                    }
                }
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                boolean zLJIL;
                ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
                boolean zBooleanValue;
                RoomContext roomContextLIZLLL;
                InterfaceC1162204Zt<Room> room;
                Room value;
                DataCenter dataCenter;
                ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
                ArrayList arrayList = new ArrayList();
                Iterator<ToolbarButton> it = this.h.iterator();
                while (it.hasNext()) {
                    ToolbarButton next = it.next();
                    if (next == ToolbarButton.AUDIENCE_RESOLUTION) {
                        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                        if (currentClient == null || (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) == null || !iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
                            zLJIL = AudienceVideoResolutionManager.LJIL();
                            zBooleanValue = true ^ zLJIL;
                        }
                    } else {
                        ToolbarButton toolbarButton = ToolbarButton.PLAY_SETTING;
                        if (next != toolbarButton || C07NN.LIZLLL(this.b).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                            if (next == ToolbarButton.TASK_CENTER) {
                                zLJIL = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin();
                                zBooleanValue = true ^ zLJIL;
                            } else if (next == ToolbarButton.REN_QI_BAO) {
                                Object obj = this.b.get("data_ren_qi_bao_button_dismiss", (String) Boolean.FALSE);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                zBooleanValue = ((Boolean) obj).booleanValue();
                            } else if (next == ToolbarButton.SHARE) {
                                if (this.e || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (!C1808306vu.LIZLLL(value) && !value.isMergeVSRoom())) {
                                    if (Intrinsics.areEqual(C669060Q6b.LIZ.getValue(), Boolean.FALSE) || (!C1789106so.LIZIZ() && !C1817206xL.LIZ(this.b))) {
                                        arrayList.add(next);
                                    }
                                }
                            } else {
                                ToolbarButton toolbarButton2 = ToolbarButton.RECORD;
                                if (next == toolbarButton2 || next == ToolbarButton.RECORD_COMBINE) {
                                    ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                                    if (currentClient2 == null || (iLivePlayerExtraRenderControllerExtraRenderController2 = currentClient2.extraRenderController()) == null || !iLivePlayerExtraRenderControllerExtraRenderController2.LJIJJ()) {
                                        if (next == toolbarButton2 && (dataCenter = this.b) != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
                                            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                                            if (!LiveRoomPermission.Companion.LIZJ()) {
                                            }
                                        }
                                    }
                                }
                                if (next != toolbarButton || !C18561078q.LIZ(this.b)) {
                                    if (next == ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE) {
                                        IService service = ServiceManager.getService(ILiveDouPlusService.class);
                                        Intrinsics.checkNotNull(service);
                                        if (!((ILiveDouPlusService) service).shouldBlockEcpLiveEntry() || !((Boolean) this.b.get("is_type_up_cart", (String) Boolean.FALSE)).booleanValue()) {
                                        }
                                    }
                                    arrayList.add(next);
                                }
                            }
                        }
                    }
                    if (!zBooleanValue) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                this.h = new ArrayList<>();
            }
        });
        this.LJI.LIZ(new C1817106xK(c1792506tM));
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA = this.LJI;
        final Context context = this.LIZIZ;
        c1791306tA.LIZ(new C06RW(context, c1792506tM) { // from class: X.06QX
            public final Context h;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final boolean LIZIZ() {
                if (C06QY.LIZ.getValue().booleanValue() && !this.d) {
                    return true;
                }
                return false;
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                this.b.observe("DATA_AUDIENCE_COMMERCE_MORE_SHOW", this);
                this.b.observe("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", this);
                C1673506aA.LIZJ().LIZJ(new C1645506Pq(this.h), ToolbarButton.COMMERCE_MORE);
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                ArrayList arrayList = new ArrayList();
                DataCenter dataCenter = this.b;
                Boolean bool = Boolean.FALSE;
                if (((Boolean) dataCenter.get("DATA_AUDIENCE_COMMERCE_MORE_SHOW", (String) bool)).booleanValue()) {
                    arrayList.add(ToolbarButton.COMMERCE_MORE);
                }
                if (((Boolean) this.b.get("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", (String) bool)).booleanValue()) {
                    arrayList.add(ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE);
                }
                return arrayList;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                Intrinsics.checkNotNullParameter(context, "context");
                this.h = context;
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06RV
            public C06RM h;
            public C06RJ i;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onUnLoad() {
                super.onUnLoad();
                this.b.removeObserver(this);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                if (UserSetting.LIZ()) {
                    this.b.observe("data_user_in_room", this);
                }
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                Intrinsics.checkNotNull(c06rtLIZJ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarFoldManager");
                C06RM c06rm = new C06RM();
                c06rtLIZJ.LJJIJIIJIL(c06rm);
                this.h = c06rm;
                C06RJ c06rj = new C06RJ();
                c06rtLIZJ.LJJIJIIJIL(c06rj);
                this.i = c06rj;
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                Collection arrayList;
                HashSet hashSet = new HashSet();
                IUser iUser = (IUser) this.b.get("data_user_in_room", (String) null);
                if (!this.d && iUser != null && iUser.getUserAttr() != null) {
                    if (iUser.getUserAttr().isAdmin()) {
                        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                        arrayList = LiveRoomPermission.Companion.LIZIZ(-1, iUser.getUserAttr().adminPrivileges);
                    } else {
                        arrayList = new ArrayList();
                    }
                    C1783506ru.d.getClass();
                    if (C1783606rv.LIZ()) {
                        ManageRoomButtonHelper manageRoomButtonHelper = ManageRoomButtonHelper.LIZ;
                        boolean zIsAdmin = iUser.getUserAttr().isAdmin();
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList(arrayList);
                        Room room = this.g;
                        manageRoomButtonHelper.getClass();
                        ManageRoomButtonHelper.LJ(zIsAdmin, hashSet, mutableList, room);
                        C06RM c06rm = this.h;
                        if (c06rm != null && c06rm.LIZLLL()) {
                            hashSet.add(ToolbarButton.PROMPT);
                        }
                        C06RJ c06rj = this.i;
                        if (c06rj != null && c06rj.LIZLLL()) {
                            hashSet.add(ToolbarButton.WISH_LIST);
                        }
                    } else {
                        if (iUser.getUserAttr().isAdmin()) {
                            hashSet.add(ToolbarButton.MANAGE);
                        }
                        List<Integer> list = iUser.getUserAttr().adminPrivileges;
                        if (list != null && list.contains(2)) {
                            hashSet.add(ToolbarButton.PROMPT);
                        }
                    }
                }
                return CollectionsKt___CollectionsKt.toList(hashSet);
            }

            @Override // X.C06RW, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((KVData) obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }

            @Override // X.C06RW
            /* renamed from: LIZ */
            public final void onChanged(KVData kVData) {
                String key;
                List<LiveRoomPermission> listEmptyList;
                InterfaceC1162204Zt<List<LiveRoomPermission>> interfaceC1162204ZtZk1;
                InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyQm1;
                C1783506ru value = null;
                if (kVData != null) {
                    key = kVData.getKey();
                } else {
                    key = null;
                }
                if (!Intrinsics.areEqual("data_user_in_room", key)) {
                    return;
                }
                IUser iUser = (IUser) kVData.getData();
                if (!this.d && iUser != null && iUser.getUserAttr() != null) {
                    if (iUser.getUserAttr().isAdmin()) {
                        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                        listEmptyList = LiveRoomPermission.Companion.LIZIZ(-1, iUser.getUserAttr().adminPrivileges);
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C04YG c04yg = RoomContext.R9;
                    DataCenter dataCenter = this.b;
                    c04yg.getClass();
                    RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                    if (roomContextLIZ != null && (interfaceC1162704ZyQm1 = roomContextLIZ.qm1()) != null) {
                        value = interfaceC1162704ZyQm1.getValue();
                    }
                    C1783506ru.d.getClass();
                    if (C1783606rv.LIZ() && value != null && (interfaceC1162204ZtZk1 = value.Zk1()) != null) {
                        interfaceC1162204ZtZk1.setValue(listEmptyList);
                    }
                }
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06RY
            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                ToolbarButton toolbarButton;
                HashSet hashSet = new HashSet();
                Boolean bool = (Boolean) this.b.get("data_hide_screen", (String) Boolean.FALSE);
                if (bool != null && bool.booleanValue()) {
                    toolbarButton = ToolbarButton.CLEAR_SCREEN_OPTIMIZE_ON;
                } else {
                    toolbarButton = ToolbarButton.CLEAR_SCREEN_OPTIMIZE_OFF;
                }
                hashSet.add(toolbarButton);
                return CollectionsKt___CollectionsKt.toList(hashSet);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        this.LJI.LIZ(new TempAreaDynamicLoader(c1792506tM, LIZIZ(), this.LIZIZ, new ALambdaS887S0100000_3(this, 615)));
        this.LJI.LIZ(new C1808806vz(c1792506tM, this.LIZIZ, new ALambdaS887S0100000_3(this, 616)));
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06Ra
            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                Room room;
                User owner;
                HashSet hashSet = new HashSet();
                if (this.e && LiveMode.OFFICIAL_ACTIVITY != this.c && (room = this.g) != null && (owner = room.getOwner()) != null && !owner.isFollowing()) {
                    hashSet.add(ToolbarButton.DISLIKE);
                }
                return CollectionsKt___CollectionsKt.toList(hashSet);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tQ
            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                C1673706aC c1673706aC = ExtendedToolbarButton.g;
                ToolbarButton toolbarButton = ToolbarButton.VIP_IM;
                c1673706aC.getClass();
                C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                C1806206vZ c1806206vZ = new C1806206vZ(c1673606aBLIZ);
                c1806206vZ.c = c1673606aBLIZ.i.getDrawableFolded();
                String strLJI = c1673606aBLIZ.LJI();
                Intrinsics.checkNotNullExpressionValue(strLJI, "showContent(...)");
                c1806206vZ.LJI(strLJI);
                Lazy<VipIMManager> lazy = VipIMManager.LJFF;
                String str = C1783106rq.LIZ().LIZIZ;
                if (!TextUtils.isEmpty(str)) {
                    c1806206vZ.LJI(str);
                }
                return CollectionsKt__CollectionsKt.arrayListOf(c1806206vZ);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tP
            public boolean h;
            public IMIndustryServiceInfo i;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                IMIndustryServiceInfo iMIndustryServiceInfo = DataCenterExtensionsKt.room(this.a.LIZ).imIndustryServiceInfo;
                boolean z = false;
                if (iMIndustryServiceInfo != null && iMIndustryServiceInfo.isEntranceOpen) {
                    z = true;
                }
                this.h = z;
                this.i = DataCenterExtensionsKt.room(this.a.LIZ).imIndustryServiceInfo;
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                IMIndustryServiceInfo iMIndustryServiceInfo;
                ImageModel imageModel;
                List<String> urls;
                HashSet hashSet = new HashSet();
                if (this.h && (iMIndustryServiceInfo = this.i) != null && (imageModel = iMIndustryServiceInfo.icon) != null && (urls = imageModel.getUrls()) != null) {
                    ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.LIVE_IM_ENTRANCE_MORE.extended();
                    Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                    C1806206vZ c1806206vZ = new C1806206vZ(extendedToolbarButtonExtended);
                    c1806206vZ.b = true;
                    c1806206vZ.d = urls;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a5d);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    c1806206vZ.LJI(strLJJIII);
                    c1806206vZ.l = new InterfaceC1824506yW<Object>() { // from class: X.06ss
                        @Override // X.InterfaceC1824506yW
                        public final void onDetached() {
                        }

                        @Override // X.InterfaceC1824506yW
                        public final View createItemView(ViewGroup parentView, float f, InterfaceC1822606yD interfaceC1822606yD) throws Throwable {
                            int iLJJI;
                            int iLJIIJ;
                            float fLIZIZ;
                            int iLJIIJ2;
                            Boolean bool;
                            Intrinsics.checkNotNullParameter(parentView, "parentView");
                            C1792806tP c1792806tP = this.a;
                            if (C04TP.LIZ(c1792806tP.d, c1792806tP.e)) {
                                iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(76);
                            } else if (C18561078q.LIZ(this.a.a.LIZ)) {
                                if (PadConfigUtils.LIZJ() || (FoldScreenUtils.LJ() && C917970Zt2.LIZIZ.getValue().getEnableExperience())) {
                                    fLIZIZ = C1621630sBy.LIZIZ(369.0f);
                                    iLJIIJ2 = (int) (fLIZIZ / f);
                                } else {
                                    DataCenter dataCenter = this.a.b;
                                    if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_morepanel_average_width", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
                                        f = 5.0f;
                                    }
                                    iLJJI = C1621630sBy.LJJI();
                                    iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(6);
                                    fLIZIZ = iLJJI - iLJIIJ;
                                    iLJIIJ2 = (int) (fLIZIZ / f);
                                }
                            } else if (PadConfigUtils.LIZJ()) {
                                fLIZIZ = C1621630sBy.LIZIZ(375.0f);
                                iLJIIJ2 = (int) (fLIZIZ / f);
                            } else {
                                iLJJI = C1621630sBy.LJJI();
                                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(10);
                                fLIZIZ = iLJJI - iLJIIJ;
                                iLJIIJ2 = (int) (fLIZIZ / f);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d42fa, parentView, false);
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
                            layoutParams.width = iLJIIJ2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        }

                        @Override // X.InterfaceC1824506yW
                        public final void bindData(WeakReference<InterfaceC1788906sm> weakReference, Object button, View itemView, int i) {
                            ViewGroup.LayoutParams layoutParams;
                            int i2;
                            int iLJ;
                            int i3;
                            Drawable background;
                            Drawable drawableMutate;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            Intrinsics.checkNotNullParameter(button, "button");
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                            if (ToolbarDynamicConfig.isV1Open() && (button instanceof C1806206vZ)) {
                                itemView.setTag(button);
                                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                                if (c06rtLIZJ instanceof C078V) {
                                    if (c06rtLIZJ != null) {
                                        Map<ExtendedToolbarButton, View> map = c06rtLIZJ.LIZJ;
                                        if (map != null) {
                                            ((HashMap) map).put(((C1806206vZ) button).a, itemView);
                                        }
                                        c06rtLIZJ.LJJII(itemView, ((C1806206vZ) button).a);
                                    }
                                } else {
                                    c06rtLIZJ = null;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS17S0200000_3(c06rtLIZJ, button, 34));
                            }
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob2);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4lo_res_0x7f0ac67f);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0t4_res_0x7f0aae9f);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
                            C1792806tP c1792806tP = this.a;
                            boolean zLIZ = C04TP.LIZ(c1792806tP.d, c1792806tP.e);
                            if (C18561078q.LIZ(this.a.a.LIZ)) {
                                if (textView != null) {
                                    layoutParams = textView.getLayoutParams();
                                } else {
                                    layoutParams = null;
                                }
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(12);
                                    if (zLIZ) {
                                        marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(16);
                                    }
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundDrawable(null);
                                }
                                if (C18561078q.LIZIZ()) {
                                    i2 = R.drawable.__res_0x7f0863a6;
                                    iLJ = 2132154403;
                                    i3 = -15329245;
                                } else {
                                    i2 = R.drawable.__res_0x7f0863a5;
                                    iLJ = UserPublishActiveness.INVALID_VALUE;
                                    i3 = -1;
                                }
                                if (zLIZ) {
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UtilityKotlinExtentionsKt.LJIIJ(56));
                                        LayoutParamExtensionsKt.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UtilityKotlinExtentionsKt.LJIIJ(56));
                                    }
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(1.0f);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                            LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UtilityKotlinExtentionsKt.LJIIJ(36));
                                            LayoutParamExtensionsKt.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, UtilityKotlinExtentionsKt.LJIIJ(36));
                                        }
                                    }
                                    iLJ = C1621630sBy.LJ(R.color.__res_0x7f061d51);
                                    if (textView != null) {
                                        textView.setTextSize(1, 12.0f);
                                    }
                                    i2 = R.drawable.__res_0x7f0863a7;
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i2);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                }
                                if (textView != null) {
                                    textView.setTextColor(iLJ);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
                                    drawableMutate.setColorFilter(i3, PorterDuff.Mode.SRC_ATOP);
                                }
                            }
                        }
                    };
                    hashSet.add(c1806206vZ);
                }
                return CollectionsKt___CollectionsKt.toList(hashSet);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        if ((C1792306tK.LIZ.getValue().booleanValue() || !ToolbarDynamicConfig.useNewLoad(this.LIZLLL)) && (interfaceC1754606nF = (InterfaceC1754606nF) VSScopeUtil.INSTANCE.provideService(InterfaceC1754606nF.class)) != null && (c1711806gLLIZIZ = interfaceC1754606nF.LIZIZ(c1792506tM)) != null) {
            this.LJI.LIZ(c1711806gLLIZIZ);
        }
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tC
            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                ArrayList arrayList = new ArrayList();
                if (((Boolean) this.b.get("cmd_toolbar_star_graph_visible", (String) Boolean.FALSE)).booleanValue()) {
                    arrayList.add(ToolbarButton.STAR_GRAPH);
                }
                return arrayList;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        if (C1789106so.LIZIZ()) {
            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tO
                @Override // X.InterfaceC1791606tD
                public final List<InterfaceC1792606tN> LJ() {
                    C04QB hostService;
                    InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
                    ArrayList arrayList = new ArrayList();
                    if (C1817206xL.LIZ(this.b)) {
                        return arrayList;
                    }
                    if (C1789106so.LIZIZ() && this.e && !this.d && (hostService = TTLiveSDKContext.getHostService()) != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && interfaceC1485280oe3LJIIIIZZ.isLogin()) {
                        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.SHARE.extended();
                        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                        C1806206vZ c1806206vZ = new C1806206vZ(extendedToolbarButtonExtended);
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af33);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        c1806206vZ.LJI(strLJJIII);
                        c1806206vZ.j = 3;
                        c1806206vZ.l = new ExtShareEnhancePanel();
                        arrayList.add(c1806206vZ);
                        return arrayList;
                    }
                    arrayList.add(ToolbarButton.SHARE);
                    return arrayList;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1792506tM);
                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                }
            });
        }
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA2 = this.LJI;
        final Context context2 = this.LIZIZ;
        final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 276);
        c1791306tA2.LIZ(new C06RW(context2, c1792506tM, aLambdaS834S0100000_3) { // from class: X.06rt
            public final Context h;
            public final Function0<Unit> i;
            public C06QJ j;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                this.b.observe("data_little_plugin", this);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void LIZLLL() {
                if (LJFF()) {
                    this.b.lambda$put$1("cmd_fetch_little_plugin", Boolean.TRUE);
                }
            }

            public final boolean LJFF() {
                InterfaceC1162704Zy<C1783506ru> interfaceC1162704ZyQm1;
                C1783506ru value;
                InterfaceC1702306eo<Boolean> interfaceC1702306eoAl1;
                Integer value2 = LIVE_PLUGIN_GUARD.INSTANCE.getValue();
                if (value2 != null && value2.intValue() == 0) {
                    return false;
                }
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.b;
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                if (roomContextLIZ != null && (interfaceC1162704ZyQm1 = roomContextLIZ.qm1()) != null && interfaceC1162704ZyQm1.getValue() != null && (value = roomContextLIZ.qm1().getValue()) != null && (interfaceC1702306eoAl1 = value.al1()) != null && interfaceC1702306eoAl1.getValue().booleanValue()) {
                    C1783606rv c1783606rv = C1783506ru.d;
                    LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIILL;
                    c1783606rv.getClass();
                    if (C1783606rv.LIZIZ(liveRoomPermission)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                Pair pair;
                boolean z;
                ArrayList arrayList = new ArrayList();
                if (LJFF()) {
                    C078W c078wLJIIL = null;
                    try {
                        pair = (Pair) this.b.get("data_little_plugin", (String) null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.loa.lit3", "conlit1plu", "java/lang/Exception", ProfileManager.VERSION);
                        pair = null;
                    }
                    if (pair != null) {
                        C263350ADq c263350ADq = (C263350ADq) pair.getFirst();
                        Object second = pair.getSecond();
                        if (c263350ADq != null && second != null && !TextUtils.isEmpty(c263350ADq.LIZIZ) && !CollectionUtils.isEmpty(c263350ADq.LIZJ)) {
                            if (second == IGameManagerService$OpenPlatformAppState.OpenPlatformAppStateRunning) {
                                z = true;
                            } else {
                                z = false;
                            }
                            List<String> iconUrls = c263350ADq.LIZJ;
                            Intrinsics.checkNotNullExpressionValue(iconUrls, "iconUrls");
                            String name = c263350ADq.LIZIZ;
                            Intrinsics.checkNotNullExpressionValue(name, "name");
                            C1807406vl c1807406vl = new C1807406vl(name, String.valueOf(c263350ADq.LIZ), iconUrls, z);
                            if (this.j == null) {
                                this.j = new C06QJ(z, this.h, c263350ADq, this.b, null);
                            }
                            C06RT c06rtLIZJ = C1673506aA.LIZJ();
                            if (!(c06rtLIZJ instanceof C078V)) {
                                c06rtLIZJ = null;
                            }
                            if (c06rtLIZJ != null) {
                                c078wLJIIL = c06rtLIZJ.LJIIL(c1807406vl);
                            }
                            if (c078wLJIIL == null) {
                                C06RT c06rtLIZJ2 = C1673506aA.LIZJ();
                                C06QJ c06qj = this.j;
                                Intrinsics.checkNotNull(c06qj);
                                c06rtLIZJ2.LIZIZ(c1807406vl, c06qj);
                            }
                            C06QJ c06qj2 = this.j;
                            if (c06qj2 != null) {
                                c06qj2.e = z;
                            }
                            arrayList.add(c1807406vl);
                            return arrayList;
                        }
                    }
                }
                return arrayList;
            }

            @Override // X.C06RW, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((KVData) obj);
            }

            @Override // X.C06RW
            /* renamed from: LIZ */
            public final void onChanged(KVData kVData) {
                String key;
                boolean z;
                if (kVData != null && (key = kVData.getKey()) != null && key.equals("data_little_plugin") && this.j != null) {
                    try {
                        Pair pair = (Pair) kVData.getData();
                        if (pair != null && pair.getFirst() != null && pair.getSecond() != null) {
                            if (pair.getSecond() == IGameManagerService$OpenPlatformAppState.OpenPlatformAppStateRunning) {
                                z = true;
                            } else {
                                z = false;
                            }
                            C06QJ c06qj = this.j;
                            if (c06qj != null && c06qj.e == z) {
                                return;
                            }
                            this.i.invoke();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.loa.lit3", "ulit1plusta1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                Intrinsics.checkNotNullParameter(aLambdaS834S0100000_3, "update");
                this.h = context2;
                this.i = aLambdaS834S0100000_3;
            }
        });
        this.LJI.LIZ(new OpenInteractGameLoader(c1792506tM, new ALambdaS834S0100000_3(this, 277)));
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA3 = this.LJI;
        final ALambdaS834S0100000_3 aLambdaS834S0100000_32 = new ALambdaS834S0100000_3(this, 278);
        c1791306tA3.LIZ(new C06RW(c1792506tM, aLambdaS834S0100000_32) { // from class: X.06QS
            public final Function0<Unit> h;
            public final String i;
            public final C078W j;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final boolean LIZIZ() {
                boolean zLIZIZ = LiveByteCastManager.LIZIZ();
                boolean zLIZ = LiveByteCastManager.LIZ();
                if (!zLIZIZ && zLIZ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
            @Override // X.C06RW, X.InterfaceC1791606tD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLoad() {
                /*
                    r7 = this;
                    com.bytedance.ies.sdk.widgets.DataCenter r1 = r7.b
                    java.lang.String r0 = r7.i
                    r1.observe(r0, r7)
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.b
                    X.07PA r0 = X.C07NN.LIZLLL(r0)
                    boolean r3 = r0.ch()
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.b
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.mRoomAuthStatus
                    if (r0 == 0) goto L7a
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.b
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
                    com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.mRoomAuthStatus
                    int r0 = r0.castScreen
                    r1 = 1
                    if (r0 != r1) goto L7a
                L28:
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.b
                    boolean r2 = com.bytedance.android.livesdk.chatroom.utils.VrUtils.LIZJ(r0)
                    if (r1 != 0) goto L32
                    if (r3 == 0) goto L6a
                L32:
                    X.06RT r1 = X.C1673506aA.LIZJ()
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CAST_SCREEN
                    boolean r0 = r1.LJIJJLI(r0)
                    if (r0 != 0) goto L6a
                    if (r2 != 0) goto L6a
                    com.bytedance.android.livesdk.castscreen.api.CastScreenDependence r6 = new com.bytedance.android.livesdk.castscreen.api.CastScreenDependence
                    r6.<init>()
                    com.bytedance.ies.sdk.widgets.DataCenter r0 = r7.b
                    com.bytedance.android.livesdkapi.depend.model.live.Room r5 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
                    X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
                    X.06tM r0 = r7.a
                    com.bytedance.ies.sdk.widgets.DataCenter r3 = r0.LIZ
                    r1 = 0
                    r0 = 2
                    com.bytedance.android.livesdk.chatroom.RoomContext r1 = X.C04YG.LIZLLL(r4, r3, r1, r0)
                    r0 = 0
                    com.bytedance.android.livesdk.castscreen.views.bytecast.ToolbarGameCastBehaviorForByteCast r2 = r6.LIZLLL(r5, r0, r1)
                    boolean r0 = r2 instanceof X.C078W
                    if (r0 == 0) goto L6a
                    X.06RT r1 = X.C1673506aA.LIZJ()
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CAST_SCREEN
                    r1.LIZJ(r2, r0)
                L6a:
                    X.078W r0 = r7.j
                    if (r0 == 0) goto L79
                    X.06RT r2 = X.C1673506aA.LIZLLL()
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CAST_SCREEN
                    X.078W r0 = r7.j
                    r2.LIZJ(r0, r1)
                L79:
                    return
                L7a:
                    r1 = 0
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C06QS.onLoad():void");
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
            @Override // X.InterfaceC1791606tD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<X.InterfaceC1792606tN> LJ() {
                /*
                    r5 = this;
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    boolean r0 = r5.d
                    if (r0 != 0) goto L52
                    boolean r0 = com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager.LIZIZ()
                    if (r0 != 0) goto L52
                    boolean r0 = com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager.LIZ()
                    if (r0 == 0) goto L52
                    X.06aC r1 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.g
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.CAST_SCREEN
                    r1.getClass()
                    X.06aB r2 = X.C1673706aC.LIZ(r0)
                    boolean r0 = r5.d
                    if (r0 != 0) goto La4
                    com.bytedance.ies.sdk.widgets.DataCenter r4 = r5.b
                    java.lang.String r1 = r5.i
                    r0 = 0
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.Object r4 = r4.get(r1, r0)
                    java.lang.Integer r4 = (java.lang.Integer) r4
                    if (r4 == 0) goto La4
                    int r0 = r4.intValue()
                    if (r0 != 0) goto L5c
                    boolean r0 = r5.e
                    if (r0 == 0) goto L53
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131256912(0x7f086650, float:1.8130624E38)
                    r1.setDrawableFolded(r0)
                L47:
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131866399(0x7f11b31f, float:1.936681E38)
                    r1.setTitleId(r0)
                L4f:
                    r3.add(r2)
                L52:
                    return r3
                L53:
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131256913(0x7f086651, float:1.8130626E38)
                    r1.setDrawableFolded(r0)
                    goto L47
                L5c:
                    int r1 = r4.intValue()
                    r0 = 1
                    if (r1 != r0) goto L74
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131256909(0x7f08664d, float:1.8130618E38)
                    r1.setDrawableFolded(r0)
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131858111(0x7f1192bf, float:1.935E38)
                    r1.setTitleId(r0)
                    goto L4f
                L74:
                    int r1 = r4.intValue()
                    r0 = 2
                    if (r1 != r0) goto L8c
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131256910(0x7f08664e, float:1.813062E38)
                    r1.setDrawableFolded(r0)
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131858110(0x7f1192be, float:1.9349999E38)
                    r1.setTitleId(r0)
                    goto L4f
                L8c:
                    int r1 = r4.intValue()
                    r0 = 3
                    if (r1 != r0) goto La4
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131256908(0x7f08664c, float:1.8130616E38)
                    r1.setDrawableFolded(r0)
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r1 = r2.i
                    r0 = 2131858109(0x7f1192bd, float:1.9349997E38)
                    r1.setTitleId(r0)
                    goto L4f
                La4:
                    if (r2 == 0) goto L52
                    goto L4f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C06QS.LJ():java.util.List");
            }

            @Override // X.C06RW, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((KVData) obj);
            }

            @Override // X.C06RW
            /* renamed from: LIZ */
            public final void onChanged(KVData kVData) {
                if (kVData != null && TextUtils.equals(kVData.getKey(), this.i)) {
                    this.h.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                Intrinsics.checkNotNullParameter(aLambdaS834S0100000_32, "update");
                this.h = aLambdaS834S0100000_32;
                this.i = "live_cast_screen_connect_status_bg_change";
                ToolbarGameCastBehaviorForByteCast toolbarGameCastBehaviorForByteCastLIZLLL = new CastScreenDependence().LIZLLL(DataCenterExtensionsKt.room(this.b), null, C04YG.LIZLLL(RoomContext.R9, this.a.LIZ, 0L, 2));
                this.j = toolbarGameCastBehaviorForByteCastLIZLLL instanceof C078W ? toolbarGameCastBehaviorForByteCastLIZLLL : null;
            }
        });
        if (C1646630sqI.LIZ.getValue().getEnabled()) {
            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06aU
                public final C1675406aT h;

                @Override // X.InterfaceC1791606tD
                public final List<InterfaceC1792606tN> LJ() {
                    return CollectionsKt__CollectionsKt.arrayListOf(ToolbarButton.GIFT_CONSUMER_TOAST);
                }

                @Override // X.C06RW, X.InterfaceC1791606tD
                public final void onLoad() {
                    C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.GIFT_CONSUMER_TOAST);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Type inference failed for: r0v1, types: [X.06aT] */
                {
                    super(c1792506tM);
                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                    this.h = new C078W() { // from class: X.06aT
                        public DataCenter a;
                        public boolean b;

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
                        public final RedDot q() {
                            return C1770006pj.LJIJJLI;
                        }

                        @Override // X.C078W
                        public final boolean showRedDot() {
                            Boolean bool = Boolean.FALSE;
                            return Intrinsics.areEqual(new PluginProperty("toolbar_gift_consumer_shown", bool).LIZ(), bool);
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1675406aT.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public final Map<String, String> LIZIZ(DataCenter dataCenter) {
                            boolean z;
                            boolean z2;
                            boolean z3;
                            boolean z4;
                            boolean z5;
                            String str;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (dataCenter != null) {
                                try {
                                    JSONObject jSONObject = new JSONObject((String) dataCenter.get("log_enter_params", ""));
                                    String strOptString = jSONObject.optString("enter_from_merge", "");
                                    Intrinsics.checkNotNull(strOptString);
                                    boolean z6 = true;
                                    if (strOptString.length() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        linkedHashMap.put("enter_from_merge", strOptString);
                                    }
                                    String strOptString2 = jSONObject.optString("enter_method", "");
                                    Intrinsics.checkNotNull(strOptString2);
                                    if (strOptString2.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        linkedHashMap.put("enter_method", strOptString2);
                                    }
                                    String strOptString3 = jSONObject.optString("action_type", "");
                                    Intrinsics.checkNotNull(strOptString3);
                                    if (strOptString3.length() > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        linkedHashMap.put("action_type", strOptString3);
                                    }
                                    String strOptString4 = jSONObject.optString("request_id", "");
                                    Intrinsics.checkNotNull(strOptString4);
                                    if (strOptString4.length() > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        linkedHashMap.put("request_id", strOptString4);
                                    }
                                    String strOptString5 = jSONObject.optString("room_id", "");
                                    Intrinsics.checkNotNull(strOptString5);
                                    if (strOptString5.length() > 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        linkedHashMap.put("room_id", strOptString5);
                                    }
                                    String strOptString6 = jSONObject.optString("anchor_id", "");
                                    Intrinsics.checkNotNull(strOptString6);
                                    if (strOptString6.length() <= 0) {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        linkedHashMap.put("anchor_id", strOptString6);
                                    }
                                    if (this.b) {
                                        str = "是";
                                    } else {
                                        str = "否";
                                    }
                                    linkedHashMap.put("whether_mark", str);
                                    return linkedHashMap;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too50", "glma", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            return linkedHashMap;
                        }

                        @Override // X.C078W
                        public final void j0(View view, DataCenter dataCenter) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            this.a = null;
                            this.b = false;
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter dataCenter) {
                            boolean zLIZJ;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                            this.a = dataCenter;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RedDotView) {
                                zLIZJ = ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LIZJ();
                            } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                                zLIZJ = true;
                            } else {
                                zLIZJ = false;
                            }
                            this.b = zLIZJ;
                            C2359291HGy.LIZLLL().sendLog("livesdk_consume_limit_button_show", LIZIZ(dataCenter), new Object[0]);
                        }

                        public static void LIZ(C1675406aT c1675406aT, View view) {
                            Context context3;
                            InterfaceC1485280oe3 interfaceC1485280oe3User;
                            c1675406aT.getClass();
                            String simpleName = null;
                            if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                                    ActivityUtil.LIZ.getClass();
                                    Activity activityLIZLLL = ActivityUtil.LIZLLL();
                                    MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                                    builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
                                    builder.setFromType(-1);
                                    builder.setEnterFrom("live_detail");
                                    builder.setActionType("consume_notice");
                                    builder.setSource("popup");
                                    Observable<IBaseUser> observableLogin = interfaceC1485280oe3User.login(activityLIZLLL, builder.build());
                                    if (observableLogin != null) {
                                        observableLogin.subscribe(new LiveEmptyObserver());
                                    }
                                }
                            } else {
                                C289910BHu.LJ(new PluginProperty("toolbar_gift_consumer_shown", Boolean.FALSE), Boolean.TRUE);
                                C07Y1 c07y1 = new C07Y1(C1646630sqI.LIZ.getValue().getLynxSchema());
                                if (C1756906nc.LIZLLL(c1675406aT.a) != null && PadConfigUtils.LIZJ() && OrientationUtils.LJIIL()) {
                                    c07y1.LIZIZ.remove("rate_height");
                                    c07y1.LIZIZ("horizontal_height_percent", "67");
                                    c07y1.LIZIZ("landscape_custom_height", ProfileManager.VERSION);
                                }
                                if (C1756906nc.LIZLLL(c1675406aT.a) != null) {
                                    c07y1.LIZIZ("use_anim_in_landscape", "true");
                                }
                                ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
                                if (view != null) {
                                    context3 = view.getContext();
                                } else {
                                    context3 = null;
                                }
                                iLiveActionHandlerActionHandler.handle(context3, c07y1.toString());
                                C2359291HGy.LIZLLL().sendLog("livesdk_consume_limit_button_click", c1675406aT.LIZIZ(c1675406aT.a), new Object[0]);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c1675406aT.toString());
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
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too50", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarGiftConsumeRemindBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                }
            });
        }
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA4 = this.LJI;
        final Context context3 = this.LIZIZ;
        c1791306tA4.LIZ(new C06RW(context3, c1792506tM) { // from class: X.06Tq
            public final C1655606Tn h;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final boolean LIZIZ() {
                return !((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).enableFilterBusinessAccount();
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.SHARE_TO_DAILY);
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                Integer value;
                InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
                HashSet hashSet = new HashSet();
                if (this.e && (value = C1656006Tr.LIZ.getValue()) != null && value.intValue() == 1 && ((interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) == null || !interfaceC1876707GoLJIIJJI.LIZ(this.b))) {
                    hashSet.add(ToolbarButton.SHARE_TO_DAILY);
                }
                return CollectionsKt___CollectionsKt.toList(hashSet);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(context3, "context");
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                this.h = new C1655606Tn(context3, this.b);
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06rz
            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                ArrayList arrayList = new ArrayList();
                List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> list = C914140Zmr.LIZ;
                if (C914140Zmr.LIZ()) {
                    C1673706aC c1673706aC = ExtendedToolbarButton.g;
                    ToolbarButton toolbarButton = ToolbarButton.LIVE_FLOAT_WINDOW_PLAY;
                    c1673706aC.getClass();
                    C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                    if (c1673606aBLIZ != null) {
                        arrayList.add(c1673606aBLIZ);
                    }
                }
                return arrayList;
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.LIVE_FLOAT_WINDOW_PLAY.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, new C078W() { // from class: X.06rw
                    public DataCenter a;
                    public boolean b;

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

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1783706rw.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void j0(View view, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        this.b = false;
                        this.a = null;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:18:0x008e  */
                    @Override // X.C078W
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LLLLLLIL(android.view.View r8, com.bytedance.ies.sdk.widgets.DataCenter r9) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "view"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.lang.String r0 = "dataCenter"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            r7.a = r9
                            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
                            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                            com.bytedance.android.livesdk.ktvapi.IKtvService r2 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r2
                            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
                            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
                            X.0oe3 r0 = r0.user()
                            java.lang.String r1 = r0.getCurrentUserIdStr()
                            java.lang.String r0 = "getCurrentUserIdStr(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            boolean r3 = r2.isUserSelectMusic(r1)
                            X.0C7H r0 = X.C0C7H.LJIIJ()
                            T r1 = r0.LIZIZ
                            java.lang.Integer r1 = (java.lang.Integer) r1
                            r6 = 2
                            r4 = 1
                            if (r1 == 0) goto L8e
                            int r0 = r1.intValue()
                            if (r0 != r6) goto L85
                            java.lang.String r2 = "link"
                        L41:
                            java.util.HashMap r5 = new java.util.HashMap
                            r5.<init>()
                            java.lang.String r1 = "position"
                            java.lang.String r0 = "more_function_panel"
                            r5.put(r1, r0)
                            if (r3 == 0) goto L82
                            java.lang.String r1 = "1"
                        L51:
                            java.lang.String r0 = "is_song_order"
                            r5.put(r0, r1)
                            java.lang.String r0 = "link_status"
                            r5.put(r0, r2)
                            boolean r0 = r7.b
                            if (r0 != 0) goto L81
                            r7.b = r4
                            kotlin.Lazy<com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger> r0 = com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger.LIZ
                            com.bytedance.android.livesdk.floatview.mob.VideoFloatWindowLogger r0 = X.C04KN.LIZ()
                            r0.getClass()
                            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
                            java.lang.Object[] r2 = new java.lang.Object[r6]
                            X.0Aj3 r1 = new X.0Aj3
                            r1.<init>()
                            r0 = 0
                            r2[r0] = r1
                            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
                            r2[r4] = r0
                            java.lang.String r0 = "livesdk_mini_window_open_icon_show"
                            r3.sendLog(r0, r5, r2)
                        L81:
                            return
                        L82:
                            java.lang.String r1 = "0"
                            goto L51
                        L85:
                            int r0 = r1.intValue()
                            if (r0 != r4) goto L8e
                            java.lang.String r2 = "apply"
                            goto L41
                        L8e:
                            java.lang.String r2 = "other"
                            goto L41
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1783706rw.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(X.C1783706rw r8, android.view.View r9) {
                        /*
                            Method dump skipped, instructions count: 317
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1783706rw.LIZ(X.06rw, android.view.View):void");
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        if (C1551105vW.LIZ.getValue().LIZIZ()) {
            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06Q1
                public final String h;
                public final C06P7 i;
                public final List<Integer> j;

                @Override // X.C06RW, X.InterfaceC1791606tD
                public final void onLoad() {
                    C1673506aA.LIZJ().LIZJ(this.i, ToolbarButton.LIVE_LISTEN);
                    C1673506aA.LIZLLL().LIZJ(this.i, ToolbarButton.LIVE_LISTEN);
                    this.a.LIZ.observe("data_online_changed_list", this);
                    this.a.LIZ.observe("data_link_state", this);
                }

                public final boolean LJFF() {
                    int currentScene;
                    int iIntValue;
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null) {
                        currentScene = iInteractService.getCurrentScene();
                    } else {
                        currentScene = 0;
                    }
                    if (!this.j.contains(Integer.valueOf(currentScene))) {
                        String str = this.h;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("nonsupport in link mic with scene : ");
                        sb.append(currentScene);
                        ALogger.d(str, StringBuilderCache.release(sb));
                        return true;
                    }
                    Integer num = (Integer) this.b.get("data_link_state", (String) 0);
                    if (num == null || (iIntValue = num.intValue()) == 0) {
                        return false;
                    }
                    String str2 = this.h;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nonsupport in pk with mode : ");
                    sb2.append(iIntValue);
                    ALogger.d(str2, StringBuilderCache.release(sb2));
                    return true;
                }

                @Override // X.InterfaceC1791606tD
                public final List<InterfaceC1792606tN> LJ() {
                    Boolean value;
                    IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
                    C1718006hL c1718006hLProvideContext;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
                    ArrayList arrayList = new ArrayList();
                    if (this.a.LIZ.get("data_live_mode", (String) LiveMode.VIDEO) == LiveMode.AUDIO) {
                        ALogger.d(this.h, "nonsupport in audio room");
                        return arrayList;
                    }
                    if (LJFF()) {
                        return arrayList;
                    }
                    C06YA c06yaLJI = C06HF.LJI(this.b);
                    if (c06yaLJI != null && c06yaLJI.al1()) {
                        ALogger.d(this.h, "nonsupport in normal room realtime play ");
                        return arrayList;
                    }
                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(this.b)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(this.b)) != null && (interfaceC1162204ZtQl1 = c1718006hLProvideContext.ql1()) != null) {
                        value = interfaceC1162204ZtQl1.getValue();
                    } else {
                        value = null;
                    }
                    if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                        ALogger.d(this.h, "nonsupport in vs room realtime play ");
                        return arrayList;
                    }
                    ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                    if (currentClient != null && !currentClient.isSupportResolutionSwitch("ao")) {
                        ALogger.d(this.h, "nonsupport ao resolution with live player");
                        return arrayList;
                    }
                    arrayList.add(ToolbarButton.LIVE_LISTEN);
                    return arrayList;
                }

                @Override // X.C06RW, androidx.lifecycle.Observer
                public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                    onChanged((KVData) obj);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Type inference failed for: r0v2, types: [X.06P7] */
                {
                    super(c1792506tM);
                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                    this.h = "listen_live";
                    this.i = new C078W(c1792506tM) { // from class: X.06P7
                        public final C1792506tM a;

                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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

                        {
                            Intrinsics.checkNotNullParameter(c1792506tM, "env");
                            this.a = c1792506tM;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C06P7.class.getName());
                                LIZ(this, view);
                            }
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter dataCenter) {
                            int i;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                            ListenLiveStatus listenLiveStatus = (ListenLiveStatus) this.a.LIZ.get("cmd_change_listen_live_status", (String) new ListenLiveStatus());
                            if (DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                                boolean zIsOpen = listenLiveStatus.isOpen();
                                i = R.drawable.__res_0x7f086a34;
                                if (zIsOpen && !listenLiveStatus.getInChanging()) {
                                    i = R.drawable.__res_0x7f086a35;
                                }
                            } else {
                                boolean zIsOpen2 = listenLiveStatus.isOpen();
                                i = R.drawable.__res_0x7f086a37;
                                if (zIsOpen2 && !listenLiveStatus.getInChanging()) {
                                    i = R.drawable.__res_0x7f086a36;
                                }
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(i));
                            }
                        }

                        public static void LIZ(C06P7 c06p7, View view) {
                            String simpleName;
                            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
                            c06p7.getClass();
                            C1641006Nx.h.getClass();
                            C1641006Nx c1641006NxLIZ = C06HH.LIZ();
                            if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
                                ToastUtil.centerToast(R.string.__res_0x7f11a070);
                            } else {
                                ListenLiveStatus listenLiveStatus = (ListenLiveStatus) c06p7.a.LIZ.get("cmd_change_listen_live_status", (String) new ListenLiveStatus());
                                if (listenLiveStatus.getInChanging()) {
                                    ToastUtil.centerToast("当前正在切换听播模式中");
                                } else {
                                    listenLiveStatus.setOpen(true ^ listenLiveStatus.isOpen());
                                    listenLiveStatus.setEndReason("user_operate");
                                    c06p7.a.LIZ.lambda$put$1("cmd_change_listen_live_status", listenLiveStatus);
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c06p7.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.lis1.ToolbarListenOnlyBehavior", "com_bytedance_android_livesdk_player_listen_ToolbarListenOnlyBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    this.j = CollectionsKt__CollectionsJVMKt.listOf(0);
                }

                @Override // X.C06RW
                /* renamed from: LIZ */
                public final void onChanged(KVData kVData) {
                    String key;
                    if (kVData != null && (key = kVData.getKey()) != null) {
                        int iHashCode = key.hashCode();
                        if (iHashCode != -1093702240) {
                            if (iHashCode != 872172481 || !key.equals("data_link_state")) {
                                return;
                            }
                        } else if (!key.equals("data_online_changed_list")) {
                            return;
                        }
                        ListenLiveStatus listenLiveStatus = (ListenLiveStatus) this.b.get("cmd_change_listen_live_status", (String) null);
                        if (listenLiveStatus == null || !listenLiveStatus.isOpen() || !LJFF()) {
                            return;
                        }
                        listenLiveStatus.setOpen(!listenLiveStatus.isOpen());
                        listenLiveStatus.setEndReason("link_adapter");
                        this.b.lambda$put$1("cmd_change_listen_live_status", listenLiveStatus);
                        ToastUtil.centerToast("本场景不支持听播");
                    }
                }
            });
        }
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06Pz
            public final C1646306Py h;

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                return CollectionsKt__CollectionsKt.arrayListOf(ToolbarButton.MINOR_REFUND);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.MINOR_REFUND);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void LIZLLL() {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                map.put("live_type", C0C7G.LIZ((C17NH) this.a.LIZ.get("data_live_mode", (String) null)));
                iLiveLoggerLIZLLL.sendLog("livesdk_teenager_refund_button_show", map, new C274780Aj3(), Room.class);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final boolean LIZIZ() {
                boolean zIsMediaRoom;
                boolean zLLFZ;
                boolean z;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.LIZ, 0L, 2);
                boolean z2 = LIVE_MINOR_REFUND_CONFIG.INSTANCE.getValue().enableShow;
                if (roomContextLIZLLL != null) {
                    zIsMediaRoom = roomContextLIZLLL.isMediaRoom();
                    zLLFZ = roomContextLIZLLL.LLFZ();
                } else {
                    zIsMediaRoom = false;
                    zLLFZ = false;
                }
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && interfaceC1485280oe3User.isLogin()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2 || zIsMediaRoom || zLLFZ || !z) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.06Py] */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                this.h = new C078W() { // from class: X.06Py
                    public DataCenter a;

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

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1646306Py.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                        this.a = dataCenter;
                    }

                    @Override // X.C078W
                    public final void j0(View view, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        this.a = null;
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
                    }

                    public static void LIZ(C1646306Py c1646306Py, View view) {
                        LiveMode liveMode;
                        c1646306Py.getClass();
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        HashMap map = new HashMap();
                        DataCenter dataCenter = c1646306Py.a;
                        String simpleName = null;
                        if (dataCenter != null) {
                            liveMode = (LiveMode) dataCenter.get("data_live_mode", (String) null);
                        } else {
                            liveMode = null;
                        }
                        map.put("live_type", C0C7G.LIZ(liveMode));
                        iLiveLoggerLIZLLL.sendLog("livesdk_teenager_refund_button_click", map, new C274780Aj3(), Room.class);
                        ActivityUtil.LIZ.getClass();
                        Activity activityLIZLLL = ActivityUtil.LIZLLL();
                        String str = LIVE_MINOR_REFUND_CONFIG.INSTANCE.getValue().schema;
                        Intrinsics.checkNotNull(str);
                        if (!(!StringsKt__StringsKt.isBlank(str))) {
                            if (LiveFlavorUtils.isDouyin) {
                                str = "sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fwallet%2Ffalcon%2Fwallet_h5_douyin%2Fpage%2Fteen_refund%2Fmain%2Findex.html%3Frequest_page%3Dmoretools%26status_bar_color%3Dwhite%26enter_from%3Dlaiyuan";
                            } else {
                                str = "";
                            }
                        }
                        if (!StringsKt__StringsKt.isBlank(str)) {
                            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(activityLIZLLL, str);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1646306Py.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarMoreMinorRefundBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarMoreMinorRefundBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            }
        });
        this.LJI.LIZ(new AddWidgetLoader(c1792506tM));
        this.LJI.LIZ(new PadAndPcPlayLoader(c1792506tM));
        this.LJI.LIZ(new AdminRecordUpdateLoader(c1792506tM, new ALambdaS834S0100000_3(this, 279)));
        this.LJI.LIZ(new AssembledSettingLoader(c1792506tM));
        this.LJI.LIZ(new PlayQualityOptLoader(this.LIZIZ, c1792506tM));
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06Q9
            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.06Q8
                    public DataCenter a;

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
                    public final boolean showRedDot() {
                        return true;
                    }

                    @Override // X.C078W
                    public final RedDot q() {
                        return C1770006pj.LJJIIJ;
                    }

                    public final Map<String, String> LIZIZ() {
                        String strLIZJ;
                        String str;
                        Room room;
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        String str2 = "";
                        if (!filter.getMap().containsKey("enter_from_merge")) {
                            strLIZJ = "";
                        } else {
                            strLIZJ = filter.getMap().get("enter_from_merge");
                        }
                        if (!filter.getMap().containsKey("enter_method")) {
                            str = "";
                        } else {
                            str = filter.getMap().get("enter_method");
                        }
                        if (filter.getMap().containsKey("action_type")) {
                            str2 = filter.getMap().get("action_type");
                        }
                        if (LiveFlavorUtils.isDouyin) {
                            strLIZJ = C18452074l.LIZJ();
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("enter_from_merge", strLIZJ);
                        linkedHashMap.put("enter_method", str);
                        linkedHashMap.put("action_type", str2);
                        linkedHashMap.put("request_page", "more_function_button");
                        linkedHashMap.put("event_page", "live_detail");
                        DataCenter dataCenter = this.a;
                        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
                            linkedHashMap.put("to_user_id", room.getOwnerUserIdString());
                            linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
                            linkedHashMap.put("room_id", room.getIdStr());
                            linkedHashMap.put("request_id", room.getRequestId());
                        }
                        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        linkedHashMap.put("widget_type", "ug_ecom_widget");
                        return linkedHashMap;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C06Q8.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void j0(View view, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        this.a = dataCenter;
                        C2359291HGy.LIZLLL().sendLog("livesdk_ug_widget_desktop_button_show", LIZIZ(), new Object[0]);
                    }

                    public static void LIZ(C06Q8 c06q8, View view) {
                        String simpleName;
                        c06q8.getClass();
                        IHostMarketing iHostMarketing = (IHostMarketing) ServiceManager.getService(IHostMarketing.class);
                        if (iHostMarketing != null) {
                            iHostMarketing.tryInstallShoppingFakeIcon();
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_ug_widget_desktop_button_click", c06q8.LIZIZ(), new Object[0]);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c06q8.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.LiveMarketingWidgetPinBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_LiveMarketingWidgetPinBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.MARKETING_WIDGET_PIN_BUTTON);
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                IHostMarketing iHostMarketing;
                HashSet hashSet = new HashSet();
                if (this.e && LiveFlavorUtils.isDouyin && C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE) && (iHostMarketing = (IHostMarketing) ServiceManager.getService(IHostMarketing.class)) != null && iHostMarketing.canInstallShoppingFakeIcon()) {
                    hashSet.add(ToolbarButton.MARKETING_WIDGET_PIN_BUTTON);
                }
                return CollectionsKt___CollectionsKt.toList(hashSet);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tR
            public final C06PB h;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void LIZLLL() {
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onUnLoad() {
                super.onUnLoad();
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.AUDIENCE_PUBLIC_SCREEN_CONFIG);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.AUDIENCE_PUBLIC_SCREEN_CONFIG);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final boolean LIZIZ() {
                if (DataCenterExtensionsKt.isAnchor(this.b, false)) {
                    return false;
                }
                C1793206tT value = C1793106tS.LIZ.getValue();
                if (!value.LIZ || value.LIZIZ != 1) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Type inference failed for: r0v1, types: [X.06PB] */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                this.h = new C078W() { // from class: X.06PB
                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C06PB.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C06PB c06pb, View view) {
                        String simpleName;
                        c06pb.getClass();
                        RxBus.LIZJ().LIZ(new C1415705Zg("more_panel"));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c06pb.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.AudiencePublicScreenConfigBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_AudiencePublicScreenConfigBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            }
        });
        this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06tV
            public final C1793706tY h;

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void LIZLLL() {
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final boolean LIZIZ() {
                return !DataCenterExtensionsKt.isAnchor(this.b, false);
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onLoad() {
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.FollowerShare.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, this.h);
            }

            @Override // X.InterfaceC1791606tD
            public final List<InterfaceC1792606tN> LJ() {
                if (!new SettingKey<Boolean>() { // from class: X.06tX
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                Room room = this.g;
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ != null && iLiveRecommendToFriendsServiceLIZIZ.canShowItem(room) && ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                    return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.FollowerShare);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C06RW, X.InterfaceC1791606tD
            public final void onUnLoad() {
                super.onUnLoad();
                C1793706tY c1793706tY = this.h;
                if (c1793706tY != null && C1793506tW.LIZ.getValue().booleanValue()) {
                    Disposable disposable = c1793706tY.b;
                    if (disposable != null && (!disposable.isDisposed())) {
                        disposable.dispose();
                    }
                    c1793706tY.b = null;
                    c1793706tY.g.clear();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c1792506tM);
                Intrinsics.checkNotNullParameter(c1792506tM, "env");
                this.h = new C1793706tY();
            }
        });
        this.LJI.LIZ(new SwitchAccountLoader(c1792506tM));
        if (C1792406tL.LIZ.getValue().booleanValue()) {
            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06t8
                @Override // X.C06RW, X.InterfaceC1791606tD
                public final void onUnLoad() {
                    super.onUnLoad();
                }

                @Override // X.C06RW, X.InterfaceC1791606tD
                public final void onLoad() {
                    C1673506aA.LIZJ().LIZJ(new ToolbarShakeMatchBehavior(), ToolbarButton.SHAKE_MATCH_SETTING);
                }

                @Override // X.InterfaceC1791606tD
                public final List<InterfaceC1792606tN> LJ() {
                    int currentScene;
                    ArrayList arrayList = new ArrayList();
                    if (!this.d && this.e && C1792406tL.LIZ.getValue().booleanValue() && ServiceManager.getService(IInteractService.class) != null && (((currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()) == 8 || currentScene == 12 || currentScene == 16 || currentScene == 9 || currentScene == 5) && !LinkPanelUtilKt.LJIILIIL(null))) {
                        C1673706aC c1673706aC = ExtendedToolbarButton.g;
                        ToolbarButton toolbarButton = ToolbarButton.SHAKE_MATCH_SETTING;
                        c1673706aC.getClass();
                        C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                        if (c1673606aBLIZ != null) {
                            arrayList.add(c1673606aBLIZ);
                        }
                    }
                    return arrayList;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1792506tM);
                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                }
            });
        }
        if (C04TP.LIZIZ()) {
            C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA5 = this.LJI;
            final Context context4 = this.LIZIZ;
            c1791306tA5.LIZ(new C06RW(context4, c1792506tM) { // from class: X.06sb
                @Override // X.C06RW, X.InterfaceC1791606tD
                public final void onLoad() {
                    C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.06P5
                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C06P5.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C06P5 c06p5, View view) {
                            String simpleName;
                            c06p5.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c06p5.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarIMListVirtualBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarIMListVirtualBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }, ToolbarButton.IM_LIST_VIRTUAL);
                    C1673506aA.LIZJ().LIZJ(new C078W(this.a.LIZ) { // from class: X.06sZ
                        public final String a;

                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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

                        {
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            this.a = "5";
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1787606sZ.class.getName());
                                LIZ(this, view);
                            }
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter dataCenter) {
                            String strValueOf;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                            if (!((Boolean) dataCenter.get("copy_show", (String) Boolean.FALSE)).booleanValue()) {
                                dataCenter.lambda$put$1("copy_show", Boolean.TRUE);
                                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                                if (filter instanceof IMiddlewarePageFilter) {
                                    strValueOf = String.valueOf(filter.getMap().get("enter_from_merge"));
                                } else {
                                    strValueOf = "";
                                }
                                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                                HashMap map = new HashMap();
                                map.put("enter_from", strValueOf);
                                map.put("schema_type", this.a);
                                map.put("panel_name", "share_3row_panel");
                                map.put("object_id", String.valueOf(DataCenterExtensionsKt.room(dataCenter).getId()));
                                map.put("function_name", "link");
                                middlewareLiveLoggerInst.sendLogNoPrefix("ug_share_client_share_function_show", map, new Object[0]);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[PHI: r1
                          0x003c: PHI (r1v11 X.06xj) = (r1v6 X.06xj), (r1v12 X.06xj) binds: [B:13:0x003a, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(X.C1787606sZ r5, android.view.View r6) {
                            /*
                                r5.getClass()
                                X.06sc r3 = new X.06sc
                                r0 = 0
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                java.lang.String r1 = "link"
                                java.lang.String r0 = ""
                                r3.<init>(r1, r0, r2)
                                X.06RT r1 = X.C1673506aA.LIZJ()
                                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.SHARE
                                X.078W r1 = r1.LJIILIIL(r0)
                                boolean r0 = r1 instanceof X.C1819606xj
                                r4 = 0
                                if (r0 == 0) goto L24
                                X.06xj r1 = (X.C1819606xj) r1
                                if (r1 != 0) goto L3c
                            L24:
                                X.078V r1 = X.C1673506aA.LJFF()
                                boolean r0 = r1 instanceof X.C078V
                                if (r0 == 0) goto L41
                                if (r1 == 0) goto L41
                                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.SHARE
                                X.078W r1 = r1.LJIILIIL(r0)
                            L34:
                                boolean r0 = r1 instanceof X.C1819606xj
                                if (r0 == 0) goto L43
                                X.06xj r1 = (X.C1819606xj) r1
                                if (r1 == 0) goto L43
                            L3c:
                                r0 = 1
                                r1.LJFF(r3, r0)
                                goto L43
                            L41:
                                r1 = r4
                                goto L34
                            L43:
                                X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8f
                                boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8f
                                if (r0 == 0) goto L9b
                                X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8f
                                boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8f
                                if (r0 == 0) goto L9b
                                java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8f
                                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8f
                                r2.<init>()     // Catch: java.lang.Exception -> L8f
                                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8f
                                r2.append(r0)     // Catch: java.lang.Exception -> L8f
                                java.lang.String r0 = ",2,"
                                r2.append(r0)     // Catch: java.lang.Exception -> L8f
                                java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L8f
                                r2.append(r0)     // Catch: java.lang.Exception -> L8f
                                r1 = 44
                                r2.append(r1)     // Catch: java.lang.Exception -> L8f
                                if (r6 == 0) goto L7c
                                java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L8f
                                java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8f
                            L7c:
                                r2.append(r4)     // Catch: java.lang.Exception -> L8f
                                r2.append(r1)     // Catch: java.lang.Exception -> L8f
                                r2.append(r3)     // Catch: java.lang.Exception -> L8f
                                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8f
                                X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8f
                                r0.LIZ(r1)     // Catch: java.lang.Exception -> L8f
                                return
                            L8f:
                                r4 = move-exception
                                java.lang.String r3 = "c.b.a.li.ch.vie2.too.ToolbarCopyLinkBehavior"
                                java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarCopyLinkBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                                java.lang.String r1 = "java/lang/Exception"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            L9b:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1787606sZ.LIZ(X.06sZ, android.view.View):void");
                        }
                    }, ToolbarButton.COPY_LINK);
                    C1673506aA.LIZJ().LIZJ(new C078W(this.a.LIZ) { // from class: X.06sa
                        public final String a;

                        @Override // X.C078W
                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                        }

                        @Override // X.C078W
                        public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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

                        {
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            this.a = "5";
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C1787706sa.class.getName());
                                LIZ(this, view);
                            }
                        }

                        @Override // X.C078W
                        public final void LLLLLLIL(View view, DataCenter dataCenter) {
                            String strValueOf;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                            if (!((Boolean) dataCenter.get("qrcode_show", (String) Boolean.FALSE)).booleanValue()) {
                                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                                if (filter instanceof IMiddlewarePageFilter) {
                                    strValueOf = String.valueOf(filter.getMap().get("enter_from_merge"));
                                } else {
                                    strValueOf = "";
                                }
                                dataCenter.lambda$put$1("qrcode_show", Boolean.TRUE);
                                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                                HashMap map = new HashMap();
                                map.put("enter_from", strValueOf);
                                map.put("schema_type", this.a);
                                map.put("panel_name", "share_3row_panel");
                                map.put("object_id", String.valueOf(DataCenterExtensionsKt.room(dataCenter).getId()));
                                map.put("function_name", "qr_code");
                                middlewareLiveLoggerInst.sendLogNoPrefix("ug_share_client_share_function_show", map, new Object[0]);
                            }
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[PHI: r1
                          0x003c: PHI (r1v11 X.06xj) = (r1v6 X.06xj), (r1v12 X.06xj) binds: [B:13:0x003a, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public static void LIZ(X.C1787706sa r5, android.view.View r6) {
                            /*
                                r5.getClass()
                                X.06sc r3 = new X.06sc
                                r0 = 0
                                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                                java.lang.String r1 = "qr_code"
                                java.lang.String r0 = ""
                                r3.<init>(r1, r0, r2)
                                X.06RT r1 = X.C1673506aA.LIZJ()
                                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.SHARE
                                X.078W r1 = r1.LJIILIIL(r0)
                                boolean r0 = r1 instanceof X.C1819606xj
                                r4 = 0
                                if (r0 == 0) goto L24
                                X.06xj r1 = (X.C1819606xj) r1
                                if (r1 != 0) goto L3c
                            L24:
                                X.078V r1 = X.C1673506aA.LJFF()
                                boolean r0 = r1 instanceof X.C078V
                                if (r0 == 0) goto L41
                                if (r1 == 0) goto L41
                                com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r0 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.SHARE
                                X.078W r1 = r1.LJIILIIL(r0)
                            L34:
                                boolean r0 = r1 instanceof X.C1819606xj
                                if (r0 == 0) goto L43
                                X.06xj r1 = (X.C1819606xj) r1
                                if (r1 == 0) goto L43
                            L3c:
                                r0 = 1
                                r1.LJFF(r3, r0)
                                goto L43
                            L41:
                                r1 = r4
                                goto L34
                            L43:
                                X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8f
                                boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8f
                                if (r0 == 0) goto L9b
                                X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8f
                                boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8f
                                if (r0 == 0) goto L9b
                                java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8f
                                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8f
                                r2.<init>()     // Catch: java.lang.Exception -> L8f
                                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8f
                                r2.append(r0)     // Catch: java.lang.Exception -> L8f
                                java.lang.String r0 = ",2,"
                                r2.append(r0)     // Catch: java.lang.Exception -> L8f
                                java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L8f
                                r2.append(r0)     // Catch: java.lang.Exception -> L8f
                                r1 = 44
                                r2.append(r1)     // Catch: java.lang.Exception -> L8f
                                if (r6 == 0) goto L7c
                                java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L8f
                                java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8f
                            L7c:
                                r2.append(r4)     // Catch: java.lang.Exception -> L8f
                                r2.append(r1)     // Catch: java.lang.Exception -> L8f
                                r2.append(r3)     // Catch: java.lang.Exception -> L8f
                                java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8f
                                X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8f
                                r0.LIZ(r1)     // Catch: java.lang.Exception -> L8f
                                return
                            L8f:
                                r4 = move-exception
                                java.lang.String r3 = "c.b.a.li.ch.vie2.too.ToolbarQRCodeBehavior"
                                java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarQRCodeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                                java.lang.String r1 = "java/lang/Exception"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            L9b:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1787706sa.LIZ(X.06sa, android.view.View):void");
                        }
                    }, ToolbarButton.QR_CODE);
                }

                @Override // X.InterfaceC1791606tD
                public final List<InterfaceC1792606tN> LJ() {
                    Room room;
                    User owner;
                    if (!C04TP.LIZ(this.d, this.e) || ((room = (Room) this.b.get("data_room", (String) null)) != null && (owner = room.getOwner()) != null && (owner.getSecret() == 1 || (room.getRoomAuthStatus() != null && room.getRoomAuthStatus().showShare == 2)))) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new ToolbarButton[]{ToolbarButton.IM_LIST_VIRTUAL, ToolbarButton.COPY_LINK, ToolbarButton.QR_CODE});
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1792506tM);
                    Intrinsics.checkNotNullParameter(context4, "context");
                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                }
            });
        }
    }

    @Override // X.InterfaceC18579079i
    public final void init(Function1<? super String, Unit> updateFunc) {
        Intrinsics.checkNotNullParameter(updateFunc, "updateFunc");
        this.LJII = updateFunc;
        DataCenter dataCenter = this.LIZ;
        Boolean bool = Boolean.FALSE;
        Object obj = dataCenter.get("data_is_anchor", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.LIZLLL = ((Boolean) obj).booleanValue();
        Object obj2 = this.LIZ.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.LJ = ((Boolean) obj2).booleanValue();
        this.LJFF = new C1792506tM(this.LIZ);
        LIZJ();
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA = this.LJI;
        InterfaceC1772306q6<InterfaceC1792606tN> interfaceC1772306q6 = new InterfaceC1772306q6<InterfaceC1792606tN>() { // from class: X.06q5
            @Override // X.InterfaceC1792606tN
            public final String debugName() {
                return "Behavior Filter";
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
            @Override // X.InterfaceC1772306q6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZJ(X.InterfaceC1792606tN r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "button"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    boolean r0 = r5 instanceof com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton
                    if (r0 == 0) goto L2e
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl r0 = r4.a
                    X.078V r0 = r0.LIZIZ()
                    if (r0 == 0) goto L56
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r5 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton) r5
                    X.078W r3 = r0.LJIILIIL(r5)
                L17:
                    r2 = 0
                    if (r3 != 0) goto L2c
                    r1 = 1
                L1b:
                    boolean r0 = r3 instanceof X.C1771906q2
                    if (r0 == 0) goto L2b
                    X.06q2 r3 = (X.C1771906q2) r3
                    X.06q3 r0 = r3.e
                    if (r0 == 0) goto L29
                    boolean r2 = r0.Mu()
                L29:
                    r1 = r2 ^ 1
                L2b:
                    return r1
                L2c:
                    r1 = 0
                    goto L1b
                L2e:
                    boolean r0 = r5 instanceof com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton
                    if (r0 == 0) goto L41
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl r0 = r4.a
                    X.078V r0 = r0.LIZIZ()
                    if (r0 == 0) goto L56
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r5 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton) r5
                    X.078W r3 = r0.LJIIL(r5)
                    goto L17
                L41:
                    boolean r0 = r5 instanceof X.C1806206vZ
                    if (r0 == 0) goto L56
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl r0 = r4.a
                    X.078V r1 = r0.LIZIZ()
                    if (r1 == 0) goto L56
                    X.06vZ r5 = (X.C1806206vZ) r5
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r0 = r5.a
                    X.078W r3 = r1.LJIIL(r0)
                    goto L17
                L56:
                    r3 = 0
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1772206q5.LIZJ(X.06tN):boolean");
            }
        };
        c1791306tA.getClass();
        C1791206t9<T> c1791206t9 = new C1791206t9<>();
        c1791306tA.LIZIZ = c1791206t9;
        c1791206t9.LIZ.add(interfaceC1772306q6);
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA2 = this.LJI;
        final DataCenter dataCenter2 = this.LIZ;
        InterfaceC1772306q6<C1806206vZ> interfaceC1772306q62 = new InterfaceC1772306q6<C1806206vZ>(dataCenter2) { // from class: X.06tG
            @Override // X.InterfaceC1792606tN
            public final String debugName() {
                return "DynamicController";
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
            }

            @Override // X.InterfaceC1772306q6
            public final boolean LIZJ(InterfaceC1792606tN interfaceC1792606tN) {
                C1806206vZ button = (C1806206vZ) interfaceC1792606tN;
                Intrinsics.checkNotNullParameter(button, "button");
                C1807106vi c1807106vi = button.k;
                if (c1807106vi != null && c1807106vi.LIZ == 2) {
                    return true;
                }
                return false;
            }
        };
        c1791306tA2.getClass();
        c1791306tA2.LIZJ.LIZ.add(interfaceC1772306q62);
        LIZLLL();
        Object obj3 = this.LIZ.get("data_is_anchor", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        final boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        this.LIZLLL = zBooleanValue;
        C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA3 = this.LJI;
        final DataCenter dataCenter3 = this.LIZ;
        InterfaceC1792106tI<C1806206vZ> interfaceC1792106tI = new InterfaceC1792106tI<C1806206vZ>(dataCenter3, zBooleanValue) { // from class: X.06vb
            public final DataCenter LIZ;
            public final boolean LIZIZ;
            public final ArrayList<InterfaceC1806806vf> LIZJ;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:105:0x01f2  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x01ed A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:90:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x01d2  */
            @Override // X.InterfaceC1792106tI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1806206vZ LIZ(X.InterfaceC1792606tN r11) {
                /*
                    Method dump skipped, instructions count: 510
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1806406vb.LIZ(X.06tN):X.06vZ");
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                this.LIZ = dataCenter3;
                this.LIZIZ = zBooleanValue;
                ArrayList<InterfaceC1806806vf> arrayList = new ArrayList<>();
                this.LIZJ = arrayList;
                arrayList.add(new InterfaceC1806806vf(zBooleanValue) { // from class: X.06vc
                    public final boolean LIZ;

                    {
                        this.LIZ = zBooleanValue;
                    }

                    @Override // X.InterfaceC1806806vf
                    public final boolean LIZ(C1806206vZ model, DataCenter dataCenter4) {
                        int i;
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
                        if (!new SSettingKey<Boolean>() { // from class: X.06vh
                            {
                                Boolean bool2 = Boolean.FALSE;
                            }
                        }.getValue().booleanValue() || this.LIZ) {
                            return false;
                        }
                        if ((new SettingKey<Boolean>() { // from class: X.06vg
                            {
                                Boolean bool2 = Boolean.TRUE;
                            }
                        }.getValue().booleanValue() && ((i = model.h) == -1 || i == 0 || ToolbarButton.SHARE_TO_DAILY.getId() == -1)) || model.h != ToolbarButton.SHARE_TO_DAILY.getId()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1806806vf
                    public final C1806206vZ LIZIZ(C1806206vZ model, DataCenter dataCenter4) {
                        int i;
                        int i2;
                        User owner;
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
                        Room room = DataCenterExtensionsKt.room(dataCenter4);
                        if (room != null) {
                            i = room.visibilityRange;
                        } else {
                            i = 0;
                        }
                        if (i != 0 || ((room != null && (owner = room.getOwner()) != null && owner.getSecret() == 1) || C0C7H.LJIIJ().LJIIL())) {
                            C1807106vi c1807106vi = model.k;
                            if (c1807106vi == null || (i2 = c1807106vi.LIZ) == 0 || i2 == 1) {
                                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11af40);
                                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                model.k = new C1807106vi(3, "LOCAL_CONFIG", strLJJIII);
                            }
                            return model;
                        }
                        return model;
                    }
                });
            }

            public final void LIZIZ(C1806206vZ c1806206vZ, C1673606aB c1673606aB) {
                String string;
                if (this.LIZIZ) {
                    c1806206vZ.c = c1673606aB.i.getBroadcastDrawableFolded();
                    Application applicationLIZ = C442650HHg.LIZ();
                    if (applicationLIZ == null || (string = applicationLIZ.getString(c1673606aB.i.getBroadcastTitleId())) == null) {
                        string = "";
                    }
                    c1806206vZ.g = string;
                    return;
                }
                c1806206vZ.c = c1673606aB.i.getDrawableFolded();
                String strLJI = c1673606aB.LJI();
                Intrinsics.checkNotNullExpressionValue(strLJI, "showContent(...)");
                c1806206vZ.LJI(strLJI);
            }
        };
        c1791306tA3.getClass();
        C1791806tF<T, R> c1791806tF = c1791306tA3.LJ;
        c1791806tF.getClass();
        c1791806tF.LIZ = interfaceC1792106tI;
    }

    public AudienceMoreDialogDataManagerImpl(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = dataCenter;
        this.LIZIZ = context;
        this.LIZJ = new CompositeDisposable();
        this.LJ = true;
        this.LJI = new C1791306tA<>();
    }
}

package X;

import Y.ACListenerS1S1200000_3;
import Y.AConsumerS173S0000000_2;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS324S0200000_3;
import Y.AObjectS486S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.ViewUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostMarketing;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.AnchorFansGroupPopEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.permission.mapping.ToolbarButtonAuthKeyMapping;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnchorToolbarButtonMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarDisableController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogManagerService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseWidgetBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarTransformWidgetBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.helper.ManageRoomButtonHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAnchorWelfareBehavior;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_NEW_MORE_PANEL;
import com.bytedance.android.livesdk.config.LIVE_NEW_ROOM_AUTH_CONTROLLER;
import com.bytedance.android.livesdk.config.LIVE_NEW_ROOM_AUTH_GRAY_BUGFIX;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.interactivity.api.IRoomNoticeService;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.message.model.AnchorCommonBubbleMessage;
import com.bytedance.android.livesdk.message.model.CornerReachMessage;
import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage;
import com.bytedance.android.livesdk.model.DislikeConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.android.livesdk.room.compatibility.commerce.ToolbarCommerceAnchorInMoreBehavior;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.IDataCenterInject;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.079b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC18572079b extends AbstractC1799506uU implements Observer<KVData>, OnMessageListener, AnonymousClass0681 {
    public Disposable A;
    public C18574079d B;
    public final boolean C;
    public C18557078m D;
    public boolean E;
    public AudienceMoreDialogManagerService F;
    public boolean G;
    public C18596079z H;
    public final Set<ToolbarButton> b;
    public final List<ToolbarButton> c;
    public final List<ToolbarButton> d;
    public final List<ExtendedToolbarButton> e;
    public DataCenter f;
    public Dialog g;
    public long h;
    public View i;
    public View j;
    public final Context k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public View f1240m;
    public CompositeDisposable n;
    public IMessageManager o;
    public Room p;
    public boolean q;
    public C078W r;
    public C06RM s;

    /* renamed from: t, reason: collision with root package name */
    public ToolbarTransformWidgetBehavior f1241t;
    public ToolbarGroupPurchaseWidgetBehavior u;
    public C1862707Be v;
    public ToolbarAnchorWelfareBehavior w;
    public LiveMode x;
    public C078W y;
    public final C18573079c z;

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id._4p__res_0x7f0ac739;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public void LLLLLLIL(View itemView, final DataCenter dataCenter) {
        boolean z;
        super.LLLLLLIL(itemView, dataCenter);
        this.G = false;
        this.f = dataCenter;
        this.x = (LiveMode) dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        this.f1240m = itemView;
        AObjectS324S0200000_3 aObjectS324S0200000_3 = new AObjectS324S0200000_3(this, dataCenter, 4);
        if (ToolbarLoadTimeStatsVM.Companion.LIZJ() > 0) {
            aObjectS324S0200000_3.invoke();
        }
        this.H = new C18596079z();
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4p__res_0x7f0ac739);
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue();
        this.l = zBooleanValue;
        if (C18581079k.LIZ(zBooleanValue)) {
            AudienceMoreDialogManagerService audienceMoreDialogManagerService = new AudienceMoreDialogManagerService(this.k, dataCenter);
            this.F = audienceMoreDialogManagerService;
            audienceMoreDialogManagerService.LJ();
        } else if (this.l && LIVE_ANCHOR_NEW_MORE_PANEL.INSTANCE.getValue().booleanValue()) {
            final Context context = this.k;
            AudienceMoreDialogManagerService audienceMoreDialogManagerService2 = new AudienceMoreDialogManagerService(context, dataCenter) { // from class: X.079e
                public final String LJII;
                public final ToolbarDisableController LJIIIIZZ;
                public final boolean LJIIIZ;
                public final C06T0 LJIIJ;

                @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogManagerService
                public final InterfaceC18579079i LIZIZ() {
                    return this.LJIIJ;
                }

                @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogManagerService
                public final String LIZJ() {
                    return this.LJII;
                }

                @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogManagerService
                public final boolean LIZLLL() {
                    return this.LJIIIZ;
                }

                @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogManagerService
                public final CommonStandardBottomDialog LIZ() {
                    AnchorToolbarButtonMoreDialog anchorToolbarButtonMoreDialog = new AnchorToolbarButtonMoreDialog(this.LIZIZ, !this.LIZLLL);
                    anchorToolbarButtonMoreDialog.setToolbarDisableController(this.LJIIIIZZ);
                    return anchorToolbarButtonMoreDialog;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.06T0] */
                {
                    super(context, dataCenter);
                    Intrinsics.checkNotNullParameter(dataCenter, "dc");
                    Intrinsics.checkNotNullParameter(context, "ctx");
                    this.LJII = "AnchorMoreDialogManagerService";
                    this.LJIIIIZZ = new ToolbarDisableController(this.LIZIZ);
                    this.LJIIIZ = true;
                    this.LJIIJ = new AudienceMoreDialogDataManagerImpl(this.LIZIZ, this.LIZ) { // from class: X.06T0
                        public final Context LJIIIIZZ;

                        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl
                        public final void LIZLLL() {
                            if (DataCenterExtensionsKt.isBroadcastMedia(this.LIZ) || !LiveFlavorUtils.isDouyin) {
                                super.LIZLLL();
                            }
                        }

                        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogDataManagerImpl
                        public final void LIZJ() {
                            final C1792506tM c1792506tM = this.LJFF;
                            if (c1792506tM == null) {
                                return;
                            }
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06uk
                                public final ArrayList<ToolbarButton> h;

                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    ArrayList<ToolbarButton> arrayList = this.h;
                                    C1713006gX.LIZLLL().getClass();
                                    arrayList.addAll(((C07AX) C19845312e0.LIZIZ(C07AX.class)).LIZJ(this.b));
                                }

                                /* JADX WARN: Removed duplicated region for block: B:90:0x00fe A[SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:92:0x00d4 A[SYNTHETIC] */
                                @Override // X.InterfaceC1791606tD
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.util.List<X.InterfaceC1792606tN> LJ() {
                                    /*
                                        Method dump skipped, instructions count: 467
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1801106uk.LJ():java.util.List");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                    this.h = new ArrayList<>();
                                }
                            });
                            this.LJI.LIZ(new C06T1(c1792506tM));
                            this.LJI.LIZ(new C1817106xK(c1792506tM));
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06RU
                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    ArrayList arrayList = new ArrayList();
                                    C06RT c06rtLIZJ = C1673506aA.LIZJ();
                                    if ((c06rtLIZJ instanceof C06RT) && c06rtLIZJ != null) {
                                        Iterator it = ((ArrayList) c06rtLIZJ.LJJIJIIJI(Panel.MORE)).iterator();
                                        while (it.hasNext()) {
                                            C06RS c06rs = (C06RS) it.next();
                                            UtilityKotlinExtentionsKt.LIZLLL(arrayList, c06rs.a, c06rs.LIZLLL());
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
                            this.LJI.LIZ(new C06RW(this.LJIIIIZZ, c1792506tM) { // from class: X.06QW
                                public final Context h;

                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    ArrayList arrayList = new ArrayList();
                                    if (C1139704Rc.LIZ()) {
                                        arrayList.add(ToolbarButton.FLOW_FEEDBACK);
                                    }
                                    return arrayList;
                                }

                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    C1673506aA.LIZJ().LIZJ(new C06P8(this.h), ToolbarButton.FLOW_FEEDBACK);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    this.h = context;
                                }
                            });
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06Q0
                                public final C06PJ h;

                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.UNION_LIVE);
                                }

                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    InterfaceC1702406ep<InterfaceC1646006Pv> interfaceC1702406epYn1;
                                    InterfaceC1646006Pv value;
                                    InterfaceC1702406ep<Boolean> enable;
                                    ArrayList arrayList = new ArrayList();
                                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
                                    if (roomContextLIZLLL != null && (interfaceC1702406epYn1 = roomContextLIZLLL.Yn1()) != null && (value = interfaceC1702406epYn1.getValue()) != null && (enable = value.getEnable()) != null && Intrinsics.areEqual(enable.getValue(), Boolean.TRUE)) {
                                        arrayList.add(ToolbarButton.UNION_LIVE);
                                    }
                                    return arrayList;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                    this.h = new C06PJ();
                                }
                            });
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06Q2
                                public final C06PO h;

                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    ArrayList arrayList = new ArrayList();
                                    if (C06Q3.LIZ.getValue().intValue() >= 2) {
                                        arrayList.add(ToolbarButton.STABLE_MODE);
                                    }
                                    return arrayList;
                                }

                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    if (C06Q3.LIZ.getValue().intValue() >= 2) {
                                        C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.STABLE_MODE);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Type inference failed for: r0v1, types: [X.06PO] */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                    this.h = new C078W() { // from class: X.06PO
                                        @Override // X.C078W
                                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter2);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void j0(View view, DataCenter dataCenter2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter2);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void onDialogClose() {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void onHide(boolean z2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z2);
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
                                                OperateMonitor.onClick(view, C06PO.class.getName());
                                                LIZ(this, view);
                                            }
                                        }

                                        public static void LIZ(C06PO c06po, View view) {
                                            String simpleName;
                                            Room currentRoom;
                                            c06po.getClass();
                                            IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                                            if (iBroadcastService != null) {
                                                iBroadcastService.openStableModeDialog("more_panel");
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                                            if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
                                                linkedHashMap.put("room_id", String.valueOf(currentRoom.getId()));
                                                linkedHashMap.put("anchor_id", currentRoom.getAnchorId());
                                            }
                                            linkedHashMap.put("icon_type", "live_stable_mode");
                                            C2359291HGy.LIZLLL().sendLog("livesdk_more_function_panel_icon_click", linkedHashMap, C274780Aj3.class);
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(c06po.toString());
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
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.AnchorStableModeBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_AnchorStableModeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    };
                                }
                            });
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06T2
                                public final C1799306uS h;

                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    ArrayList arrayList = new ArrayList();
                                    C04YF c04yf = MiddlewareRoomContext.y8;
                                    DataCenter dataCenter2 = this.b;
                                    c04yf.getClass();
                                    MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter2);
                                    if (middlewareRoomContextLIZ != null && C1917407Wf.LIZ(middlewareRoomContextLIZ)) {
                                        arrayList.add(ToolbarButton.ANCHOR_CHAT_CHANNEL);
                                    }
                                    return arrayList;
                                }

                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    C04YF c04yf = MiddlewareRoomContext.y8;
                                    DataCenter dataCenter2 = this.b;
                                    c04yf.getClass();
                                    if (C04YF.LIZ(0L, dataCenter2) != null) {
                                        C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.ANCHOR_CHAT_CHANNEL);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Type inference failed for: r0v1, types: [X.06uS] */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                    this.h = new AbstractC1799506uU() { // from class: X.06uS
                                        public DataCenter b;
                                        public final String c = C1799406uT.LIZ.getValue().LJFF();

                                        @Override // X.AbstractC1799506uU
                                        public final int LJ() {
                                            return R.id._4p__res_0x7f0ac739;
                                        }

                                        @Override // X.AbstractC1799506uU, X.C078W
                                        public final boolean showRedDot() {
                                            InterfaceC1443380nYT broadcastDotManager;
                                            InterfaceC1443380nYT broadcastDotManager2;
                                            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                            if (iBroadcastService == null || (broadcastDotManager = iBroadcastService.getBroadcastDotManager()) == null || !Intrinsics.areEqual(broadcastDotManager.LIZIZ("room_toolbar_anchor_more", "3061", new WeakReference<>(this)), Boolean.TRUE)) {
                                                return false;
                                            }
                                            IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                            if (iBroadcastService2 != null && (broadcastDotManager2 = iBroadcastService2.getBroadcastDotManager()) != null) {
                                                broadcastDotManager2.LIZLLL("room_toolbar_anchor_more", "3061");
                                                return true;
                                            }
                                            return true;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LJFF(this, view);
                                            } else {
                                                OperateMonitor.onClick(view, C1799306uS.class.getName());
                                                LJFF(this, view);
                                            }
                                        }

                                        public static void LJI(String str) {
                                            Room currentRoom;
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                                            if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
                                                linkedHashMap.put("room_id", String.valueOf(currentRoom.getId()));
                                                linkedHashMap.put("anchor_id", currentRoom.getAnchorId());
                                                linkedHashMap.put("live_type", currentRoom.getStreamType().sceneName);
                                            }
                                            linkedHashMap.put("icon_type", "chat_channel");
                                            C2359291HGy.LIZLLL().sendLog(str, linkedHashMap, C274780Aj3.class);
                                        }

                                        @Override // X.AbstractC1799506uU, X.C078W
                                        public final void LLLLLLIL(View view, DataCenter dataCenter2) {
                                            Intrinsics.checkNotNullParameter(view, "view");
                                            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                                            super.LLLLLLIL(view, dataCenter2);
                                            LJI("livesdk_more_function_chat_channel_icon_show");
                                            this.b = dataCenter2;
                                        }

                                        public static void LJFF(C1799306uS c1799306uS, View view) {
                                            String strLIZ;
                                            IBaseLiveActionHandler iBaseLiveActionHandler;
                                            Context context2;
                                            InterfaceC1443380nYT broadcastDotManager;
                                            c1799306uS.getClass();
                                            String simpleName = null;
                                            if (C04YG.LIZLLL(RoomContext.R9, c1799306uS.b, 0L, 2) != null) {
                                                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                                if (iBroadcastService != null && (broadcastDotManager = iBroadcastService.getBroadcastDotManager()) != null) {
                                                    broadcastDotManager.LIZJ("room_toolbar_anchor_more", "3061");
                                                }
                                                LJI("livesdk_more_function_chat_channel_icon_click");
                                                String str = c1799306uS.c;
                                                if (str != null && (strLIZ = C652102Zo.LIZ(str, "more_function_panel")) != null && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)) != null) {
                                                    if (view != null) {
                                                        context2 = view.getContext();
                                                    } else {
                                                        context2 = null;
                                                    }
                                                    iBaseLiveActionHandler.handle(context2, strLIZ);
                                                }
                                            }
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ2 = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(c1799306uS.toString());
                                                    sb.append(',');
                                                    if (view != null) {
                                                        simpleName = view.getClass().getSimpleName();
                                                    }
                                                    sb.append(simpleName);
                                                    sb.append(',');
                                                    sb.append(strLIZ2);
                                                    C0XNL.LIZJ.LIZ(sb.toString());
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorChannelBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorChannelBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    };
                                }
                            });
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06QC
                                public final C06QB h;

                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.LINKMIC_ANNOUNCE);
                                }

                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    ArrayList arrayList = new ArrayList();
                                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                    if (iInteractService != null && iInteractService.isCanShowLinkmicAnnounce(true)) {
                                        arrayList.add(ToolbarButton.LINKMIC_ANNOUNCE);
                                    }
                                    return arrayList;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Type inference failed for: r0v1, types: [X.06QB] */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                    this.h = new C078W() { // from class: X.06QB
                                        @Override // X.C078W
                                        public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter2);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void j0(View view, DataCenter dataCenter2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter2);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void onDialogClose() {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                                        }

                                        @Override // X.C078W
                                        public final /* synthetic */ void onHide(boolean z2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z2);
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
                                            RedDot redDot = C1770006pj.LIZ;
                                            return C1770006pj.LJJ;
                                        }

                                        @Override // X.C078W
                                        public final boolean showRedDot() {
                                            InterfaceC1162204Zt<Room> room;
                                            Room value;
                                            String anchorAbValue = null;
                                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                                                anchorAbValue = value.getAnchorAbValue("live_chatroom_announce_image_enable");
                                            }
                                            if (Intrinsics.areEqual(anchorAbValue, "true")) {
                                                Boolean boolLIZ = LivePluginProperties.LJJIIJ.LIZ();
                                                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                                                return boolLIZ.booleanValue();
                                            }
                                            Boolean boolLIZ2 = LivePluginProperties.LJJIII.LIZ();
                                            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
                                            return boolLIZ2.booleanValue();
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view);
                                            } else {
                                                OperateMonitor.onClick(view, C06QB.class.getName());
                                                LIZ(this, view);
                                            }
                                        }

                                        public static void LIZ(C06QB c06qb, View view) {
                                            Context context2;
                                            String anchorAbValue;
                                            InterfaceC1162204Zt<Room> room;
                                            Room value;
                                            c06qb.getClass();
                                            String simpleName = null;
                                            if (view != null) {
                                                context2 = view.getContext();
                                            } else {
                                                context2 = null;
                                            }
                                            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context2);
                                            if (fragmentActivityLIZIZ != null) {
                                                C0BP6.LIZIZ(fragmentActivityLIZIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "more_panel")));
                                            }
                                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                                                anchorAbValue = value.getAnchorAbValue("live_chatroom_announce_image_enable");
                                            } else {
                                                anchorAbValue = null;
                                            }
                                            if (Intrinsics.areEqual(anchorAbValue, "true")) {
                                                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIIJ;
                                                Boolean bool2 = Boolean.FALSE;
                                                pluginProperty.getClass();
                                                C289910BHu.LJ(pluginProperty, bool2);
                                            } else {
                                                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LJJIII;
                                                Boolean bool3 = Boolean.FALSE;
                                                pluginProperty2.getClass();
                                                C289910BHu.LJ(pluginProperty2, bool3);
                                            }
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(c06qb.toString());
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
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarLinkmicAnnounceBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarLinkmicAnnounceBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    };
                                }
                            });
                            if (!C1654106Sy.LIZ.getValue().booleanValue()) {
                                C1791306tA<InterfaceC1792606tN, C1806206vZ> c1791306tA = this.LJI;
                                final Context context2 = this.LIZIZ;
                                final DataCenter dataCenter2 = this.LIZ;
                                c1791306tA.LIZ(new C06RW(c1792506tM, context2, dataCenter2) { // from class: X.07GM
                                    public final C1654006Sx h;

                                    @Override // X.C06RW, X.InterfaceC1791606tD
                                    public final void LIZLLL() {
                                    }

                                    @Override // X.C06RW, X.InterfaceC1791606tD
                                    public final void onLoad() {
                                        C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.OPEN_PLATFORM_MINI_APP_MORE);
                                    }

                                    @Override // X.InterfaceC1791606tD
                                    public final List<InterfaceC1792606tN> LJ() {
                                        C1462200o2p c1462200o2pLIZ;
                                        InterfaceC1162304Zu interfaceC1162304Zu;
                                        C07GN c07gn;
                                        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                                        ArrayList arrayList = new ArrayList();
                                        C1462200o2p.o.getClass();
                                        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
                                        if ((c1462200o2pLIZ2 == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ2.Zk1()) == null || interfaceC1162704ZyZk1.getValue() == null) && (c1462200o2pLIZ = C1461930o2O.LIZ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462200o2pLIZ.i.LIZ(c1462200o2pLIZ, C1462200o2p.p[3])) != null && (c07gn = (C07GN) interfaceC1162304Zu.getValue()) != null && c07gn.LIZ) {
                                            arrayList.add(ToolbarButton.OPEN_PLATFORM_MINI_APP_MORE);
                                        }
                                        return arrayList;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(c1792506tM);
                                        Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                        Intrinsics.checkNotNullParameter(context2, "ctx");
                                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                                        this.h = new C1654006Sx(context2, dataCenter2);
                                    }
                                });
                            }
                            this.LJI.LIZ(new C06RW(c1792506tM) { // from class: X.06QR
                                @Override // X.C06RW, X.InterfaceC1791606tD
                                public final void onLoad() {
                                    C1673506aA.LIZJ().LIZJ(new C078W() { // from class: X.06Po
                                        public boolean a;
                                        public DataCenter b;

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
                                        public final /* synthetic */ void onHide(boolean z2) {
                                            IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z2);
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
                                        public final boolean showRedDot() {
                                            return false;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                LIZ(this, view);
                                            } else {
                                                OperateMonitor.onClick(view, C1645306Po.class.getName());
                                                LIZ(this, view);
                                            }
                                        }

                                        @Override // X.C078W
                                        public final void j0(View view, DataCenter dataCenter3) {
                                            Intrinsics.checkNotNullParameter(view, "view");
                                            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                                            IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                                            this.b = null;
                                            this.a = false;
                                        }

                                        @Override // X.C078W
                                        public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                                            Intrinsics.checkNotNullParameter(view, "view");
                                            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                                            IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                                            this.b = dataCenter3;
                                            if (!this.a) {
                                                C2359291HGy.LIZLLL().sendLog("livesdk_more_function_screen_assistant_icon_show", MapsKt__MapsKt.emptyMap(), Room.class);
                                                this.a = true;
                                            }
                                        }

                                        public static void LIZ(C1645306Po c1645306Po, View view) {
                                            Context context3;
                                            String simpleName = null;
                                            if (view != null) {
                                                c1645306Po.getClass();
                                                context3 = view.getContext();
                                            } else {
                                                context3 = null;
                                            }
                                            SelectedMsgABHelper.LJI(context3, c1645306Po.b, "more_function_panel", SelectedMsgABHelper.LIZIZ().LJII);
                                            C2359291HGy.LIZLLL().sendLog("livesdk_more_function_screen_assistant_icon_click", MapsKt__MapsKt.emptyMap(), Room.class);
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    String strLIZ = v2.LIZ();
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(",2,");
                                                    sb.append(c1645306Po.toString());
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
                                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAnchorAIHelperBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarAnchorAIHelperBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    }, ToolbarButton.PUBLIC_SCREEN_AI_HELPER);
                                }

                                @Override // X.InterfaceC1791606tD
                                public final List<InterfaceC1792606tN> LJ() {
                                    Room room = DataCenterExtensionsKt.room(this.b);
                                    if (SelectedMsgABHelper.LIZ(this.d, room, DataCenterExtensionsKt.getLiveMode(this.b)) && SelectedMsgABHelper.LIZJ(room)) {
                                        return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.PUBLIC_SCREEN_AI_HELPER);
                                    }
                                    return CollectionsKt__CollectionsKt.emptyList();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1792506tM);
                                    Intrinsics.checkNotNullParameter(c1792506tM, "env");
                                }
                            });
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(ctx, dc);
                            Intrinsics.checkNotNullParameter(dc, "dc");
                            Intrinsics.checkNotNullParameter(ctx, "ctx");
                            this.LJIIIIZZ = ctx;
                        }
                    };
                }
            };
            this.F = audienceMoreDialogManagerService2;
            audienceMoreDialogManagerService2.LJ();
        }
        View view = this.j;
        if ((C07C6.LIZ(this.l) || C07C6.LIZIZ(this.l)) && (view instanceof RedDotView)) {
            if (this.l) {
                ((RedDotView) view).LJIIIIZZ(new RedDot("anchor_more", -1, 3, 0, -1), null, null, null);
            } else {
                ((RedDotView) view).LJIIIIZZ(C1770006pj.LIZLLL, null, null, null);
            }
        }
        if (C07C6.LIZIZ(this.l)) {
            this.h = C07B0.LIZ.LIZ().longValue();
        }
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4nx_res_0x7f0ac6d8);
        C06QM c06qm = C06QM.LIZ;
        this.B = new C18574079d(c06qm.getValue().LIZIZ(), c06qm.getValue().LIZ());
        this.D = new C18557078m();
        C18573079c c18573079c = this.z;
        c18573079c.getClass();
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        c18573079c.LJIIJJI = itemView;
        c18573079c.LJIIL = dataCenter;
        this.f = dataCenter;
        KeyEvent.Callback callback = this.g;
        if (callback != null) {
            ((IDataCenterInject) callback).setDataCenter(dataCenter);
        }
        this.n = new CompositeDisposable();
        Room room = (Room) dataCenter.get("data_room");
        this.p = (Room) dataCenter.get("data_room", (String) null);
        dataCenter.observe("cmd_toolbar_click_filter", this);
        dataCenter.observe("cmd_dismiss_anchor_more_dialog", this);
        dataCenter.observe("cmd_show_aud_backtrack_finished_popup", this);
        dataCenter.observe("data_hide_screen", this);
        dataCenter.observe("cmd_toolbar_star_graph_visible", this);
        dataCenter.observe("cmd_toolbar_click_update_red_dot", this);
        this.n.add(RxBus.LIZJ().LIZIZ(ToolbarClearScreenEvent.class).subscribe(new AConsumerS91S0100000_3(this, 424)));
        if (this.n == null) {
            this.n = new CompositeDisposable();
        }
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.add(RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS91S0100000_3(this, 428)));
        }
        if (this.n == null) {
            this.n = new CompositeDisposable();
        }
        CompositeDisposable compositeDisposable2 = this.n;
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(RxBus.LIZJ().LIZIZ(C1228104kW.class).subscribe(new AConsumerS91S0100000_3(this, 429)));
        }
        List<ToolbarButton> arrayList = new ArrayList<>();
        if (!this.l) {
            C1713006gX.LIZLLL().LJFF().LJFF(dataCenter, arrayList);
        } else {
            C1713006gX.LIZLLL().getClass();
            arrayList = ((C07AX) C19845312e0.LIZIZ(C07AX.class)).LIZJ(dataCenter);
        }
        this.b.addAll(arrayList);
        if (((HashSet) this.b).contains(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE)) {
            dataCenter.lambda$put$1("data_dou_plus_share_entry_enable", bool);
        }
        if (!this.l) {
            C1713006gX.LIZLLL().LJFF().LIZJ();
            C1713006gX.LIZLLL().LJFF().LJ(this.e, this.C);
            IMessageManager iMessageManager = (IMessageManager) this.f.get("data_message_manager", (String) null);
            this.o = iMessageManager;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.CORNER_REACH_MESSAGE.getIntType(), this);
                this.o.addMessageListener(MessageType.TEMP_STATE_AREA_MESSAGE.getIntType(), this);
                if (UserSetting.LIZ()) {
                    this.o.addMessageListener(MessageType.ADMIN_PRIVILEGE_CHANGE.getIntType(), this);
                }
            }
            this.f.observe("data_is_portrait", this);
        } else {
            IMessageManager iMessageManager2 = (IMessageManager) this.f.get("data_message_manager", (String) null);
            this.o = iMessageManager2;
            if (iMessageManager2 != null) {
                iMessageManager2.addMessageListener(MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType(), this);
            }
        }
        if (LiveFlavorUtils.isDouyin || !this.l) {
            CompositeDisposable compositeDisposable3 = this.n;
            Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1460290nzk.class);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLIZIZ.compose(new C945080aal());
            AConsumerS91S0100000_3 aConsumerS91S0100000_3 = new AConsumerS91S0100000_3(this, 425);
            AConsumerS173S0000000_2 aConsumerS173S0000000_2 = RxUtil.LIZIZ;
            compositeDisposable3.add(observableCompose.subscribe(aConsumerS91S0100000_3, aConsumerS173S0000000_2));
            this.n.add(RxBus.LIZJ().LIZIZ(C18583079m.class).compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 427), aConsumerS173S0000000_2));
        }
        C1805606vT c1805606vT = C1806106vY.LIZ;
        ArrayList arrayList2 = new ArrayList(((HashSet) this.b).size());
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            arrayList2.add(((ToolbarButton) it.next()).name());
        }
        c1805606vT.LJ(arrayList2);
        LJIILIIL();
        boolean z2 = this.l;
        String str = ProfileManager.VERSION;
        if (z2) {
            if (this.k instanceof FragmentActivity) {
                Boolean bool2 = Boolean.FALSE;
                if (((Boolean) dataCenter.get("data_room_audio_comment_anchor_show", (String) bool2)).booleanValue() && !LivePluginProperties.TIPS_HAS_SHOWN_AUDIO_COMMENT_BROADCAST.LIZ().booleanValue() && !C1575520qzb.LIZ(this.p.getRoomAuthStatus())) {
                    this.n.add(((InterfaceC1419010mvA) Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 407)));
                } else if (C07S2.LIZ.getValue().booleanValue() && !LivePluginProperties.LIVE_BROADCAST_WINDOW_HAS_POPUP.LIZ().booleanValue() && !LivePluginProperties.LIVE_FIRST_TIME_TO_START.LIZ().booleanValue() && this.p.getStreamType() == LiveMode.AUDIO) {
                    this.n.add(((InterfaceC1419010mvA) Single.timer(180L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 408)));
                } else if (!LivePluginProperties.LIVE_BROADCAST_ADMIN_PIN_POPUP.LIZ().booleanValue() && ProfileManager.VERSION.equals(this.p.getAnchorAbValue("admin_pin_ab_group"))) {
                    this.n.add(((InterfaceC1419010mvA) Single.timer(90L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 410)));
                } else if ((C1433340nIH.LIZ(this.x) && Intrinsics.areEqual(LivePluginProperties.LIVE_BROADCAST_RESTART_POPUP_HAS_SHOW.LIZ(), bool2) && (new SSettingKey<Boolean>() { // from class: X.079t
                    {
                        Boolean bool3 = Boolean.TRUE;
                    }
                }.getValue().booleanValue() || LivePluginProperties.LIVE_BROADCAST_START_CONTINUE.LIZ().booleanValue())) || (C1433340nIH.LIZIZ(this.x) && Intrinsics.areEqual(LivePluginProperties.LIVE_BROADCAST_RESTART_POPUP_HAS_SHOW.LIZ(), bool2) && (new SSettingKey<Boolean>() { // from class: X.079t
                    {
                        Boolean bool3 = Boolean.TRUE;
                    }
                }.getValue().booleanValue() || LivePluginProperties.LIVE_BROADCAST_START_CONTINUE.LIZ().booleanValue()))) {
                    this.n.add(((InterfaceC1419010mvA) Single.timer(120L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 412)));
                }
                this.n.add(((InterfaceC1419010mvA) Single.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 413)));
                if (C07Y3.LIZ.LIZ().booleanValue()) {
                    this.n.add(RxBus.LIZJ().LIZIZ(C18582079l.class).subscribe(new AConsumerS91S0100000_3(this, 415)));
                }
                if (LiveFlavorUtils.isDouyin) {
                    String secUid = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid();
                    if (DouPlusUtil.LJII(secUid).LIZ().longValue() >= 1) {
                        CompositeDisposable compositeDisposable4 = this.n;
                        JSONObject clientDouPlusPopupSettings = ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).getClientDouPlusPopupSettings();
                        int iOptInt = clientDouPlusPopupSettings == null ? 5 : clientDouPlusPopupSettings.optInt("douplus_live_bubble_coupon_delay_mins", 5);
                        TimeUnit timeUnit = TimeUnit.MINUTES;
                        compositeDisposable4.add(((InterfaceC1419010mvA) Single.timer(iOptInt, timeUnit).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 418)));
                        this.n.add(((InterfaceC1419010mvA) Single.timer(((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).getClientDouPlusPopupSettings() != null ? r1.optInt("douplus_live_bubble_delay_mins", 5) : 5, timeUnit).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 419)));
                    }
                    C289910BHu.LJ(DouPlusUtil.LJII(secUid), Long.valueOf(DouPlusUtil.LJII(secUid).LIZ().longValue() + 1));
                }
            }
        } else if (C1952607e5.LJFF(room, false)) {
            if (LivePluginProperties.LIVE_SHOW_BACKTRACE_TIP_POPUP.LIZ().booleanValue()) {
                this.n.add(((InterfaceC1419010mvA) Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.k))).LIZ(new AConsumerS91S0100000_3(this, 420)));
            }
        } else if (C940140aSn.LIZIZ() && ((!(z = LiveFlavorUtils.isDouyin) || !C271970AeW.LIZ() || ((!SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJ(C271970AeW.LIZ, true)) && C271970AeW.LIZIZ != 2)) && z && C274600Ail.LJ())) {
            SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJ(C274600Ail.LIZJ, true);
        }
        this.q = false;
        C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this);
        if (this.l) {
            if (!NewCommonSlotOpt.LIZIZ()) {
                LJIIL();
            }
            if (!NewCommonSlotOpt.LIZIZ()) {
                if (C277080Aml.LJIIIIZZ(this.x)) {
                    if (this.f1241t == null) {
                        this.f1241t = new ToolbarTransformWidgetBehavior(this.k, dataCenter, true);
                    }
                    C1673506aA.LIZJ().LIZJ(this.f1241t, ToolbarButton.TRANSFORM_WIDGET_MORE);
                }
                if (AnonymousClass0786.LIZ(this.x)) {
                    if (this.u == null) {
                        this.u = new ToolbarGroupPurchaseWidgetBehavior(true);
                    }
                    C1673506aA.LIZJ().LIZJ(this.u, ToolbarButton.GROUP_PURCHASE_MORE);
                }
            }
            if (C06TQ.LIZ().booleanValue() && this.l && !NewCommonSlotOpt.LIZIZ()) {
                if (this.w == null) {
                    this.w = new ToolbarAnchorWelfareBehavior(true);
                }
                C1673506aA.LIZJ().LIZJ(this.w, ToolbarButton.WELFARE_FOLD);
            }
            if (this.x == LiveMode.VIDEO && C0PM4.LIZ.getValue().getLive_anchor_clarity_open()) {
                if (this.v == null) {
                    this.v = new C1862707Be();
                }
                C1673506aA.LIZJ().LIZIZ(ToolbarButton.IN_ROOM_RESOLUTION.extended(), this.v);
            }
            LivePluginSPIManager.LJFF.getClass();
            C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
            c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.078l
                @Override // X.InterfaceC2320531Flg
                public final void onSuccess(String str2) {
                    AbstractC18572079b abstractC18572079b = this.LIZ;
                    if (abstractC18572079b.y == null) {
                        abstractC18572079b.y = C1800806uh.LIZ(ToolbarButton.ROOM_INTRO);
                    }
                    C1673506aA.LIZJ().LIZJ(this.LIZ.y, ToolbarButton.ROOM_INTRO);
                }
            });
            c2320511Fle.LIZ();
            c2320511Fle.LIZIZ();
            c2320511Fle.LIZJ();
            Room room2 = this.p;
            if (room2 != null && room2.isMediaRoom()) {
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.ROOM_NOTICE.extended();
                final Room room3 = this.p;
                c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, new C078W(room3) { // from class: X.06Q7
                    public final Room a;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void LLLLLLIL(View view2, DataCenter dataCenter2) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view2, dataCenter2);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view2, DataCenter dataCenter2) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view2, dataCenter2);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z3);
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
                        this.a = room3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, C06Q7.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(C06Q7 c06q7, View view2) {
                        Context context2;
                        c06q7.getClass();
                        String simpleName = null;
                        if (view2 != null) {
                            context2 = view2.getContext();
                        } else {
                            context2 = null;
                        }
                        Activity requestActivity = ViewUtils.getRequestActivity(context2);
                        if (requestActivity != null && (requestActivity instanceof FragmentActivity)) {
                            ((IRoomNoticeService) ServiceManager.LJIIJ(IRoomNoticeService.class)).openLandscapeRoomNoticeDialog((FragmentActivity) requestActivity, c06q7.a, "", "");
                        }
                        HashMap map = new HashMap();
                        if (c06q7.a != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c06q7.a.getOwnerUserIdString());
                            sb.append("");
                            map.put("anchor_id", StringBuilderCache.release(sb));
                        }
                        map.put("request_page", "live_more");
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_announcement_click", map, new Object[0]);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(c06q7.toString());
                                sb2.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarRoomNoticeBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarRoomNoticeBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
        dataCenter.observe("data_live_mini_app_commerce_status", this, true);
        dataCenter.observe("data_has_interact_more", this);
        dataCenter.observe("data_interact_dot_show", this);
        if (UserSetting.LIZIZ()) {
            C07A5 c07a5LIZ = C079X.LIZ(dataCenter);
            if (c07a5LIZ != null) {
                this.n.add(c07a5LIZ.hk0().subscribe(new AConsumerS91S0100000_3(this, 406)));
            }
        } else {
            dataCenter.observe("data_user_in_room", this);
        }
        dataCenter.observe("cmd_anchor_backtrack_tip", this);
        dataCenter.observe("cmd_anchor_fans_group_tip", this);
        if (!this.l && C06QY.LIZ.getValue().booleanValue()) {
            this.f.observe("DATA_AUDIENCE_COMMERCE_MORE_SHOW", this);
            this.f.observe("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", this);
            DataCenter dataCenter2 = this.f;
            Boolean bool3 = Boolean.FALSE;
            if (((Boolean) dataCenter2.get("DATA_AUDIENCE_COMMERCE_MORE_SHOW", (String) bool3)).booleanValue()) {
                ((HashSet) this.b).add(ToolbarButton.COMMERCE_MORE);
            }
            if (this.r == null) {
                this.r = new C1645506Pq(this.k);
            }
            C1673506aA.LIZJ().LIZJ(this.r, ToolbarButton.COMMERCE_MORE);
            if (((Boolean) this.f.get("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW", (String) bool3)).booleanValue()) {
                ((HashSet) this.b).add(ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE);
            }
        }
        if (!this.l && room != null && this.C && room.isNeedCornerMarkReach()) {
            LJI(room.getCornerMarkShowDuration(), true);
            room.setCornerMarkReach(false);
        }
        HashMap map = new HashMap();
        map.put("user_type", this.l ? "anchor" : "user");
        if (C06KL.LJ(this.f)) {
            str = "3";
        } else if (C06KL.LJFF(this.f)) {
            str = "4";
        }
        map.put("more_function_location", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_show_more_function_button", map, Room.class, C274780Aj3.class);
    }

    public C06RT LJII() {
        return C1673506aA.LIZJ();
    }

    public final C18557078m LJIIIIZZ() {
        if (this.D == null) {
            this.D = new C18557078m();
        }
        return this.D;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final boolean showRedDot() {
        if (this.l && C06BI.LIZ.getValue().booleanValue()) {
            LJIILIIL();
            return false;
        }
        return false;
    }

    public final void LJIIL() {
        Room room = this.p;
        if (room != null) {
            if ((room.hasCommerceGoods() || (room.getOwner() != null && room.getOwner().isWithCommercePermission())) && LiveFlavorUtils.isDouyin) {
                if (this.r == null) {
                    this.r = new ToolbarCommerceAnchorInMoreBehavior(this.k);
                }
                C1673506aA.LIZJ().LIZJ(this.r, ToolbarButton.COMMERCE_MORE);
            }
        }
    }

    public final void LJIILIIL() {
        boolean z;
        DataCenter dataCenter;
        boolean z2;
        String string = "";
        if (C07C6.LIZ(this.l)) {
            View view = this.j;
            if (view instanceof RedDotView) {
                RedDotView redDotView = (RedDotView) view;
                if (redDotView.getRedDot() != null) {
                    RedDotDelegate redDotDelegate = redDotView.getRedDot();
                    Intrinsics.checkNotNullParameter(redDotDelegate, "redDotDelegate");
                    TreeSet<RedDotDelegate> treeSet = redDotDelegate.c;
                    if (treeSet != null) {
                        treeSet.clear();
                    }
                    Iterator it = ((HashSet) this.b).iterator();
                    while (it.hasNext()) {
                        ToolbarButton toolbarButton = (ToolbarButton) it.next();
                        C078W c078wLJIILIIL = LJII().LJIILIIL(toolbarButton);
                        Map<ExtendedToolbarButton, View> map = LJII().LIZJ;
                        ExtendedToolbarButton.g.getClass();
                        View view2 = (View) ((HashMap) map).get(C1673706aC.LIZ(toolbarButton));
                        if (view2 != null && view2.getVisibility() == 8) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (c078wLJIILIIL != null && z2) {
                            if (c078wLJIILIIL.q() != null) {
                                if (C07C6.LIZIZ(this.l)) {
                                    if (toolbarButton.name().equals(ToolbarButton.BROADCAST_GIFT.name())) {
                                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZJ(c078wLJIILIIL.q(), new AObjectS324S0200000_3(this, toolbarButton, 1)));
                                    }
                                } else {
                                    C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZJ(c078wLJIILIIL.q(), new AObjectS324S0200000_3(this, toolbarButton, 3)));
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("not find red dot in ToolbarButton.");
                                sb.append(toolbarButton.name());
                                ALogger.i("ToolbarMoreBehavior", StringBuilderCache.release(sb));
                            }
                        }
                    }
                    if (C07C6.LIZ(this.l) && DislikeConfigUtils.isFeedbackInMore()) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LJIJI));
                    }
                    if (C07C6.LIZ(this.l) && SPHelper.getSp().getString("live_collect_game_and_should_show_hot_dot", "").length() > 2) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LIZIZ));
                    }
                    if (C07C6.LIZ(this.l) && C1646630sqI.LIZ.getValue().getEnabled()) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LJIJJLI));
                    }
                    if (C07C6.LIZ(this.l) && C1712406gR.LIZIZ(RoomContext.xo1(this.f), this.p)) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LJIIIIZZ));
                    }
                    if (C07C6.LIZ(this.l) && C1875507Gc.LIZLLL() && !this.C) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LJJI));
                    }
                    if (C07C6.LIZ(this.l) && this.C && LiveFlavorUtils.isDouyin && C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE) && ServiceManager.getService(IHostMarketing.class) != null && ((IHostMarketing) ServiceManager.getService(IHostMarketing.class)).canInstallShoppingFakeIcon()) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LJJIIJ));
                    }
                    Room room = this.p;
                    if (room != null && room.getRoomAuthStatus() != null && this.p.getRoomAuthStatus().isEnableRoomWidget() && C18589079s.LIZ.getValue().booleanValue()) {
                        C1864507Bw.LIZ(redDotView.getRedDot(), C1864507Bw.LIZIZ(C1770006pj.LJJIII));
                    }
                }
            }
            View view3 = this.j;
            if (((view3 instanceof RedDotView) && ((RedDotView) view3).LIZJ()) || ((dataCenter = this.f) != null && ((Integer) dataCenter.get("data_live_im_entrance_folded_unread", (String) 0)).intValue() > 0)) {
                LJIIJ(0);
                return;
            } else {
                LJIIJ(8);
                return;
            }
        }
        boolean zBooleanValue = C1805906vW.LIZ.getValue().booleanValue();
        if (C07C6.LIZIZ(this.l)) {
            if (C07C6.LIZIZ(this.l)) {
                long jLongValue = C07B0.LIZ.LIZ().longValue();
                this.h = jLongValue;
                if (jLongValue >= 0) {
                    LJIIJ(0);
                } else {
                    LJIIJ(8);
                }
            }
            if (!zBooleanValue) {
                return;
            }
        }
        Iterator it2 = ((HashSet) this.b).iterator();
        boolean zLIZLLL = false;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ToolbarButton toolbarButton2 = (ToolbarButton) it2.next();
            C078W c078wLJIILIIL2 = LJII().LJIILIIL(toolbarButton2);
            Map<ExtendedToolbarButton, View> map2 = LJII().LIZJ;
            ExtendedToolbarButton.g.getClass();
            View view4 = (View) ((HashMap) map2).get(C1673706aC.LIZ(toolbarButton2));
            if (view4 != null && view4.getVisibility() == 8) {
                z = false;
            } else {
                z = true;
            }
            if (c078wLJIILIIL2 != null && z && (zLIZLLL = C1806106vY.LIZ.LIZLLL(toolbarButton2.extended(), LJII()))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(toolbarButton2.name());
                sb2.append(" red dot sync more button");
                ALogger.d("toolbar-red-dot", StringBuilderCache.release(sb2));
                break;
            }
        }
        if (this.l) {
            Boolean bool = Boolean.TRUE;
            C0WAJ c0waj = C1566205xx.LIZ;
            if (bool.equals(((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LIZIZ("room_toolbar_anchor", String.valueOf(24), new WeakReference<>(this)))) {
                View view5 = this.j;
                if (view5 != null && view5.getVisibility() != 0) {
                    ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LIZLLL("room_toolbar_anchor", String.valueOf(24));
                }
                zLIZLLL = true;
            }
        }
        if (zBooleanValue && this.h >= 0 && !C06BI.LIZ.getValue().booleanValue()) {
            zLIZLLL = true;
        }
        Context context = this.k;
        Object[] objArr = new Object[1];
        if (zLIZLLL) {
            string = context.getString(R.string.__res_0x7f11a2f6);
        }
        objArr[0] = string;
        String string2 = context.getString(R.string.__res_0x7f11a2f5, objArr);
        if (zLIZLLL) {
            LJIIJ(0);
        } else {
            LJIIJ(8);
        }
        LiveAccessibilityHelper.LIZ(this.f1240m, string2);
    }

    @Override // X.AnonymousClass0681
    public final void onChange(ILiveRecordService.RecordStatus recordStatus) {
        if (recordStatus == ILiveRecordService.RecordStatus.RECORDING) {
            this.q = true;
            LJIIJ(8);
        } else {
            if (!this.q) {
                return;
            }
            this.q = false;
            LJIILIIL();
        }
    }

    public final boolean LJFF(Boolean bool) {
        if (LiveFlavorUtils.isDylite || this.l || this.p == null || this.E || !AnonymousClass0799.LIZ.getValue().booleanValue()) {
            return false;
        }
        if (!(this.g instanceof InterfaceC18578079h) && !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(int i) {
        if (this.j == null) {
            return;
        }
        if (DataCenterExtensionsKt.isBroadcastMedia(this.f)) {
            ALogger.d("toolbar-red-dot", "media hide forever");
            this.j.setVisibility(8);
        } else if (this.q) {
            ALogger.d("toolbar-red-dot", "mHideRedDot is true");
            this.j.setVisibility(8);
        } else {
            this.j.setVisibility(i);
        }
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public void qd(AbstractC1128204Mr abstractC1128204Mr) {
        InterfaceC1473450oKy<IconBubbleCommand> value;
        if (this.f1240m == null) {
            return;
        }
        if (abstractC1128204Mr instanceof IconBubbleCommand) {
            if (C06KL.LIZJ(this.f)) {
                return;
            }
            IconBubbleCommand iconBubbleCommand = (IconBubbleCommand) abstractC1128204Mr;
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.f;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null && (value = roomContextLIZ.bn1().getValue()) != null && this.k != null && this.f1240m != null) {
                value.cf0(iconBubbleCommand, iconBubbleCommand.LJIIIZ, new ToolbarBubble(this.k, this.f1240m), new AObjectS486S0100000_3(this, 28));
            }
        }
        if (abstractC1128204Mr instanceof C07BA) {
            if (LiveFlavorUtils.isDouyin && ((C07BA) abstractC1128204Mr).LIZ) {
                LJIIJ(0);
            } else {
                LJIILIIL();
            }
        }
        if (abstractC1128204Mr instanceof C07A2) {
            abstractC1128204Mr.getClass();
        } else if (abstractC1128204Mr instanceof C1815506x4) {
            KeyEvent.Callback callback = this.g;
            if (callback instanceof InterfaceC18578079h) {
                ((InterfaceC18578079h) callback).reloadTempStateArea();
            }
        }
    }

    public void LJIIIZ(KVData kVData) {
        C1460190nza c1460190nza;
        List<LiveRoomPermission> listEmptyList;
        if (kVData != null) {
            if (!"cmd_toolbar_click_filter".equals(kVData.getKey()) && !"data_has_interact_more".equals(kVData.getKey()) && !"data_interact_dot_show".equals(kVData.getKey()) && !"data_live_im_entrance_folded_unread".equals(kVData.getKey()) && !"cmd_toolbar_click_update_red_dot".equals(kVData.getKey())) {
                if ("data_user_in_room".equals(kVData.getKey())) {
                    IUser iUser = (IUser) kVData.getData();
                    if (!this.l && iUser != null && iUser.getUserAttr() != null) {
                        if (iUser.getUserAttr().isAdmin()) {
                            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
                            listEmptyList = LiveRoomPermission.Companion.LIZIZ(-1, iUser.getUserAttr().adminPrivileges);
                        } else {
                            listEmptyList = Collections.emptyList();
                        }
                        C04YG c04yg = RoomContext.R9;
                        DataCenter dataCenter = this.f;
                        c04yg.getClass();
                        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                        if (roomContextLIZ == null) {
                            return;
                        }
                        C1783506ru value = roomContextLIZ.qm1().getValue();
                        C1783506ru.d.getClass();
                        if (C1783606rv.LIZ()) {
                            value.Zk1().setValue(listEmptyList);
                            ManageRoomButtonHelper manageRoomButtonHelper = ManageRoomButtonHelper.LIZ;
                            boolean zIsAdmin = iUser.getUserAttr().isAdmin();
                            Set<ToolbarButton> set = this.b;
                            Room room = this.p;
                            manageRoomButtonHelper.getClass();
                            ManageRoomButtonHelper.LJ(zIsAdmin, set, listEmptyList, room);
                        } else {
                            if (iUser.getUserAttr().isAdmin()) {
                                ((HashSet) this.b).add(ToolbarButton.MANAGE);
                            } else {
                                ((HashSet) this.b).remove(ToolbarButton.MANAGE);
                            }
                            List<Integer> adminPrivileges = iUser.getUserAttr().getAdminPrivileges();
                            if (adminPrivileges != null && adminPrivileges.contains(2)) {
                                Set<ToolbarButton> set2 = this.b;
                                ToolbarButton toolbarButton = ToolbarButton.PROMPT;
                                ((HashSet) set2).add(toolbarButton);
                                this.s = new C06RM();
                                C1673506aA.LIZJ().LIZIZ(toolbarButton.extended(), this.s);
                            } else if (this.s != null) {
                                Set<ToolbarButton> set3 = this.b;
                                ToolbarButton toolbarButton2 = ToolbarButton.PROMPT;
                                ((HashSet) set3).remove(toolbarButton2);
                                C1673506aA.LIZJ().LJJIIJZLJL(toolbarButton2.extended(), this.s);
                                this.s = null;
                            }
                        }
                    }
                    LJIILIIL();
                    return;
                }
                if (!"cmd_dismiss_dialog_end".equals(kVData.getKey()) && !"cmd_dismiss_anchor_more_dialog".equals(kVData.getKey())) {
                    if ("data_live_mini_app_commerce_status".equals(kVData.getKey())) {
                        if (!NewCommonSlotOpt.LIZIZ() && (c1460190nza = (C1460190nza) kVData.getData()) != null) {
                            if (c1460190nza.LIZIZ() == 0 && c1460190nza.LIZIZ) {
                                LJIIL();
                                ((HashSet) this.b).add(ToolbarButton.COMMERCE_MORE);
                            } else {
                                ((HashSet) this.b).remove(ToolbarButton.COMMERCE_MORE);
                            }
                            if (LiveFlavorUtils.isDouyin) {
                                if (c1460190nza.LIZJ() == 0 && c1460190nza.LIZJ) {
                                    if (this.l) {
                                    }
                                    ((HashSet) this.b).add(ToolbarButton.GAME_PROMOTE_MORE);
                                } else {
                                    ((HashSet) this.b).remove(ToolbarButton.GAME_PROMOTE_MORE);
                                }
                                if (C277080Aml.LJIIIIZZ(this.x)) {
                                    if (c1460190nza.LJ && !c1460190nza.LJIILIIL) {
                                        ((HashSet) this.b).add(ToolbarButton.TRANSFORM_WIDGET_MORE);
                                    } else {
                                        ((HashSet) this.b).remove(ToolbarButton.TRANSFORM_WIDGET_MORE);
                                    }
                                }
                            }
                            if (AnonymousClass0786.LIZ(this.x)) {
                                if (c1460190nza.LJFF && !c1460190nza.LJIILJJIL) {
                                    ((HashSet) this.b).add(ToolbarButton.GROUP_PURCHASE_MORE);
                                } else {
                                    ((HashSet) this.b).remove(ToolbarButton.GROUP_PURCHASE_MORE);
                                }
                            }
                            if (C06TQ.LIZ().booleanValue()) {
                                if (c1460190nza.LJIIIIZZ() == 0) {
                                    ((HashSet) this.b).remove(ToolbarButton.WELFARE_FOLD);
                                    return;
                                }
                                LiveMode liveMode = this.x;
                                if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.AUDIO || liveMode == LiveMode.SCREEN_RECORD || liveMode == LiveMode.MEDIA) {
                                    ((HashSet) this.b).add(ToolbarButton.WELFARE_FOLD);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if ("cmd_anchor_fans_group_tip".equals(kVData.getKey())) {
                        AnchorFansGroupPopEvent anchorFansGroupPopEvent = (AnchorFansGroupPopEvent) kVData.getData();
                        if (anchorFansGroupPopEvent != null) {
                            C18573079c c18573079c = this.z;
                            Spannable content = anchorFansGroupPopEvent.getContent();
                            String scheme = anchorFansGroupPopEvent.getSchema();
                            Map<String, String> extraMap = anchorFansGroupPopEvent.getExtra();
                            c18573079c.getClass();
                            Intrinsics.checkNotNullParameter(content, "content");
                            Intrinsics.checkNotNullParameter(scheme, "scheme");
                            Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                            View view = c18573079c.LJIIJJI;
                            if (view != null) {
                                View viewInflate = LayoutInflater.from(c18573079c.LIZ).inflate(R.layout.__res_0x7f0d3ed4, (ViewGroup) null);
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content)).setText(content);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS1S1200000_3(extraMap, c18573079c, scheme, 2));
                                C1438100nPx c1438100nPx = c18573079c.LJIIIIZZ;
                                if (c1438100nPx != null) {
                                    c1438100nPx.LIZLLL();
                                }
                                c18573079c.LJIIIIZZ = null;
                                C1438100nPx c1438100nPx2 = new C1438100nPx(c18573079c.LIZ);
                                c1438100nPx2.d = viewInflate;
                                c1438100nPx2.e = 0;
                                c1438100nPx2.f6901m = 5L;
                                c1438100nPx2.n = true;
                                c1438100nPx2.l = true;
                                c1438100nPx2.LIZ();
                                c18573079c.LJIIIIZZ = c1438100nPx2;
                                Intrinsics.checkNotNull(c1438100nPx2);
                                c1438100nPx2.LJIIIIZZ(view, 1, 1, C1621630sBy.LIZJ(42.0f), C1621630sBy.LIZJ(-4.0f));
                                C18573079c.LIZ("livesdk_fan_group_pop_show", extraMap);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if ("cmd_show_aud_backtrack_finished_popup".equals(kVData.getKey())) {
                        C18573079c c18573079c2 = this.z;
                        View viewLIZIZ = c18573079c2.LIZIZ();
                        if (viewLIZIZ != null) {
                            View viewInflate2 = LayoutInflater.from(c18573079c2.LIZ).inflate(R.layout.__res_0x7f0d41fd, (ViewGroup) null);
                            C1438100nPx c1438100nPx3 = new C1438100nPx(c18573079c2.LIZ);
                            c1438100nPx3.d = viewInflate2;
                            c1438100nPx3.e = 0;
                            c1438100nPx3.f6901m = 5L;
                            c1438100nPx3.n = true;
                            c1438100nPx3.l = true;
                            c1438100nPx3.LIZ();
                            c18573079c2.LJ = c1438100nPx3;
                            Intrinsics.checkNotNull(c1438100nPx3);
                            c1438100nPx3.LJIIIIZZ(viewLIZIZ, 1, 1, C1621630sBy.LIZJ(80.0f), 0);
                            return;
                        }
                        return;
                    }
                    if (!"data_hide_screen".equals(kVData.getKey())) {
                        if ("DATA_AUDIENCE_COMMERCE_MORE_SHOW".equals(kVData.getKey())) {
                            if (NewCommonSlotOpt.LIZIZ()) {
                                return;
                            }
                            UtilityKotlinExtentionsKt.LIZLLL(this.b, ToolbarButton.COMMERCE_MORE, ((Boolean) kVData.getData(Boolean.FALSE)).booleanValue());
                            return;
                        } else if ("DATA_AUDIENCE_TRANSFORM_WIDGET_MORE_SHOW".equals(kVData.getKey())) {
                            if (NewCommonSlotOpt.LIZIZ()) {
                                return;
                            }
                            UtilityKotlinExtentionsKt.LIZLLL(this.b, ToolbarButton.TRANSFORM_WIDGET_AUDIENCE_MORE, ((Boolean) kVData.getData(Boolean.FALSE)).booleanValue());
                            return;
                        } else {
                            if ("cmd_toolbar_star_graph_visible".equals(kVData.getKey())) {
                                boolean zBooleanValue = ((Boolean) kVData.getData(Boolean.FALSE)).booleanValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("CMD_TOOLBAR_STAR_GRAPH_VISIBLE=");
                                sb.append(zBooleanValue);
                                ALogger.i("ToolbarMoreBehavior", StringBuilderCache.release(sb));
                                UtilityKotlinExtentionsKt.LIZLLL(this.b, ToolbarButton.STAR_GRAPH, zBooleanValue);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                Dialog dialog = this.g;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            LJIILIIL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        ItemBubbleInfo itemBubbleInfo;
        C18573079c c18573079c;
        View viewLIZIZ;
        IBroadcastService iBroadcastService;
        InterfaceC18593079w broadcastBubbleManager;
        User value;
        List<Integer> arrayList;
        InterfaceC1162204Zt<User> user;
        if (iMessage instanceof C1870807Eh) {
            C07J1 c07j1 = ((C1870807Eh) iMessage).a;
            if (C07AD.LIZ.getValue().booleanValue()) {
                ManageRoomButtonHelper manageRoomButtonHelper = ManageRoomButtonHelper.LIZ;
                DataCenter dataCenter = this.f;
                manageRoomButtonHelper.getClass();
                ManageRoomButtonHelper.LIZJ(dataCenter, c07j1);
                return;
            }
            ManageRoomButtonHelper manageRoomButtonHelper2 = ManageRoomButtonHelper.LIZ;
            DataCenter dataCenter2 = this.f;
            int i = c07j1.LIZ;
            int i2 = c07j1.LIZIZ;
            manageRoomButtonHelper2.getClass();
            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
            C1783506ru.d.getClass();
            C1783506ru c1783506ruLIZJ = C1783606rv.LIZJ();
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
            LiveRoomPermission liveRoomPermissionLIZ = LiveRoomPermission.Companion.LIZ(i);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null) {
                value = user.getValue();
            } else {
                value = null;
            }
            if (c1783506ruLIZJ != null && liveRoomPermissionLIZ != null && value != null) {
                List<LiveRoomPermission> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c1783506ruLIZJ.Zk1().getValue());
                if (value.getUserAttr() == null) {
                    value.setUserAttr(new UserAttr());
                }
                UserAttr userAttr = value.getUserAttr();
                if (userAttr == null || (arrayList = userAttr.adminPrivileges) == null) {
                    arrayList = new ArrayList<>();
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        mutableList.remove(liveRoomPermissionLIZ);
                        arrayList.remove(Integer.valueOf(i));
                        ManageRoomButtonHelper.LIZLLL(i, arrayList, mutableList);
                        ManageRoomButtonHelper.LIZ();
                    }
                } else {
                    mutableList.add(liveRoomPermissionLIZ);
                    if (!arrayList.contains(Integer.valueOf(i))) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                c1783506ruLIZJ.Zk1().setValue(mutableList);
                UserAttr userAttr2 = value.getUserAttr();
                if (userAttr2 != null) {
                    userAttr2.adminPrivileges = arrayList;
                }
                if (i2 == 1) {
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(liveRoomPermissionLIZ);
                    if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                        for (Object obj : listListOf) {
                            if (Intrinsics.areEqual(obj, LiveRoomPermission.LJIIL) || Intrinsics.areEqual(obj, LiveRoomPermission.LJIILIIL) || Intrinsics.areEqual(obj, LiveRoomPermission.LJIILJJIL)) {
                                PluginProperty pluginProperty = new PluginProperty("refine_permission_bubble_for_admin", Boolean.FALSE);
                                if (!((Boolean) pluginProperty.LIZ()).booleanValue()) {
                                    C078V c078vLJFF = C1673506aA.LJFF();
                                    ToolbarButton toolbarButton = ToolbarButton.MORE;
                                    IconBubbleCommand.LJIILJJIL.getClass();
                                    c078vLJFF.LIZLLL(toolbarButton, IconBubbleCommand.Companion.LIZ("新获得的特权功能可在这里查看"));
                                    C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                                }
                            }
                        }
                    }
                }
                if (Intrinsics.areEqual(liveRoomPermissionLIZ, LiveRoomPermission.LJIIIZ)) {
                    ManageRoomButtonHelper.LIZIZ();
                    return;
                }
                if (Intrinsics.areEqual(liveRoomPermissionLIZ, LiveRoomPermission.LJJIFFI)) {
                    ManageRoomButtonHelper.LIZIZ();
                    return;
                }
                ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().LLILZLL(value.getUserAttr());
                dataCenter2.lambda$put$1("data_user_in_room", value);
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                Intrinsics.checkNotNull(roomContextLIZLLL2);
                roomContextLIZLLL2.getUser().setValue(value);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update to ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(mutableList, null, null, null, 0, null, null, 63, null));
                ALogger.i("LiveRoomPermission", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("null, ctx: ");
            sb2.append(c1783506ruLIZJ);
            sb2.append(", permission: ");
            sb2.append(i);
            sb2.append(", user: ");
            sb2.append(value);
            ALogger.w("LiveRoomPermission", StringBuilderCache.release(sb2));
            return;
        }
        if ((iMessage instanceof CornerReachMessage) && iMessage.getIntType() == MessageType.CORNER_REACH_MESSAGE.getIntType()) {
            CornerReachMessage cornerReachMessage = (CornerReachMessage) iMessage;
            if (cornerReachMessage.elemType != TempStateAreaReachMessage.ELEM_TYPE.OPEN_GAME.type) {
                LJI(cornerReachMessage.duration, true);
                return;
            }
        }
        if ((iMessage instanceof TempStateAreaReachMessage) && iMessage.getIntType() == MessageType.TEMP_STATE_AREA_MESSAGE.getIntType()) {
            TempStateAreaReachMessage tempStateAreaReachMessage = (TempStateAreaReachMessage) iMessage;
            if (tempStateAreaReachMessage.e == null || !LJFF(Boolean.FALSE)) {
                return;
            }
            long j = tempStateAreaReachMessage.d;
            if (j == TempStateAreaReachMessage.Status.ADD.value) {
                C07A7 c07a7 = tempStateAreaReachMessage.e;
                ExtendedToolbarButton.NetworkIcon networkIconLJIIJJI = LJIIJJI(tempStateAreaReachMessage.a, tempStateAreaReachMessage.b, c07a7.LIZIZ, c07a7.LIZ, c07a7.LIZJ, String.valueOf(tempStateAreaReachMessage.c));
                LJIIIIZZ().LIZ(networkIconLJIIJJI, new C1771906q2(tempStateAreaReachMessage.a, this.k, this.C, tempStateAreaReachMessage.c, tempStateAreaReachMessage.b, tempStateAreaReachMessage.e.LIZ));
                ((InterfaceC18578079h) this.g).addTempAreaStateIcon(networkIconLJIIJJI);
                return;
            }
            if (j == TempStateAreaReachMessage.Status.DELETE.value) {
                ((InterfaceC18578079h) this.g).removeTempAreaStateIcon(String.valueOf(tempStateAreaReachMessage.c));
                LJIIIIZZ().LIZJ(tempStateAreaReachMessage.c);
                return;
            } else {
                if (j != TempStateAreaReachMessage.Status.UPDATE.value) {
                    return;
                }
                InterfaceC18578079h interfaceC18578079h = (InterfaceC18578079h) this.g;
                long j2 = tempStateAreaReachMessage.c;
                C07A7 c07a72 = tempStateAreaReachMessage.e;
                interfaceC18578079h.updateTempAreaStateIcon(j2, c07a72.LIZIZ, c07a72.LIZ, c07a72.LIZJ);
                return;
            }
        }
        if (!(iMessage instanceof AnchorCommonBubbleMessage) || (itemBubbleInfo = ((AnchorCommonBubbleMessage) iMessage).b) == null || !itemBubbleInfo.getShowItemId().equals(String.valueOf(24)) || (viewLIZIZ = (c18573079c = this.z).LIZIZ()) == null || (iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)) == null || (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) == null) {
            return;
        }
        broadcastBubbleManager.LIZ(c18573079c.LIZ, viewLIZIZ, itemBubbleInfo, "room_toolbar_anchor", BubblePosition.Top);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        C04YG c04yg;
        RoomContext roomContextLIZLLL;
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        String str2;
        BottomToolbarViewModel bottomToolbarViewModelLIZ;
        C18596079z c18596079z;
        if (new SSettingKey<Boolean>() { // from class: X.079p
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (c18596079z = this.H) != null) {
            if (view != null && c18596079z.LIZ) {
                c18596079z.LIZ = false;
                TimonTransmit.android_view_View_postDelayed(view, c18596079z.LIZIZ, 500L);
            } else {
                ALogger.d("ToolbarMoreBehavior", "double click return");
                return;
            }
        }
        View view2 = this.j;
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
        c2320471Fla.LJ(new C04QC<IBroadcastService>() { // from class: X.079g
            @Override // X.C04QC
            public final void onSuccess(IBroadcastService iBroadcastService, String str3) {
                IBroadcastService iBroadcastService2 = iBroadcastService;
                if (iBroadcastService2.getBroadcastDotManager() != null) {
                    iBroadcastService2.getBroadcastDotManager().LIZJ("room_toolbar_anchor", String.valueOf(24));
                }
            }
        });
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.LJI();
        c2320471Fla.requireByUser("AbsToolbarMoreBehavior");
        if ((C07C6.LIZ(this.l) || C07C6.LIZIZ(this.l)) && (view2 instanceof RedDotView)) {
            ((RedDotView) view2).LJ();
            LJIILIIL();
        }
        Iterator it = ((ArrayList) LJII().LJJIJIIJI(Panel.MORE)).iterator();
        while (it.hasNext()) {
            C06RS c06rs = (C06RS) it.next();
            UtilityKotlinExtentionsKt.LIZLLL(this.b, c06rs.a, c06rs.LIZLLL());
        }
        if (this.l && NewCommonSlotOpt.LIZIZ() && (bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.f)) != null) {
            List<ToolbarButton> listKi = bottomToolbarViewModelLIZ.ki(Boolean.valueOf(this.l));
            ((HashSet) this.b).remove(ToolbarButton.COMMERCE_MORE);
            ((HashSet) this.b).remove(ToolbarButton.GAME_PROMOTE_MORE);
            ((HashSet) this.b).remove(ToolbarButton.TRANSFORM_WIDGET_MORE);
            ((HashSet) this.b).remove(ToolbarButton.WELFARE_FOLD);
            ((HashSet) this.b).remove(ToolbarButton.GROUP_PURCHASE_MORE);
            ((HashSet) this.b).remove(ToolbarButton.TICKET_SALE_ANCHOR_MORE);
            this.b.addAll(listKi);
        }
        Set<ToolbarButton> originals = this.b;
        List<ToolbarButton> target = this.c;
        Intrinsics.checkNotNullParameter(originals, "originals");
        Intrinsics.checkNotNullParameter(target, "target");
        ArrayList arrayList = (ArrayList) target;
        arrayList.clear();
        HashSet hashSet = new HashSet(originals);
        for (ToolbarButton toolbarButton : C077D.a.invoke()) {
            if (hashSet.remove(toolbarButton)) {
                arrayList.add(toolbarButton);
            }
        }
        arrayList.addAll(hashSet);
        List<ToolbarButton> list = this.c;
        String str3 = "";
        if ((this.F == null || !LIVE_NEW_ROOM_AUTH_GRAY_BUGFIX.INSTANCE.getValue().booleanValue()) && LIVE_NEW_ROOM_AUTH_CONTROLLER.INSTANCE.getValue().booleanValue() && RoomContext.xo1(this.f) != null && RoomContext.xo1(this.f).gm1() != null && RoomContext.xo1(this.f).gm1().getValue() != null) {
            DataCenter dataCenter = this.f;
            C07GC.B2.getClass();
            C07GC c07gcLIZ = C07GL.LIZ(dataCenter);
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                ToolbarButton toolbarButton2 = (ToolbarButton) it2.next();
                String str4 = (String) ((Map) ToolbarButtonAuthKeyMapping.LIZ.getValue()).get(toolbarButton2);
                if (TextUtils.isEmpty(str4)) {
                    str4 = "";
                }
                C1873007Fd c1873007FdSW0 = c07gcLIZ.sW0(str4, C07GF.LIZJ);
                if (c1873007FdSW0 != null) {
                    if (c1873007FdSW0.LIZIZ()) {
                        it2.remove();
                    } else if (c1873007FdSW0.LIZ == 3) {
                        String str5 = c1873007FdSW0.LIZIZ;
                        if (str5 == null) {
                            str5 = "";
                        }
                        LJII().LJIIJ(toolbarButton2, str5);
                    }
                }
            }
        }
        AudienceMoreDialogManagerService audienceMoreDialogManagerService = this.F;
        if (audienceMoreDialogManagerService != null) {
            Context context = audienceMoreDialogManagerService.LIZIZ;
            if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                C078O c078o = (C078O) MorePanelDynamicControllerViewModel.w.getInstance(audienceMoreDialogManagerService.LIZ);
                if (c078o != null) {
                    c078o.Nf1(new C18576079f(audienceMoreDialogManagerService));
                } else {
                    audienceMoreDialogManagerService.LJFF();
                }
            }
        } else {
            boolean z = this.l;
            if (!z) {
                if (C18581079k.LIZ(z)) {
                    if (this.G) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                } else if (this.G) {
                    i = 3;
                } else {
                    i = 0;
                }
                C944720aaB c944720aaB = new C944720aaB("click_show_more_panel_when_is_null", LiveTracingMonitor.EventModule.common);
                c944720aaB.LJIILIIL(i);
                c944720aaB.LIZJ("live");
                c944720aaB.LIZ().LIZ();
            }
            if (!((HashSet) this.b).isEmpty()) {
                Dialog dialog = this.g;
                if (dialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                }
                C18573079c c18573079c = this.z;
                C1438100nPx c1438100nPx = c18573079c.LJFF;
                if (c1438100nPx != null) {
                    c1438100nPx.LIZLLL();
                }
                c18573079c.LJFF = null;
            }
        }
        LJI(0L, false);
        Room room = this.p;
        Boolean bool = Boolean.FALSE;
        if (LJFF(bool) && !C18581079k.LIZ(this.l)) {
            long id = room.getId();
            this.E = true;
            C1713006gX.LIZLLL().getClass();
            Observable<C941030aUE<C266830ARa>> observableFetchTempStateAreaData = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchTempStateAreaData(id);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.n.add(observableFetchTempStateAreaData.compose(new C945080aal()).map(new AFunctionS439S0100000_3(this, 23)).subscribe(new AConsumerS91S0100000_3(this, 432), new AConsumerS91S0100000_3(this, 433)));
        }
        C18573079c c18573079c2 = this.z;
        View view3 = this.j;
        View view4 = this.i;
        Set<ToolbarButton> buttons = this.b;
        c18573079c2.getClass();
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        if (view3 != null && (roomContextLIZLLL = C04YG.LIZLLL((c04yg = RoomContext.R9), null, 0L, 3)) != null) {
            boolean zBooleanValue = roomContextLIZLLL.isAnchor().getValue().booleanValue();
            Room value = roomContextLIZLLL.getRoom().getValue();
            DataCenter dataCenter2 = c18573079c2.LJIIL;
            HashMap map = new HashMap();
            String str6 = "0";
            String str7 = ProfileManager.VERSION;
            if (zBooleanValue) {
                if (view3.getVisibility() != 0) {
                    str = "";
                } else {
                    str = "red_dot";
                }
                map.put("notice_type", str);
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && roomContextLIZLLL2.Fo1()) {
                    if (roomContextLIZLLL2.cm1().getValue().intValue() < 5) {
                        str7 = "0";
                    }
                    map.put("live_status", str7);
                    if (roomContextLIZLLL2.Yl1().getValue() == LiveMode.MEDIA) {
                        str3 = "media";
                    }
                    map.put("live_type", str3);
                }
                if (view3.getVisibility() == 0) {
                    str2 = "yes";
                } else {
                    str2 = "no";
                }
                map.put("spot_click", str2);
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LIZIZ = "live_take_detail";
                c274780Aj3.LIZ = "live_take";
                iLiveLoggerLIZLLL.sendLog("anchor_more_function_click", map, c274780Aj3, new RemoveStagingFlagLog(), Room.class);
                if (C1801206ul.LIZ.getValue().booleanValue()) {
                    HashMap map2 = new HashMap();
                    map2.put("_param_live_platform", "live");
                    map2.put("room_id", String.valueOf(value.getId()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_mission_entrance_show", map2, new Object[0]);
                }
            } else if (dataCenter2 != null) {
                Object obj4 = dataCenter2.get("data_more_dialog_is_show_interact_more", (String) bool);
                Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                if (!((Boolean) obj4).booleanValue()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_connection_button", obj);
                if (view4 == null || view4.getVisibility() != 0) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                map.put("is_game_button", obj2);
                if (!C07NN.LIZLLL(dataCenter2).ch()) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                map.put("is_paidlive", obj3);
                map.put("watch_paidlive_status", C07NN.LIZLLL(dataCenter2).LIZJ().LJIIJ(dataCenter2));
                if (view3.getVisibility() == 0) {
                    str6 = ProfileManager.VERSION;
                }
                map.put("if_with_notification", str6);
                map.put("room_live_type", String.valueOf(C1951107dq.LIZ()));
                map.put("more_function_location", dataCenter2.get("key_report_more_btn_click_location", ProfileManager.VERSION));
                C2359291HGy.LIZLLL().sendLog("livesdk_click_more_function_button", map, new C274780Aj3(), Room.class);
            }
            C0B3E c0b3e = C0B3E.LIZ;
            if (c0b3e.getValue() != null && c0b3e.getValue().LIZ) {
                HashMap map3 = new HashMap();
                map3.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                map3.put("entrance_type", "tool_panel");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_challenge_show", map3, new Object[0]);
            }
            c18573079c2.LJIIJ = true;
        }
    }

    public AbstractC18572079b(Context context, DataCenter dataCenter) {
        new ArrayList();
        this.b = new HashSet();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.h = -1L;
        this.q = false;
        this.C = false;
        this.E = false;
        this.G = false;
        this.k = context;
        this.f = dataCenter;
        if (dataCenter != null) {
            this.C = ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.FALSE)).booleanValue();
        }
        this.z = new C18573079c(context);
    }

    public final void LJI(long j, boolean z) {
        C18574079d c18574079d;
        if (this.i == null || this.l || !AnonymousClass0799.LIZ.getValue().booleanValue() || !LJFF(Boolean.TRUE)) {
            return;
        }
        if (this.n == null) {
            this.n = new CompositeDisposable();
        }
        if (z && (c18574079d = this.B) != null) {
            if (c18574079d.LIZ()) {
                return;
            }
            Disposable disposable = this.A;
            if (disposable != null && !disposable.isDisposed()) {
                this.n.remove(this.A);
            } else {
                C2359291HGy.LIZLLL().sendLog("livesdk_click_more_function_game_show", new HashMap(), new C274780Aj3(), Room.class);
            }
            ((ArrayList) this.B.LIZJ).add(Long.valueOf(System.currentTimeMillis()));
            TimonTransmit.android_view_View_post(this.i, new ARunnableS342S0100000_3(this, 39));
            Disposable disposableSubscribe = Single.just(0).delay(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 430), new C694602gf());
            this.A = disposableSubscribe;
            this.n.add(disposableSubscribe);
            return;
        }
        TimonTransmit.android_view_View_post(this.i, new ARunnableS342S0100000_3(this, 40));
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public void j0(View view, DataCenter dataCenter) {
        LiveMode liveMode;
        C1713006gX.LIZLLL().LJ().removeRecordStatsChangeListener(this);
        C18573079c c18573079c = this.z;
        C1438100nPx c1438100nPx = c18573079c.LIZLLL;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        c18573079c.LIZLLL = null;
        C1438100nPx c1438100nPx2 = c18573079c.LIZJ;
        if (c1438100nPx2 != null) {
            c1438100nPx2.LIZLLL();
        }
        c18573079c.LIZJ = null;
        c18573079c.LJIIIZ = true;
        c18573079c.LJIIJ = false;
        c18573079c.LJIIJJI = null;
        c18573079c.LJIIL = null;
        c18573079c.LJIILIIL.clear();
        c18573079c.LJIILIIL = new CompositeDisposable();
        AudienceMoreDialogManagerService audienceMoreDialogManagerService = this.F;
        if (audienceMoreDialogManagerService != null) {
            try {
                CommonStandardBottomDialog commonStandardBottomDialog = audienceMoreDialogManagerService.LJ;
                if (commonStandardBottomDialog != null) {
                    commonStandardBottomDialog.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.dat.aud56", "odes", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.i(audienceMoreDialogManagerService.LIZJ(), "dimiss error: " + e);
            }
            audienceMoreDialogManagerService.LJFF.dispose();
            audienceMoreDialogManagerService.LIZIZ().LIZ();
            this.F = null;
        }
        if (this.g != null) {
            PluginProperty<Long> pluginProperty = C07B0.LIZ;
            long jLongValue = pluginProperty.LIZ().longValue();
            this.g.dismiss();
            C289910BHu.LJ(pluginProperty, Long.valueOf(jLongValue));
        }
        dataCenter.removeObserver(this);
        CompositeDisposable compositeDisposable = this.n;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        IMessageManager iMessageManager = this.o;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (this.l && ((liveMode = this.x) == LiveMode.VIDEO || liveMode == LiveMode.AUDIO || liveMode == LiveMode.SCREEN_RECORD)) {
            C1673506aA.LIZJ().LJFF(this.r, ToolbarButton.COMMERCE);
            C1673506aA.LIZJ().LJFF(null, ToolbarButton.GAME_PROMOTE);
            C1673506aA.LIZJ().LJFF(this.f1241t, ToolbarButton.TRANSFORM_WIDGET_MORE);
            C1673506aA.LIZJ().LJFF(this.u, ToolbarButton.GROUP_PURCHASE_MORE);
        }
        LJIIIIZZ().LIZIZ();
        KeyEvent.Callback callback = this.g;
        if (callback instanceof InterfaceC18578079h) {
            ((InterfaceC18578079h) callback).onUnload();
        }
        this.G = true;
    }

    public static ExtendedToolbarButton.NetworkIcon LJIIJJI(long j, long j2, String str, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ExtendedToolbarButton.NetworkIcon networkIcon = new ExtendedToolbarButton.NetworkIcon(str2, str4, arrayList, false);
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        networkIcon.p = str3;
        networkIcon.c = j;
        networkIcon.r = j;
        networkIcon.q = j2;
        networkIcon.f6380m = R.drawable.__res_0x7f086f40;
        return networkIcon;
    }
}

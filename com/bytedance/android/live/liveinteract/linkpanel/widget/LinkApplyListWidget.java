package com.bytedance.android.live.liveinteract.linkpanel.widget;

import X.C07NN;
import X.C0A92;
import X.C0BP1;
import X.C0BTH;
import X.C0BY3;
import X.C0BY4;
import X.C0BYA;
import X.C0BYE;
import X.C0BYJ;
import X.C0BYK;
import X.C0BYL;
import X.C0BYM;
import X.C0BZ7;
import X.C0C07;
import X.C0C8B;
import X.C0CB7;
import X.C1184404dT;
import X.C12M5;
import X.C1621630sBy;
import X.C274780Aj3;
import X.C294130BYa;
import X.C294150BYc;
import X.C294170BYe;
import X.C295180Bar;
import X.C295860Bbx;
import X.C309360Bxj;
import X.C311760C3v;
import X.C312290C5w;
import X.C315150CGw;
import X.C671040QDr;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1250204o5;
import X.InterfaceC1702406ep;
import X.InterfaceC2276651Dx6;
import X.InterfaceC292650BSi;
import X.InterfaceC294680Ba3;
import X.InterfaceC295530BbQ;
import X.InterfaceC312270C5u;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.common.ui.OnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseRefreshLayout;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkApplyListWidget;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LinkApplyListWidget extends C0BY4 {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f5903O = 0;
    public boolean C;
    public boolean E;
    public boolean F;
    public boolean G;
    public IRoom H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final TransmitHandler f5904J;
    public final boolean K;
    public BannerWidget L;
    public final CompositeDisposable M;
    public final C294170BYe N;
    public InterfaceC1250204o5<Integer> d;
    public WidgetManager e;
    public ViewGroup f;
    public BaseRefreshLayout h;
    public ILinkPlayerInfoBridge k;

    /* renamed from: m, reason: collision with root package name */
    public View f5905m;
    public RecyclerView n;
    public LinearLayout o;
    public LinearLayout p;
    public TextView q;
    public TextView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f5906t;
    public OnlineFriendsCircleContainer u;
    public C849740XEz v;
    public ViewGroup w;
    public ViewGroup x;
    public TextView y;
    public View z;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(135));
    public int g = -1;
    public final LinkedList<Object> i = new LinkedList<>();
    public final LinkedList<ILinkPlayerInfoBridge> j = new LinkedList<>();
    public boolean l = true;
    public String A = "";
    public int B = WaitingListType.UNKNOWN.ordinal();
    public final CompositeDisposable D = new CompositeDisposable();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d39aa;
    }

    @Override // X.C0BY4, X.C0BV9, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C315150CGw.LIZJ("apply_panel");
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
            return;
        }
        ((C0BY3) this.b).LIZLLL();
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0BYe] */
    public LinkApplyListWidget() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LinkApplyListWidget_<init>_handler");
        this.f5904J = transmitHandler;
        this.K = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        this.M = new CompositeDisposable();
        this.N = new InterfaceC295530BbQ() { // from class: X.0BYe
            @Override // X.InterfaceC295530BbQ
            public final void sc(ILinkPlayerInfoBridge linkPlayerInfo) {
                Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v6, types: [X.0BYQ] */
            @Override // X.InterfaceC295530BbQ
            public final void kF(int i, ILinkPlayerInfoBridge linkPlayerInfo) {
                String str;
                String applyReason;
                IBaseUseHonor userHonor;
                String string;
                Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
                LinkApplyListWidget linkApplyListWidget = this.a;
                if (!linkApplyListWidget.isViewValid) {
                    return;
                }
                linkApplyListWidget.k = linkPlayerInfo;
                IBaseUser user = linkPlayerInfo.getUser();
                if (user == null) {
                    return;
                }
                if (!this.a.I && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                        ToastUtil.centerToast(R.string.__res_0x7f118dff);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                    }
                    C0CB7.LJLLLL(TalkRoomOperate.PERMIT);
                    return;
                }
                C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                if (linkPanelTransitService != null) {
                    final LinkApplyListWidget linkApplyListWidget2 = this.a;
                    ((LinkPanelTransitService) linkPanelTransitService).LJII(user, new C0C95() { // from class: X.0BYQ
                        @Override // X.C0C95
                        public final void LIZ() {
                        }

                        @Override // X.C0C95
                        public final void onPermitSuccess(String str2) {
                            String idString;
                            String idString2;
                            int i2 = 0;
                            if (((Boolean) C0Q6W.LLLL.getValue(null, C0Q6W.LIZ[177])).booleanValue()) {
                                LinkApplyListWidget linkApplyListWidget3 = linkApplyListWidget2;
                                int size = linkApplyListWidget3.i.size();
                                while (i2 < size) {
                                    Object obj = linkApplyListWidget3.i.get(i2);
                                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                    if (obj instanceof ILinkPlayerInfoBridge) {
                                        IBaseUser user2 = ((ILinkPlayerInfoBridge) obj).getUser();
                                        if (user2 != null) {
                                            idString2 = user2.getIdString();
                                        } else {
                                            idString2 = null;
                                        }
                                        if (Intrinsics.areEqual(idString2, str2)) {
                                            if (i2 >= 0 && i2 < linkApplyListWidget3.i.size()) {
                                                linkApplyListWidget3.i.remove(i2);
                                                C849740XEz c849740XEz = linkApplyListWidget3.v;
                                                if (c849740XEz != null) {
                                                    c849740XEz.notifyItemRemoved(i2);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    i2++;
                                }
                                return;
                            }
                            LinkApplyListWidget linkApplyListWidget4 = linkApplyListWidget2;
                            int size2 = linkApplyListWidget4.i.size();
                            while (i2 < size2) {
                                Object obj2 = linkApplyListWidget4.i.get(i2);
                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                if (obj2 instanceof ILinkPlayerInfoBridge) {
                                    IBaseUser user3 = ((ILinkPlayerInfoBridge) obj2).getUser();
                                    if (user3 != null) {
                                        idString = user3.getIdString();
                                    } else {
                                        idString = null;
                                    }
                                    if (Intrinsics.areEqual(idString, str2)) {
                                        if (i2 < 0 || i2 >= linkApplyListWidget4.i.size()) {
                                            return;
                                        }
                                        Object obj3 = linkApplyListWidget4.i.get(i2);
                                        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                                        if (obj3 instanceof ILinkPlayerInfoBridge) {
                                            ((ILinkPlayerInfoBridge) obj3).setHasApplied(true);
                                        }
                                        C849740XEz c849740XEz2 = linkApplyListWidget4.v;
                                        if (c849740XEz2 == null) {
                                            return;
                                        }
                                        c849740XEz2.notifyItemChanged(i2);
                                        return;
                                    }
                                }
                                i2++;
                            }
                        }
                    });
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("position", String.valueOf(i));
                linkPlayerInfo.getPaidAmount();
                linkedHashMap.put("paid_amount", String.valueOf(linkPlayerInfo.getPaidAmount()));
                boolean zAreEqual = Intrinsics.areEqual(linkPlayerInfo.getButtonText(), C1621630sBy.LJJIII(R.string.__res_0x7f11a1b5));
                String idString = user.getIdString();
                if (this.a.I) {
                    str = "anchor";
                } else {
                    str = "administrator";
                }
                List<KtvMusic> songList = linkPlayerInfo.getSongList();
                IWaitingListUserInfo waitingListUserInfo = linkPlayerInfo.getWaitingListUserInfo();
                if (waitingListUserInfo != null) {
                    applyReason = waitingListUserInfo.getApplyReason();
                } else {
                    applyReason = null;
                }
                boolean z = !TextUtils.isEmpty(applyReason);
                String fuzzyFanTicket = linkPlayerInfo.getFuzzyFanTicket();
                String str2 = "";
                if (fuzzyFanTicket == null) {
                    fuzzyFanTicket = "";
                }
                String topR = ILinkPlayerInfoBridgeKt.getTopR(linkPlayerInfo);
                String relationship = ILinkPlayerInfoBridgeKt.getRelationship(linkPlayerInfo);
                IBaseUser user2 = linkPlayerInfo.getUser();
                if (user2 != null && (userHonor = user2.getUserHonor()) != null && (string = Integer.valueOf(userHonor.getLevel()).toString()) != null) {
                    str2 = string;
                }
                IBaseUser user3 = linkPlayerInfo.getUser();
                Intrinsics.checkNotNull(user3);
                C295180Bar.LJJIFFI(idString, str, songList, "list", z, fuzzyFanTicket, relationship, topR, str2, user3.isSubscriber(), Long.valueOf(ILinkPlayerInfoBridgeKt.getLinkMicPosTagType(linkPlayerInfo)), zAreEqual, linkedHashMap);
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData<Pair<C12M5<IWaitingListResponse>, Throwable>> mutableLiveData;
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.f5904J, null);
        this.i.clear();
        this.j.clear();
        this.l = true;
        this.C = false;
        this.M.clear();
        T t2 = this.b;
        if (t2 != 0) {
            t2.LIZ = null;
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.removePermitCallback();
        }
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            AdminInviteAndApplyViewModel adminInviteAndApplyViewModel = (AdminInviteAndApplyViewModel) this.c.getValue();
            if (adminInviteAndApplyViewModel != null && (mutableLiveData = adminInviteAndApplyViewModel.f) != null) {
                mutableLiveData.setValue(null);
            }
            this.a = null;
            this.d = null;
            WidgetManager widgetManager = this.e;
            if (widgetManager != null) {
                widgetManager.unload(this.L);
            }
            WidgetManager widgetManager2 = this.e;
            if (widgetManager2 != null) {
                widgetManager2.contentView = null;
            }
            this.e = null;
            this.L = null;
            this.contentView = null;
            this.containerView = null;
        }
    }

    public final void vh() throws JSONException {
        if (this.E && this.F) {
            boolean zLJIIJJI = LinkPanelUtilKt.LJIIJJI();
            String str = null;
            String str2 = "seat";
            if (!Intrinsics.areEqual((Object) null, "seat")) {
                str2 = "card";
                if (!Intrinsics.areEqual((Object) null, "card")) {
                    str2 = "icon";
                }
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                str = (String) dataCenter.get("data_task_name_when_open_invite_panel", "");
            }
            C295180Bar.LJIIJJI(this.j.size(), 0, "apply", 0, str2, str, zLJIIJJI);
            if (C309360Bxj.LIZLLL()) {
                C295180Bar.LJIIZILJ("show", 0, "apply", this.j.size(), 0, 0);
            }
        }
    }

    public final void xh() {
        int size;
        Integer numValueOf;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        String str;
        HashMap map = new HashMap();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null) {
            size = 0;
        } else {
            size = linkUserInfoCenter.LIZ().size();
        }
        map.put("apply_list_num", String.valueOf(size));
        map.put("refresh_type", "click_icon");
        map.put("play_mode", C295180Bar.LIZLLL());
        if (LinkPanelUtilKt.LJIL() && !LinkPanelUtilKt.LJJIFFI()) {
            if (this.B == WaitingListType.PAID.ordinal()) {
                str = "priority";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("show_tab", str);
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c312290C5wLJJIII.LIZ);
        } else {
            numValueOf = null;
        }
        C295180Bar.LJJIII(numValueOf, null, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_apply_panel_show", map, C274780Aj3.class, IRoom.class);
    }

    public final void zh() {
        int size;
        String str;
        this.i.clear();
        ((C0BY3) this.b).LJI("linkListDownRefresh", this.B, true, false, "", 20L);
        HashMap map = new HashMap();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null) {
            size = 0;
        } else {
            size = linkUserInfoCenter.LIZ().size();
        }
        map.put("apply_list_num", String.valueOf(size));
        map.put("refresh_type", "draw");
        if (LinkPanelUtilKt.LJIL() && !LinkPanelUtilKt.LJJIFFI()) {
            if (this.B == WaitingListType.PAID.ordinal()) {
                str = "priority";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("show_tab", str);
        }
        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_apply_panel_show", map, C274780Aj3.class, IRoom.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String ownerUserIdString;
        IRoom value;
        TextView textView;
        AdminInviteAndApplyViewModel adminInviteAndApplyViewModel;
        MutableLiveData<Pair<C12M5<IWaitingListResponse>, Throwable>> mutableLiveData;
        long jLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDR;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        TextView textView2;
        TextView textView3;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter;
        super.onCreate();
        final Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        this.H = currentRoom;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter2 = new BaseTalkApplyListPresenter(currentRoom, this) { // from class: X.0BY8
            public final IRoom LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(currentRoom, this);
                Intrinsics.checkNotNullParameter(this, "view");
                this.LJIIIIZZ = currentRoom;
            }
        };
        this.b = baseTalkApplyListPresenter2;
        baseTalkApplyListPresenter2.LIZ = this;
        IRoom iRoom = this.H;
        IRoom value2 = null;
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        this.I = Intrinsics.areEqual(ownerUserIdString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        this.h = (BaseRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._33k_res_0x7f0ac305);
        this.n = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.weg);
        this.f5905m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._33h_res_0x7f0ac302);
        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hsp);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vt6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 401));
        }
        this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.error);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.l7__res_0x7f0a5234);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.l7j);
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hoe);
        this.f5906t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1o7_res_0x7f0ab424);
        this.u = (OnlineFriendsCircleContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jlh);
        C849740XEz c849740XEz = new C849740XEz();
        this.v = c849740XEz;
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setAdapter(c849740XEz);
        }
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this.context));
        }
        C849740XEz c849740XEz2 = this.v;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(C0BYA.class, new C0BYE());
        }
        C849740XEz c849740XEz3 = this.v;
        if (c849740XEz3 != null) {
            T t2 = this.b;
            if (t2 instanceof BaseTalkApplyListPresenter) {
                baseTalkApplyListPresenter = (BaseTalkApplyListPresenter) t2;
            } else {
                baseTalkApplyListPresenter = null;
            }
            c849740XEz3.LLLLJI(C0BYJ.class, new C0BYK(baseTalkApplyListPresenter, this.i));
        }
        C849740XEz c849740XEz4 = this.v;
        if (c849740XEz4 != null) {
            c849740XEz4.LLLLJI(C0BYL.class, new C0BYM(new AnonymousClass2(this), new AnonymousClass3(this), 2));
        }
        C849740XEz c849740XEz5 = this.v;
        if (c849740XEz5 != null) {
            c849740XEz5.LLLLJI(C294150BYc.class, new C294130BYa());
        }
        C849740XEz c849740XEz6 = this.v;
        if (c849740XEz6 != null) {
            c849740XEz6.a = this.i;
        }
        if (!this.I && this.K && (textView3 = this.q) != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.q;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
        }
        Context context = this.context;
        if (context != null && (textView2 = this.q) != null) {
            textView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f086550));
        }
        BaseRefreshLayout baseRefreshLayout = this.h;
        if (baseRefreshLayout != null) {
            baseRefreshLayout.setmIsDisable(false);
        }
        BaseRefreshLayout baseRefreshLayout2 = this.h;
        if (baseRefreshLayout2 != null) {
            baseRefreshLayout2.setOnRefreshListener(new InterfaceC2276651Dx6() { // from class: X.0BY7
                @Override // X.InterfaceC2276651Dx6
                public final void onFinish() {
                }

                @Override // X.InterfaceC2276651Dx6
                public final void onLoose() {
                }

                @Override // X.InterfaceC2276651Dx6
                public final void onRefresh() {
                    this.LIZ.zh();
                }

                @Override // X.InterfaceC2276651Dx6
                public final void onNormal() {
                    View view = this.LIZ.f5905m;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }
            });
        }
        RecyclerView recyclerView3 = this.n;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS2S0100000_6(this, 5));
        }
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext();
        if (interfaceC294680Ba3PaidLinkMicContext != null && (interfaceC1162204ZtDR = interfaceC294680Ba3PaidLinkMicContext.dR()) != null && (observableOnValueChanged = interfaceC1162204ZtDR.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 248), 112))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.D);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cli);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cgb);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.a2k);
        this.x = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.sz0);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.szz);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.szy);
        TextView textView5 = this.y;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS43S0100000_6(this, 153));
        }
        View view = this.z;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 154));
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.L = new BannerWidget(value, 21L, "apply_message_panel", null, new C0BP1() { // from class: X.0BY9
            @Override // X.C0BP1
            public final void LIZ(Map map, boolean z) {
            }

            @Override // X.C0BP1
            public final boolean LIZIZ() {
                this.LIZ.getClass();
                return false;
            }
        });
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.e = WidgetManager.of((FragmentActivity) context2, this.contentView);
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
            View view2 = this.contentView;
            if (view2 != null) {
                Runnable runnable = new Runnable() { // from class: X.0BY6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        WidgetManager widgetManager;
                        LinkApplyListWidget linkApplyListWidget = this.a;
                        if (linkApplyListWidget.contentView != null && (widgetManager = linkApplyListWidget.e) != null) {
                            widgetManager.load(R.id.iu__res_0x7f0a3cdd, linkApplyListWidget.L);
                        }
                    }
                };
                C0BZ7 c0bz7LIZ2 = C671040QDr.LIZ();
                if (c0bz7LIZ2 != null) {
                    jLIZ = c0bz7LIZ2.LIZ();
                } else {
                    jLIZ = 1000;
                }
                TimonTransmit.android_view_View_postDelayed(view2, runnable, jLIZ);
            }
        } else {
            WidgetManager widgetManager = this.e;
            if (widgetManager != null) {
                widgetManager.load(R.id.iu__res_0x7f0a3cdd, this.L);
            }
        }
        this.M.add(RxBus.LIZJ().LIZIZ(C1184404dT.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 247), 112), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(71), 112)));
        C849740XEz c849740XEz7 = this.v;
        if (c849740XEz7 != null) {
            c849740XEz7.LLLLJI(ILinkPlayerInfoBridge.class, new C295860Bbx(this.N, 0));
        }
        if ((this.I || this.K) && (textView = this.q) != null) {
            textView.setVisibility(0);
        }
        TextView textView6 = this.q;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS40S0100000_2(this, 400));
        }
        Ah(false, true);
        C0BZ7 c0bz7LIZ3 = C671040QDr.LIZ();
        if (c0bz7LIZ3 != null && c0bz7LIZ3.LIZIZ() && (adminInviteAndApplyViewModel = (AdminInviteAndApplyViewModel) this.c.getValue()) != null && (mutableLiveData = adminInviteAndApplyViewModel.f) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 18));
        }
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dr_);
        if (C309360Bxj.LIZLLL()) {
            InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
            if (room2 != null) {
                value2 = room2.getValue();
            }
            if (!C07NN.LIZJ(value2).ch()) {
                ViewGroup viewGroup = this.f;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS43S0100000_6(this, 163));
                    return;
                }
                return;
            }
        }
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
    }

    /* renamed from: com.bytedance.android.live.liveinteract.linkpanel.widget.LinkApplyListWidget$onCreate$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, LinkApplyListWidget.class, "paidQueueTabChanged", "paidQueueTabChanged(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            LinkApplyListWidget linkApplyListWidget = (LinkApplyListWidget) this.receiver;
            int i2 = linkApplyListWidget.B;
            linkApplyListWidget.B = i;
            C0BY3 c0by3 = (C0BY3) linkApplyListWidget.b;
            if (c0by3 != null) {
                c0by3.LJI("audienceIncreasePriceApplySuccess", i, true, true, "", 50L);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabIndex: ");
            sb.append(i);
            ALogger.d("BaseTalkApplyListFragment", StringBuilderCache.release(sb));
            if (i2 != linkApplyListWidget.B) {
                linkApplyListWidget.xh();
            }
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.linkpanel.widget.LinkApplyListWidget$onCreate$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, LinkApplyListWidget.class, "sortCommonQueue", "sortCommonQueue(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            LinkApplyListWidget linkApplyListWidget = (LinkApplyListWidget) this.receiver;
            linkApplyListWidget.getClass();
            Integer numLIZ = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE.LIZ();
            if (numLIZ != null && i == numLIZ.intValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sortCommonQueue same order:");
                sb.append(i);
                ALogger.i("BaseTalkApplyListFragment", StringBuilderCache.release(sb));
                return;
            }
            C0BY3 c0by3 = (C0BY3) linkApplyListWidget.b;
            if (c0by3 == null) {
                return;
            }
            c0by3.LJIIJJI(i, new ALambdaS890S0100000_6(linkApplyListWidget, 249));
        }
    }

    @Override // X.C0BY4
    public final void Ig(boolean z) {
        String strLJJIII;
        TextView textView = this.f5906t;
        if (textView != null) {
            if (z) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d1b);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d1a);
            }
            textView.setText(strLJJIII);
        }
    }

    @Override // X.C0BY4
    public final void Jg(boolean z) {
        if (z && !this.i.isEmpty()) {
            if (this.i.get(r1.size() - 1) instanceof C0BYA) {
                this.i.removeLast();
            }
        }
    }

    @Override // X.C0BY4
    public final void Kg(List<? extends ILinkPlayerInfoBridge> linkPlayerInfos) {
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        if (Lists.isEmpty(linkPlayerInfos) && !LinkPanelUtilKt.LJIL()) {
            ((C0BY3) this.b).LJ();
        } else {
            ((C0BY3) this.b).LJI("onCheckApplySuccessListNotEmpty", this.B, true, false, "", 20L);
        }
    }

    public final List<String> wh(List<? extends ILinkPlayerInfoBridge> list) {
        String idString;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                if (user == null || (idString = user.getIdString()) == null) {
                    idString = "";
                }
                arrayList.add(idString);
            }
        }
        return arrayList;
    }

    @Override // X.C0BY4
    public final void Lg(List<? extends ILinkPlayerInfoBridge> linkPlayerInfos) {
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        if (Lists.isEmpty(linkPlayerInfos)) {
            ((C0BY3) this.b).LJIIIIZZ();
        } else {
            this.G = false;
            LinearLayout linearLayout = this.o;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.n;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.p;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            TextView textView = this.q;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b68));
            }
            TextView textView2 = this.r;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b67));
            }
            Ah(false, true);
        }
        if (!LinkPanelUtilKt.LJIL() && !this.C) {
            this.C = true;
            xh();
        }
    }

    @Override // X.C0BY4
    public final void onFailed(Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.contentView == null) {
            C315150CGw.LJFF("apply_panel", null, -40001, "contentView is null", 2);
            return;
        }
        C315150CGw.LJFF("apply_panel", throwable, null, null, 12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        this.G = false;
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.o;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.p;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        Ah(true, false);
        this.F = true;
        vh();
    }

    @Override // X.C0BY4
    public final void uh(C0A92 body) {
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(body, "body");
        LinearLayout linearLayout = this.o;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.p;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        Ah(false, true);
        IRoom iRoom = this.H;
        if ((iRoom != null && (owner = iRoom.getOwner()) != null && owner.getSecret() == 1) || (!this.I && this.K)) {
            ImageView imageView = this.s;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer = this.u;
            if (onlineFriendsCircleContainer != null) {
                onlineFriendsCircleContainer.setVisibility(8);
                return;
            }
            return;
        }
        this.G = true;
        if (Lists.isEmpty(body.LIZ)) {
            ImageView imageView2 = this.s;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            TextView textView = this.q;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
            }
        } else {
            ImageView imageView3 = this.s;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer2 = this.u;
            if (onlineFriendsCircleContainer2 != null) {
                onlineFriendsCircleContainer2.LIZ(body.LIZ);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer3 = this.u;
            if (onlineFriendsCircleContainer3 != null) {
                onlineFriendsCircleContainer3.setVisibility(0);
            }
            TextView textView2 = this.q;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
            }
        }
        TextView textView3 = this.r;
        if (textView3 != null) {
            textView3.setText(body.LIZIZ);
        }
        TextView textView4 = this.q;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
        }
        TextView textView5 = this.q;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS43S0100000_6(this, 155));
        }
    }

    public final void Ah(boolean z, boolean z2) {
        boolean z3;
        IRoom iRoom = this.H;
        boolean z4 = true;
        if (iRoom != null && iRoom.isLiveTypeAudio() && Intrinsics.areEqual(C0C07.LLFFF.LIZ(), Boolean.FALSE)) {
            z3 = true;
        } else {
            z3 = false;
        }
        IRoom iRoom2 = this.H;
        if (iRoom2 == null || iRoom2.isLiveTypeAudio() || !Intrinsics.areEqual(C0C07.LLJJIJIL.LIZ(), Boolean.FALSE)) {
            z4 = false;
        }
        if (!z && !z2 && (z3 || z4)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.a2j);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.a2j);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }

    @Override // X.C0BY4
    public final void th(List<? extends ILinkPlayerInfoBridge> linkPlayerInfos, long j, boolean z, String nextCursor, String reqSource, boolean z2, int i, boolean z3, boolean z4) throws JSONException {
        ViewTreeObserver viewTreeObserver;
        RecyclerView.Adapter adapter;
        LinkedList<Object> linkedList;
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        Intrinsics.checkNotNullParameter(nextCursor, "nextCursor");
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        if (this.contentView == null) {
            return;
        }
        if (this.B == WaitingListType.UNKNOWN.ordinal()) {
            this.B = i;
        }
        final BaseRefreshLayout baseRefreshLayout = this.h;
        if (baseRefreshLayout != null && baseRefreshLayout.e) {
            this.f5904J.postDelayed(new Runnable() { // from class: X.0BYC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    baseRefreshLayout.A.run();
                }
            }, 1000L);
        }
        this.G = false;
        if (Intrinsics.areEqual(reqSource, "anchorChangeSortType")) {
            this.i.clear();
        }
        boolean z5 = this.l;
        if (j > linkPlayerInfos.size() && z5 && !z4) {
            if (!C311760C3v.LIZ(this.j) && !C311760C3v.LIZ(linkPlayerInfos)) {
                ArrayList arrayList = (ArrayList) wh(this.j);
                arrayList.retainAll(wh(linkPlayerInfos));
                if (arrayList.size() > 0) {
                    this.j.clear();
                }
            }
        } else {
            this.j.clear();
        }
        this.j.addAll(linkPlayerInfos);
        if (!this.F) {
            this.F = true;
            vh();
        }
        C849740XEz c849740XEz = this.v;
        if (c849740XEz != null) {
            LinkedList<ILinkPlayerInfoBridge> linkedList2 = this.j;
            if (Lists.isEmpty(linkedList2)) {
                if (z3 && !LinkPanelUtilKt.LJJIFFI()) {
                    this.i.clear();
                    this.i.add(new C0BYL(this.B, ApplyTitlePanelType.ANCHOR_APPLY, ((C0BY3) this.b).LJIIIZ()));
                    if (this.B == WaitingListType.PAID.ordinal()) {
                        this.i.add(new C294150BYc(3));
                    } else if (this.B == WaitingListType.NORMAL.ordinal()) {
                        this.i.add(new C294150BYc(5));
                    }
                }
                linkedList = this.i;
            } else {
                C0BYA c0bya = new C0BYA();
                this.i.clear();
                this.i.addAll(linkedList2);
                Iterator<Object> it = this.i.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    if ((next instanceof ILinkPlayerInfoBridge) && ((ILinkPlayerInfoBridge) next).isAddPrice()) {
                        i2++;
                    }
                }
                if (i2 > 0 && LinkPanelUtilKt.LJJI()) {
                    if (LinkPanelUtilKt.LJJIL()) {
                        this.i.add(0, new C0BYJ(false, 3, ApplyTitlePanelType.ANCHOR_APPLY));
                    } else {
                        LinkedList<Object> linkedList3 = this.i;
                        ApplyTitlePanelType applyTitlePanelType = ApplyTitlePanelType.ANCHOR_APPLY;
                        linkedList3.add(0, new C0BYJ(true, 1, applyTitlePanelType));
                        int i3 = i2 + 1;
                        if (this.i.size() > i3) {
                            this.i.add(i3, new C0BYJ(true, 2, applyTitlePanelType));
                        }
                    }
                } else if (LinkPanelUtilKt.LJJIL() && LinkPanelUtilKt.LJJIFFI()) {
                    if (!this.i.isEmpty()) {
                        this.i.add(0, new C0BYJ(false, 3, ApplyTitlePanelType.ANCHOR_APPLY));
                    }
                } else if (z3 && !LinkPanelUtilKt.LJJI()) {
                    this.i.add(0, new C0BYL(this.B, ApplyTitlePanelType.ANCHOR_APPLY, ((C0BY3) this.b).LJIIIZ()));
                } else if (this.i.size() > 0) {
                    this.i.add(0, new C0BYJ(false, 2, ApplyTitlePanelType.ANCHOR_APPLY));
                }
                if (!z) {
                    c0bya.LIZ = 1;
                } else {
                    c0bya.LIZ = 0;
                }
                if (!(this.i.getLast() instanceof C0BYA)) {
                    this.i.add(c0bya);
                } else {
                    this.i.removeLast();
                    this.i.add(c0bya);
                }
                this.l = z;
                linkedList = this.i;
            }
            c849740XEz.a = linkedList;
        }
        C849740XEz c849740XEz2 = this.v;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        if (!C315150CGw.LIZ("apply_panel")) {
            C315150CGw.LJIIIIZZ("apply_panel");
            RecyclerView recyclerView = this.n;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() == 0) {
                C315150CGw.LJ("apply_panel");
            } else {
                RecyclerView recyclerView2 = this.n;
                if (recyclerView2 != null && (viewTreeObserver = recyclerView2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BY5
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            ViewTreeObserver viewTreeObserver2;
                            RecyclerView recyclerView3 = this.a.n;
                            if (recyclerView3 != null && (viewTreeObserver2 = recyclerView3.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                            }
                            C315150CGw.LJ("apply_panel");
                        }
                    });
                }
            }
        }
        if (Lists.isEmpty(this.i)) {
            RecyclerView recyclerView3 = this.n;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            LinearLayout linearLayout = this.o;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.p;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            RecyclerView recyclerView4 = this.n;
            if (recyclerView4 != null) {
                recyclerView4.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.o;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.p;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        Ah(false, Lists.isEmpty(this.i));
        this.A = nextCursor;
        if (z2) {
            ViewGroup viewGroup = this.x;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            IRoom iRoom = this.H;
            if (iRoom != null) {
                C0CB7.LJJIJIIJI(iRoom.getRoomId(), j);
            }
        }
        if (!this.C) {
            this.C = true;
            xh();
        }
    }
}

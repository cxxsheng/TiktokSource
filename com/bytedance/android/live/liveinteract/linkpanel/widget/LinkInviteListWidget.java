package com.bytedance.android.live.liveinteract.linkpanel.widget;

import X.AbstractC293770BWq;
import X.AbstractC293780BWr;
import X.C07P4;
import X.C0A92;
import X.C0B3X;
import X.C0B78;
import X.C0B79;
import X.C0BX0;
import X.C0BX2;
import X.C0BZ7;
import X.C0CB7;
import X.C0Q6W;
import X.C0XEP;
import X.C0XF0;
import X.C12M5;
import X.C1621630sBy;
import X.C292590BSc;
import X.C293730BWm;
import X.C293740BWn;
import X.C293830BWw;
import X.C295180Bar;
import X.C309360Bxj;
import X.C313120C9b;
import X.C315150CGw;
import X.C668690Q4q;
import X.C671040QDr;
import X.C849740XEz;
import X.InterfaceC1260704pm;
import X.InterfaceC293720BWl;
import X.InterfaceC295530BbQ;
import X.InterfaceC313580CAv;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.FriendsInviteListBinder;
import com.bytedance.android.live.liveinteract.common.ui.OnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S1210000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes52.dex */
public final class LinkInviteListWidget extends AbstractC293770BWq {
    public static final /* synthetic */ int P = 0;
    public int B;
    public boolean C;
    public BannerWidget D;
    public WidgetManager E;
    public DataCenter I;
    public Disposable K;
    public ViewGroup d;
    public RecyclerView e;
    public C849740XEz f;
    public LinearLayout g;
    public LinearLayout h;
    public IRoom k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5909m;
    public String p;
    public boolean q;
    public boolean r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f5910t;
    public TextView u;
    public View v;
    public OnlineFriendsCircleContainer w;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(136));
    public final LinkedList<Object> i = new LinkedList<>();
    public final LinkedList<Object> j = new LinkedList<>();
    public final boolean n = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
    public final C293740BWn o = new C293740BWn();
    public final List<ILinkPlayerInfoBridge> x = new ArrayList();
    public final List<C293730BWm> y = new ArrayList();
    public final List<ILinkPlayerInfoBridge> z = new ArrayList();
    public final Map<String, String> A = new LinkedHashMap();
    public final Lazy F = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(137));
    public final boolean G = true;
    public final Function1<String, Boolean> H = new ALambdaS889S0100000_5(this, 45);

    /* renamed from: J, reason: collision with root package name */
    public int f5907J = -1;
    public final CompositeDisposable L = new CompositeDisposable();
    public final C293830BWw M = new InterfaceC295530BbQ() { // from class: X.0BWw
        @Override // X.InterfaceC295530BbQ
        public final void kF(int i, ILinkPlayerInfoBridge linkPlayerInfo) {
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        }

        @Override // X.InterfaceC295530BbQ
        public final void sc(ILinkPlayerInfoBridge linkPlayerInfo) {
            Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
            LinkInviteListWidget.xh(this.a, linkPlayerInfo, false, 6);
        }
    };
    public LinkInviteListWidget$mInviteCallback$1 N = new InterfaceC313580CAv() { // from class: com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget$mInviteCallback$1
        @Override // X.InterfaceC313580CAv
        public final void N(IBaseUser user, List<? extends INoticeInfo> list) {
            IRoom iRoom;
            FriendsInviteListBinder friendsInviteListBinder;
            C849740XEz c849740XEz;
            InterfaceC293720BWl interfaceC293720BWl;
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
            String idString;
            String idString2;
            Intrinsics.checkNotNullParameter(user, "user");
            LinkInviteListWidget linkInviteListWidget = this.LIZ;
            Context context = linkInviteListWidget.context;
            if (context == null || (iRoom = linkInviteListWidget.k) == null) {
                return;
            }
            int i = 0;
            if (list != null && !list.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logInviteByIM: source = ");
                sb.append("panel_friend");
                ALogger.i("InvitePageLogger", StringBuilderCache.release(sb));
                boolean needPush = list.get(0).getNeedPush();
                String action = list.get(0).getAction();
                if (action == null) {
                    action = "";
                }
                IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
                if (iMiddlewareHostSocial != null) {
                    iMiddlewareHostSocial.inviteFriendByIM(context, user, new ALambdaS8S1210000_6(iRoom, this.LIZ, needPush, action, 0));
                }
            }
            C0XF0<?, ?> c0xf0LIZ = null;
            int i2 = -1;
            if (!((ArrayList) this.LIZ.y).isEmpty()) {
                LinkInviteListWidget linkInviteListWidget2 = this.LIZ;
                if (!linkInviteListWidget2.l && !linkInviteListWidget2.n) {
                    Iterator<Object> it = linkInviteListWidget2.i.iterator();
                    iLinkPlayerInfoBridge = null;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (next instanceof C293730BWm) {
                            C293730BWm c293730BWm = (C293730BWm) next;
                            IBaseUser user2 = c293730BWm.LIZ.getUser();
                            if (user2 != null) {
                                idString2 = user2.getIdString();
                            } else {
                                idString2 = null;
                            }
                            if (Intrinsics.areEqual(idString2, user.getIdString())) {
                                iLinkPlayerInfoBridge = c293730BWm.LIZ;
                                i2 = i;
                            }
                        }
                        i = i3;
                    }
                } else {
                    Iterator<Object> it2 = linkInviteListWidget2.j.iterator();
                    iLinkPlayerInfoBridge = null;
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i4 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (next2 instanceof C293730BWm) {
                            C293730BWm c293730BWm2 = (C293730BWm) next2;
                            IBaseUser user3 = c293730BWm2.LIZ.getUser();
                            if (user3 != null) {
                                idString = user3.getIdString();
                            } else {
                                idString = null;
                            }
                            if (Intrinsics.areEqual(idString, user.getIdString())) {
                                iLinkPlayerInfoBridge = c293730BWm2.LIZ;
                                i2 = i;
                            }
                        }
                        i = i4;
                    }
                }
                if (iLinkPlayerInfoBridge != null) {
                    if (iLinkPlayerInfoBridge.isActive() && iLinkPlayerInfoBridge.getListUserType() == 2) {
                        iLinkPlayerInfoBridge.setInviting(true);
                    }
                    iLinkPlayerInfoBridge.setLastInvitedTimeMillis(TimeUtil.LIZJ());
                }
            }
            if (Intrinsics.areEqual(((LinkedHashMap) this.LIZ.A).get(user.getIdString()), "friend")) {
                this.LIZ.A.remove(user.getIdString());
                C849740XEz c849740XEz2 = this.LIZ.f;
                if (c849740XEz2 != null && (interfaceC293720BWl = c849740XEz2.b) != null) {
                    c0xf0LIZ = ((C0XEP) interfaceC293720BWl).LIZ(3);
                }
                if ((c0xf0LIZ instanceof FriendsInviteListBinder) && (friendsInviteListBinder = (FriendsInviteListBinder) c0xf0LIZ) != null && (c849740XEz = friendsInviteListBinder.h) != null) {
                    c849740XEz.notifyItemChanged(i2);
                }
            }
            C849740XEz c849740XEz3 = this.LIZ.f;
            if (c849740XEz3 != null) {
                c849740XEz3.notifyDataSetChanged();
            }
        }
    };

    /* renamed from: O, reason: collision with root package name */
    public final C292590BSc f5908O = new InterfaceC1260704pm() { // from class: X.0BSc
        @Override // X.InterfaceC1260704pm
        public final void LIZIZ() {
            DataCenter dataCenter = this.LIZ.I;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_audio_talk_show_invite_list_or_search", Boolean.TRUE);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d39ac;
    }

    @Override // X.AbstractC293770BWq, X.C0BV9, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C315150CGw.LIZJ("invite_panel");
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        boolean z = true;
        if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
            return;
        }
        if (LinkPanelUtilKt.LJIJ(this.l)) {
            AbstractC293780BWr abstractC293780BWr = (AbstractC293780BWr) this.b;
            if (!this.l && !LinkPanelUtilKt.LJJIJIIJIL()) {
                z = false;
            }
            abstractC293780BWr.LIZLLL(z);
            return;
        }
        ((AbstractC293780BWr) this.b).LJ();
    }

    public final void wh() {
        ViewTreeObserver viewTreeObserver;
        RecyclerView.Adapter adapter;
        if (!C315150CGw.LIZ("invite_panel")) {
            C315150CGw.LJIIIIZZ("invite_panel");
            RecyclerView recyclerView = this.e;
            if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() == 0) {
                C315150CGw.LJ("invite_panel");
                return;
            }
            RecyclerView recyclerView2 = this.e;
            if (recyclerView2 == null || (viewTreeObserver = recyclerView2.getViewTreeObserver()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0BWt
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    RecyclerView recyclerView3 = this.a.e;
                    if (recyclerView3 != null && (viewTreeObserver2 = recyclerView3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    C315150CGw.LJ("invite_panel");
                }
            });
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData<Pair<C12M5<PlayerInfoListData>, Throwable>> mutableLiveData;
        super.onDestroy();
        T t2 = this.b;
        if (t2 != 0) {
            t2.LIZ = null;
        }
        Disposable disposable = this.K;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.L.clear();
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            AdminInviteAndApplyViewModel adminInviteAndApplyViewModel = (AdminInviteAndApplyViewModel) this.c.getValue();
            if (adminInviteAndApplyViewModel != null && (mutableLiveData = adminInviteAndApplyViewModel.g) != null) {
                mutableLiveData.setValue(null);
            }
            WidgetManager widgetManager = this.E;
            if (widgetManager != null) {
                widgetManager.unload(this.D);
            }
            WidgetManager widgetManager2 = this.E;
            if (widgetManager2 != null) {
                widgetManager2.contentView = null;
            }
            this.D = null;
            this.a = null;
            this.contentView = null;
            this.containerView = null;
            this.N = null;
        }
    }

    public final void th() {
        String str;
        if (this.q && this.r) {
            String str2 = this.p;
            String str3 = "seat";
            if (!Intrinsics.areEqual(str2, "seat")) {
                str3 = "card";
                if (!Intrinsics.areEqual(str2, "card")) {
                    str3 = "icon";
                }
            }
            DataCenter dataCenter = this.I;
            if (dataCenter != null) {
                str = (String) dataCenter.get("data_task_name_when_open_invite_panel", "");
            } else {
                str = null;
            }
            C295180Bar.LJIIJJI(0, ((ArrayList) this.x).size(), "invite", ((ArrayList) this.y).size(), str3, str, false);
            if (C309360Bxj.LIZLLL()) {
                C295180Bar.LJIIZILJ("show", 1, "invite", 0, ((ArrayList) this.x).size(), ((ArrayList) this.y).size());
            }
        }
    }

    public final boolean vh() {
        List onlineUserList;
        String idString;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        ILinkUserInfoCenter iLinkUserInfoCenter = (ILinkUserInfoCenter) this.F.getValue();
        if (iLinkUserInfoCenter != null && (onlineUserList = iLinkUserInfoCenter.getOnlineUserList()) != null) {
            if ((onlineUserList instanceof Collection) && onlineUserList.isEmpty()) {
                return false;
            }
            Iterator it = onlineUserList.iterator();
            while (it.hasNext()) {
                IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0296 A[PHI: r0
      0x0296: PHI (r0v31 com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService) = 
      (r0v30 com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService)
      (r0v36 com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService)
     binds: [B:58:0x0289, B:60:0x0294] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02da  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.widget.LinkInviteListWidget.onCreate():void");
    }

    @Override // X.AbstractC293770BWq
    public final void onFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.contentView == null) {
            C315150CGw.LJFF("invite_panel", null, -40001, "contentView is null", 2);
            return;
        }
        C315150CGw.LJFF("invite_panel", throwable, null, null, 12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        this.r = true;
        th();
    }

    public final int uh(int i) {
        int iLIZJ = LinkPanelUtilKt.LIZJ();
        int curUILayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurUILayout();
        if ((((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null && C668690Q4q.LJIIIIZZ(curUILayout)) || (iLIZJ != 8 && (iLIZJ != 5 || LinkMicPlayMode.isEqualOnVoice(C309360Bxj.LJIIJ().getCurrentRoom()) || !LinkPanelUtilKt.LJJIIZI(curUILayout)))) {
            return i;
        }
        return i + 1;
    }

    public final void zh(View view) {
        if (DoubleClickUtil.isDoubleClick(view.getId(), 1500L)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showIMInvitePage: social service = ");
        sb.append(ServiceManager.getService(IMiddlewareHostSocial.class));
        ALogger.i("LinkInviteListWidget", StringBuilderCache.release(sb));
        IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
        if (iMiddlewareHostSocial != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iMiddlewareHostSocial.showInviteFriendActivity(context, new ALambdaS890S0100000_6(this, 254));
        }
    }

    @Override // X.AbstractC293770BWq
    public final void Ig(List<? extends ILinkPlayerInfoBridge> linkPlayerInfos) {
        String idString;
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        if (this.contentView == null) {
            return;
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkPlayerInfos) {
            IBaseUser user = ((ILinkPlayerInfoBridge) obj).getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString, currentUserIdStr)) {
                arrayList.add(obj);
            }
        }
        if (Lists.isEmpty(arrayList)) {
            ((AbstractC293780BWr) this.b).LJFF();
            return;
        }
        this.i.clear();
        Object obj2 = new Object() { // from class: X.0BX4
        };
        if (LinkPanelUtilKt.LIZJ() != 4) {
            this.i.add(obj2);
        }
        this.i.addAll(arrayList);
        C849740XEz c849740XEz = this.f;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    @Override // X.AbstractC293770BWq
    public final void Jg(C0A92 body) {
        TextView textView;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(body, "body");
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.g;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        IRoom iRoom = this.k;
        if ((iRoom != null && (owner = iRoom.getOwner()) != null && owner.getSecret() == 1) || (!this.l && this.n)) {
            View view = this.v;
            if (view != null) {
                view.setVisibility(0);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer = this.w;
            if (onlineFriendsCircleContainer != null) {
                onlineFriendsCircleContainer.setVisibility(8);
                return;
            }
            return;
        }
        if (Lists.isEmpty(body.LIZ)) {
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = this.v;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer2 = this.w;
            if (onlineFriendsCircleContainer2 != null) {
                onlineFriendsCircleContainer2.LIZ(body.LIZ);
            }
            OnlineFriendsCircleContainer onlineFriendsCircleContainer3 = this.w;
            if (onlineFriendsCircleContainer3 != null) {
                onlineFriendsCircleContainer3.setVisibility(0);
            }
        }
        TextView textView2 = this.u;
        if (textView2 != null) {
            textView2.setText(body.LIZIZ);
        }
        if (this.l && (textView = this.f5910t) != null) {
            textView.setVisibility(0);
        }
        TextView textView3 = this.f5910t;
        if (textView3 != null) {
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
        }
        TextView textView4 = this.f5910t;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS43S0100000_6(this, 156));
        }
    }

    @Override // X.AbstractC293770BWq
    public final void Lg(PlayerInfoListData data) {
        boolean z;
        String str;
        List<ILinkPlayerInfoBridge> aiGuests;
        List<ILinkPlayerInfoBridge> friends;
        List<ILinkPlayerInfoBridge> aiGuests2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.contentView == null) {
            return;
        }
        this.r = true;
        List<ILinkPlayerInfoBridge> playerInfo = data.getPlayerInfo();
        if (playerInfo != null && !playerInfo.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z && (((friends = data.getFriends()) == null || friends.isEmpty()) && ((aiGuests2 = data.getAiGuests()) == null || aiGuests2.isEmpty()))) {
            wh();
            LinearLayout linearLayout = this.h;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.g;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            th();
            return;
        }
        List<ILinkPlayerInfoBridge> playerInfo2 = data.getPlayerInfo();
        List<ILinkPlayerInfoBridge> friends2 = data.getFriends();
        if (playerInfo2 != null && playerInfo2.size() == ((ArrayList) this.x).size() && friends2 != null && friends2.size() == ((ArrayList) this.y).size() && ((aiGuests = data.getAiGuests()) == null || aiGuests.isEmpty())) {
            return;
        }
        LinearLayout linearLayout3 = this.h;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        LinearLayout linearLayout4 = this.g;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        ((ArrayList) this.x).clear();
        ((ArrayList) this.y).clear();
        ((ArrayList) this.z).clear();
        this.B = 0;
        List<ILinkPlayerInfoBridge> playerInfo3 = data.getPlayerInfo();
        if (playerInfo3 == null) {
            playerInfo3 = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it = playerInfo3.iterator();
        while (it.hasNext()) {
            ((ArrayList) this.x).add(it.next());
        }
        List<ILinkPlayerInfoBridge> friends3 = data.getFriends();
        if (friends3 == null) {
            friends3 = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it2 = friends3.iterator();
        while (it2.hasNext()) {
            ((ArrayList) this.y).add(new C293730BWm((ILinkPlayerInfoBridge) it2.next()));
        }
        List<ILinkPlayerInfoBridge> aiGuests3 = data.getAiGuests();
        if (aiGuests3 == null) {
            aiGuests3 = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it3 = aiGuests3.iterator();
        while (it3.hasNext()) {
            ((ArrayList) this.z).add(it3.next());
        }
        th();
        String str2 = null;
        if (C0Q6W.LJLILLLLZI() && C07P4.LJ(this.k, null)) {
            LinkedList<Object> linkedList = this.i;
            linkedList.clear();
            linkedList.add(new C0BX2(0));
            linkedList.add(new C0BX0((byte) 8));
            linkedList.add(new C0B78(new LinkedList(), this.z));
            if ((!((ArrayList) this.x).isEmpty()) || (true ^ ((ArrayList) this.y).isEmpty())) {
                linkedList.add(new C0BX0((byte) 4));
            }
            linkedList.addAll(this.x);
            linkedList.addAll(this.y);
        } else {
            LinkedList<Object> linkedList2 = this.i;
            linkedList2.clear();
            linkedList2.add(new C0BX2(0));
            this.B++;
            if ((!((ArrayList) this.x).isEmpty()) || (!((ArrayList) this.y).isEmpty()) || (!((ArrayList) this.z).isEmpty())) {
                if ((this.l || this.n) && (((ArrayList) this.y).size() > 0 || ((ArrayList) this.z).size() > 0)) {
                    LinkedList<Object> linkedList3 = this.j;
                    linkedList3.clear();
                    linkedList3.addAll(this.y);
                    if (linkedList3.size() > 0) {
                        linkedList3.add(C0B79.LIZ);
                    }
                    linkedList2.add(new C0B78(this.j, this.z));
                }
                List<ILinkPlayerInfoBridge> list = this.x;
                if ((list == null || ((ArrayList) list).isEmpty()) && (this.n || this.l)) {
                    linkedList2.add(new Object() { // from class: X.0BX1
                    });
                } else {
                    linkedList2.addAll(this.x);
                    this.B += ((ArrayList) this.x).size();
                }
            }
            if (!this.l && !this.n && (true ^ ((ArrayList) this.y).isEmpty())) {
                linkedList2.addAll(this.y);
            }
            if (!this.l && !this.n) {
                linkedList2.add(C0B79.LIZ);
                linkedList2.add(new C0BX2(UtilityKotlinExtentionsKt.LJIIJ(20)));
            }
            if (this.l || this.n) {
                RecyclerView recyclerView3 = this.e;
                if (recyclerView3 != null) {
                    recyclerView3.removeItemDecoration(this.o);
                }
                RecyclerView recyclerView4 = this.e;
                if (recyclerView4 != null) {
                    recyclerView4.addItemDecoration(this.o);
                }
                LiveAccessibilityHelper.LIZ(this.e, C1621630sBy.LJJIII(R.string.__res_0x7f119d4d));
            }
            LinkedList<Object> linkedList4 = this.j;
            linkedList4.clear();
            linkedList4.addAll(this.y);
            if (linkedList4.size() > 0) {
                linkedList4.add(C0B79.LIZ);
            }
        }
        C849740XEz c849740XEz = this.f;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
        wh();
        boolean z2 = this.G;
        DataCenter dataCenter = this.I;
        if (dataCenter != null) {
            str2 = (String) dataCenter.get("data_task_name_when_open_invite_panel", "");
        }
        if (!C295180Bar.LJIIIIZZ()) {
            HashMap map = new HashMap();
            C295180Bar.LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
            C295180Bar.LJJIJIIJI(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
            if (z2) {
                str = "voice_live";
            } else {
                str = "video_live";
            }
            map.put("live_type", str);
            map.put("enter_from", "live_detail");
            map.put("user_type", "link_user");
            if (!TextUtils.isEmpty(str2)) {
                map.put("is_task", ProfileManager.VERSION);
                Intrinsics.checkNotNull(str2);
                map.put("activity_name", str2);
            }
            C295180Bar.LJJIJLIJ("livesdk_anchor_connection_invite_show", map, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC293770BWq
    public final void Kg(List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> invitedList, List<? extends INoticeInfo> list) {
        IRoom iRoom;
        String idString;
        String idString2;
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
        Context context = this.context;
        if (context == null || (iRoom = this.k) == null) {
            return;
        }
        if (list != null) {
            for (INoticeInfo iNoticeInfo : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logInviteByIM: source = ");
                sb.append("panel_friends");
                ALogger.i("InvitePageLogger", StringBuilderCache.release(sb));
                Iterator<T> it = invitedList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((IMiddlewareHostSocial.InviteFriendsConfig.Friend) next).getUid(), String.valueOf(iNoticeInfo.getUserId()))) {
                            if (next != null) {
                                ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(next);
                                boolean needPush = iNoticeInfo.getNeedPush();
                                String action = iNoticeInfo.getAction();
                                if (action == null) {
                                    action = "";
                                }
                                IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
                                if (iMiddlewareHostSocial != null) {
                                    iMiddlewareHostSocial.inviteFriendsByIM(context, arrayListArrayListOf, new ALambdaS8S1210000_6(iRoom, this, needPush, action, 1));
                                }
                            }
                        }
                    }
                }
            }
        }
        Set set = SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(invitedList), AFLambdaS358S0000000_6.get$arr$(75)), AFLambdaS358S0000000_6.get$arr$(76)));
        if (!this.l && !this.n) {
            Sequence<C293730BWm> sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.i), AFLambdaS358S0000000_6.get$arr$(73));
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            for (C293730BWm c293730BWm : sequenceFilter) {
                IBaseUser user = c293730BWm.LIZ.getUser();
                if (user != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (CollectionsKt___CollectionsKt.contains(set, idString2)) {
                    c293730BWm.LIZ.setLastInvitedTimeMillis(TimeUtil.LIZJ());
                }
            }
        } else {
            Sequence<C293730BWm> sequenceFilter2 = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.j), AFLambdaS358S0000000_6.get$arr$(74));
            Intrinsics.checkNotNull(sequenceFilter2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            for (C293730BWm c293730BWm2 : sequenceFilter2) {
                IBaseUser user2 = c293730BWm2.LIZ.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                } else {
                    idString = null;
                }
                if (CollectionsKt___CollectionsKt.contains(set, idString)) {
                    c293730BWm2.LIZ.setLastInvitedTimeMillis(TimeUtil.LIZJ());
                }
            }
        }
        C849740XEz c849740XEz = this.f;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
    }

    public static void xh(LinkInviteListWidget linkInviteListWidget, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, boolean z, int i) {
        boolean z2;
        String str;
        C849740XEz c849740XEz;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if (linkInviteListWidget.isViewValid) {
            if (!LinkPanelUtilKt.LJJIII() && (c849740XEz = linkInviteListWidget.f) != null) {
                c849740XEz.notifyDataSetChanged();
            }
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            if (user != null) {
                if (z2 && !linkInviteListWidget.l && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                        ToastUtil.centerToast(R.string.__res_0x7f118dff);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                    }
                    C0CB7.LJLLLL(TalkRoomOperate.INVITE);
                    return;
                }
                IRoom iRoom = linkInviteListWidget.k;
                if (iRoom == null) {
                    return;
                }
                iRoom.getId();
                int iUh = linkInviteListWidget.uh(linkInviteListWidget.f5907J);
                C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                if (linkPanelTransitService != null) {
                    C313120C9b c313120C9b = new C313120C9b(linkInviteListWidget.k, user, iUh);
                    c313120C9b.LJIIIIZZ = z2;
                    c313120C9b.LJFF = true;
                    if (z) {
                        c313120C9b.LJ = -1;
                    }
                    ((LinkPanelTransitService) linkPanelTransitService).LJFF(c313120C9b);
                }
                if (linkInviteListWidget.l) {
                    str = "anchor";
                } else {
                    str = "administrator";
                }
                C295180Bar.LJII(iUh, str, user.getIdString(), "list");
            }
        }
    }
}

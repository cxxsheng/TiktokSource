package com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget;

import X.AbstractC20956016sl;
import X.AbstractC20957716t2;
import X.AbstractC212611182c;
import X.C0ANK;
import X.C0ANN;
import X.C0PO7;
import X.C1456640ntr;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C17I5;
import X.C17I8;
import X.C17J1;
import X.C17JC;
import X.C17JH;
import X.C17JN;
import X.C17JQ;
import X.C17JX;
import X.C17K1;
import X.C17LF;
import X.C183P;
import X.C183Q;
import X.C20955116sc;
import X.C20988116xw;
import X.C20990216yH;
import X.C20990516yK;
import X.C20990616yL;
import X.C20990916yO;
import X.C20991016yP;
import X.C20991116yQ;
import X.C21049417Ir;
import X.C21049817Iv;
import X.C21051717Jo;
import X.C21051817Jp;
import X.C21051917Jq;
import X.C2359291HGy;
import X.C267270ASs;
import X.C270180Abd;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1456630ntq;
import X.InterfaceC1610640ruF;
import X.InterfaceC1702506eq;
import X.InterfaceC20990816yN;
import X.InterfaceC21050717Je;
import X.InterfaceC21052417Jv;
import X.InterfaceC21056017Lf;
import X.InterfaceC564100Lxd;
import Y.AConsumerS130S0100000_43;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.anchorlink.network.model.AnchorApplyData;
import com.bytedance.android.live.anchorlink.network.model.AnchorPermitData;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveControlPresenter;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveControlWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.LinkBanApi;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScreenLiveControlWidget extends LiveWidget implements InterfaceC20990816yN, InterfaceC1456630ntq, InterfaceC1610640ruF, C17LF {
    public final IMessage a;
    public final C17JC b = new C17JC();
    public InterfaceC21050717Je c;
    public Disposable d;
    public boolean e;
    public Room f;
    public AnchorLinkUserCenter g;
    public ScreenLiveControlPresenter h;
    public ScreenLiveLinkDialog i;
    public final C20991116yQ j;
    public long k;
    public final HashMap<String, String> l;

    /* renamed from: m, reason: collision with root package name */
    public String f5585m;
    public C21051817Jp n;
    public final C21049417Ir o;

    @Override // X.InterfaceC20990816yN
    public final void B5(C20990916yO params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void Gf(C20990916yO params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void Rb(C20990216yH params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void U1(C20990516yK params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void U9(C20990616yL params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void b4(C20991016yP params, AnchorApplyData applyResult, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
    }

    @Override // X.InterfaceC20990816yN
    public final void e7(LinkerMessage linkerMessage) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a207";
    }

    @Override // X.InterfaceC20990816yN
    public final void hg(C20991016yP params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1456630ntq
    public final long getChannelId() {
        return this.k;
    }

    @Override // X.InterfaceC1456630ntq
    public final InterfaceC21050717Je getLinkOutManager() {
        return this.c;
    }

    @Override // X.InterfaceC1456630ntq
    public final AnchorLinkUserCenter getLinkUserCenter() {
        return this.g;
    }

    public final Room Jg() {
        Room room = this.f;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    @Override // X.InterfaceC1456630ntq
    public final String getInviteSource() {
        String str = this.l.get(this.f5585m);
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void Lg() {
        C21051817Jp c21051817Jp = this.n;
        if (c21051817Jp != null) {
            Disposable disposable = c21051817Jp.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            c21051817Jp.LIZIZ = null;
        }
        this.n = null;
    }

    public final void Ig() {
        ScreenLiveLinkDialog screenLiveLinkDialogJa;
        C17JQ.e2.getClass();
        C17JQ c17jqLIZ = C17JH.LIZ();
        if (c17jqLIZ != null && (screenLiveLinkDialogJa = c17jqLIZ.Ja()) != null && screenLiveLinkDialogJa.getFragmentManager() != null && screenLiveLinkDialogJa.getParentFragmentManager() != null) {
            screenLiveLinkDialogJa.dismiss();
        }
        ScreenLiveLinkDialog screenLiveLinkDialog = this.i;
        if (screenLiveLinkDialog != null && screenLiveLinkDialog.isShowing()) {
            screenLiveLinkDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C20991116yQ c20991116yQ = this.j;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(14, this);
        }
        InterfaceC21052417Jv interfaceC21052417Jv = this.b.LIZ.get(0);
        if (interfaceC21052417Jv != null) {
            interfaceC21052417Jv.onClear();
        }
        Ig();
        super.onDestroy();
        ScreenLiveControlPresenter screenLiveControlPresenter = this.h;
        if (screenLiveControlPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            screenLiveControlPresenter = null;
        }
        screenLiveControlPresenter.detachView();
        AnchorLinkUserCenter anchorLinkUserCenter = this.g;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.detach();
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mDiposable");
        }
        C17JC c17jc = this.b;
        c17jc.LIZJ = null;
        AnchorLinkUserCenter anchorLinkUserCenter2 = c17jc.LIZIZ;
        if (anchorLinkUserCenter2 != null) {
            anchorLinkUserCenter2.LIZLLL(c17jc.LJ);
        }
        this.b.LIZ.clear();
        Lg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        AnchorLinkUserCenter linkUserCenter;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm1;
        super.onCreate();
        Object obj = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.e = ((Boolean) obj).booleanValue();
        Object obj2 = this.dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        Room room = (Room) obj2;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.f = room;
        C20991116yQ c20991116yQ = this.j;
        if (c20991116yQ != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            this.c = c20991116yQ.LIZJ(dataCenter);
            this.j.LIZ(14, this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        AnchorLinkUserCenter anchorLinkUserCenter = new AnchorLinkUserCenter(dataCenter2, new InterfaceC21056017Lf() { // from class: X.17Kk
            @Override // X.InterfaceC21056017Lf
            public final long getChannelId() {
                return C17J1.LIZ();
            }
        }, 14);
        this.g = anchorLinkUserCenter;
        anchorLinkUserCenter.LIZIZ();
        AnchorLinkUserCenter anchorLinkUserCenter2 = this.g;
        if (anchorLinkUserCenter2 != null) {
            anchorLinkUserCenter2.LJ(this.o);
        }
        ScreenLiveControlPresenter screenLiveControlPresenter = new ScreenLiveControlPresenter(Jg(), this.a);
        this.h = screenLiveControlPresenter;
        screenLiveControlPresenter.attachView(this);
        Pair pairLIZ = C183P.LIZ(ScreenLiveControlWidget$onCreate$pair$1.INSTANCE);
        C0PO7 c0po7 = (C0PO7) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0po7.b.LIZ(c0po7, C0PO7.c[0])).LIZLLL(this);
        C183Q.LIZ("IScreenLiveService", (C1627510sLS) pairLIZ.getFirst());
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        Intrinsics.checkNotNullParameter(disposable, "<set-?>");
        this.d = disposable;
        C17JC c17jc = this.b;
        c17jc.getClass();
        InterfaceC1456630ntq.f2.getClass();
        InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
        if (interfaceC1456630ntqLIZ != null) {
            linkUserCenter = interfaceC1456630ntqLIZ.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        c17jc.LIZIZ = linkUserCenter;
        if (linkUserCenter != null) {
            linkUserCenter.LJ(c17jc.LJFF);
        }
        if (c17jc.LIZIZ == null) {
            HashMap map = new HashMap();
            map.put("event_name", "MULTI_ANCHOR_BE_INVITED_LISTENER_WRAPPER_INIT_FAILED");
            map.put("detail", "UserCenter null");
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            liveTraceLoggerInst.getClass();
            if (!TextUtils.isEmpty("ttlive_anchor")) {
                ALogger.w("ttlive_anchor", liveTraceLoggerInst.LJIIIIZZ("ttlive_anchor", AbstractC212611182c.LJIILIIL(map)));
            }
        }
        this.b.LIZ.put(0, new InterfaceC21052417Jv() { // from class: X.17Ih
            public ScreenLiveLinkDialog a;
            public C17IT b;

            @Override // X.InterfaceC21052417Jv
            public final void LJIIJJI() {
                LIZ();
            }

            @Override // X.InterfaceC21052417Jv
            public final void onClear() {
                LIZ();
            }

            public final void LIZ() {
                ScreenLiveLinkDialog screenLiveLinkDialog = this.a;
                if (screenLiveLinkDialog != null) {
                    screenLiveLinkDialog.dismiss();
                }
                this.a = null;
                this.b = null;
            }

            @Override // X.InterfaceC21052417Jv
            public final void LJIIIIZZ(long j, int i, String inviteUserId) {
                Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
                LIZ();
            }

            @Override // X.InterfaceC21052417Jv
            public final void LJ(String inviteUserId, String str, long j, long j2, int i) {
                Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
                C17IT c17it = this.b;
                if (c17it != null) {
                    c17it.CV(i);
                }
            }

            @Override // X.InterfaceC21052417Jv
            public final void LIZLLL(boolean z, int i, long j, long j2, int i2, String inviteUserId, String str, C21049917Iw c21049917Iw) {
                FragmentManager supportFragmentManager;
                ScreenLiveLinkDialog screenLiveLinkDialog;
                Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
                if (z && c21049917Iw != null) {
                    LIZ();
                    ScreenLiveControlWidget screenLiveControlWidget = this.c;
                    C17K1 c17k1Builder = ScreenLiveLinkDialog.builder(screenLiveControlWidget.dataCenter, screenLiveControlWidget);
                    c17k1Builder.getClass();
                    ScreenLiveLinkDialog screenLiveLinkDialog2 = new ScreenLiveLinkDialog();
                    screenLiveLinkDialog2.params = c17k1Builder;
                    screenLiveLinkDialog2.lifecycleOwner = c17k1Builder.LIZIZ;
                    screenLiveLinkDialog2.dataCenter = c17k1Builder.LIZ;
                    this.a = screenLiveLinkDialog2;
                    C17IT c17it = new C17IT();
                    c17it.c = screenLiveLinkDialog2;
                    c17it.s = C1621630sBy.LJJIII(R.string.__res_0x7f11913c);
                    c17it.f4418m = 1;
                    c17it.v = screenLiveLinkDialog2.getCurrentRoom();
                    c17it.r = screenLiveLinkDialog2.getCurrentRoom().getId();
                    c17it.q = j;
                    c17it.f4419t = i2;
                    c17it.n = inviteUserId;
                    c17it.o = str;
                    c17it.p = c21049917Iw;
                    this.b = c17it;
                    ScreenLiveLinkDialog screenLiveLinkDialog3 = this.a;
                    if (screenLiveLinkDialog3 != null) {
                        screenLiveLinkDialog3.setInitFragment(c17it);
                    }
                    FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.c.context);
                    if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (screenLiveLinkDialog = this.a) != null) {
                        screenLiveLinkDialog.show(supportFragmentManager, "LinkDialog");
                    }
                }
            }
        });
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
        if (middlewareRoomContext != null && (interfaceC1162204ZtDm1 = middlewareRoomContext.dm1()) != null) {
            interfaceC1162204ZtDm1.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1456630ntq
    public final void Kd(String inviteeId) {
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        this.l.remove(inviteeId);
    }

    @Override // X.InterfaceC1610640ruF
    public final void iq(long j) {
        this.k = j;
        C17JQ.e2.getClass();
        C17JQ c17jqLIZ = C17JH.LIZ();
        if (c17jqLIZ != null) {
            c17jqLIZ.H6(128);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.17Ir] */
    public ScreenLiveControlWidget(IMessage iMessage) {
        this.a = iMessage;
        C17I8.LIZ.getClass();
        this.j = C17I5.LIZ();
        this.l = new HashMap<>();
        this.f5585m = "0";
        this.o = new C21051717Jo() { // from class: X.17Ir
            public final void LJIIZILJ(List list) {
                C17JH c17jh = C17JQ.e2;
                c17jh.getClass();
                C17JQ c17jqLIZ = C17JH.LIZ();
                if (c17jqLIZ != null) {
                    this.a.getClass();
                    c17jh.getClass();
                    C17JQ c17jqLIZ2 = C17JH.LIZ();
                    if (c17jqLIZ2 != null && c17jqLIZ2.S8()) {
                        c17jqLIZ.onMultiAnchorStateChange(2);
                    } else if (!Lists.isEmpty(list)) {
                        c17jqLIZ.onMultiAnchorStateChange(1);
                    } else {
                        c17jqLIZ.onMultiAnchorStateChange(0);
                    }
                }
            }

            @Override // X.C21051717Jo, X.C17JX
            public final void LIZIZ(int i, List<User> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                LJIIZILJ(list);
            }

            @Override // X.C21051717Jo, X.C17JX
            public final void LIZJ(int i, List<AnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.a.dataCenter.lambda$put$1("DATA_ANCHOR_LINK_USERS", list);
            }

            @Override // X.C21051717Jo, X.C17JX
            public final void LIZLLL(int i, List list) {
                String idString;
                User user;
                Intrinsics.checkNotNullParameter(list, "list");
                ScreenLiveControlWidget screenLiveControlWidget = this.a;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                if (copyOnWriteArrayList.size() == 1) {
                    AnchorLinkUser anchorLinkUser = (AnchorLinkUser) copyOnWriteArrayList.get(0);
                    String ownerUserIdString = null;
                    if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    Room roomJg = screenLiveControlWidget.Jg();
                    if (roomJg != null) {
                        ownerUserIdString = roomJg.getOwnerUserIdString();
                    }
                    if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                        LJIIZILJ(new ArrayList());
                        return;
                    }
                }
                LJIIZILJ(copyOnWriteArrayList);
            }
        };
    }

    @Override // X.InterfaceC20990816yN
    public final void i3(C20988116xw params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AnchorLinkUserCenter anchorLinkUserCenter = this.g;
        if (anchorLinkUserCenter != null) {
            Iterator<C17JX> it = anchorLinkUserCenter.k.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C17JX next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LJFF();
            }
        }
        AnchorLinkUserCenter anchorLinkUserCenter2 = this.g;
        if (anchorLinkUserCenter2 != null) {
            anchorLinkUserCenter2.LIZJ(4, "permit_failed");
        }
    }

    @Override // X.InterfaceC1456630ntq
    public final void setOnInvitedListener(InterfaceC21052417Jv interfaceC21052417Jv) {
        ConcurrentHashMap<Integer, InterfaceC21052417Jv> concurrentHashMap = this.b.LIZ;
        if (interfaceC21052417Jv == null) {
            if (concurrentHashMap.contains(1)) {
                concurrentHashMap.remove(1);
                return;
            }
            return;
        }
        concurrentHashMap.put(1, interfaceC21052417Jv);
    }

    @Override // X.InterfaceC20990816yN
    public final void Q8(C20990516yK params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        C17JC c17jc = this.b;
        long j = params.LIZIZ;
        int i = params.LIZLLL;
        String inviteUserId = params.LJ;
        c17jc.getClass();
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        C17JN c17jn = c17jc.LIZLLL;
        if (c17jn != null && c17jn.LIZIZ == j) {
            UserIdCompat.Companion companion = UserIdCompat.Companion;
            if (c17jn != null) {
                str = c17jn.LIZ;
            } else {
                str = null;
            }
            if (companion.compareEqual(str, inviteUserId)) {
                c17jc.LIZJ = null;
                Iterator<Map.Entry<Integer, InterfaceC21052417Jv>> it = c17jc.LIZ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().LJIIIIZZ(j, i, inviteUserId);
                }
            }
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void w9(C20990216yH params) {
        int i;
        InterfaceC21050717Je interfaceC21050717Je;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("link onInviteTimeOut, ");
        sb.append(params.LIZJ);
        sb.append(' ');
        sb.append(params.LJII.getOwnerUserIdString());
        sb.append(" inviteSource=");
        sb.append(params.LJIIL);
        ALogger.e("ttlive_anchor_link", StringBuilderCache.release(sb));
        if (C17J1.LIZ() != 0 && (i = params.LJIIL) != 2 && i != 1 && (interfaceC21050717Je = this.c) != null) {
            int i2 = params.LIZ;
            long jLIZ = C17J1.LIZ();
            long j = params.LIZJ;
            String ownerUserIdString = params.LJII.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            interfaceC21050717Je.LIZ(new C20990916yO(i2, ownerUserIdString, jLIZ, params.LJI, j, 0, "invite_apply_timeout"));
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void b8(C20990916yO params) {
        String str;
        CopyOnWriteArrayList<User> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(params, "params");
        AnchorLinkUserCenter anchorLinkUserCenter = this.g;
        if (anchorLinkUserCenter != null) {
            CopyOnWriteArrayList<User> copyOnWriteArrayList2 = anchorLinkUserCenter.e;
            if (copyOnWriteArrayList2 != null) {
                Iterator<User> it = copyOnWriteArrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    User next = it.next();
                    if (TextUtils.equals(next.getSecUid(), params.LJ)) {
                        anchorLinkUserCenter.LLJ(next);
                        break;
                    }
                }
            }
            CopyOnWriteArrayList<User> copyOnWriteArrayList3 = anchorLinkUserCenter.f;
            if (copyOnWriteArrayList3 != null) {
                Iterator<User> it2 = copyOnWriteArrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    User next2 = it2.next();
                    if (TextUtils.equals(next2.getSecUid(), params.LJ)) {
                        anchorLinkUserCenter.LJIIIZ(next2);
                        break;
                    }
                }
            }
        }
        C17JQ.e2.getClass();
        C17JQ c17jqLIZ = C17JH.LIZ();
        if ((c17jqLIZ == null || !c17jqLIZ.S8()) && ((anchorLinkUserCenter == null || (copyOnWriteArrayList = anchorLinkUserCenter.e) == null || copyOnWriteArrayList.isEmpty()) && ((str = params.LJII) == null || str.length() == 0))) {
            if (anchorLinkUserCenter != null) {
                anchorLinkUserCenter.clear(false);
            } else {
                return;
            }
        } else if (anchorLinkUserCenter == null) {
            return;
        }
        anchorLinkUserCenter.LIZJ(4, "cancel_success_callback");
    }

    @Override // X.InterfaceC1456630ntq
    public final void Ya(String inviteeId, String source) {
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        Intrinsics.checkNotNullParameter(source, "source");
        this.l.put(inviteeId, source);
    }

    @Override // X.InterfaceC20990816yN
    public final void e6(C20988116xw params, AnchorPermitData permitData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permitData, "permitData");
        AnchorLinkUserCenter anchorLinkUserCenter = this.g;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.LIZJ(4, "permit_success");
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void E6(C20991016yP params, Throwable th) {
        ApiServerException apiServerException;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(th instanceof ApiServerException) || (apiServerException = (ApiServerException) th) == null) {
            return;
        }
        switch (((ApiException) th).getErrorCode()) {
            case 4004129:
                HashMap map = new HashMap();
                map.put("connection_type", "anchor");
                map.put("control_user", "inviter");
                C2359291HGy.LIZLLL().sendLog("livesdk_connection_anchor_control_toast_show", map, Room.class, C274780Aj3.class);
                break;
            case 4004130:
                HashMap map2 = new HashMap();
                map2.put("connection_type", "anchor");
                map2.put("control_user", "invitee");
                C2359291HGy.LIZLLL().sendLog("livesdk_connection_anchor_control_toast_show", map2, Room.class, C274780Aj3.class);
                break;
        }
        ToastUtil.centerToast(apiServerException.getPrompt());
    }

    public final void Kg(boolean z, LinkerMessage linkerMessage) {
        int i;
        String str;
        String str2;
        AnchorLinkUserCenter anchorLinkUserCenter;
        C0ANK c0ank;
        if (linkerMessage.mScene != 14) {
            return;
        }
        if (linkerMessage.getBattleLinkerInviteMessageExtra() != null) {
            i = linkerMessage.getBattleLinkerInviteMessageExtra().LIZJ;
        } else {
            i = 0;
        }
        C17JC c17jc = this.b;
        int i2 = linkerMessage.mScene;
        long j = linkerMessage.mLinkerId;
        long id = Jg().getId();
        LinkerInviteContent mInvite = linkerMessage.mInvite;
        Intrinsics.checkNotNullExpressionValue(mInvite, "mInvite");
        String inviteUserId = C20955116sc.LIZ(mInvite);
        String str3 = linkerMessage.mInvite.secFromUserId;
        C0ANN battleLinkerInviteMessageExtra = linkerMessage.getBattleLinkerInviteMessageExtra();
        if (battleLinkerInviteMessageExtra != null && (c0ank = battleLinkerInviteMessageExtra.LJIIIIZZ) != null) {
            str = c0ank.LIZ;
        } else {
            str = null;
        }
        C0ANN battleLinkerInviteMessageExtra2 = linkerMessage.getBattleLinkerInviteMessageExtra();
        if (battleLinkerInviteMessageExtra2 != null) {
            str2 = battleLinkerInviteMessageExtra2.LIZIZ;
        } else {
            str2 = null;
        }
        c17jc.getClass();
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        if (!z) {
            Iterator<Map.Entry<Integer, InterfaceC21052417Jv>> it = c17jc.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZLLL(false, 10, j, id, i, inviteUserId, str3, null);
            }
            return;
        }
        c17jc.LIZJ = null;
        c17jc.LIZLLL = null;
        c17jc.LIZLLL = new C17JN(inviteUserId, j, id);
        if (i2 == 14 && (anchorLinkUserCenter = c17jc.LIZIZ) != null) {
            c17jc.LIZJ = new C21049817Iv(i2, z, j, id, i, inviteUserId, str3, str, str2);
            anchorLinkUserCenter.LIZJ(4, "show_be_invited_procedure");
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void p0(C20990216yH params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
        if ((th instanceof ApiServerException) && th != null) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode != 31012) {
                switch (errorCode) {
                    case 4004129:
                        HashMap map = new HashMap();
                        map.put("connection_type", "anchor");
                        map.put("control_user", "inviter");
                        C2359291HGy.LIZLLL().sendLog("livesdk_connection_anchor_control_toast_show", map, Room.class, C274780Aj3.class);
                        break;
                    case 4004130:
                        HashMap map2 = new HashMap();
                        map2.put("connection_type", "anchor");
                        map2.put("control_user", "invitee");
                        C2359291HGy.LIZLLL().sendLog("livesdk_connection_anchor_control_toast_show", map2, Room.class, C274780Aj3.class);
                        break;
                }
                return;
            }
            ((InterfaceC1419010mvA) ((LinkBanApi) LiveClient.get().getService(LinkBanApi.class)).getLatestBanRecord(14L).as(autoDisposeWithTransformer())).LIZJ(new AConsumerS130S0100000_43((Function1) new ALambdaS886S0100000_2(new WeakReference(getContext()), (WeakReference<InterfaceC564100Lxd>) 19), 75), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(31), 75));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0129  */
    @Override // X.InterfaceC20990816yN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sd(com.bytedance.android.livesdk.message.model.LinkerMessage r11, X.AbstractC20957716t2 r12) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveControlWidget.Sd(com.bytedance.android.livesdk.message.model.LinkerMessage, X.16t2):void");
    }

    @Override // X.InterfaceC20990816yN
    public final void Ve(int i, LinkerMessage linkerMessage) {
        User owner;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (this.e && linkerMessage.mInvite != null && linkerMessage.getBattleLinkerInviteMessageExtra() != null && linkerMessage.getBattleLinkerInviteMessageExtra().LJII != null) {
            if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32)) {
                Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                if (currentRoom != null) {
                    InterfaceC21050717Je interfaceC21050717Je = this.c;
                    if (interfaceC21050717Je != null) {
                        long j = linkerMessage.mLinkerId;
                        long id = currentRoom.getId();
                        LinkerInviteContent mInvite = linkerMessage.mInvite;
                        Intrinsics.checkNotNullExpressionValue(mInvite, "mInvite");
                        interfaceC21050717Je.LIZIZ(new C20990516yK(i, j, id, 4, C20955116sc.LIZ(mInvite), linkerMessage.mInvite.secFromUserId));
                    }
                    Kg(false, linkerMessage);
                    return;
                }
                return;
            }
            if (!C267270ASs.LIZ(linkerMessage) && C17J1.LIZ() != 0 && C17J1.LIZ() != linkerMessage.mLinkerId) {
                Room currentRoom2 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                if (currentRoom2 != null) {
                    InterfaceC21050717Je interfaceC21050717Je2 = this.c;
                    if (interfaceC21050717Je2 != null) {
                        long j2 = linkerMessage.mLinkerId;
                        long id2 = currentRoom2.getId();
                        LinkerInviteContent mInvite2 = linkerMessage.mInvite;
                        Intrinsics.checkNotNullExpressionValue(mInvite2, "mInvite");
                        interfaceC21050717Je2.LIZIZ(new C20990516yK(i, j2, id2, 4, C20955116sc.LIZ(mInvite2), linkerMessage.mInvite.secFromUserId));
                    }
                    Kg(false, linkerMessage);
                    return;
                }
                return;
            }
            if (linkerMessage.mScene == 14) {
                C17JQ.e2.getClass();
                C17JQ c17jqLIZ = C17JH.LIZ();
                if (c17jqLIZ == null || !c17jqLIZ.o2()) {
                    Room currentRoom3 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                    if (currentRoom3 != null) {
                        InterfaceC21050717Je interfaceC21050717Je3 = this.c;
                        if (interfaceC21050717Je3 != null) {
                            long j3 = linkerMessage.mLinkerId;
                            long id3 = currentRoom3.getId();
                            LinkerInviteContent mInvite3 = linkerMessage.mInvite;
                            Intrinsics.checkNotNullExpressionValue(mInvite3, "mInvite");
                            interfaceC21050717Je3.LIZIZ(new C20990516yK(i, j3, id3, 3, C20955116sc.LIZ(mInvite3), linkerMessage.mInvite.secFromUserId));
                        }
                        Kg(false, linkerMessage);
                        return;
                    }
                    return;
                }
            }
            this.k = linkerMessage.mLinkerId;
            Room currentRoom4 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
            if (currentRoom4 != null && (owner = currentRoom4.getOwner()) != null) {
                owner.getIdString();
            }
            linkerMessage.getBattleLinkerInviteMessageExtra();
            linkerMessage.getBattleLinkerInviteMessageExtra();
            C17K1 c17k1Builder = ScreenLiveLinkDialog.builder(this.dataCenter, this);
            c17k1Builder.getClass();
            ScreenLiveLinkDialog screenLiveLinkDialog = new ScreenLiveLinkDialog();
            screenLiveLinkDialog.params = c17k1Builder;
            screenLiveLinkDialog.lifecycleOwner = c17k1Builder.LIZIZ;
            screenLiveLinkDialog.dataCenter = c17k1Builder.LIZ;
            this.i = screenLiveLinkDialog;
            if (screenLiveLinkDialog.isShowing()) {
                screenLiveLinkDialog.dismiss();
            }
            Lg();
            if (linkerMessage.mScene == 14) {
                long id4 = Jg().getId();
                long j4 = linkerMessage.mLinkerId;
                LinkerInviteContent mInvite4 = linkerMessage.mInvite;
                Intrinsics.checkNotNullExpressionValue(mInvite4, "mInvite");
                C21051817Jp c21051817Jp = new C21051817Jp(id4, j4, C20955116sc.LIZ(mInvite4), linkerMessage.mInvite.secFromUserId, this);
                this.n = c21051817Jp;
                c21051817Jp.LIZ();
                Kg(true, linkerMessage);
            }
        }
    }

    @Override // X.C17LF
    public final void Z3(C21051917Jq timer, int i, int i2) {
        C21051817Jp c21051817Jp;
        String str;
        Intrinsics.checkNotNullParameter(timer, "timer");
        if (Intrinsics.areEqual(this.n, timer) && (c21051817Jp = this.n) != null) {
            C17JC c17jc = this.b;
            long j = c21051817Jp.LIZLLL;
            long j2 = c21051817Jp.LIZJ;
            String inviteUserId = c21051817Jp.LJ;
            String str2 = c21051817Jp.LJFF;
            c17jc.getClass();
            Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
            C17JN c17jn = c17jc.LIZLLL;
            if (c17jn != null && c17jn.LIZIZ == j) {
                UserIdCompat.Companion companion = UserIdCompat.Companion;
                if (c17jn != null) {
                    str = c17jn.LIZ;
                } else {
                    str = null;
                }
                if (companion.compareEqual(str, inviteUserId)) {
                    Iterator<Map.Entry<Integer, InterfaceC21052417Jv>> it = c17jc.LIZ.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().LJ(inviteUserId, str2, j, j2, i2);
                    }
                    if (i2 <= 0) {
                        c17jc.LIZJ = null;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void n9(C20990516yK params, LinkReplyResult replyResult, long j) {
        LiveWidget liveWidgetLLJLLL;
        ScreenLiveLinkWidget screenLiveLinkWidget;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        int i = params.LIZLLL;
        if (i == 4) {
            return;
        }
        if (i == 1) {
            C17JQ.e2.getClass();
            C17JQ c17jqLIZ = C17JH.LIZ();
            if (c17jqLIZ != null) {
                c17jqLIZ.H6(128);
            }
            C17JQ c17jqLIZ2 = C17JH.LIZ();
            if (c17jqLIZ2 != null && (liveWidgetLLJLLL = c17jqLIZ2.LLJLLL()) != null && (liveWidgetLLJLLL instanceof ScreenLiveLinkWidget) && (screenLiveLinkWidget = (ScreenLiveLinkWidget) liveWidgetLLJLLL) != null) {
                screenLiveLinkWidget.v = false;
            }
        } else {
            AnchorLinkUserCenter anchorLinkUserCenter = this.g;
            if (anchorLinkUserCenter != null) {
                anchorLinkUserCenter.clear(false);
            }
            if (i == 4) {
                return;
            }
        }
        Ig();
        Lg();
    }

    @Override // X.InterfaceC20990816yN
    public final void n3(int i, LinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (linkerMessage.mScene != 14) {
            return;
        }
        if (abstractC20957716t2 != null && (abstractC20956016sl = abstractC20957716t2.LIZ) != null) {
            Long lValueOf = Long.valueOf(abstractC20956016sl.LIZ);
            long jLongValue = lValueOf.longValue();
            if (jLongValue != 0 && jLongValue != linkerMessage.mLinkerId) {
                lValueOf.longValue();
                return;
            }
        }
        if (!this.e) {
            return;
        }
        int i2 = linkerMessage.mType;
        if (i2 != 9) {
            if (i2 == 14) {
                ToastUtil.centerToast(R.string.__res_0x7f119127, 1);
            }
        } else {
            C17JQ.e2.getClass();
            C17JQ c17jqLIZ = C17JH.LIZ();
            if (c17jqLIZ != null && !C270180Abd.LIZ(c17jqLIZ.LIZJ(), 64)) {
                LLFF(i, null, "receive_link_message_9", false);
            }
            ToastUtil.centerToast(R.string.__res_0x7f119139, 1);
            C17JC c17jc = this.b;
            long j = linkerMessage.mLinkerId;
            long id = Jg().getId();
            C17JN c17jn = c17jc.LIZLLL;
            if (c17jn != null && c17jn.LIZIZ == j && c17jn.LIZJ == id) {
                c17jc.LIZJ = null;
                c17jc.LIZLLL = null;
                Iterator<Map.Entry<Integer, InterfaceC21052417Jv>> it = c17jc.LIZ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().LJIIJJI();
                }
            }
        }
        Ig();
        Lg();
    }

    @Override // X.InterfaceC1456630ntq
    public final void LLFF(int i, Runnable runnable, String reqSrc, boolean z) {
        ScreenLiveLinkWidget screenLiveLinkWidget;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        C17JQ.e2.getClass();
        C17JQ c17jqLIZ = C17JH.LIZ();
        if (c17jqLIZ != null && i == 14 && c17jqLIZ.S8()) {
            LiveWidget liveWidgetLLJLLL = c17jqLIZ.LLJLLL();
            if ((liveWidgetLLJLLL instanceof ScreenLiveLinkWidget) && (screenLiveLinkWidget = (ScreenLiveLinkWidget) liveWidgetLLJLLL) != null) {
                screenLiveLinkWidget.ES0(runnable, reqSrc);
            }
        }
        if (runnable == null) {
            AnchorLinkUserCenter anchorLinkUserCenter = this.g;
            if (anchorLinkUserCenter != null) {
                anchorLinkUserCenter.clear(false);
            }
            Ig();
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void P9(C20990216yH params, long j, LinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
        AnchorLinkUserCenter anchorLinkUserCenter;
        Room room;
        User owner;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        this.k = inviteResult.getChannelId();
        if (C17J1.LIZ() > 0) {
            if (inviteResult.mScene == 2 && (room = params.LJII) != null && (owner = room.getOwner()) != null) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119125, owner.getNickName()));
            }
            User owner2 = params.LJII.getOwner();
            if (owner2 != null && (anchorLinkUserCenter = this.g) != null) {
                anchorLinkUserCenter.LLILZLL(owner2);
            }
        }
    }
}

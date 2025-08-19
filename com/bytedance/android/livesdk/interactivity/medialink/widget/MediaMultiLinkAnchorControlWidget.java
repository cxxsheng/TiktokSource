package com.bytedance.android.livesdk.interactivity.medialink.widget;

import X.AbstractC20957716t2;
import X.C04YG;
import X.C1484260ocP;
import X.C1627510sLS;
import X.C17I5;
import X.C17I8;
import X.C17IE;
import X.C17IF;
import X.C17IY;
import X.C17JF;
import X.C17JG;
import X.C17JI;
import X.C17LA;
import X.C183P;
import X.C183Q;
import X.C20906316kk;
import X.C20906616kn;
import X.C20908016l1;
import X.C20926016nv;
import X.C20955116sc;
import X.C20988116xw;
import X.C20990216yH;
import X.C20990316yI;
import X.C20990416yJ;
import X.C20990516yK;
import X.C20990616yL;
import X.C20990916yO;
import X.C20991016yP;
import X.C20991116yQ;
import X.C21043817Gn;
import X.C21043917Go;
import X.C21044017Gp;
import X.C21047817Ib;
import X.C21048317Ig;
import X.C21049317Iq;
import X.C21049517Is;
import X.C21051717Jo;
import X.C2359291HGy;
import X.C267270ASs;
import X.C270180Abd;
import X.C274780Aj3;
import X.C293650BWe;
import X.C306500Bt7;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import X.InterfaceC20990816yN;
import X.InterfaceC21050717Je;
import X.InterfaceC21050917Jg;
import X.InterfaceC21056017Lf;
import X.InterfaceC21056517Lk;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.anchorlink.network.model.AnchorApplyData;
import com.bytedance.android.live.anchorlink.network.model.AnchorPermitData;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdk.interactivity.medialink.contract.AnchorLinkInitType;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaLinkDialog;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAnchorControlWidget extends LiveWidget implements InterfaceC20990816yN, InterfaceC21050917Jg, InterfaceC21056517Lk {
    public InterfaceC21050717Je a;
    public final C20991116yQ b;
    public final CompositeDisposable c;
    public Room d;
    public C17JI e;
    public C21048317Ig f;
    public MediaLinkDialog g;
    public final C21043817Gn h;
    public C21043917Go i;
    public C17LA j;
    public C20906616kn k;
    public final C21049317Iq l;

    @Override // X.InterfaceC20990816yN
    public final void B5(C20990916yO params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void E6(C20991016yP params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void Gf(C20990916yO params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20990816yN
    public final void Q8(C20990516yK params) {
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
    public final void e6(C20988116xw params, AnchorPermitData permitData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permitData, "permitData");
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

    @Override // X.InterfaceC20990816yN
    public final void i3(C20988116xw params) {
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

    @Override // X.InterfaceC21050917Jg
    public final C20906616kn LJLLLL() {
        return this.k;
    }

    /* renamed from: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget$onCreate$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<C17LA> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(0, C17LA.class, "<init>", "<init>()V", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Type inference failed for: r0v0, types: [X.17LA] */
        @Override // kotlin.jvm.functions.Function0
        public final C17LA invoke() {
            return new C306500Bt7() { // from class: X.17LA
            };
        }
    }

    @Override // X.InterfaceC306520Bt9
    public final C17JI getLinkUserCenter() {
        return Jg();
    }

    public final C17JI Jg() {
        C17JI c17ji = this.e;
        if (c17ji != null) {
            return c17ji;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLinkUserCenter");
        return null;
    }

    public final Room Kg() {
        Room room = this.d;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    @Override // X.InterfaceC21050917Jg
    public final InterfaceC21050717Je getLinkOutManager() {
        InterfaceC21050717Je interfaceC21050717Je = this.a;
        if (interfaceC21050717Je == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
            return null;
        }
        return interfaceC21050717Je;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.17Iq] */
    public MediaMultiLinkAnchorControlWidget() {
        C17I8.LIZ.getClass();
        this.b = C17I5.LIZ();
        this.c = new CompositeDisposable();
        this.h = new C21043817Gn();
        this.k = new C20906616kn(null, null, null, null, 2047);
        this.l = new C21051717Jo() { // from class: X.17Iq
            public final void LJIIZILJ(List<? extends Object> list) {
                C21049517Is c21049517Is = C17JG.X2;
                c21049517Is.getClass();
                C17JG c17jgLIZ = C21049517Is.LIZ();
                if (c17jgLIZ != null) {
                    this.a.getClass();
                    c21049517Is.getClass();
                    C17JG c17jgLIZ2 = C21049517Is.LIZ();
                    if (c17jgLIZ2 != null && c17jgLIZ2.LJLJJLL(256)) {
                        c17jgLIZ.onMultiAnchorStateChange(2);
                    } else if (!Lists.isEmpty(list)) {
                        c17jgLIZ.onMultiAnchorStateChange(1);
                    } else {
                        c17jgLIZ.onMultiAnchorStateChange(0);
                    }
                }
            }

            @Override // X.C21051717Jo, X.C17JX
            public final void LIZIZ(int i, List<User> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                if (i != 17) {
                    return;
                }
                LJIIZILJ(list);
            }

            @Override // X.C21051717Jo, X.C17JX
            public final void LIZJ(int i, List<AnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                if (i != 17) {
                    return;
                }
                this.a.dataCenter.lambda$put$1("DATA_ANCHOR_LINK_USERS", list);
            }

            @Override // X.C21051717Jo, X.C17JX
            public final void LIZLLL(int i, List list) {
                String idString;
                Intrinsics.checkNotNullParameter(list, "list");
                if (i != 17) {
                    return;
                }
                MediaMultiLinkAnchorControlWidget mediaMultiLinkAnchorControlWidget = this.a;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                if (copyOnWriteArrayList.size() == 1) {
                    User user = ((AnchorLinkUser) copyOnWriteArrayList.get(0)).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, mediaMultiLinkAnchorControlWidget.Kg().getOwnerUserIdString())) {
                        LJIIZILJ(new ArrayList<>());
                        return;
                    }
                }
                LJIIZILJ(copyOnWriteArrayList);
            }
        };
    }

    public final void Ig() {
        DialogFragment dialogFragmentVc;
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null) {
            c17jgLIZ.LJIILL();
        }
        C17JG c17jgLIZ2 = C21049517Is.LIZ();
        if (c17jgLIZ2 != null && (dialogFragmentVc = c17jgLIZ2.vc()) != null) {
            dialogFragmentVc.dismiss();
        }
        MediaLinkDialog mediaLinkDialog = this.g;
        if (mediaLinkDialog != null) {
            mediaLinkDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C20991116yQ c20991116yQ = this.b;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(17, this);
        }
        Ig();
        super.onDestroy();
        C21048317Ig c21048317Ig = this.f;
        if (c21048317Ig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c21048317Ig = null;
        }
        c21048317Ig.detachView();
        Jg().detach();
        this.h.LIZIZ("MultiLinkAnchorControlWidget onDestory");
        this.c.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1484260ocP.LIZIZ("MediaLinkTracer", "MediaMultiLinkAnchorControlWidget onCreate", false);
        Object obj = this.dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Room room = (Room) obj;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.d = room;
        C20991116yQ c20991116yQ = this.b;
        if (c20991116yQ != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C20990316yI c20990316yILIZJ = c20991116yQ.LIZJ(dataCenter);
            Intrinsics.checkNotNullParameter(c20990316yILIZJ, "<set-?>");
            this.a = c20990316yILIZJ;
            this.b.LIZ(17, this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        AnchorLinkUserCenter anchorLinkUserCenter = new AnchorLinkUserCenter(dataCenter2, new InterfaceC21056017Lf() { // from class: X.17Kq
            @Override // X.InterfaceC21056017Lf
            public final long getChannelId() {
                return C21047817Ib.LIZIZ();
            }
        }, 17);
        anchorLinkUserCenter.LIZIZ();
        anchorLinkUserCenter.LJ(this.l);
        this.e = anchorLinkUserCenter;
        Room roomKg = Kg();
        InterfaceC21050717Je interfaceC21050717Je = this.a;
        if (interfaceC21050717Je == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
            interfaceC21050717Je = null;
        }
        C21048317Ig c21048317Ig = new C21048317Ig(roomKg, interfaceC21050717Je);
        c21048317Ig.attachView(this);
        this.f = c21048317Ig;
        Pair pairLIZ = C183P.LIZ(AnonymousClass5.INSTANCE);
        C183Q.LIZ(C306500Bt7.class, (C1627510sLS) pairLIZ.getFirst());
        C306500Bt7 c306500Bt7 = (C306500Bt7) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c306500Bt7.b.LIZ(c306500Bt7, C306500Bt7.e[0])).LIZLLL(this);
        RxUtilKt.LIZIZ((Disposable) pairLIZ.getSecond(), this.c);
        this.j = (C17LA) pairLIZ.getFirst();
    }

    @Override // X.InterfaceC21050917Jg
    public final boolean LLILLJJLI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return Jg().LLILLJJLI(uid);
    }

    @Override // X.InterfaceC20990816yN
    public final void Rb(C20990216yH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C21043817Gn c21043817Gn = this.h;
        c21043817Gn.LIZIZ = params.LJ;
        c21043817Gn.LIZJ(params.LIZLLL);
        C21043817Gn c21043817Gn2 = this.h;
        Intrinsics.checkNotNullExpressionValue(params.LJII.getOwnerUserIdString(), "getOwnerUserIdString(...)");
        c21043817Gn2.getClass();
    }

    public final void Lg(LinkerMessage linkerMessage) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            InterfaceC21050717Je interfaceC21050717Je = this.a;
            if (interfaceC21050717Je == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
                interfaceC21050717Je = null;
            }
            long j = linkerMessage.mLinkerId;
            long id = value.getId();
            LinkerInviteContent mInvite = linkerMessage.mInvite;
            Intrinsics.checkNotNullExpressionValue(mInvite, "mInvite");
            interfaceC21050717Je.LIZIZ(new C20990516yK(17, j, id, 4, C20955116sc.LIZ(mInvite), linkerMessage.mInvite.secFromUserId));
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void b8(C20990916yO params) {
        List<User> listLLILII;
        String str;
        InterfaceC1702306eo<C293650BWe> interfaceC1702306eoZk1;
        C293650BWe value;
        Intrinsics.checkNotNullParameter(params, "params");
        C17JI c17jiJg = Jg();
        Iterator<User> it = c17jiJg.LLILII().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            User next = it.next();
            if (TextUtils.equals(next.getSecUid(), params.LJ)) {
                c17jiJg.LLJ(next);
                break;
            }
        }
        if (params.LIZIZ == this.h.LIZ) {
            C17JG.X2.getClass();
            C17JG c17jgLIZ = C21049517Is.LIZ();
            if ((c17jgLIZ == null || !c17jgLIZ.LJLJJLL(256)) && (((listLLILII = c17jiJg.LLILII()) == null || listLLILII.isEmpty()) && ((str = params.LJII) == null || str.length() == 0))) {
                if (C21047817Ib.LIZJ()) {
                    C1484260ocP.LIZIZ("MediaLinkTracer", "intercept cancelSuccess reset", false);
                } else {
                    C17LA c17la = this.j;
                    if (c17la != null && (interfaceC1702306eoZk1 = c17la.Zk1()) != null && (value = interfaceC1702306eoZk1.getValue()) != null) {
                        value.LIZ = null;
                    }
                    c17jiJg.clear(false);
                    this.h.LIZIZ("onCancelInviteSuccess");
                }
            }
        }
        c17jiJg.LIZJ(4, "cancel_success_callback");
    }

    @Override // X.InterfaceC20990816yN
    public final void w9(C20990216yH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("link onInviteTimeOut, ");
        sb.append(params.LIZJ);
        sb.append(' ');
        sb.append(params.LJII.getOwnerUserIdString());
        sb.append(" inviteSource=");
        sb.append(params.LJIIL);
        C1484260ocP.LIZIZ("MediaLinkTracer", StringBuilderCache.release(sb), false);
        if (C21047817Ib.LIZIZ() != 0) {
            IMediaLinkOutService iMediaLinkOutService = (IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class);
            if (iMediaLinkOutService != null) {
                String ownerUserIdString = params.LJII.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                if (iMediaLinkOutService.isUserInMediaLink(ownerUserIdString)) {
                    return;
                }
            }
            InterfaceC21050717Je interfaceC21050717Je = this.a;
            if (interfaceC21050717Je == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinkManager");
                interfaceC21050717Je = null;
            }
            long jLIZIZ = C21047817Ib.LIZIZ();
            long j = params.LIZJ;
            String ownerUserIdString2 = params.LJII.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
            interfaceC21050717Je.LIZ(new C20990916yO(17, ownerUserIdString2, jLIZIZ, params.LJI, j, 0, "invite_apply_timeout"));
        }
    }

    @Override // X.InterfaceC21050917Jg
    public final void T0(String reason, C17IF source) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadModule reason=");
        sb.append(reason);
        C1484260ocP.LIZIZ("MediaLinkTracer", StringBuilderCache.release(sb), false);
        C21043817Gn c21043817Gn = this.h;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("finishMultiLink ");
        sb2.append(reason);
        c21043817Gn.LIZIZ(StringBuilderCache.release(sb2));
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null) {
            c17jgLIZ.x(256);
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void U1(C20990516yK params, Throwable th) {
        ApiServerException apiServerException;
        String prompt;
        InterfaceC1702306eo<C293650BWe> interfaceC1702306eoZk1;
        C293650BWe value;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJIIIIZZ.LJI) {
            return;
        }
        if (!C21047817Ib.LIZLLL()) {
            Jg().LLIZ();
            C17LA c17la = this.j;
            if (c17la != null && (interfaceC1702306eoZk1 = c17la.Zk1()) != null && (value = interfaceC1702306eoZk1.getValue()) != null) {
                value.LIZ = null;
            }
            this.h.LIZIZ("onReplyFailed");
        }
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() > 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void p0(C20990216yH params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(th instanceof ApiServerException) || th == null) {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0171  */
    @Override // X.InterfaceC20990816yN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sd(com.bytedance.android.livesdk.message.model.LinkerMessage r15, X.AbstractC20957716t2 r16) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget.Sd(com.bytedance.android.livesdk.message.model.LinkerMessage, X.16t2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0170  */
    @Override // X.InterfaceC20990816yN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ve(int r16, com.bytedance.android.livesdk.message.model.LinkerMessage r17) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaMultiLinkAnchorControlWidget.Ve(int, com.bytedance.android.livesdk.message.model.LinkerMessage):void");
    }

    @Override // X.InterfaceC20990816yN
    public final void n3(int i, LinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (linkerMessage.mScene != 17) {
            return;
        }
        long j = this.h.LIZ;
        if (j != 0 && j != linkerMessage.mLinkerId) {
            return;
        }
        if (linkerMessage.mType == 9) {
            C17JG.X2.getClass();
            C17JG c17jgLIZ = C21049517Is.LIZ();
            if (c17jgLIZ != null && !C270180Abd.LIZ(c17jgLIZ.LIZJ(), 256)) {
                LLFF(i, null, "receive_link_message_9", false);
            }
            ToastUtil.centerToast(R.string.__res_0x7f11a5d9, 1);
        }
        Ig();
    }

    @Override // X.InterfaceC20990816yN
    public final void n9(C20990516yK params, LinkReplyResult replyResult, long j) {
        InterfaceC1702306eo<C293650BWe> interfaceC1702306eoZk1;
        C293650BWe value;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        int i = params.LIZLLL;
        if (i == 4) {
            return;
        }
        C20990416yJ c20990416yJ = params.LJIIIIZZ;
        if (c20990416yJ.LJI) {
            if (i == 1) {
                this.h.LIZ(replyResult, c20990416yJ);
                C21043817Gn c21043817Gn = this.h;
                c21043817Gn.getClass();
                this.i = new C21043917Go(c21043817Gn);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replyMultiAnchor success ");
            sb.append(i);
            sb.append(' ');
            sb.append(c20990416yJ);
            C1484260ocP.LIZIZ("MediaLinkTracer", StringBuilderCache.release(sb), false);
            return;
        }
        if (i == 1) {
            this.h.LIZ(replyResult, c20990416yJ);
            C20990416yJ replyParams = params.LJIIIIZZ;
            Intrinsics.checkNotNullParameter(replyParams, "replyParams");
            this.k = new C20906616kn(AnchorLinkInitType.REPLY_AGREE_API, "manual_link", "manual_link", new C20906316kk(replyParams.LIZLLL, 6), 1928);
            C21043817Gn c21043817Gn2 = this.h;
            c21043817Gn2.getClass();
            this.i = new C21043917Go(c21043817Gn2);
            C17JG.X2.getClass();
            C17JG c17jgLIZ = C21049517Is.LIZ();
            if (c17jgLIZ != null) {
                c17jgLIZ.ea(new C17JF(new C21044017Gp(this.i, this.k), null, 2));
            }
        } else if (C21047817Ib.LIZJ()) {
            C1484260ocP.LIZIZ("MediaLinkTracer", "intercept reply rejected reset", false);
        } else {
            C17LA c17la = this.j;
            if (c17la != null && (interfaceC1702306eoZk1 = c17la.Zk1()) != null && (value = interfaceC1702306eoZk1.getValue()) != null) {
                value.LIZ = null;
            }
            Jg().clear(false);
        }
        if (params.LIZLLL != 4) {
            Ig();
        }
    }

    @Override // X.InterfaceC20990816yN
    public final void P9(C20990216yH params, long j, LinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
        User owner;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        this.h.LIZ = inviteResult.getChannelId();
        C17IY.LJ(params, params.LJII);
        if (C21047817Ib.LIZIZ() > 0 && (owner = params.LJII.getOwner()) != null) {
            Jg().LLILZLL(owner);
        }
    }

    @Override // X.InterfaceC306520Bt9
    public final void LLFF(int i, Runnable runnable, String reqSrc, boolean z) {
        InterfaceC1702306eo<C293650BWe> interfaceC1702306eoZk1;
        C293650BWe value;
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        C17JG.X2.getClass();
        C17JG c17jgLIZ = C21049517Is.LIZ();
        if (c17jgLIZ != null) {
            if (i == 17 && c17jgLIZ.LJLJJLL(256)) {
                LiveWidget liveWidgetLLJLLL = c17jgLIZ.LLJLLL();
                if ((liveWidgetLLJLLL instanceof MediaMultiLinkAnchorWidget) && (mediaMultiLinkAnchorWidget = (MediaMultiLinkAnchorWidget) liveWidgetLLJLLL) != null) {
                    if (LLILLJJLI(C267270ASs.LIZIZ())) {
                        mediaMultiLinkAnchorWidget.ES0(null, reqSrc);
                    } else {
                        mediaMultiLinkAnchorWidget.YE0(reqSrc, z);
                    }
                }
            } else if (TextUtils.equals(reqSrc, "receive_link_message_9")) {
                C21048317Ig c21048317Ig = this.f;
                if (c21048317Ig == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                    c21048317Ig = null;
                }
                c21048317Ig.getClass();
                C20991116yQ c20991116yQ = c21048317Ig.e;
                if (c20991116yQ != null) {
                    new C17IE(c20991116yQ.LIZIZ.em0()).LIZIZ(new C20908016l1(C21047817Ib.LIZIZ(), 17, reqSrc, false, null, C20926016nv.LIZ(reqSrc), 216));
                }
            }
        }
        if (!z) {
            C17LA c17la = this.j;
            if (c17la != null && (interfaceC1702306eoZk1 = c17la.Zk1()) != null && (value = interfaceC1702306eoZk1.getValue()) != null) {
                value.LIZ = null;
            }
            C21043817Gn c21043817Gn = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishMultiAnchor ");
            sb.append(reqSrc);
            c21043817Gn.LIZIZ(StringBuilderCache.release(sb));
            Jg().clear(false);
        }
        Ig();
    }
}

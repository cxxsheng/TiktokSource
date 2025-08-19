package X;

import Y.AConsumerS117S0100000_30;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.ILinkerInviteContent;
import com.bytedance.android.livesdk.message.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458040nw7 extends C1452490nnA implements InterfaceC1452640nnP, InterfaceC1452690nnU, Observer<KVData>, InterfaceC21052417Jv {
    public final C1452540nnF a;
    public LiveFloatWindow b;
    public C05GY c;
    public String d;
    public Disposable e;
    public boolean f;
    public ILinkerMessageBridge g;
    public ILinkerMessage h;
    public Disposable i;
    public final C1458050nw8 j;
    public C21049917Iw k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f3365m;
    public long n;
    public String o;
    public String p;

    @Override // X.InterfaceC1452640nnP
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1452640nnP
    public final LiveFloatWindow LJIIJ() {
        return this.b;
    }

    @Override // X.InterfaceC1452690nnU
    public final void LIZJ() {
        this.d = "msg_view";
    }

    @Override // X.InterfaceC1452640nnP
    public final void hide() {
        LiveFloatWindow liveFloatWindow = this.b;
        if (liveFloatWindow != null) {
            liveFloatWindow.hide();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void onRegister() {
        C1452540nnF c1452540nnF = this.a;
        if (c1452540nnF != null) {
            c1452540nnF.LIZ(this);
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final int getWidth() {
        C05GY c05gy = this.c;
        if (c05gy != null) {
            return c05gy.getWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC1452640nnP
    public final boolean isShowing() {
        LiveFloatWindow liveFloatWindow = this.b;
        if (liveFloatWindow != null) {
            return liveFloatWindow.isShowing();
        }
        return false;
    }

    @Override // X.InterfaceC1452640nnP
    public final void show() {
        LiveFloatWindow liveFloatWindow = this.b;
        if (liveFloatWindow != null) {
            liveFloatWindow.show();
        }
        C1456350ntO.LJIIIZ("open", "micro_page");
    }

    @Override // X.InterfaceC21052417Jv
    public final void LJIIJJI() {
        C05GY c05gy = this.c;
        if (c05gy != null) {
            c05gy.setTiming(false);
        }
        LJIIZILJ(C1621630sBy.LJJIII(R.string.__res_0x7f1197ec));
    }

    @Override // X.InterfaceC1452640nnP
    public final void dismiss() {
        LiveFloatWindow liveFloatWindow = this.b;
        if (liveFloatWindow != null) {
            liveFloatWindow.dismiss();
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).setOnInvitedListener(null);
    }

    @Override // X.InterfaceC21052417Jv
    public final void onClear() {
        InterfaceC20920216mz connectService;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (connectService = iLinkServiceExternal.getConnectService()) != null) {
            connectService.tG0(7, this.j);
        }
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1452690nnU
    public final void LJIIIZ() {
        hide();
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).reply("entrance_game_floating_window", this.l, 14, true, this.f3365m, this.n, 9, this.o, this.p, this.k);
    }

    public final void LJIJI() {
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        if (isShowing()) {
            return;
        }
        C1452540nnF c1452540nnF = this.a;
        if (c1452540nnF != null && (linkedHashMap = c1452540nnF.LJI) != null) {
            for (Map.Entry<String, InterfaceC1452640nnP> entry : linkedHashMap.entrySet()) {
                if (entry.getValue().isShowing()) {
                    this.d = entry.getKey();
                }
            }
        }
        C1452540nnF c1452540nnF2 = this.a;
        if (c1452540nnF2 != null) {
            c1452540nnF2.LJIIIZ(Boolean.TRUE, "link_mic_view");
        }
        C1452540nnF c1452540nnF3 = this.a;
        if (c1452540nnF3 != null) {
            LiveFloatWindow liveFloatWindow = this.b;
            int iLJI = c1452540nnF3.LJI();
            this.a.getClass();
            c1452540nnF3.LIZJ(liveFloatWindow, iLJI);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZIZ(Command cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        super.LIZIZ(cmd);
        if (C1452440nn5.LIZ[cmd.ordinal()] == 1) {
            LJIJI();
        }
    }

    public final void LJIIZILJ(String str) {
        LiveFloatWindow liveFloatWindowLJIIJ;
        LiveFloatWindow liveFloatWindow = this.b;
        if (liveFloatWindow != null && liveFloatWindow.isShowing()) {
            hide();
            ToastUtil.centerToastBySdk(str, 1);
            C1452540nnF c1452540nnF = this.a;
            if (c1452540nnF != null) {
                c1452540nnF.LJIIIZ(Boolean.FALSE, this.d);
            }
            C1452540nnF c1452540nnF2 = this.a;
            if (c1452540nnF2 != null) {
                InterfaceC1452640nnP interfaceC1452640nnP = c1452540nnF2.LJI.get(this.d);
                if (interfaceC1452640nnP != null) {
                    liveFloatWindowLJIIJ = interfaceC1452640nnP.LJIIJ();
                } else {
                    liveFloatWindowLJIIJ = null;
                }
                int iLJI = this.a.LJI();
                this.a.getClass();
                c1452540nnF2.LIZJ(liveFloatWindowLJIIJ, iLJI);
            }
        }
    }

    public final void LJIJ(int i) {
        long roomId;
        String string;
        String secFromUserId;
        String clientAttachedInfoStr;
        C20989316y8 c20989316y8;
        InterfaceC20920216mz connectService;
        C20961716tg c20961716tgLi1;
        C17G4 roomContext;
        InterfaceC20946216rB value;
        InterfaceC20989816yD liveCore;
        InterfaceC20946016r9 interfaceC20946016r9LJIILLIIL;
        ILinkerInviteContent invite;
        String battleAttachedInfoStr;
        ILinkerInviteContent invite2;
        ILinkerInviteContent invite3;
        ILinkerInviteContent invite4;
        Room currentRoom;
        C20941516qQ c20941516qQ = new C20941516qQ(0, 0, 0, null, false, false, false, null, 0, null, null, null, 4095);
        c20941516qQ.LJIIIIZZ = 0;
        c20941516qQ.LJII = "multiReply";
        c20941516qQ.LIZ = 0;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        long linkerId = 0;
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            roomId = currentRoom.getRoomId();
        } else {
            roomId = 0;
        }
        ILinkerMessageBridge iLinkerMessageBridge = this.g;
        if (iLinkerMessageBridge != null) {
            linkerId = iLinkerMessageBridge.getLinkerId();
        }
        ILinkerMessage iLinkerMessage = this.h;
        String str = "";
        if (iLinkerMessage == null || (invite4 = iLinkerMessage.getInvite()) == null || (string = Long.valueOf(invite4.getFromUserId()).toString()) == null) {
            string = "";
        }
        ILinkerMessage iLinkerMessage2 = this.h;
        if (iLinkerMessage2 == null || (invite3 = iLinkerMessage2.getInvite()) == null || (secFromUserId = invite3.getSecFromUserId()) == null) {
            secFromUserId = "";
        }
        Boolean bool = Boolean.FALSE;
        ILinkerMessage iLinkerMessage3 = this.h;
        if (iLinkerMessage3 == null || (invite2 = iLinkerMessage3.getInvite()) == null || (clientAttachedInfoStr = invite2.getClientAttachedInfoStr()) == null) {
            clientAttachedInfoStr = "";
        }
        ILinkerMessage iLinkerMessage4 = this.h;
        if (iLinkerMessage4 != null && (invite = iLinkerMessage4.getInvite()) != null && (battleAttachedInfoStr = invite.getBattleAttachedInfoStr()) != null) {
            str = battleAttachedInfoStr;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (value = roomContext.getLiveStream().getValue()) != null && (liveCore = value.getLiveCore()) != null && (interfaceC20946016r9LJIILLIIL = liveCore.LJIILLIIL()) != null) {
            c20989316y8 = new C20989316y8(Integer.valueOf(interfaceC20946016r9LJIILLIIL.LJJJZ() / 1000), Integer.valueOf(interfaceC20946016r9LJIILLIIL.getVideoWidth()), Integer.valueOf(interfaceC20946016r9LJIILLIIL.getVideoHeight()));
        } else {
            c20989316y8 = null;
        }
        C20987116xm c20987116xm = new C20987116xm(7, 0, linkerId, roomId, i, string, secFromUserId, bool, 0, c20941516qQ, clientAttachedInfoStr, "", str, c20989316y8);
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (connectService = iLinkServiceExternal.getConnectService()) != null && (c20961716tgLi1 = connectService.li1()) != null) {
            c20961716tgLi1.LIZJ(c20987116xm, null);
        }
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILJJIL(C1452550nnG oldState, C1452550nnG currentState) {
        C05GY c05gy;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        super.LJIILJJIL(oldState, currentState);
        String str = currentState.LIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -1611014101) {
            if (iHashCode != -1325719369) {
                if (iHashCode == -854904569 && str.equals("hiddenState")) {
                    hide();
                    return;
                }
                return;
            }
            if (!str.equals("destroyState")) {
                return;
            }
            dismiss();
            return;
        }
        if (!str.equals("floatingState") || (c05gy = this.c) == null || !c05gy.g) {
            return;
        }
        LJIJI();
    }

    @Override // X.InterfaceC21052417Jv
    public final void LJIIIIZZ(long j, int i, String inviteUserId) {
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        if (Long.valueOf(this.f3365m).equals(Long.valueOf(j))) {
            this.f = true;
            C05GY c05gy = this.c;
            if (c05gy != null) {
                c05gy.setTiming(false);
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 5) {
                        LJIIZILJ(C1621630sBy.LJJIII(R.string.__res_0x7f1197ef));
                        return;
                    } else {
                        LJIIZILJ(C1621630sBy.LJJIII(R.string.__res_0x7f1197ee));
                        return;
                    }
                }
                LJIIZILJ(C1621630sBy.LJJIII(R.string.__res_0x7f1197ee));
                return;
            }
            LJIIZILJ(C1621630sBy.LJJIII(R.string.__res_0x7f1197eb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0nw8, X.16sy] */
    public C1458040nw7(FragmentActivity context, final C1452540nnF c1452540nnF, DataCenter dataCenter) {
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC20920216mz connectService;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = c1452540nnF;
        this.d = "";
        ?? r4 = new C20934316pG() { // from class: X.0nw8
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void LLLLLZIL(C20987116xm params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.hide();
                C05GY c05gy = this.a.c;
                if (c05gy != null) {
                    c05gy.setTiming(false);
                }
                Disposable disposable = this.a.i;
                if (disposable != null) {
                    disposable.dispose();
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void U3(int i, com.bytedance.android.livesdk.link.model.ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                if (i != 7) {
                    return;
                }
                C05GY c05gy = this.a.c;
                if (c05gy != null) {
                    c05gy.setTiming(false);
                }
                this.a.hide();
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void dd(int i, com.bytedance.android.livesdk.link.model.ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                IBaseUser user;
                long waitSec;
                C1452550nnG c1452550nnG;
                String nickName;
                IImageModel avatarLarge;
                IAnchorLinkUserBridge anchorLinkUser;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                if (i != 7) {
                    return;
                }
                ILinkerMessage iLinkerMessage = (ILinkerMessage) linkerMessage.castTo(ILinkerMessage.class);
                ILinkerInviteContent invite = iLinkerMessage.getInvite();
                String str = null;
                if (invite != null && (anchorLinkUser = invite.getAnchorLinkUser()) != null) {
                    user = anchorLinkUser.getUser();
                } else {
                    user = null;
                }
                ILinkerInviteContent invite2 = iLinkerMessage.getInvite();
                if (invite2 != null) {
                    waitSec = invite2.getWaitSec();
                } else {
                    waitSec = 10;
                }
                C05GY c05gy = this.a.c;
                if (c05gy != null) {
                    int i2 = (int) waitSec;
                    if (user != null) {
                        nickName = user.getNickName();
                        avatarLarge = user.getAvatarLarge();
                    } else {
                        nickName = null;
                        avatarLarge = null;
                    }
                    TextView textView = c05gy.b;
                    if (textView != null) {
                        textView.setText(nickName);
                    }
                    TextView textView2 = c05gy.d;
                    if (textView2 != null) {
                        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1197f0));
                    }
                    ImageLoader.LJFF(c05gy.a, avatarLarge);
                    TextView textView3 = c05gy.e;
                    if (textView3 != null) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197ed);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(i2);
                        sb.append('s');
                        String str2 = String.format(strLJJIII, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        textView3.setText(str2);
                    }
                }
                C1458040nw7 c1458040nw7 = this.a;
                c1458040nw7.g = linkerMessage;
                c1458040nw7.h = iLinkerMessage;
                C05GY c05gy2 = c1458040nw7.c;
                if (c05gy2 != null) {
                    c05gy2.setTiming(true);
                }
                C1452540nnF c1452540nnF2 = this.a.a;
                if (c1452540nnF2 != null && (c1452550nnG = c1452540nnF2.LJII) != null) {
                    str = c1452550nnG.LIZ;
                }
                if (Intrinsics.areEqual(str, "floatingState")) {
                    this.a.LJIJI();
                }
                this.a.i = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(this.a, waitSec, 2), 63));
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void J1(C20987116xm params, ILinkReplyResult replyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                C05GY c05gy;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(replyResult, "replyResult");
                if (params.LIZ == 7 && (c05gy = this.a.c) != null) {
                    c05gy.setTiming(false);
                }
            }
        };
        this.j = r4;
        C05GY c05gy = new C05GY(context);
        this.c = c05gy;
        c05gy.setOnBtnClickListener(new C05GX() { // from class: X.0nwB
            @Override // X.C05GX
            public final void LIZ() {
                if (C05GZ.LIZ.getValue().booleanValue()) {
                    this.LIZ.LJIJ(2);
                    return;
                }
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
                C1458040nw7 c1458040nw7 = this.LIZ;
                iBroadcastService.reply("entrance_game_floating_window", c1458040nw7.l, 14, false, c1458040nw7.f3365m, c1458040nw7.n, 2, c1458040nw7.o, c1458040nw7.p, c1458040nw7.k);
            }

            @Override // X.C05GX
            public final void LIZIZ() {
                if (C05GZ.LIZ.getValue().booleanValue()) {
                    this.LIZ.LJIJ(5);
                    return;
                }
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
                C1458040nw7 c1458040nw7 = this.LIZ;
                iBroadcastService.reply("entrance_game_floating_window", c1458040nw7.l, 14, true, c1458040nw7.f3365m, c1458040nw7.n, 5, c1458040nw7.o, c1458040nw7.p, c1458040nw7.k);
            }

            @Override // X.C05GX
            public final void LIZJ() {
                if (C05GZ.LIZ.getValue().booleanValue()) {
                    this.LIZ.LJIJ(1);
                    return;
                }
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iBroadcastService == null) {
                    return;
                }
                C1458040nw7 c1458040nw7 = this.LIZ;
                iBroadcastService.reply("entrance_game_floating_window", c1458040nw7.l, 14, false, c1458040nw7.f3365m, c1458040nw7.n, 1, c1458040nw7.o, c1458040nw7.p, c1458040nw7.k);
            }
        });
        LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C1621630sBy.LJI());
        builderWith.setView(this.c);
        builderWith.setTag("link_mic_view");
        builderWith.setMoveType(2);
        builderWith.setMargin(0, 0);
        builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
        builderWith.setDesktopShow(true);
        builderWith.setFlag(C1458730nxE.LIZIZ());
        builderWith.setTitle(C1458730nxE.LIZJ());
        builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0nmi
            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onShow() {
                super.onShow();
                C1456350ntO.LJIIL("link_mic_view");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onMoveEnd() {
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(Command.CMD_DRAG_MOVE_END);
                }
                C1451130nky.LIZJ(true);
                C1451120nkx.LIZJ(true);
                FloatWindowTrace.LJII(0, "game_float_window_drag_float_window", "");
            }

            @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
            public final void onPosUpdate(int i, int i2) {
                C1452660nnR c1452660nnR = new C1452660nnR(false, i, i2);
                Command command = Command.CMD_DRAG_ONGOING;
                command.setParam(c1452660nnR);
                C1452540nnF c1452540nnF2 = c1452540nnF;
                if (c1452540nnF2 != null) {
                    c1452540nnF2.LJIIJ(command);
                }
            }
        });
        builderWith.build();
        this.b = (LiveFloatWindow) LiveFloatWindowManager.get("link_mic_view");
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) C183P.LJFF(RoomContext.class);
        C05GZ c05gz = C05GZ.LIZ;
        if (!c05gz.getValue().booleanValue() && middlewareRoomContext != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm1 = middlewareRoomContext.dm1();
            if (interfaceC1162204ZtDm1 != null && interfaceC1162204ZtDm1.getValue().booleanValue()) {
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).setOnInvitedListener(this);
            } else {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDm12 = middlewareRoomContext.dm1();
                if (interfaceC1162204ZtDm12 != null && (observableOnValueChanged2 = interfaceC1162204ZtDm12.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 92), 63))) != null) {
                    this.e = disposableSubscribe2;
                }
            }
        }
        if (c05gz.getValue().booleanValue() && middlewareRoomContext != null) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGm1 = middlewareRoomContext.Gm1();
            if (interfaceC1162204ZtGm1 != null && interfaceC1162204ZtGm1.getValue().booleanValue()) {
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (connectService = iLinkServiceExternal.getConnectService()) != 0) {
                    connectService.gx0(7, r4);
                }
            } else {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGm12 = middlewareRoomContext.Gm1();
                if (interfaceC1162204ZtGm12 != null && (observableOnValueChanged = interfaceC1162204ZtGm12.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 93), 63))) != null) {
                    this.e = disposableSubscribe;
                }
            }
        }
        this.l = -1;
        this.o = "0";
    }

    @Override // X.InterfaceC21052417Jv
    public final void LJ(String inviteUserId, String str, long j, long j2, int i) {
        C05GY c05gy;
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        if (!this.f && (c05gy = this.c) != null) {
            c05gy.D1(i);
        }
    }

    @Override // X.InterfaceC21052417Jv
    public final void LIZLLL(boolean z, int i, long j, long j2, int i2, String inviteUserId, String str, C21049917Iw c21049917Iw) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        this.f = false;
        if (z) {
            this.l = i2;
            this.f3365m = j;
            this.n = j2;
            this.o = inviteUserId;
            this.p = str;
            this.k = c21049917Iw;
            C05GY c05gy = this.c;
            if (c05gy != null) {
                TextView textView = c05gy.b;
                IImageModel iImageModel = null;
                if (textView != null) {
                    if (c21049917Iw != null) {
                        str3 = c21049917Iw.LIZ;
                    } else {
                        str3 = null;
                    }
                    textView.setText(str3);
                }
                TextView textView2 = c05gy.c;
                if (textView2 != null) {
                    if (c21049917Iw != null) {
                        str2 = c21049917Iw.LJI;
                    } else {
                        str2 = null;
                    }
                    textView2.setText(str2);
                }
                TextView textView3 = c05gy.d;
                if (textView3 != null) {
                    textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1197f0));
                }
                HSImageView hSImageView = c05gy.a;
                if (c21049917Iw != null) {
                    iImageModel = c21049917Iw.LIZIZ;
                }
                ImageLoader.LJFF(hSImageView, iImageModel);
                TextView textView4 = c05gy.e;
                if (textView4 != null) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197ed);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append('s');
                    String str4 = String.format(strLJJIII, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView4.setText(str4);
                }
            }
            C1452540nnF c1452540nnF = this.a;
            if (c1452540nnF != null) {
                c1452540nnF.LJIIJ(Command.CMD_LINK_MIC_MSG);
            }
        }
    }
}

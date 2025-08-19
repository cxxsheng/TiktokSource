package com.bytedance.android.livesdk.interactivity.chatchannel.usecase;

import X.AbstractC1580530r7g;
import X.AnonymousClass0792;
import X.C06XK;
import X.C1353305Bg;
import X.C1578530r4S;
import X.C1578630r4c;
import X.C1578730r4m;
import X.C1578850r4y;
import X.C1578880r51;
import X.C1578890r52;
import X.C1579400r5r;
import X.InterfaceC1485280oe3;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC20518715Ao;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelCreateAndInviteRequestV3 extends AbstractC1580530r7g implements InterfaceC1578860r4z {
    public final Context f;
    public final DataCenter g;
    public final InterfaceC1579000r5D h;
    public final C1578630r4c i;
    public ShareParams j;
    public final String k;

    @Override // X.InterfaceC1578860r4z
    public final void Bb(long j, Throwable th) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void D1(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void L1(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void M4(long j, long j2, Long l, Long l2, Throwable th) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void Mb() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void V8(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void h0(long j) {
    }

    @Override // X.InterfaceC1578860r4z
    public final void u2() {
    }

    @Override // X.InterfaceC1578860r4z
    public final void P6() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC1580530r7g.d = false;
    }

    @Override // X.InterfaceC1578860r4z
    public final void Dg(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void F0(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void S9(List<? extends InterfaceC1579180r5V> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
    }

    @Override // X.InterfaceC1578860r4z
    public final void af(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void f3(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void i6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @Override // X.InterfaceC1578860r4z
    public final void p6(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    public final void LIZJ(CompositeDisposable compositeDisposable) {
        if (!AnonymousClass0792.LIZ().user().isLogin()) {
            Bundle bundle = new Bundle();
            InterfaceC1485280oe3 interfaceC1485280oe3User = AnonymousClass0792.LIZ().user();
            Context context = this.f;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setEnterFrom("");
            builder.setBundle(bundle);
            Disposable disposableSubscribe = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(260), 285), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(157), 285));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
                return;
            }
            return;
        }
        if (this.i != null) {
            AbstractC1580530r7g.d = true;
            this.h.ic0(this);
            this.b = Disposables.LIZ(new AActionS592S0100000_32(this, 25));
            this.h.Tz(this.i.LIZLLL);
        }
    }

    @Override // X.InterfaceC1578860r4z
    public final void Ab(long j, C1578890r52 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1578860r4z
    public final void F1(long j, C1578880r51 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vf(InterfaceC1579180r5V channel, int i) {
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    public final void LIZLLL(InterfaceC1579180r5V channel, String str) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LJ(channel, str);
    }

    @Override // X.InterfaceC1578860r4z
    public final void Vc(final InterfaceC1579180r5V channel, C1579400r5r c1579400r5r) {
        final String str;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        C1578630r4c c1578630r4c = this.i;
        if (c1578630r4c != null && c1578630r4c.LIZ) {
            if (c1578630r4c.LIZJ && c1579400r5r != null) {
                str = c1579400r5r.LIZJ;
            } else {
                str = null;
            }
            long j = c1578630r4c.LIZIZ;
            if (j > 0) {
                MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0r4Y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ(channel, str);
                    }
                }, j);
            } else {
                LJ(channel, str);
            }
        }
        AbstractC1580530r7g.d = false;
    }

    public final void LJ(final InterfaceC1579180r5V interfaceC1579180r5V, final String str) {
        C06XK c06xkProvideVSPlayerViewControlService;
        if (!(this.f instanceof FragmentActivity)) {
            this.g.lambda$put$1("cmd_room_channel_show_invite_dialog", new C1578530r4S(false, str, interfaceC1579180r5V));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1580530r7g.e = true;
        ShareParams shareParamsLIZ = LIZ(0, -1L, "");
        final Context context = this.f;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.g)) != null) {
            c06xkProvideVSPlayerViewControlService.setVisibilityStatus(false);
        }
        int i = C1353305Bg.LIZ;
        int iLJIIJJI = (int) UtilityKotlinExtentionsKt.LJIIJJI(C1353305Bg.LIZIZ(this.a));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openNewShareDialog, height is ");
        sb.append(iLJIIJJI);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        DialogFragment dialogFragmentLoadLiveSharePanel = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).loadLiveSharePanel(context, shareParamsLIZ, Boolean.FALSE, Boolean.valueOf(this.h.getConfig().LJIIIZ), iLJIIJJI, new InterfaceC20518715Ao() { // from class: X.0r4h
            @Override // X.InterfaceC20518715Ao
            public final void onDismiss() {
                ChatChannelCreateAndInviteRequestV3 chatChannelCreateAndInviteRequestV3 = this;
                chatChannelCreateAndInviteRequestV3.h.wz0(null, chatChannelCreateAndInviteRequestV3.k);
                AbstractC1580530r7g.e = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
            @Override // X.InterfaceC20518715Ao
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    r5 = this;
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3 r1 = r3
                    com.bytedance.android.livehostapi.business.depend.share.ShareParams r0 = r1.j
                    if (r0 == 0) goto L25
                    android.content.Context r3 = r5
                    java.lang.Class<com.bytedance.android.livehostapi.business.IHostBusiness> r0 = com.bytedance.android.livehostapi.business.IHostBusiness.class
                    com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.livehostapi.business.IHostBusiness r2 = (com.bytedance.android.livehostapi.business.IHostBusiness) r2
                    if (r2 == 0) goto L25
                    com.bytedance.android.livehostapi.business.depend.share.ShareParams r1 = r1.j
                    X.0r4i r0 = new X.0r4i
                    r0.<init>()
                    r2.shareGenCode(r3, r1, r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 != 0) goto L2b
                L25:
                    r0 = 2131858215(0x7f119327, float:1.9350212E38)
                    com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
                L2b:
                    java.lang.String r0 = "livesdk_match_chat_wechat_invite_click"
                    X.C1578730r4m.LJII(r0, r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1578680r4h.LIZ():void");
            }

            @Override // X.InterfaceC20518715Ao
            public final void onShow() {
                Boolean bool = C1578830r4w.LIZ;
                long jLIZLLL = C1578830r4w.LIZLLL(Long.valueOf(jCurrentTimeMillis));
                new C944890aaS(jLIZLLL, null, 0, null, 11).LIZ(InteractivityMonitor.Event.ChatChannelInviteShowCost);
                C2359291HGy.LIZLLL().sendLog("ttlive_chat_channel_invite_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(jLIZLLL))), C274780Aj3.class, Room.class);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
            @Override // X.InterfaceC20518715Ao
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.util.List<? extends X.C1585380rFV> r7, java.util.Map<java.lang.String, java.lang.String> r8) {
                /*
                    r6 = this;
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    r4.putAll(r8)
                    com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3 r1 = r3
                    com.bytedance.android.livehostapi.business.depend.share.ShareParams r0 = r1.j
                    r5 = 0
                    if (r0 == 0) goto L29
                    android.content.Context r3 = r5
                    java.lang.Class<com.bytedance.android.livehostapi.business.IHostBusiness> r0 = com.bytedance.android.livehostapi.business.IHostBusiness.class
                    com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    com.bytedance.android.livehostapi.business.IHostBusiness r2 = (com.bytedance.android.livehostapi.business.IHostBusiness) r2
                    if (r2 == 0) goto L29
                    com.bytedance.android.livehostapi.business.depend.share.ShareParams r1 = r1.j
                    X.0r4j r0 = new X.0r4j
                    r0.<init>()
                    r2.shareInviteMsg(r3, r1, r7, r0)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 != 0) goto L2f
                L29:
                    r0 = 2131858215(0x7f119327, float:1.9350212E38)
                    com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
                L2f:
                    com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3 r0 = r3
                    X.0r5D r1 = r0.h
                    X.0r5V r0 = r4
                    X.AbstractC1580530r7g.LIZIZ(r1, r0, r7)
                    java.lang.String r1 = "invite_panel"
                    r0 = 0
                    X.C1578730r4m.LIZJ(r1, r5, r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1578680r4h.LIZIZ(java.util.List, java.util.Map):void");
            }
        });
        if (dialogFragmentLoadLiveSharePanel != null) {
            this.h.wz0(dialogFragmentLoadLiveSharePanel, this.k);
        }
        C1578730r4m.LJII("livesdk_match_chat_invite_panel_show", null);
        if (!TextUtils.isEmpty(str)) {
            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0ZMw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToastUtil.centerToast(str);
                }
            }, 200L);
        }
        this.c = this.h.HK0(interfaceC1579180r5V.getChannelId()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(interfaceC1579180r5V, jCurrentTimeMillis, this, 5), 285), new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(interfaceC1579180r5V, jCurrentTimeMillis, this, 6), 285));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatChannelCreateAndInviteRequestV3(Context context, RoomContext roomContext, InterfaceC1579000r5D chatManager, C1578630r4c c1578630r4c, DataCenter dataCenter) {
        super(roomContext);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        this.f = context;
        this.g = dataCenter;
        this.h = chatManager;
        this.i = c1578630r4c;
        this.k = "SharePanel";
    }
}

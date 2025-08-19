package com.bytedance.android.livesdk.chatroom.vs_host.business;

import X.AnonymousClass0770;
import X.AnonymousClass0772;
import X.AnonymousClass0774;
import X.C06AB;
import X.C070G;
import X.C07VH;
import X.C1139804Rd;
import X.C1483580obJ;
import X.C1564205xd;
import X.C1571505yo;
import X.C1575390qzO;
import X.C1634230sWI;
import X.C1722006hz;
import X.C18518076z;
import X.C1906107Rw;
import X.C1954907eS;
import X.C285720B1r;
import X.InterfaceC1731706jY;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.EpisodePlayItemDelegate;
import com.bytedance.android.livesdk.chatroom.event.DisableRotateSensorEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent;
import com.bytedance.android.livesdk.event.ICommentEvent;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.event.SendVSTextEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSEventService implements InterfaceC1731706jY, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIIIIZZ() {
        RxBus.LIZJ().LIZ(40);
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIIJ() {
        RxBus.LIZJ().LIZ(new LiveEvent(5));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIILL() {
        RxBus.LIZJ().LIZ(new DisableRotateSensorEvent());
    }

    @Override // X.InterfaceC1731706jY
    public final void LJJ() {
        RxBus.LIZJ().LIZ(new C1564205xd(true));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIL(DataCenter dataCenter) {
        C06AB.LIZ().getClass();
        if (dataCenter instanceof DataCenter) {
            C06AB.LIZIZ = dataCenter;
        }
    }

    @Override // X.InterfaceC1731706jY
    public final void LJJI(boolean z) {
        RxBus.LIZJ().LIZ(new C1483580obJ(0, z));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LIZLLL(Function5<? super Integer, ? super Integer, ? super Integer, ? super String, Object, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(C1139804Rd.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(callback, (Function5<? super Integer, ? super Integer, ? super Integer, ? super String, Object, Unit>) 107), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LJII(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(AnonymousClass0770.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function1<? super C1906107Rw, Unit>) 684), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LJIILIIL(Function1<Object, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(C1575390qzO.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function1<? super C1906107Rw, Unit>) 686), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LJIILLIIL(Function1<? super C070G, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(UserProfileEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3((Function1) callback, (Function1<? super SendReplayTextEvent, Unit>) this, (VSEventService) 92), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LJIJ(Function6<? super Long, ? super String, ? super Bundle, ? super String, ? super Boolean, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(C285720B1r.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS890S0100000_6(callback, (Function6<? super Long, ? super String, ? super Bundle, ? super String, ? super Boolean, ? super Boolean, Unit>) 556), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LJIJI(Function1<? super SendReplayTextEvent, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(ICommentEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3((Function1) callback, (Function1<? super SendReplayTextEvent, Unit>) this, (VSEventService) 91), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final Disposable LJJIFFI(Function4<? super Boolean, ? super Integer, ? super String, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return RxBus.LIZJ().LIZIZ(C1722006hz.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function4<? super Boolean, ? super Integer, ? super String, ? super Boolean, Unit>) 685), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final void LIZ(Episode episode, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(map, "map");
        RxBus.LIZJ().LIZ(new C1571505yo(new EpisodePlayItemDelegate(episode), map));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIIJJI(int i, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RxBus.LIZJ().LIZ(new AnonymousClass0774(i, event));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIIIZ(LifecycleOwner lifecycleOwner, Function3<? super Integer, ? super Integer, ? super KeyEvent, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(AnonymousClass0774.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function3<? super Integer, ? super Integer, ? super KeyEvent, Unit>) 681), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIILJJIL(LifecycleOwner lifecycleOwner, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(LiveEvent.class).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function0<Unit>) 683), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIIZILJ(LifecycleOwner lifecycleOwner, Function1<? super Uri, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(AnonymousClass0772.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(callback, (Function1<? super C1906107Rw, Unit>) 682), 446));
    }

    @Override // X.InterfaceC1731706jY
    public final void LJIJJ(SendReplayTextEvent sendReplayTextEvent, boolean z) {
        ISendCommentEvent.Sender sender;
        Intrinsics.checkNotNullParameter(sendReplayTextEvent, "sendReplayTextEvent");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        String str = sendReplayTextEvent.LIZ;
        int i = C18518076z.LIZ[sendReplayTextEvent.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        sender = ISendCommentEvent.Sender.Unknown;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    sender = ISendCommentEvent.Sender.VsPlusOne;
                }
            } else {
                sender = ISendCommentEvent.Sender.Lottery;
            }
        } else {
            sender = ISendCommentEvent.Sender.CommentWidget;
        }
        rxBusLIZJ.LIZ(new SendCommentResult(new SendVSTextEvent(str, sender, sendReplayTextEvent.LIZJ, null, null, 24, null), z));
    }

    @Override // X.InterfaceC1731706jY
    public final void LIZJ(long j, String str, String str2) {
        RxBus.LIZJ().LIZ(new C1954907eS(str, j, str2));
    }

    @Override // X.InterfaceC1731706jY
    public final void LIZIZ(long j, String str, Bundle bundle) {
        C285720B1r c285720B1r = new C285720B1r(j);
        c285720B1r.LIZLLL = bundle;
        c285720B1r.LIZIZ = str;
        RxBus.LIZJ().LIZ(c285720B1r);
    }

    @Override // X.InterfaceC1731706jY
    public final void LJFF(String content, SendReplayTextEvent.Sender sender, Map<String, ? extends Object> args) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(args, "args");
        RxBus.LIZJ().LIZ(new SendVSTextEvent(content, ISendCommentEvent.Sender.VsPlusOne, args, null, null, 24, null));
    }
}

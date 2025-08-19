package com.bytedance.android.livesdk.interactivity.chatchannel.usecase;

import X.AbstractC1580530r7g;
import X.AnonymousClass0792;
import X.C1578720r4l;
import X.C1578880r51;
import X.C1578890r52;
import X.C1579400r5r;
import X.C1585380rFV;
import X.InterfaceC1485280oe3;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelCreateAndInviteRequestV2 extends AbstractC1580530r7g implements InterfaceC1578860r4z {
    public final Context f;
    public final InterfaceC1579000r5D g;
    public final List<C1585380rFV> h;
    public final C1578720r4l i;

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
            Disposable disposableSubscribe = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(259), 284), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(156), 284));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
                return;
            }
            return;
        }
        AbstractC1580530r7g.d = true;
        this.g.ic0(this);
        this.b = Disposables.LIZ(new AActionS592S0100000_32(this, 24));
        this.g.Tz(this.i);
    }

    public final void LIZLLL(InterfaceC1579180r5V interfaceC1579180r5V) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1580530r7g.e = true;
        this.c = this.g.HK0(interfaceC1579180r5V.getChannelId()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(interfaceC1579180r5V, jCurrentTimeMillis, this, 3), 284), new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(interfaceC1579180r5V, jCurrentTimeMillis, this, 4), 284));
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

    @Override // X.InterfaceC1578860r4z
    public final void Vc(InterfaceC1579180r5V channel, C1579400r5r c1579400r5r) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZLLL(channel);
        AbstractC1580530r7g.d = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatChannelCreateAndInviteRequestV2(Context context, RoomContext roomContext, InterfaceC1579000r5D chatManager, C1578720r4l c1578720r4l, List inviteUsers) {
        super(roomContext);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        Intrinsics.checkNotNullParameter(inviteUsers, "inviteUsers");
        this.f = context;
        this.g = chatManager;
        this.h = inviteUsers;
        this.i = c1578720r4l;
    }
}

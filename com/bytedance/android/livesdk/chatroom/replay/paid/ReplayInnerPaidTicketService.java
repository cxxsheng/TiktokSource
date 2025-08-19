package com.bytedance.android.livesdk.chatroom.replay.paid;

import X.C07VH;
import X.C1727706iu;
import X.InterfaceC1818606xZ;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.livesdk.chatroom.replay.paid.api.ReplayPaidTicketApi;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.AsyncSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS131S1100000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ReplayInnerPaidTicketService implements InterfaceC1818606xZ, C07VH {
    public final String a = "ReplayInnerPaidTicketService";
    public AsyncSubject<Boolean> b = new AsyncSubject<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1818606xZ
    public final AsyncSubject LIZ() {
        return this.b;
    }

    @Override // X.InterfaceC1818606xZ
    public final void LIZIZ(String str) {
        AsyncSubject<Boolean> asyncSubject = new AsyncSubject<>();
        this.b = asyncSubject;
        if (str == null) {
            asyncSubject.onNext(Boolean.FALSE);
            this.b.onComplete();
        } else {
            Object objProvideService = VSScopeUtil.INSTANCE.provideService(C1727706iu.class);
            Intrinsics.checkNotNull(objProvideService);
            ((ReplayPaidTicketApi) ((C1727706iu) objProvideService).getService(ReplayPaidTicketApi.class)).paidLiveTicketPublic(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS131S1100000_5(this, str, 1), 18), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 95), 18));
        }
    }
}

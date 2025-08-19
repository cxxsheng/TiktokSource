package com.bytedance.android.livesdk.chatroom.end.vip.repos;

import X.C1407680mct;
import X.C1621630sBy;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.end.vip.models.RestartLiveStatus;
import com.bytedance.android.livesdk.chatroom.end.vip.utils.EndRoomMessageType;
import com.bytedance.android.livesdk.config.LIVE_ROOM_END_VIP_TIME_OUT_SECONDS;
import com.bytedance.android.livesdk.message.model.SubscribeVipLiveMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RestartLiveStateRepository implements Disposable {
    public final CompositeDisposable a = new CompositeDisposable();
    public boolean b;
    public Disposable c;
    public final String d;
    public IMessageManager e;
    public final Lazy f;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.clear();
    }

    public RestartLiveStateRepository() {
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.c = emptyDisposable;
        this.d = "live_finish_page";
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(64));
    }

    public final BehaviorSubject LIZ(long j, final long j2) {
        if (j2 > 0) {
            Disposable disposableSubscribe = Completable.timer(2L, TimeUnit.SECONDS).subscribe(new Action() { // from class: X.181r
                @Override // io.reactivex.functions.Action
                public final void run() {
                    ((BehaviorSubject) this.a.f.getValue()).onNext(new C212598181p(RestartLiveStatus.STREAMING, j2));
                }
            });
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
            Intrinsics.checkNotNull(disposableSubscribe);
        } else {
            IMessageManager iMessageManagerLIZIZ = C1407680mct.LIZIZ(this.d, j, C1621630sBy.LJI(), MapsKt__MapsKt.emptyMap());
            Intrinsics.checkNotNullExpressionValue(iMessageManagerLIZIZ, "configOuter(...)");
            this.e = iMessageManagerLIZIZ;
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS602S0100000_43(this, 13)), this.a);
            IMessageManager iMessageManager = this.e;
            IMessageManager iMessageManager2 = null;
            if (iMessageManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imManager");
                iMessageManager = null;
            }
            iMessageManager.addMessageListener(EndRoomMessageType.VipEndRoom.getMessageIntType(), new OnMessageListener() { // from class: X.181q
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    if (iMessage instanceof SubscribeVipLiveMessage) {
                        this.a.c.dispose();
                        ((BehaviorSubject) this.a.f.getValue()).onNext(new C212598181p(RestartLiveStatus.STREAMING, ((SubscribeVipLiveMessage) iMessage).b));
                    }
                }
            });
            IMessageManager iMessageManager3 = this.e;
            if (iMessageManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imManager");
            } else {
                iMessageManager2 = iMessageManager3;
            }
            iMessageManager2.startMessage();
            Long value = LIVE_ROOM_END_VIP_TIME_OUT_SECONDS.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe2 = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 278), 156));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            this.c = disposableSubscribe2;
        }
        return (BehaviorSubject) this.f.getValue();
    }
}

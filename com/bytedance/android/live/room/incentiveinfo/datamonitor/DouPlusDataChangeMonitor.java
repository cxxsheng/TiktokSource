package com.bytedance.android.live.room.incentiveinfo.datamonitor;

import X.AbstractC1605180rlR;
import X.C1605120rlL;
import X.C1605160rlP;
import X.C1637570sbg;
import X.C1698706eE;
import X.C945080aal;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.bytedance.android.live.base.model.message.IDouplusIndicatorMessage;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.incentiveinfo.model.CarouselTabType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DouPlusDataChangeMonitor extends AbstractC1605180rlR {
    public final List<String> h;
    public final C1605160rlP i;
    public Disposable j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6160m;

    @Override // X.AbstractC1605180rlR
    public final List<String> LIZLLL() {
        return this.h;
    }

    @Override // X.AbstractC1605180rlR, X.InterfaceC1604990rl8
    public final void LIZ() {
        super.LIZ();
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1698706eE.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 72), 62));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZJ(disposableSubscribe);
    }

    @Override // X.AbstractC1605180rlR
    public final void LJ(IMessage message) {
        long jLongValue;
        IDouplusIndicatorMessage iDouplusIndicatorMessage;
        IDouplusIndicatorMessage iDouplusIndicatorMessage2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof IDouplusIndicatorMessage) {
            this.i.LIZIZ = message;
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            IDouplusIndicatorMessage iDouplusIndicatorMessage3 = (IDouplusIndicatorMessage) message;
            Long status = iDouplusIndicatorMessage3.getStatus();
            if (status != null) {
                jLongValue = status.longValue();
            } else {
                jLongValue = 0;
            }
            switch ((int) jLongValue) {
                case 1:
                case 4:
                    if (!this.g) {
                        this.g = true;
                        LJFF((C1605120rlL) this.k.getValue());
                        break;
                    } else {
                        LJFF((C1605120rlL) this.f6160m.getValue());
                        break;
                    }
                case 2:
                    if (this.g) {
                        LJFF((C1605120rlL) this.k.getValue());
                        Observable observableDelay = Observable.just("").delay(9500L, TimeUnit.MILLISECONDS);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.j = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 71), 62));
                        break;
                    }
                    break;
                case 3:
                    if (this.g) {
                        LJFF((C1605120rlL) this.k.getValue());
                        IMessage iMessage = this.i.LIZIZ;
                        if ((iMessage instanceof IDouplusIndicatorMessage) && (iDouplusIndicatorMessage2 = (IDouplusIndicatorMessage) iMessage) != null) {
                            iDouplusIndicatorMessage2.setStatus(1L);
                        }
                        IMessage iMessage2 = this.i.LIZIZ;
                        if ((iMessage2 instanceof IDouplusIndicatorMessage) && (iDouplusIndicatorMessage = (IDouplusIndicatorMessage) iMessage2) != null) {
                            iDouplusIndicatorMessage.setBuyerNickname("");
                        }
                        LJFF((C1605120rlL) this.f6160m.getValue());
                        break;
                    }
                    break;
                case 5:
                case 6:
                    String toast = iDouplusIndicatorMessage3.getToast();
                    if (toast != null) {
                        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.c, toast, 0, false, false, 28, (Object) null);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DouPlusDataChangeMonitor(Context context, IRoom iRoom, DataCenter dataCenter) {
        super(context, iRoom, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.h = CollectionsKt__CollectionsJVMKt.listOf("WebcastDouplusIndicatorMessage");
        this.i = new C1605160rlP(CarouselTabType.DOU_PLUS);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 34));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 35));
        this.f6160m = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 36));
    }
}

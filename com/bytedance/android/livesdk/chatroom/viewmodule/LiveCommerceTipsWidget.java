package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C063H;
import X.C063I;
import X.C063J;
import X.C1528005rn;
import X.C1572805z1;
import X.C15842062b;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C2536909q8;
import X.InterfaceC1419010mvA;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveCommerceTipsWidget extends LiveRecyclableWidget implements Observer<KVData>, OnMessageListener {
    public static final /* synthetic */ int c = 0;
    public boolean a;
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IMessageManager iMessageManager;
        C1633706Lc.LIZLLL(this);
        if (!this.b.isDisposed()) {
            this.b.dispose();
            this.b.clear();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final void onEvent(C1528005rn c1528005rn) {
        C063H.LIZLLL(c1528005rn.LIZ, this.dataCenter);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof C2536909q8) && C063H.LIZIZ((C2536909q8) iMessage) && !C063H.LIZ(this.dataCenter)) {
            ALogger.w("LiveCommerceTipsWidget", "commerce tips msg has received");
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1379241172 && key.equals("cmd_commerce_record_save") && !this.b.isDisposed()) {
            this.b.dispose();
            this.b.clear();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IMessageManager iMessageManager;
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_commerce_record_save", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.ROOM_NOTIFY.getIntType(), this);
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C063J.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 546), 353));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
        CompositeDisposable compositeDisposable = this.b;
        C063I value = C15842062b.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        compositeDisposable.add(((InterfaceC1419010mvA) Single.timer(value.LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS889S0100000_5(this, 101), 353), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(380), 353)));
        if (C1572805z1.LJIILIIL(getComponentContext())) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1528005rn.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 352));
        }
    }
}

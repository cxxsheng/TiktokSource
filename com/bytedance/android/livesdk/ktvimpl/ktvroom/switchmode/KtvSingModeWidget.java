package com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode;

import X.C0C7H;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C183P;
import X.C183Q;
import X.C310650Bzo;
import X.C311320C2d;
import X.C312210C5o;
import X.InterfaceC1698806eF;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* loaded from: classes52.dex */
public final class KtvSingModeWidget extends MiddlewareRoomWidget {
    public boolean b;
    public KtvSingModeProcessor e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(246));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 214));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 215));
    public KtvSingMode f = KtvSingMode.AUDIO;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0C7H.LJIIJ().LJIIIZ((InterfaceC1698806eF) this.c.getValue());
        ((CompositeDisposable) this.a.getValue()).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String str;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(AFLambdaS302S0000000_6.get$arr$(247));
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy((BusinessDegradeStrategy) this.d.getValue());
        C183Q.LIZ(C311320C2d.class, (C1627510sLS) pairLIZ.getFirst());
        ((CompositeDisposable) this.a.getValue()).add((Disposable) pairLIZ.getSecond());
        C311320C2d c311320C2d = (C311320C2d) pairLIZ.getFirst();
        KtvSingMode value = c311320C2d.hl1().getValue();
        this.f = value;
        this.e = new KtvSingModeProcessor(value);
        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).observerCurrentIsSinger(this, false, new AConsumerS94S0100000_6(this, 349));
        boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
        if (zLJIIL) {
            str = "audience online";
        } else {
            str = "audience offline";
        }
        ALogger.i("KtvDigitAvatar", str);
        if (zLJIIL) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null) {
                c311320C2dLIZ.Zk1();
            }
        }
        C0C7H.LJIIJ().LJI((InterfaceC1698806eF) this.c.getValue());
        ((InterfaceC918970Zue) c311320C2d.hl1().onValueChanged().as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 596), 350), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(233), 350));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C312210C5o.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 597), 350), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(234), 350));
    }
}

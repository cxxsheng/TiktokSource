package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.message.model.IOrderInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* renamed from: X.0CHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315200CHb extends C0CHR {
    public final CompositeDisposable b = new CompositeDisposable();
    public final C315250CHg c = new C315250CHg();

    @Override // X.C0CHV
    public final void detach() {
        this.b.dispose();
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        IOrderInfo iOrderInfoKtvCurrentSingerOrderInfo;
        InterfaceC1616790s4A<KtvSingerChangedEvent> interfaceC1616790s4AKtvComponentSingerChangedEvent;
        Disposable disposableSubscribe;
        C315250CHg c315250CHg = this.c;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iOrderInfoKtvCurrentSingerOrderInfo = iKtvService.ktvCurrentSingerOrderInfo();
        } else {
            iOrderInfoKtvCurrentSingerOrderInfo = null;
        }
        c315250CHg.LIZ = iOrderInfoKtvCurrentSingerOrderInfo;
        LIZ().LJIJ(this.c);
        IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService2 != null && (interfaceC1616790s4AKtvComponentSingerChangedEvent = iKtvService2.ktvComponentSingerChangedEvent()) != null && (disposableSubscribe = interfaceC1616790s4AKtvComponentSingerChangedEvent.onEvent().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 275), NitaOptAB.OPEN_ALL))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
    }
}

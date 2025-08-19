package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IPropInfoNotifyResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20916016mJ {
    public final InterfaceC20901816k1 LIZ;
    public final Function0<Integer> LIZIZ;
    public final IRoom LIZJ;
    public final InterfaceC20912116lg LIZLLL;
    public final CompositeDisposable LJ;
    public Disposable LJFF;

    public final void LIZ(int i) {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        long jLIZJ;
        String anchorId;
        Disposable disposableSubscribe;
        C20903816kL c20903816kLN;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        if (((InterfaceC20896116j6) C658270Pl8.LIZ(InterfaceC20896116j6.class)).hasPKPropCard() && (interfaceC20901816k1 = this.LIZ) != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null) {
            InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
            if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                jLIZJ = c20903816kLN.LIZJ();
            } else {
                jLIZJ = 0;
            }
            long jLJJJJLL = this.LIZLLL.LJJJJLL();
            IRoom iRoom = this.LIZJ;
            if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
                anchorId = "";
            }
            Observable<ExtraResponse<IPropInfoNotifyResponse, Extra>> observableLJIIIZ = interfaceC20981816wvLLZ.LJIIIZ(i, jLIZJ, jLJJJJLL, anchorId);
            if (observableLJIIIZ != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable<ExtraResponse<IPropInfoNotifyResponse, Extra>> observableSubscribeOn = observableLJIIIZ.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable<ExtraResponse<IPropInfoNotifyResponse, Extra>> observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(155), 596), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(156), 599))) != null) {
                        this.LJ.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    public C20916016mJ(InterfaceC20901816k1 interfaceC20901816k1, Function0<Integer> scene, IRoom iRoom, InterfaceC20912116lg pkBaseService) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = scene;
        this.LIZJ = iRoom;
        this.LIZLLL = pkBaseService;
        this.LJ = new CompositeDisposable();
    }
}

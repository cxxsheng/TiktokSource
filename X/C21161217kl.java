package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.incentive.balance.UpdateReason;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21161217kl implements C07VH, C17W3 {
    public final InterfaceC1642330sjM a;
    public Disposable b;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.dispose();
    }

    @Override // X.C17W3
    public final void LJIILL() {
        UpdateReason updateReason = UpdateReason.EnterRoom;
        InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21162017kt.class);
        Intrinsics.checkNotNull(service);
        ((InterfaceC21162017kt) service).LJFF(new C21190417pT(updateReason));
    }

    @Override // X.C07VH
    public final void onStart() {
        Disposable disposableSubscribe = RxUtilKt.asObservable(this.a.getDataCenter(), "cmd_gift_dialog_switch", false).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(110), 70)).distinctUntilChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 210), 434));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b = disposableSubscribe;
    }

    public C21161217kl(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.b = emptyDisposable;
    }
}

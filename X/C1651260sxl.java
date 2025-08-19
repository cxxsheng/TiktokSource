package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651260sxl implements C07VH {
    public final InterfaceC1642330sjM a;
    public final GiftScope b;
    public final C1642720sjz c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null) {
            CompositeDisposable compositeDisposable = this.d;
            Observable<? extends PayGrade> observableSubscribeOn = interfaceC1635730sYiLJIIIIZZ.x10().onValueChanged().subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            compositeDisposable.add(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 332), 197)));
        }
    }

    public C1651260sxl(InterfaceC1642330sjM roomDataService, GiftScope scope, C1642720sjz giftMVIFacade) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(giftMVIFacade, "giftMVIFacade");
        this.a = roomDataService;
        this.b = scope;
        this.c = giftMVIFacade;
        this.d = new CompositeDisposable();
    }
}

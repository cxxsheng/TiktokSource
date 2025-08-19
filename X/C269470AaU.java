package X;

import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftGroupLiveRecommendService$receiveRecommendMessage$1;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269470AaU implements C07VH {
    public final InterfaceC1641580si9 a;
    public final C1645850sp2 b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.a;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJJJ, false, null).subscribe(new AConsumerS93S0100000_5((Function1) new GiftGroupLiveRecommendService$receiveRecommendMessage$1(this), 21)), this.c);
    }

    public C269470AaU(InterfaceC1641580si9 roomMessageService, C1645850sp2 recommendReceiverService) {
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(recommendReceiverService, "recommendReceiverService");
        this.a = roomMessageService;
        this.b = recommendReceiverService;
        this.c = new CompositeDisposable();
    }
}

package X;

import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.anchorv3.matchpurchase.MatchPurchaseHelper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.ShopBrandVO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.MatchPurchaseRepository;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;

/* renamed from: X.0DPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342950DPu extends BaseViewModel {
    public final MatchPurchaseRepository a;
    public final QLiveData<ShopBrandVO> b;
    public final QLiveData<Integer> c;
    public final QLiveData<Boolean> d;
    public MatchPurchaseParams e;

    public C342950DPu() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = MatchPurchaseRepository.LIZ;
        this.b = new QLiveData<>();
        this.c = new QLiveData<>();
        this.d = new QLiveData<>();
        this.e = new MatchPurchaseParams("", null, "", 0, 0, "", "", "", "", "", "", "", "", "", 0, true, true, "", "");
    }

    public final void Yk1(MatchPurchaseParams matchPurchaseParams) {
        if (matchPurchaseParams == null) {
            return;
        }
        this.e = matchPurchaseParams;
        C0E5M c0e5m = C0E5M.LIZ;
        MatchPurchaseHelper.LIZ.getClass();
        InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(MatchPurchaseHelper.LIZIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("request_start");
        }
        SchedulerUtilKt.io2main(this.a.LIZ(this.e, 0)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 77), 16), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseActivityModel$getMatchPurchasePageInfo$disposable$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                ECExceptionMonitor.ensureNotReachHere(String.valueOf(th.getMessage()));
                return Unit.INSTANCE;
            }
        }, 16));
    }
}

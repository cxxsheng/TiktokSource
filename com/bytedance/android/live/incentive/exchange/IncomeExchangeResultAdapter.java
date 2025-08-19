package com.bytedance.android.live.incentive.exchange;

import X.C21177617nP;
import X.C21178117nU;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class IncomeExchangeResultAdapter {
    public final C21177617nP LIZ;

    /* renamed from: com.bytedance.android.live.incentive.exchange.IncomeExchangeResultAdapter$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C21178117nU, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, IncomeExchangeResultAdapter.class, "onResult", "onResult(Lcom/bytedance/android/live/incentive/exchange/IncomeExchangeResult;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21178117nU c21178117nU) {
            invoke2(c21178117nU);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C21178117nU p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            IncomeExchangeResultAdapter incomeExchangeResultAdapter = (IncomeExchangeResultAdapter) this.receiver;
            incomeExchangeResultAdapter.getClass();
            int i = p0.LIZIZ;
            if (i == 0) {
                incomeExchangeResultAdapter.LIZ.LIZLLL(p0.LIZLLL);
                return;
            }
            if (i == 2) {
                incomeExchangeResultAdapter.LIZ.LIZ("front-end exchange result is canceled");
                return;
            }
            if (i == 1) {
                C21177617nP c21177617nP = incomeExchangeResultAdapter.LIZ;
                int i2 = p0.LJ;
                String str = p0.LJFF;
                ApiServerException apiServerException = new ApiServerException(i2);
                apiServerException.setErrorMsg(str);
                c21177617nP.LIZIZ(apiServerException);
                return;
            }
            C21177617nP c21177617nP2 = incomeExchangeResultAdapter.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown income exchange result ");
            sb.append(p0.LIZIZ);
            c21177617nP2.LIZIZ(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }
    }

    public IncomeExchangeResultAdapter(C21177617nP context, Observable<C21178117nU> event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = context;
        final AObjectS332S0100000_43 aObjectS332S0100000_43 = new AObjectS332S0100000_43(this, 331);
        RxUtilKt.LIZIZ(event.filter(new Predicate() { // from class: X.17ok
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS332S0100000_43;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        }).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 626)), context.LJ);
    }
}

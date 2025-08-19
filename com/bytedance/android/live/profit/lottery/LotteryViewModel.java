package com.bytedance.android.live.profit.lottery;

import X.AbstractC1443570nYm;
import X.AbstractC21070617Qv;
import X.C07VH;
import X.C0PBC;
import X.C1443580nYn;
import X.C1579790r6U;
import X.C17UZ;
import X.C21070117Qq;
import X.C21070717Qw;
import X.C21071917Ri;
import X.C21072017Rj;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryViewModel implements C07VH {
    public final C21070117Qq a;
    public final LotteryRepository b;
    public final CompositeDisposable c;
    public final PropertyOwner<AbstractC21070617Qv> d;
    public final PropertyOwner e;
    public final PropertyOwner<AbstractC1443570nYm<C21072017Rj>> f;
    public final PropertyOwner g;
    public final PropertyOwner<AbstractC1443570nYm<C17UZ>> h;
    public final PropertyOwner i;

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(C0PBC.LIZJ(this.b.h).switchMap(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 193), 26)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 194), BuildConfig.VERSION_CODE)), this.c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lotteryRepository.currentLottery1 = ");
        sb.append(this.b.h.c);
        ALogger.i("LOTTERY_VIEW_MODE", StringBuilderCache.release(sb));
        if (((Boolean) C21071917Ri.LJIIJ.getValue(null, C21071917Ri.LIZ[9])).booleanValue() && !Intrinsics.areEqual(this.b.h.c, C1443580nYn.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lotteryRepository.currentLottery.value != None ");
            sb2.append(this.b.h.c);
            ALogger.i("LOTTERY_VIEW_MODE", StringBuilderCache.release(sb2));
            Lottery lottery = (Lottery) C1579790r6U.LIZIZ((AbstractC1443570nYm) this.b.h.c);
            if (lottery != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("currentLottery有值 subscribe ");
                sb3.append(this.b.h.c);
                ALogger.i("LOTTERY_VIEW_MODE", StringBuilderCache.release(sb3));
                LIZ(lottery);
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("lotteryRepository.currentLottery.value == None ");
            sb4.append(this.b.h.c);
            ALogger.i("LOTTERY_VIEW_MODE", StringBuilderCache.release(sb4));
            RxUtilKt.LIZIZ(this.b.h.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 195), BuildConfig.VERSION_CODE)), this.c);
        }
        RxUtilKt.LIZIZ(this.b.n.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 196), BuildConfig.VERSION_CODE)), this.c);
    }

    public final void LIZ(Lottery lottery) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeLotteryStateChange = ");
        sb.append(this.b.h.c);
        ALogger.i("LOTTERY_VIEW_MODE", StringBuilderCache.release(sb));
        Observable observableStartWith = lottery.LIZIZ.map(new AFunctionS475S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(248), 26)).startWith((Observable<R>) lottery.getState());
        final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(42);
        RxUtilKt.LIZIZ(observableStartWith.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17Rg
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                this.a = aFLambdaS402S0000000_43;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 191), BuildConfig.VERSION_CODE)), this.c);
    }

    public LotteryViewModel(C21070117Qq lotteryContext, LotteryRepository lotteryRepository) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        Intrinsics.checkNotNullParameter(lotteryRepository, "lotteryRepository");
        this.a = lotteryContext;
        this.b = lotteryRepository;
        this.c = new CompositeDisposable();
        PropertyOwner<AbstractC21070617Qv> propertyOwner = new PropertyOwner<>(C21070717Qw.LIZ);
        this.d = propertyOwner;
        this.e = propertyOwner;
        C1443580nYn c1443580nYn = C1443580nYn.LIZ;
        PropertyOwner<AbstractC1443570nYm<C21072017Rj>> propertyOwner2 = new PropertyOwner<>(c1443580nYn);
        this.f = propertyOwner2;
        this.g = propertyOwner2;
        PropertyOwner<AbstractC1443570nYm<C17UZ>> propertyOwner3 = new PropertyOwner<>(c1443580nYn);
        this.h = propertyOwner3;
        this.i = propertyOwner3;
    }
}

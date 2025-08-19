package X;

import Y.AConsumerS120S0100000_33;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdatePropExpireTime;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0syo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651910syo implements C07VH {
    public final GiftPanelScope a;
    public Disposable b;
    public List<? extends Map<Integer, ? extends List<C1651860syj>>> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C1651910syo(GiftPanelScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    public final void LIZ(List<? extends Map<Integer, ? extends List<C1651860syj>>> list) {
        List<C1651860syj> list2;
        long jCurrentTimeMillis;
        long j = C21075617St.l.a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ((Map) it.next());
                if (entryLIZIZ != null && (list2 = (List) entryLIZIZ.getValue()) != null) {
                    for (C1651860syj c1651860syj : list2) {
                        if (c1651860syj.LJ) {
                            jCurrentTimeMillis = c1651860syj.LJI.LIZLLL - ((System.currentTimeMillis() / 1000) + c1651860syj.LJI.LJ);
                            if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < j) {
                                j = jCurrentTimeMillis;
                            }
                        } else {
                            jCurrentTimeMillis = c1651860syj.LIZ.getGiftEndingTime() - ((System.currentTimeMillis() / 1000) + c1651860syj.LIZ.getNowTimeDiffSeconds());
                            if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < j) {
                                j = jCurrentTimeMillis;
                            }
                        }
                    }
                }
            }
        }
        if (j > 0) {
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = j;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = 1L;
            long j2 = 1000;
            long j3 = longRef.element * j2;
            long j4 = C21075617St.k.a;
            if (j3 > j4) {
                longRef2.element = j4 / j2;
            } else {
                long j5 = C21075617St.j.a;
                if (j3 > j5) {
                    longRef2.element = j5 / j2;
                } else {
                    long j6 = C21075617St.i.a;
                    if (j3 > j6) {
                        longRef2.element = j6 / j2;
                    }
                }
            }
            if (longRef.element > 0) {
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                long j7 = longRef2.element;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                observableCompat.getClass();
                Observable observableLIZJ = ObservableCompat.LIZJ(j7, timeUnit);
                final Function1<Long, Boolean> function1 = new Function1<Long, Boolean>() { // from class: com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftTimerService$startCountDown$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                        boolean z;
                        Long it2 = l;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        if (longRef.element > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                Observable observableSubscribeOn = observableLIZJ.takeWhile(new Predicate(function1) { // from class: X.0t5a
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function1, "function");
                        this.a = function1;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                this.b = RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS256S0300000_33(longRef, longRef2, this, 1), 15));
            }
        }
    }

    public final void LIZIZ(long j, boolean z) {
        if (z) {
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZ(this.c);
        }
        C1642720sjz c1642720sjzLIZLLL = C1641900sif.LIZLLL();
        if (c1642720sjzLIZLLL != null) {
            c1642720sjzLIZLLL.LIZ(new UpdatePropExpireTime(j));
        }
    }
}

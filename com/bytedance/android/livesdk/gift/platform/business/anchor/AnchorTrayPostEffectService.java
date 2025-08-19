package com.bytedance.android.livesdk.gift.platform.business.anchor;

import X.AnonymousClass0249;
import X.C07VH;
import X.C0QCD;
import X.InterfaceC1642330sjM;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AnchorTrayPostEffectService implements C07VH {
    public final InterfaceC1642330sjM a;
    public final AtomicBoolean b;
    public final Lazy c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator it = ((Map) this.c.getValue()).values().iterator();
        while (it.hasNext()) {
            Disposable disposable = ((AnonymousClass0249) it.next()).LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public AnchorTrayPostEffectService(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new AtomicBoolean(false);
        this.c = LazyKt__LazyJVMKt.lazy((AnchorTrayPostEffectService$postEffectTimerMap$2) new Function0<Map<Integer, ? extends AnonymousClass0249>>() { // from class: com.bytedance.android.livesdk.gift.platform.business.anchor.AnchorTrayPostEffectService$postEffectTimerMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<Integer, ? extends AnonymousClass0249> invoke() {
                Map<Integer, Float> mapLIZ = C0QCD.LIZ().LIZ();
                ArrayList arrayList = new ArrayList(mapLIZ.size());
                for (Map.Entry<Integer, Float> entry : mapLIZ.entrySet()) {
                    arrayList.add(TuplesKt.to(entry.getKey(), new AnonymousClass0249((long) (entry.getValue().floatValue() * 60))));
                }
                return MapsKt__MapsKt.toMap(arrayList);
            }
        });
    }

    public final void LIZ(Integer num) {
        if (num == null || !C0QCD.LIZ().LIZIZ()) {
            return;
        }
        if (this.b.get()) {
            this.b.set(false);
            return;
        }
        this.b.set(true);
        final AnonymousClass0249 anonymousClass0249 = (AnonymousClass0249) ((Map) this.c.getValue()).get(num);
        if (anonymousClass0249 != null) {
            Disposable disposable = anonymousClass0249.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            long j = anonymousClass0249.LIZ;
            if (j != 0) {
                anonymousClass0249.LIZIZ = true;
                Observable<Long> observableTimer = Observable.timer(j, TimeUnit.SECONDS, Schedulers.io());
                final Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.anchor.TrayPostEffectFreqController$startTimer$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                        anonymousClass0249.LIZIZ = false;
                        return Unit.INSTANCE;
                    }
                };
                anonymousClass0249.LIZJ = observableTimer.subscribe(new Consumer(function1) { // from class: X.024A
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(function1, "function");
                        this.a = function1;
                    }

                    @Override // io.reactivex.functions.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        this.a.invoke(obj);
                    }
                });
            }
        }
    }
}

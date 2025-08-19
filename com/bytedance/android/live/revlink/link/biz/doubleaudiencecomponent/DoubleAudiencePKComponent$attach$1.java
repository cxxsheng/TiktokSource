package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20874216fZ;
import X.C20881316gi;
import X.C20887216hf;
import X.InterfaceC20886016hT;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudiencePKComponent$attach$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public DoubleAudiencePKComponent$attach$1(Object obj) {
        super(1, obj, DoubleAudiencePKComponent.class, "onPKTimeLeftChange", "onPKTimeLeftChange(Ljava/lang/Long;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) throws JSONException {
        invoke2(l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Long l) throws JSONException {
        List<Long> pkTimeToEnd;
        DoubleAudiencePKComponent doubleAudiencePKComponent = (DoubleAudiencePKComponent) this.receiver;
        doubleAudiencePKComponent.getClass();
        if (l != null) {
            l.longValue();
            if (!doubleAudiencePKComponent.k) {
                doubleAudiencePKComponent.k = true;
                long jLongValue = l.longValue() * 1000;
                doubleAudiencePKComponent.f.clear();
                if (jLongValue > 0) {
                    C20887216hf c20887216hf = C20887216hf.LIZ;
                    if (c20887216hf.LIZ().getEnablePk()) {
                        pkTimeToEnd = c20887216hf.LIZ().getPkTimeToEnd();
                    } else {
                        pkTimeToEnd = ((InterfaceC20886016hT) C20887216hf.LIZJ.getValue(c20887216hf, C20887216hf.LIZIZ[0])).getPkTimeToEnd();
                    }
                    Iterator<T> it = pkTimeToEnd.iterator();
                    while (it.hasNext()) {
                        long jLongValue2 = ((Number) it.next()).longValue();
                        if (1 <= jLongValue2 && jLongValue2 < jLongValue) {
                            Observable observableJust = Observable.just(1);
                            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
                            Scheduler schedulerComputation = Schedulers.computation();
                            Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                            Observable observableDelay = observableJust.delay(jLongValue - jLongValue2, TimeUnit.MILLISECONDS, schedulerComputation, false);
                            Intrinsics.checkNotNullExpressionValue(observableDelay, "delay(delayMillis, TimeU…S, scheduler, delayError)");
                            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                            DisposableKt.bind(observableDelay.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(doubleAudiencePKComponent, 334), 631)), doubleAudiencePKComponent.f);
                        }
                    }
                    C20874216fZ c20874216fZ = doubleAudiencePKComponent.h;
                    c20874216fZ.getClass();
                    JSONObject jSONObject = new JSONObject();
                    C20881316gi.LIZJ(jSONObject, "time_left", jLongValue);
                    jSONObject.put("delay_time", CollectionsKt___CollectionsKt.toList(pkTimeToEnd));
                    c20874216fZ.LIZ("delay_sync", jSONObject);
                }
            }
        }
    }
}

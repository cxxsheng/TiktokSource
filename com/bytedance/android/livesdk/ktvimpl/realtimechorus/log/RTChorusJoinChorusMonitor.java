package com.bytedance.android.livesdk.ktvimpl.realtimechorus.log;

import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RTChorusJoinChorusMonitor {
    public final Map<String, BehaviorSubject<Long>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("start_time", BehaviorSubject.createDefault(0L)), TuplesKt.to("music_download_time", BehaviorSubject.createDefault(0L)), TuplesKt.to("music_set_time", BehaviorSubject.createDefault(0L)), TuplesKt.to("seek_sync_info_time", BehaviorSubject.createDefault(0L)));
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    public final void LIZ() {
        this.LIZIZ.clear();
        Iterator<T> it = this.LIZ.values().iterator();
        while (it.hasNext()) {
            ((BehaviorSubject) it.next()).onNext(0L);
        }
    }

    public final void LIZLLL() {
        LIZ();
        BehaviorSubject<Long> behaviorSubject = this.LIZ.get("start_time");
        if (behaviorSubject != null) {
            behaviorSubject.onNext(Long.valueOf(System.currentTimeMillis()));
        }
        Disposable disposableSubscribe = Observable.combineLatest(this.LIZ.values(), new AFunctionS448S0100000_15(new Function1<Object[], Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.realtimechorus.log.RTChorusJoinChorusMonitor$startReportJoinChorusDuration$1
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x010f A[LOOP:2: B:31:0x0109->B:33:0x010f, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x013d  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0162  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Object[] r16) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 357
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.log.RTChorusJoinChorusMonitor$startReportJoinChorusDuration$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 15)).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(252), 303), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(253), 303));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZIZ);
        }
    }

    public final long LIZIZ(String str) {
        Long value;
        BehaviorSubject<Long> behaviorSubject = this.LIZ.get(str);
        if (behaviorSubject != null && (value = behaviorSubject.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final void LIZJ(long j, String step) {
        BehaviorSubject<Long> behaviorSubject;
        Long value;
        BehaviorSubject<Long> behaviorSubject2;
        Intrinsics.checkNotNullParameter(step, "step");
        if ((!Intrinsics.areEqual(step, "seek_sync_info_time") || LIZIZ("music_set_time") > 0) && (behaviorSubject = this.LIZ.get(step)) != null && (value = behaviorSubject.getValue()) != null && value.longValue() == 0 && (behaviorSubject2 = this.LIZ.get(step)) != null) {
            behaviorSubject2.onNext(Long.valueOf(j));
        }
    }
}

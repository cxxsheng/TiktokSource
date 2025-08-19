package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.trigger;

import X.AbstractC1597330rYm;
import X.C1594120rTb;
import X.C2489709iW;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.TriggerKey;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class TopicWithoutClickThenDismissTrigger extends AbstractC1597330rYm {
    public final TriggerKey LIZLLL = TriggerKey.TopicWithoutClickThenDismiss;
    public final String LJ = "time_ms";
    public Disposable LJFF;

    @Override // X.InterfaceC1594150rTe
    public final void release() {
        this.LIZJ.clear();
        this.LIZ = null;
        LJ();
    }

    public final void LJ() {
        Disposable disposable = this.LJFF;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.LJFF = null;
    }

    @Override // X.AbstractC1597330rYm
    public final void LIZJ() {
        Map<String, String> map;
        String str;
        Long longOrNull;
        String key = this.LJ;
        Intrinsics.checkNotNullParameter(key, "key");
        C2489709iW c2489709iW = this.LIZIZ;
        if (c2489709iW != null && (map = c2489709iW.c) != null && (str = map.get(key)) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0) {
            long jLongValue = longOrNull.longValue();
            LJ();
            this.LJFF = Observable.timer(jLongValue, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 498), 266));
        }
        LIZLLL(C1594120rTb.class, new ALambdaS916S0100000_32(this, 499));
    }
}

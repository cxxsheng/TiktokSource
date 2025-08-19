package com.bytedance.android.live.broadcast.preview.subbroadcast;

import X.C06GQ;
import X.C1631590sS2;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SubBroadcastConnectCheckTask {
    public final InterfaceC1445080nbD LIZ;
    public final PreviewWidgetContext LIZIZ;
    public final Context LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final CompositeDisposable LJ;
    public final CompositeDisposable LJFF;
    public ConfirmConnectDialog LJI;

    public final void LIZ() {
        this.LJFF.add(this.LIZIZ.bl1(new ALambdaS914S0100000_30(this, 202)));
        Disposable disposableSubscribe = this.LIZIZ.ml1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 203), BuildConfig.VERSION_CODE));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJFF.add(disposableSubscribe);
    }

    public final void LIZIZ() {
        this.LJ.clear();
        this.LJ.add(C1631590sS2.LIZLLL(C06GQ.LIZ.getValue().LIZLLL(), TimeUnit.MILLISECONDS).startWith((Observable<Long>) 0L).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 205), BuildConfig.VERSION_CODE), new AConsumerS117S0100000_30((Function1) AFLambdaS377S0000000_19.get$arr$(39), BuildConfig.VERSION_CODE)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubBroadcastConnectCheckTask(InterfaceC1445080nbD interfaceC1445080nbD, PreviewWidgetContext previewWidgetContext, Context context, Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(previewWidgetContext, "previewWidgetContext");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = interfaceC1445080nbD;
        this.LIZIZ = previewWidgetContext;
        this.LIZJ = context;
        this.LIZLLL = callBack;
        this.LJ = new CompositeDisposable();
        this.LJFF = new CompositeDisposable();
    }
}

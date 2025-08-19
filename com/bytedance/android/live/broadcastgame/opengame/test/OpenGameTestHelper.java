package com.bytedance.android.live.broadcastgame.opengame.test;

import X.C1462970o44;
import X.C1929407aL;
import X.InterfaceC1464800o71;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class OpenGameTestHelper implements InterfaceC1464800o71 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(232));
    public OpenGameTestFloatBall LIZIZ;
    public View LIZJ;

    @Override // X.InterfaceC1464800o71
    public final void release() {
        ((CompositeDisposable) this.LIZ.getValue()).clear();
        OpenGameTestFloatBall openGameTestFloatBall = this.LIZIZ;
        if (openGameTestFloatBall != null) {
            openGameTestFloatBall.setGone();
        }
    }

    public final void LIZ(Context context, ViewGroup viewGroup) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        if (viewGroup != null && context != null) {
            this.LIZJ = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4005, viewGroup);
            C1462970o44.P.getClass();
            C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
            if (c1462970o44LIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c1462970o44LIZ.E.LIZ(c1462970o44LIZ, C1462970o44.Q[14])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 651), 294))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.LIZ.getValue());
            }
        }
    }
}

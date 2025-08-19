package com.bytedance.android.live.soloktv.model;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC268810AYq;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.api.PracticesongApi;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS22S0200100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PracticeSongModel implements InterfaceC268810AYq {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public Long LIZIZ;
    public float LIZJ;
    public String LIZLLL;

    public final void LIZJ(Function3<? super String, ? super Integer, ? super String, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.LIZ;
        Observable<C12M5<GetPersonalKaraokeMediaInfoResponse>> personalKaraokeMediaInfo = ((PracticesongApi) LiveClient.get().getService(PracticesongApi.class)).getPersonalKaraokeMediaInfo();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(personalKaraokeMediaInfo.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS22S0200100_5(jCurrentTimeMillis, (long) this, (PracticeSongModel) cb, (Function3<? super String, ? super Integer, ? super String, Unit>) 5), 13), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, (long) cb, (Function3<? super String, ? super Integer, ? super String, Unit>) 46), 13)));
    }

    @Override // X.InterfaceC268810AYq
    public final void LIZIZ(long j, Long l, float f) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.LIZ;
        PracticesongApi practicesongApi = (PracticesongApi) LiveClient.get().getService(PracticesongApi.class);
        if (l == null && (l = this.LIZIZ) == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        Observable<AbstractC19783912Ly> observablePersonalKaraokeEnd = practicesongApi.personalKaraokeEnd(j, jLongValue, f);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observablePersonalKaraokeEnd.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 3), 13), new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 4), 13)));
    }

    @Override // X.InterfaceC268810AYq
    public final void LIZ(long j, int i, Long l, Long l2, Function0<Unit> function0, Function1<? super Throwable, Unit> function1) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = this.LIZ;
        Observable<C12M5<StartPersonalSingResponse>> observablePersonalSongStart = ((PracticesongApi) LiveClient.get().getService(PracticesongApi.class)).personalSongStart(j, i, l, l2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observablePersonalSongStart.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS22S0200100_5(jCurrentTimeMillis, (long) this, (PracticeSongModel) function0, (Function0<Unit>) 6), 13), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, (long) function1, (Function1<? super AbstractC19783912Ly, Unit>) 47), 13)));
    }
}

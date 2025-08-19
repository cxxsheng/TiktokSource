package com.bytedance.android.live.livelink.guestlink.timer;

import X.AbstractC299700Bi9;
import X.InterfaceC299520Bhr;
import X.InterfaceC299550Bhu;
import Y.AActionS572S0100000_6;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestLinkCountDownManager extends AbstractC299700Bi9 implements InterfaceC299520Bhr {
    public static final /* synthetic */ int LJFF = 0;
    public long LIZIZ;
    public long LIZJ;
    public final Set<InterfaceC299550Bhu> LIZLLL = new HashSet();
    public Disposable LJ;

    @Override // X.InterfaceC299520Bhr
    public final long LJIJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC299520Bhr
    public final long getStartTime() {
        return this.LIZJ;
    }

    @Override // X.AbstractC299700Bi9, X.InterfaceC299870BiQ
    public final void detach() {
        super.detach();
        release();
    }

    @Override // X.InterfaceC299520Bhr
    public final void release() {
        ALogger.i("GuestLinkCountDownManager", BuildConfig.BUILD_TYPE);
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        ((HashSet) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC299520Bhr
    public final void LJIIIZ(long j) {
        this.LIZIZ = j;
    }

    @Override // X.InterfaceC299520Bhr
    public final void setStartTime(long j) {
        this.LIZJ = j;
    }

    @Override // X.InterfaceC299520Bhr
    public final void LJJIIJ(InterfaceC299550Bhu countDownListener) {
        Intrinsics.checkNotNullParameter(countDownListener, "countDownListener");
        ((HashSet) this.LIZLLL).add(countDownListener);
    }

    public final void LJJIJIIJIL(long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.LJ = Observable.interval(0L, 1L, timeUnit).take(j, timeUnit).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(j, this, 67), 219), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 450), 219), new AActionS572S0100000_6(this, 2));
    }

    @Override // X.InterfaceC299520Bhr
    public final void LJJIIJZLJL(long j, long j2) {
        release();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimerForLinker, callDuration: ");
        sb.append(j);
        sb.append(", startTime: ");
        sb.append(j2);
        sb.append(", currentTime: ");
        sb.append(TimeUtil.LIZJ());
        ALogger.i("GuestLinkCountDownManager", StringBuilderCache.release(sb));
        if (j <= 0) {
            ALogger.i("GuestLinkCountDownManager", "startTimerForLinker return, cause: countDownDuration <= 0");
        } else {
            LJJIJIIJIL(j);
        }
    }

    @Override // X.InterfaceC299520Bhr
    public final void LJIILL(long j, long j2) {
        release();
        long jLIZJ = (TimeUtil.LIZJ() - j2) / 1000;
        long j3 = j - jLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTimerForAudience, callDuration: ");
        sb.append(j);
        sb.append(", startTime: ");
        sb.append(j2);
        sb.append(", currentTime: ");
        sb.append(TimeUtil.LIZJ());
        sb.append(", pastTimeInSeconds: ");
        sb.append(jLIZJ);
        sb.append(", countDownDuration: ");
        sb.append(j3);
        ALogger.i("GuestLinkCountDownManager", StringBuilderCache.release(sb));
        if (j3 <= 0) {
            ALogger.i("GuestLinkCountDownManager", "startTimerForAudience return, cause: countDownDuration <= 0");
        } else {
            LJJIJIIJIL(j3);
        }
    }
}

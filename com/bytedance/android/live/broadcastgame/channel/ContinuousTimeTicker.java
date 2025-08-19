package com.bytedance.android.live.broadcastgame.channel;

import Y.AConsumerS115S0100000_28;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS64S0200100_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ContinuousTimeTicker {
    public Function1<? super Long, Unit> LIZIZ;
    public Disposable LIZJ;
    public final String LIZ = "heart-beat";
    public long LIZLLL = System.currentTimeMillis();
    public boolean LJ = true;
    public long LJFF = 1000;

    public final void LIZIZ() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZ);
            sb.append("]@{");
            sb.append(hashCode());
            sb.append("} stop, isStop: ");
            sb.append(this.LJ);
            ALogger.i("AAM.ContinuousTimeTicker", StringBuilderCache.release(sb));
            this.LJ = true;
            this.LIZIZ = null;
            Disposable disposable = this.LIZJ;
            if (disposable != null) {
                disposable.dispose();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(this.LIZ);
        sb2.append("] only invoke by main thread");
        ALogger.e("AAM.ContinuousTimeTicker", StringBuilderCache.release(sb2));
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS859S0100000_28(this, 7));
    }

    public final void LIZ(long j, Function1<? super Long, Unit> action) {
        long j2 = j;
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZ);
            sb.append("]@{");
            sb.append(hashCode());
            sb.append("} continuous with: ");
            sb.append(j2);
            sb.append(" | ");
            sb.append(this.LJFF);
            ALogger.i("AAM.ContinuousTimeTicker", StringBuilderCache.release(sb));
            if (j2 == 0) {
                j2 = 1000;
            }
            if (!this.LJ && System.currentTimeMillis() - this.LIZLLL < 2 * this.LJFF && j2 != this.LJFF) {
                LIZIZ();
            }
            this.LJFF = j2;
            this.LIZIZ = action;
            if (!this.LJ && System.currentTimeMillis() - this.LIZLLL < 2 * this.LJFF) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(this.LIZ);
            sb2.append("]@{");
            sb2.append(hashCode());
            sb2.append("} start");
            ALogger.i("AAM.ContinuousTimeTicker", StringBuilderCache.release(sb2));
            this.LJ = false;
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            long j3 = this.LJFF;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            this.LIZJ = ObservableCompat.LIZ(0L, j3, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 1), 3), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 2), 3));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('[');
        sb3.append(this.LIZ);
        sb3.append("] only invoke by main thread");
        ALogger.e("AAM.ContinuousTimeTicker", StringBuilderCache.release(sb3));
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS64S0200100_28(this, (ContinuousTimeTicker) j2, (long) action, (Function1<? super Long, Unit>) 0));
    }
}

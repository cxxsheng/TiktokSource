package com.bytedance.android.livesdk.chatroom.resolution.tips.stall;

import X.C06N3;
import X.C1947507dG;
import X.C1948407dP;
import X.InterfaceC1947907dK;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GameStallSceneStrategy implements InterfaceC1947907dK {
    public final DataCenter LIZIZ;
    public final C1947507dG LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public Disposable LJI;
    public Disposable LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;

    @Override // X.InterfaceC1947907dK
    public final void LIZLLL() {
        this.LJFF = -1L;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJII;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void LJFF() {
        ALogger.d("PlayerTipsLog", "GameStallSceneStrategy hideDowngradeViewTask");
        Disposable disposable = this.LJII;
        if (disposable != null && !disposable.isDisposed()) {
            this.LIZLLL = System.currentTimeMillis();
        }
        C1948407dP.LIZJ(new C06N3(2, 1, 124));
        Disposable disposable2 = this.LJII;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // X.InterfaceC1947907dK
    public final void LIZJ() {
        ALogger.d("PlayerTipsLog", "GameStallSceneStrategy handleStallStart");
        Disposable disposable = this.LJII;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZLLL;
        long j2 = jCurrentTimeMillis - j;
        if (j != 0 && j2 <= this.LJIIJJI) {
            return;
        }
        this.LJFF = jCurrentTimeMillis;
        this.LJI = Observable.timer(this.LJIIJ, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 399), 208));
    }

    @Override // X.InterfaceC1947907dK
    public final void LIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LJ = System.currentTimeMillis();
        this.LJFF = -1L;
    }

    @Override // X.InterfaceC1947907dK
    public final void LIZIZ(boolean z) {
        if (this.LJFF <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
        if (z) {
            LJFF();
        } else {
            long j = this.LJIIJ;
            if (jCurrentTimeMillis > j) {
                long j2 = (jCurrentTimeMillis - j) - this.LJIIIZ;
                if (j2 > 0) {
                    LJFF();
                } else {
                    LJ(-j2);
                }
            }
        }
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJFF = -1L;
    }

    public final void LJ(long j) {
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJII = Observable.timer(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 398), 208));
    }

    public GameStallSceneStrategy(DataCenter dataCenter, C1947507dG stallTipsConfig) {
        Intrinsics.checkNotNullParameter(stallTipsConfig, "stallTipsConfig");
        this.LIZIZ = dataCenter;
        this.LIZJ = stallTipsConfig;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJIIIIZZ = stallTipsConfig.LJ();
        this.LJIIIZ = stallTipsConfig.LJFF();
        this.LJIIJ = stallTipsConfig.LJI();
        this.LJIIJJI = stallTipsConfig.LIZLLL();
    }
}
